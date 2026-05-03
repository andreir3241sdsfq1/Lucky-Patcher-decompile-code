package sun.security.x509;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jf.dexlib2.analysis.RegisterType;
import sun.security.action.GetBooleanAction;
import sun.security.pkcs.PKCS9Attribute;
import sun.security.util.Debug;
import sun.security.util.DerEncoder;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;

/* JADX INFO: loaded from: classes.dex */
public class AVA implements DerEncoder {
    static final int DEFAULT = 1;
    static final int RFC1779 = 2;
    static final int RFC2253 = 3;
    private static final String hexDigits = "0123456789ABCDEF";
    private static final String specialChars = ",+=\n<>#;";
    private static final String specialChars2253 = ",+\"\\<>;";
    private static final String specialCharsAll = ",=\n+<>#;\\\" ";
    final ObjectIdentifier oid;
    final DerValue value;
    private static final Debug debug = Debug.getInstance(X509CertImpl.NAME, "\t[AVA]");
    private static final boolean PRESERVE_OLD_DC_ENCODING = ((Boolean) AccessController.doPrivileged(new GetBooleanAction("com.sun.security.preserveOldDCEncoding"))).booleanValue();

    public AVA(ObjectIdentifier objectIdentifier, DerValue derValue) {
        if (objectIdentifier == null || derValue == null) {
            throw null;
        }
        this.oid = objectIdentifier;
        this.value = derValue;
    }

    private static Byte getEmbeddedHexPair(int i, Reader reader) throws IOException {
        char c = (char) i;
        if ("0123456789ABCDEF".indexOf(Character.toUpperCase(c)) < 0) {
            return null;
        }
        char c2 = (char) readChar(reader, "unexpected EOF - escaped hex value must include two valid digits");
        if ("0123456789ABCDEF".indexOf(Character.toUpperCase(c2)) < 0) {
            throw new IOException("escaped hex value must include two valid digits");
        }
        return new Byte((byte) ((Character.digit(c, 16) << 4) + Character.digit(c2, 16)));
    }

    private static String getEmbeddedHexString(List<Byte> list) throws IOException {
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i = 0; i < size; i++) {
            bArr[i] = list.get(i).byteValue();
        }
        return new String(bArr, "UTF8");
    }

    private static boolean isDerString(DerValue derValue, boolean z) {
        if (z) {
            byte b = derValue.tag;
            return b == 12 || b == 19;
        }
        byte b2 = derValue.tag;
        return b2 == 12 || b2 == 22 || b2 == 27 || b2 == 30 || b2 == 19 || b2 == 20;
    }

    private static boolean isTerminator(int i, int i2) {
        if (i != -1) {
            return (i == 59 || i == 62) ? i2 != 3 : i == 43 || i == 44;
        }
        return true;
    }

    private static DerValue parseHexString(Reader reader, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        byte b = 0;
        while (true) {
            int i3 = reader.read();
            if (isTerminator(i3, i)) {
                if (i2 == 0) {
                    throw new IOException("AVA parse, zero hex digits");
                }
                if (i2 % 2 != 1) {
                    return new DerValue(byteArrayOutputStream.toByteArray());
                }
                throw new IOException("AVA parse, odd number of hex digits");
            }
            char c = (char) i3;
            int iIndexOf = "0123456789ABCDEF".indexOf(Character.toUpperCase(c));
            if (iIndexOf == -1) {
                throw new IOException("AVA parse, invalid hex digit: " + c);
            }
            if (i2 % 2 == 1) {
                b = (byte) ((b * RegisterType.UNINIT_REF) + ((byte) iIndexOf));
                byteArrayOutputStream.write(b);
            } else {
                b = (byte) iIndexOf;
            }
            i2++;
        }
    }

    private DerValue parseQuotedString(Reader reader, StringBuilder sb) throws IOException {
        int i;
        int i2 = readChar(reader, "Quoted string did not end in quote");
        ArrayList arrayList = new ArrayList();
        boolean zIsPrintableStringChar = true;
        while (i2 != 34) {
            if (i2 == 92) {
                i2 = readChar(reader, "Quoted string did not end in quote");
                Byte embeddedHexPair = getEmbeddedHexPair(i2, reader);
                if (embeddedHexPair != null) {
                    arrayList.add(embeddedHexPair);
                    i2 = reader.read();
                    zIsPrintableStringChar = false;
                } else if (i2 != 92 && i2 != 34) {
                    char c = (char) i2;
                    if (specialChars.indexOf(c) < 0) {
                        throw new IOException("Invalid escaped character in AVA: " + c);
                    }
                }
            }
            if (arrayList.size() > 0) {
                sb.append(getEmbeddedHexString(arrayList));
                arrayList.clear();
            }
            char c2 = (char) i2;
            zIsPrintableStringChar &= DerValue.isPrintableStringChar(c2);
            sb.append(c2);
            i2 = readChar(reader, "Quoted string did not end in quote");
        }
        if (arrayList.size() > 0) {
            sb.append(getEmbeddedHexString(arrayList));
            arrayList.clear();
        }
        while (true) {
            i = reader.read();
            if (i != 10 && i != 32) {
                break;
            }
        }
        if (i == -1) {
            return (this.oid.equals(PKCS9Attribute.EMAIL_ADDRESS_OID) || (this.oid.equals(X500Name.DOMAIN_COMPONENT_OID) && !PRESERVE_OLD_DC_ENCODING)) ? new DerValue(DerValue.tag_IA5String, sb.toString().trim()) : zIsPrintableStringChar ? new DerValue(sb.toString().trim()) : new DerValue((byte) 12, sb.toString().trim());
        }
        throw new IOException("AVA had characters other than whitespace after terminating quote");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        throw new java.io.IOException("Invalid escaped character in AVA: '" + ((char) r7) + "'");
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017b A[LOOP:0: B:3:0x0013->B:91:0x017b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private sun.security.util.DerValue parseString(java.io.Reader r17, int r18, int r19, java.lang.StringBuilder r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.x509.AVA.parseString(java.io.Reader, int, int, java.lang.StringBuilder):sun.security.util.DerValue");
    }

    private static int readChar(Reader reader, String str) throws IOException {
        int i = reader.read();
        if (i != -1) {
            return i;
        }
        throw new IOException(str);
    }

    private String toKeyword(int i, Map<String, String> map) {
        return AVAKeyword.getKeyword(this.oid, i, map);
    }

    private String toKeywordValueString(String str) {
        char cCharAt;
        StringBuilder sb = new StringBuilder(40);
        sb.append(str);
        sb.append("=");
        try {
            String asString = this.value.getAsString();
            if (asString == null) {
                byte[] byteArray = this.value.toByteArray();
                sb.append('#');
                for (int i = 0; i < byteArray.length; i++) {
                    sb.append("0123456789ABCDEF".charAt((byteArray[i] >> 4) & 15));
                    sb.append("0123456789ABCDEF".charAt(byteArray[i] & RegisterType.DOUBLE_HI));
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                int i2 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    boolean z3 = true;
                    if (i2 >= asString.length()) {
                        break;
                    }
                    char cCharAt2 = asString.charAt(i2);
                    if (DerValue.isPrintableStringChar(cCharAt2) || ",+=\n<>#;\\\"".indexOf(cCharAt2) >= 0) {
                        if (!z && ((i2 == 0 && (cCharAt2 == ' ' || cCharAt2 == '\n')) || ",+=\n<>#;\\\"".indexOf(cCharAt2) >= 0)) {
                            z = true;
                        }
                        if (cCharAt2 != ' ' && cCharAt2 != '\n') {
                            if (cCharAt2 == '\"' || cCharAt2 == '\\') {
                                sb2.append('\\');
                            }
                            z3 = false;
                        } else if (!z && z2) {
                            z = true;
                        }
                        sb2.append(cCharAt2);
                        z2 = z3;
                    } else {
                        if (debug == null || !Debug.isOn("ava")) {
                            sb2.append(cCharAt2);
                        } else {
                            byte[] bytes = Character.toString(cCharAt2).getBytes("UTF8");
                            for (int i3 = 0; i3 < bytes.length; i3++) {
                                sb2.append('\\');
                                sb2.append(Character.toUpperCase(Character.forDigit((bytes[i3] >>> 4) & 15, 16)));
                                sb2.append(Character.toUpperCase(Character.forDigit(bytes[i3] & RegisterType.DOUBLE_HI, 16)));
                            }
                        }
                        z2 = false;
                    }
                    i2++;
                }
                if (sb2.length() > 0 && ((cCharAt = sb2.charAt(sb2.length() - 1)) == ' ' || cCharAt == '\n')) {
                    z = true;
                }
                if (z) {
                    sb.append("\"" + sb2.toString() + "\"");
                } else {
                    sb.append(sb2.toString());
                }
            }
            return sb.toString();
        } catch (IOException unused) {
            throw new IllegalArgumentException("DER Value conversion");
        }
    }

    private static boolean trailingSpace(Reader reader) throws IOException {
        boolean z = true;
        if (!reader.markSupported()) {
            return true;
        }
        reader.mark(9999);
        while (true) {
            int i = reader.read();
            if (i == -1) {
                break;
            }
            if (i != 32 && (i != 92 || reader.read() != 32)) {
                break;
            }
        }
        z = false;
        reader.reset();
        return z;
    }

    @Override // sun.security.util.DerEncoder
    public void derEncode(OutputStream outputStream) throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        DerOutputStream derOutputStream2 = new DerOutputStream();
        derOutputStream.putOID(this.oid);
        this.value.encode(derOutputStream);
        derOutputStream2.write((byte) 48, derOutputStream);
        outputStream.write(derOutputStream2.toByteArray());
    }

    public void encode(DerOutputStream derOutputStream) throws IOException {
        derEncode(derOutputStream);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AVA) {
            return toRFC2253CanonicalString().equals(((AVA) obj).toRFC2253CanonicalString());
        }
        return false;
    }

    public DerValue getDerValue() {
        return this.value;
    }

    public ObjectIdentifier getObjectIdentifier() {
        return this.oid;
    }

    public String getValueString() {
        try {
            String asString = this.value.getAsString();
            if (asString != null) {
                return asString;
            }
            throw new RuntimeException("AVA string is null");
        } catch (IOException e) {
            throw new RuntimeException("AVA error: " + e, e);
        }
    }

    boolean hasRFC2253Keyword() {
        return AVAKeyword.hasKeyword(this.oid, 3);
    }

    public int hashCode() {
        return toRFC2253CanonicalString().hashCode();
    }

    public String toRFC1779String() {
        return toRFC1779String(Collections.emptyMap());
    }

    public String toRFC2253CanonicalString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append(toKeyword(3, Collections.emptyMap()));
        sb.append('=');
        if ((sb.charAt(0) < '0' || sb.charAt(0) > '9') && isDerString(this.value, true)) {
            try {
                String str = new String(this.value.getDataBytes(), "UTF8");
                StringBuilder sb2 = new StringBuilder();
                boolean z = false;
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (DerValue.isPrintableStringChar(cCharAt) || ",+<>;\"\\".indexOf(cCharAt) >= 0 || (i == 0 && cCharAt == '#')) {
                        if ((i == 0 && cCharAt == '#') || ",+<>;\"\\".indexOf(cCharAt) >= 0) {
                            sb2.append('\\');
                        }
                        if (Character.isWhitespace(cCharAt)) {
                            if (!z) {
                                sb2.append(cCharAt);
                                z = true;
                            }
                        } else {
                            sb2.append(cCharAt);
                        }
                    } else if (debug == null || !Debug.isOn("ava")) {
                        sb2.append(cCharAt);
                    } else {
                        try {
                            byte[] bytes = Character.toString(cCharAt).getBytes("UTF8");
                            for (int i2 = 0; i2 < bytes.length; i2++) {
                                sb2.append('\\');
                                sb2.append(Character.forDigit((bytes[i2] >>> 4) & 15, 16));
                                sb2.append(Character.forDigit(bytes[i2] & RegisterType.DOUBLE_HI, 16));
                            }
                        } catch (IOException unused) {
                            throw new IllegalArgumentException("DER Value conversion");
                        }
                    }
                    z = false;
                }
                sb.append(sb2.toString().trim());
            } catch (IOException unused2) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        } else {
            try {
                byte[] byteArray = this.value.toByteArray();
                sb.append('#');
                for (byte b : byteArray) {
                    sb.append(Character.forDigit((b >>> 4) & 15, 16));
                    sb.append(Character.forDigit(b & RegisterType.DOUBLE_HI, 16));
                }
            } catch (IOException unused3) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        }
        String string = sb.toString();
        Locale locale = Locale.US;
        return string.toUpperCase(locale).toLowerCase(locale);
    }

    public String toRFC2253String() {
        return toRFC2253String(Collections.emptyMap());
    }

    public String toString() {
        return toKeywordValueString(toKeyword(1, Collections.emptyMap()));
    }

    public String toRFC1779String(Map<String, String> map) {
        return toKeywordValueString(toKeyword(2, map));
    }

    public String toRFC2253String(Map<String, String> map) {
        char c;
        StringBuilder sb = new StringBuilder(100);
        sb.append(toKeyword(3, map));
        sb.append('=');
        int i = 0;
        if ((sb.charAt(0) < '0' || sb.charAt(0) > '9') && isDerString(this.value, false)) {
            try {
                String str = new String(this.value.getDataBytes(), "UTF8");
                StringBuilder sb2 = new StringBuilder();
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (DerValue.isPrintableStringChar(cCharAt) || ",=+<>#;\"\\".indexOf(cCharAt) >= 0) {
                        if (",=+<>#;\"\\".indexOf(cCharAt) >= 0) {
                            sb2.append('\\');
                        }
                        sb2.append(cCharAt);
                    } else if (debug == null || !Debug.isOn("ava")) {
                        sb2.append(cCharAt);
                    } else {
                        try {
                            byte[] bytes = Character.toString(cCharAt).getBytes("UTF8");
                            for (int i3 = 0; i3 < bytes.length; i3++) {
                                sb2.append('\\');
                                sb2.append(Character.toUpperCase(Character.forDigit((bytes[i3] >>> 4) & 15, 16)));
                                sb2.append(Character.toUpperCase(Character.forDigit(bytes[i3] & RegisterType.DOUBLE_HI, 16)));
                            }
                        } catch (IOException unused) {
                            throw new IllegalArgumentException("DER Value conversion");
                        }
                    }
                }
                char[] charArray = sb2.toString().toCharArray();
                StringBuilder sb3 = new StringBuilder();
                int i4 = 0;
                while (i4 < charArray.length && ((c = charArray[i4]) == ' ' || c == '\r')) {
                    i4++;
                }
                int length = charArray.length - 1;
                while (length >= 0) {
                    char c2 = charArray[length];
                    if (c2 != ' ' && c2 != '\r') {
                        break;
                    }
                    length--;
                }
                while (i < charArray.length) {
                    char c3 = charArray[i];
                    if (i < i4 || i > length) {
                        sb3.append('\\');
                    }
                    sb3.append(c3);
                    i++;
                }
                sb.append(sb3.toString());
            } catch (IOException unused2) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        } else {
            try {
                byte[] byteArray = this.value.toByteArray();
                sb.append('#');
                while (i < byteArray.length) {
                    byte b = byteArray[i];
                    sb.append(Character.forDigit((b >>> 4) & 15, 16));
                    sb.append(Character.forDigit(b & RegisterType.DOUBLE_HI, 16));
                    i++;
                }
            } catch (IOException unused3) {
                throw new IllegalArgumentException("DER Value conversion");
            }
        }
        return sb.toString();
    }

    AVA(Reader reader) throws IOException {
        this(reader, 1);
    }

    AVA(Reader reader, Map<String, String> map) throws IOException {
        this(reader, 1, map);
    }

    AVA(Reader reader, int i) throws IOException {
        this(reader, i, Collections.emptyMap());
    }

    AVA(Reader reader, int i, Map<String, String> map) throws IOException {
        int i2;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = readChar(reader, "Incorrect AVA format");
            if (i3 == 61) {
                break;
            } else {
                sb.append((char) i3);
            }
        }
        this.oid = AVAKeyword.getOID(sb.toString(), i, map);
        sb.setLength(0);
        if (i != 3) {
            while (true) {
                i2 = reader.read();
                if (i2 != 32 && i2 != 10) {
                    break;
                }
            }
        } else {
            i2 = reader.read();
            if (i2 == 32) {
                throw new IOException("Incorrect AVA RFC2253 format - leading space must be escaped");
            }
        }
        if (i2 == -1) {
            this.value = new DerValue("");
            return;
        }
        if (i2 == 35) {
            this.value = parseHexString(reader, i);
        } else if (i2 == 34 && i != 3) {
            this.value = parseQuotedString(reader, sb);
        } else {
            this.value = parseString(reader, i2, i, sb);
        }
    }

    AVA(DerValue derValue) throws IOException {
        if (derValue.tag == 48) {
            this.oid = X500Name.intern(derValue.data.getOID());
            this.value = derValue.data.getDerValue();
            if (derValue.data.available() == 0) {
                return;
            }
            throw new IOException("AVA, extra bytes = " + derValue.data.available());
        }
        throw new IOException("AVA not a sequence");
    }

    AVA(DerInputStream derInputStream) throws IOException {
        this(derInputStream.getDerValue());
    }
}
