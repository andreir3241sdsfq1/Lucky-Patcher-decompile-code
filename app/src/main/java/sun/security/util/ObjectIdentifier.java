package sun.security.util;

import java.io.IOException;
import java.io.Serializable;
import org.jf.dexlib2.Opcode;

/* JADX INFO: loaded from: classes.dex */
public final class ObjectIdentifier implements Serializable {
    private static final int allocationQuantum = 5;
    private static final int maxFirstComponent = 2;
    private static final int maxSecondComponent = 39;
    private static final long serialVersionUID = 8697030238860181294L;
    private int componentLen;
    private int[] components;
    private volatile transient String stringForm;

    public ObjectIdentifier(String str) throws IOException {
        int i = 0;
        this.componentLen = 0;
        int i2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(46, i2);
            if (iIndexOf == -1) {
                break;
            }
            i2 = iIndexOf + 1;
            this.componentLen++;
        }
        int i3 = this.componentLen + 1;
        this.componentLen = i3;
        this.components = new int[i3];
        int i4 = 0;
        while (true) {
            try {
                int iIndexOf2 = str.indexOf(46, i);
                if (iIndexOf2 == -1) {
                    this.components[i4] = Integer.valueOf(str.substring(i)).intValue();
                    checkValidOid(this.components, this.componentLen);
                    this.stringForm = str;
                    return;
                }
                this.components[i4] = Integer.valueOf(str.substring(i, iIndexOf2)).intValue();
                i = iIndexOf2 + 1;
                i4++;
            } catch (Exception e) {
                throw new IOException("ObjectIdentifier() -- Invalid format: " + e.toString());
            }
        }
    }

    private void checkValidOid(int[] iArr, int i) throws IOException {
        if (iArr == null || i < 2) {
            throw new IOException("ObjectIdentifier() -- Must be at least two oid components ");
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] < 0) {
                throw new IOException("ObjectIdentifier() -- oid component #" + (i2 + 1) + " must be non-negative ");
            }
        }
        int i3 = iArr[0];
        if (i3 > 2) {
            throw new IOException("ObjectIdentifier() -- First oid component is invalid ");
        }
        if (i3 < 2 && iArr[1] > 39) {
            throw new IOException("ObjectIdentifier() -- Second oid component is invalid ");
        }
    }

    private static int getComponent(DerInputStream derInputStream) throws IOException {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i << 7;
            int i4 = derInputStream.getByte();
            if (i2 == 0 && i4 == 128) {
                throw new IOException("ObjectIdentifier() -- sub component starts with 0x80");
            }
            i = i3 | (i4 & 127);
            if ((i4 & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
                return i;
            }
        }
        throw new IOException("ObjectIdentifier() -- component value too big");
    }

    private void initFromEncoding(DerInputStream derInputStream, int i) throws IOException {
        this.components = new int[5];
        this.componentLen = 0;
        boolean z = true;
        while (derInputStream.available() > i) {
            int component = getComponent(derInputStream);
            if (component < 0) {
                throw new IOException("ObjectIdentifier() -- component values must be nonnegative");
            }
            if (z) {
                int i2 = component < 40 ? 0 : component < 80 ? 1 : 2;
                int[] iArr = this.components;
                iArr[0] = i2;
                iArr[1] = component - (i2 * 40);
                this.componentLen = 2;
                z = false;
            } else {
                int i3 = this.componentLen;
                int[] iArr2 = this.components;
                if (i3 >= iArr2.length) {
                    int[] iArr3 = new int[iArr2.length + 5];
                    System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
                    this.components = iArr3;
                }
                int[] iArr4 = this.components;
                int i4 = this.componentLen;
                this.componentLen = i4 + 1;
                iArr4[i4] = component;
            }
        }
        checkValidOid(this.components, this.componentLen);
        if (derInputStream.available() != i) {
            throw new IOException("ObjectIdentifier() -- malformed input data");
        }
    }

    public static ObjectIdentifier newInternal(int[] iArr) {
        return new ObjectIdentifier(iArr, true);
    }

    private static void putComponent(DerOutputStream derOutputStream, int i) throws IOException {
        byte[] bArr = new byte[4];
        int i2 = 0;
        while (i2 < 4) {
            bArr[i2] = (byte) (i & 127);
            i >>>= 7;
            if (i == 0) {
                break;
            } else {
                i2++;
            }
        }
        while (i2 > 0) {
            derOutputStream.write(bArr[i2] | DerValue.TAG_CONTEXT);
            i2--;
        }
        derOutputStream.write(bArr[0]);
    }

    void encode(DerOutputStream derOutputStream) throws IOException {
        DerOutputStream derOutputStream2 = new DerOutputStream();
        int[] iArr = this.components;
        int i = iArr[0];
        if (i < 2) {
            derOutputStream2.write((i * 40) + iArr[1]);
        } else {
            putComponent(derOutputStream2, (i * 40) + iArr[1]);
        }
        for (int i2 = 2; i2 < this.componentLen; i2++) {
            putComponent(derOutputStream2, this.components[i2]);
        }
        derOutputStream.write((byte) 6, derOutputStream2);
    }

    @Deprecated
    public boolean equals(ObjectIdentifier objectIdentifier) {
        return equals((Object) objectIdentifier);
    }

    public int hashCode() {
        int i = this.componentLen;
        for (int i2 = 0; i2 < this.componentLen; i2++) {
            i += this.components[i2] * 37;
        }
        return i;
    }

    public boolean precedes(ObjectIdentifier objectIdentifier) {
        int i;
        int i2;
        if (objectIdentifier != this && (i = this.componentLen) >= (i2 = objectIdentifier.componentLen)) {
            if (i2 < i) {
                return true;
            }
            for (int i3 = 0; i3 < this.componentLen; i3++) {
                if (objectIdentifier.components[i3] < this.components[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        String str = this.stringForm;
        if (str != null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(this.componentLen * 4);
        for (int i = 0; i < this.componentLen; i++) {
            if (i != 0) {
                stringBuffer.append('.');
            }
            stringBuffer.append(this.components[i]);
        }
        String string = stringBuffer.toString();
        this.stringForm = string;
        return string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectIdentifier)) {
            return false;
        }
        ObjectIdentifier objectIdentifier = (ObjectIdentifier) obj;
        if (this.componentLen != objectIdentifier.componentLen) {
            return false;
        }
        for (int i = 0; i < this.componentLen; i++) {
            if (this.components[i] != objectIdentifier.components[i]) {
                return false;
            }
        }
        return true;
    }

    public ObjectIdentifier(int[] iArr) throws IOException {
        checkValidOid(iArr, iArr.length);
        this.components = (int[]) iArr.clone();
        this.componentLen = iArr.length;
    }

    public ObjectIdentifier(DerInputStream derInputStream) throws IOException {
        byte b = (byte) derInputStream.getByte();
        if (b == 6) {
            int iAvailable = (derInputStream.available() - derInputStream.getLength()) - 1;
            if (iAvailable >= 0) {
                initFromEncoding(derInputStream, iAvailable);
                return;
            }
            throw new IOException("ObjectIdentifier() -- not enough data");
        }
        throw new IOException("ObjectIdentifier() -- data isn't an object ID (tag = " + ((int) b) + ")");
    }

    ObjectIdentifier(DerInputBuffer derInputBuffer) throws IOException {
        initFromEncoding(new DerInputStream(derInputBuffer), 0);
    }

    private ObjectIdentifier(int[] iArr, boolean z) {
        this.components = iArr;
        this.componentLen = iArr.length;
    }
}
