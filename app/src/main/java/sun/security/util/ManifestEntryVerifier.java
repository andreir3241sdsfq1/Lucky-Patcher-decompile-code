package sun.security.util;

import java.io.IOException;
import java.security.CodeSigner;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarException;
import java.util.jar.Manifest;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.analysis.RegisterType;
import sun.misc.BASE64Decoder;

/* JADX INFO: loaded from: classes.dex */
public class ManifestEntryVerifier {
    private static final Debug debug = Debug.getInstance("jar");
    private static final char[] hexc = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private BASE64Decoder decoder;
    private JarEntry entry;
    private Manifest man;
    private String name = null;
    private boolean skip = true;
    private CodeSigner[] signers = null;
    HashMap<String, MessageDigest> createdDigests = new HashMap<>(11);
    ArrayList<MessageDigest> digests = new ArrayList<>();
    ArrayList<byte[]> manifestHashes = new ArrayList<>();

    public ManifestEntryVerifier(Manifest manifest) {
        this.decoder = null;
        this.decoder = new BASE64Decoder();
        this.man = manifest;
    }

    static String toHex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = hexc;
            stringBuffer.append(cArr[(bArr[i] >> 4) & 15]);
            stringBuffer.append(cArr[bArr[i] & RegisterType.DOUBLE_HI]);
        }
        return stringBuffer.toString();
    }

    public JarEntry getEntry() {
        return this.entry;
    }

    public void setEntry(String str, JarEntry jarEntry) throws IOException {
        this.digests.clear();
        this.manifestHashes.clear();
        this.name = str;
        this.entry = jarEntry;
        this.skip = true;
        this.signers = null;
        Manifest manifest = this.man;
        if (manifest == null || str == null) {
            return;
        }
        Attributes attributes = manifest.getAttributes(str);
        if (attributes == null) {
            attributes = this.man.getAttributes("./" + str);
            if (attributes == null) {
                attributes = this.man.getAttributes(InternalZipConstants.ZIP_FILE_SEPARATOR + str);
                if (attributes == null) {
                    return;
                }
            }
        }
        for (Map.Entry<Object, Object> entry : attributes.entrySet()) {
            String string = entry.getKey().toString();
            if (string.toUpperCase(Locale.ENGLISH).endsWith("-DIGEST")) {
                String strSubstring = string.substring(0, string.length() - 7);
                MessageDigest messageDigest = this.createdDigests.get(strSubstring);
                if (messageDigest == null) {
                    try {
                        messageDigest = MessageDigest.getInstance(strSubstring);
                        this.createdDigests.put(strSubstring, messageDigest);
                    } catch (NoSuchAlgorithmException unused) {
                    }
                }
                if (messageDigest != null) {
                    this.skip = false;
                    messageDigest.reset();
                    this.digests.add(messageDigest);
                    this.manifestHashes.add(this.decoder.decodeBuffer((String) entry.getValue()));
                }
            }
        }
    }

    public void update(byte b) {
        if (this.skip) {
            return;
        }
        for (int i = 0; i < this.digests.size(); i++) {
            this.digests.get(i).update(b);
        }
    }

    public CodeSigner[] verify(Hashtable<String, CodeSigner[]> hashtable, Hashtable<String, CodeSigner[]> hashtable2) throws JarException {
        if (this.skip) {
            return null;
        }
        CodeSigner[] codeSignerArr = this.signers;
        if (codeSignerArr != null) {
            return codeSignerArr;
        }
        for (int i = 0; i < this.digests.size(); i++) {
            MessageDigest messageDigest = this.digests.get(i);
            byte[] bArr = this.manifestHashes.get(i);
            byte[] bArrDigest = messageDigest.digest();
            Debug debug2 = debug;
            if (debug2 != null) {
                debug2.println("Manifest Entry: " + this.name + " digest=" + messageDigest.getAlgorithm());
                StringBuilder sb = new StringBuilder();
                sb.append("  manifest ");
                sb.append(toHex(bArr));
                debug2.println(sb.toString());
                debug2.println("  computed " + toHex(bArrDigest));
                debug2.println();
            }
            if (!MessageDigest.isEqual(bArrDigest, bArr)) {
                throw new SecurityException(messageDigest.getAlgorithm() + " digest error for " + this.name);
            }
        }
        CodeSigner[] codeSignerArrRemove = hashtable2.remove(this.name);
        this.signers = codeSignerArrRemove;
        if (codeSignerArrRemove != null) {
            hashtable.put(this.name, codeSignerArrRemove);
        }
        return this.signers;
    }

    public void update(byte[] bArr, int i, int i2) {
        if (this.skip) {
            return;
        }
        for (int i3 = 0; i3 < this.digests.size(); i3++) {
            this.digests.get(i3).update(bArr, i, i2);
        }
    }
}
