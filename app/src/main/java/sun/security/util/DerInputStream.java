package sun.security.util;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Date;
import java.util.Vector;
import org.jf.dexlib2.Opcode;

/* JADX INFO: loaded from: classes.dex */
public class DerInputStream {
    DerInputBuffer buffer;
    public byte tag;

    public DerInputStream(byte[] bArr) throws IOException {
        init(bArr, 0, bArr.length);
    }

    private void init(byte[] bArr, int i, int i2) throws IOException {
        if (i + 2 > bArr.length || i + i2 > bArr.length) {
            throw new IOException("Encoding bytes too short");
        }
        if (DerIndefLenConverter.isIndefinite(bArr[i + 1])) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            this.buffer = new DerInputBuffer(new DerIndefLenConverter().convert(bArr2));
        } else {
            this.buffer = new DerInputBuffer(bArr, i, i2);
        }
        this.buffer.mark(Integer.MAX_VALUE);
    }

    private String readString(byte b, String str, String str2) throws IOException {
        if (this.buffer.read() != b) {
            throw new IOException("DER input not a " + str + " string");
        }
        int length = getLength(this.buffer);
        byte[] bArr = new byte[length];
        if (length == 0 || this.buffer.read(bArr) == length) {
            return new String(bArr, str2);
        }
        throw new IOException("short read of DER " + str + " string");
    }

    public int available() {
        return this.buffer.available();
    }

    public String getBMPString() throws IOException {
        return readString(DerValue.tag_BMPString, "BMP", "UnicodeBigUnmarked");
    }

    public BigInteger getBigInteger() throws IOException {
        if (this.buffer.read() != 2) {
            throw new IOException("DER input, Integer tag error");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getBigInteger(getLength(derInputBuffer), false);
    }

    public byte[] getBitString() throws IOException {
        if (this.buffer.read() != 3) {
            throw new IOException("DER input not an bit string");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getBitString(getLength(derInputBuffer));
    }

    int getByte() throws IOException {
        return this.buffer.read() & 255;
    }

    public void getBytes(byte[] bArr) throws IOException {
        if (bArr.length != 0 && this.buffer.read(bArr) != bArr.length) {
            throw new IOException("short read of DER octet string");
        }
    }

    public DerValue getDerValue() throws IOException {
        return new DerValue(this.buffer);
    }

    public int getEnumerated() throws IOException {
        if (this.buffer.read() != 10) {
            throw new IOException("DER input, Enumerated tag error");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getInteger(getLength(derInputBuffer));
    }

    public String getGeneralString() throws IOException {
        return readString(DerValue.tag_GeneralString, "General", "ASCII");
    }

    public Date getGeneralizedTime() throws IOException {
        if (this.buffer.read() != 24) {
            throw new IOException("DER input, GeneralizedTime tag invalid ");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getGeneralizedTime(getLength(derInputBuffer));
    }

    public String getIA5String() throws IOException {
        return readString(DerValue.tag_IA5String, "IA5", "ASCII");
    }

    public int getInteger() throws IOException {
        if (this.buffer.read() != 2) {
            throw new IOException("DER input, Integer tag error");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getInteger(getLength(derInputBuffer));
    }

    int getLength() throws IOException {
        return getLength(this.buffer);
    }

    public void getNull() throws IOException {
        if (this.buffer.read() != 5 || this.buffer.read() != 0) {
            throw new IOException("getNull, bad data");
        }
    }

    public ObjectIdentifier getOID() throws IOException {
        return new ObjectIdentifier(this);
    }

    public byte[] getOctetString() throws IOException {
        if (this.buffer.read() != 4) {
            throw new IOException("DER input not an octet string");
        }
        int length = getLength(this.buffer);
        byte[] bArr = new byte[length];
        if (length == 0 || this.buffer.read(bArr) == length) {
            return bArr;
        }
        throw new IOException("short read of DER octet string");
    }

    public BigInteger getPositiveBigInteger() throws IOException {
        if (this.buffer.read() != 2) {
            throw new IOException("DER input, Integer tag error");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getBigInteger(getLength(derInputBuffer), true);
    }

    public String getPrintableString() throws IOException {
        return readString((byte) 19, "Printable", "ASCII");
    }

    public DerValue[] getSequence(int i) throws IOException {
        byte b = (byte) this.buffer.read();
        this.tag = b;
        if (b == 48) {
            return readVector(i);
        }
        throw new IOException("Sequence tag error");
    }

    public DerValue[] getSet(int i) throws IOException {
        byte b = (byte) this.buffer.read();
        this.tag = b;
        if (b == 49) {
            return readVector(i);
        }
        throw new IOException("Set tag error");
    }

    public String getT61String() throws IOException {
        return readString(DerValue.tag_T61String, "T61", "ISO-8859-1");
    }

    public Date getUTCTime() throws IOException {
        if (this.buffer.read() != 23) {
            throw new IOException("DER input, UTCtime tag invalid ");
        }
        DerInputBuffer derInputBuffer = this.buffer;
        return derInputBuffer.getUTCTime(getLength(derInputBuffer));
    }

    public String getUTF8String() throws IOException {
        return readString((byte) 12, "UTF-8", "UTF8");
    }

    public BitArray getUnalignedBitString() throws IOException {
        if (this.buffer.read() != 3) {
            throw new IOException("DER input not a bit string");
        }
        int length = getLength(this.buffer) - 1;
        int i = (length * 8) - this.buffer.read();
        byte[] bArr = new byte[length];
        if (length == 0 || this.buffer.read(bArr) == length) {
            return new BitArray(i, bArr);
        }
        throw new IOException("short read of DER bit string");
    }

    public void mark(int i) {
        this.buffer.mark(i);
    }

    public int peekByte() throws IOException {
        return this.buffer.peek();
    }

    protected DerValue[] readVector(int i) throws IOException {
        byte b = (byte) this.buffer.read();
        int length = getLength(b & 255, this.buffer);
        if (length == -1) {
            int iAvailable = this.buffer.available();
            byte[] bArr = new byte[iAvailable + 2];
            bArr[0] = this.tag;
            bArr[1] = b;
            DataInputStream dataInputStream = new DataInputStream(this.buffer);
            dataInputStream.readFully(bArr, 2, iAvailable);
            dataInputStream.close();
            DerInputBuffer derInputBuffer = new DerInputBuffer(new DerIndefLenConverter().convert(bArr));
            this.buffer = derInputBuffer;
            if (this.tag != derInputBuffer.read()) {
                throw new IOException("Indefinite length encoding not supported");
            }
            length = getLength(this.buffer);
        }
        if (length == 0) {
            return new DerValue[0];
        }
        DerInputStream derInputStreamSubStream = this.buffer.available() == length ? this : subStream(length, true);
        Vector vector = new Vector(i);
        do {
            vector.addElement(new DerValue(derInputStreamSubStream.buffer));
        } while (derInputStreamSubStream.available() > 0);
        if (derInputStreamSubStream.available() != 0) {
            throw new IOException("extra data at end of vector");
        }
        int size = vector.size();
        DerValue[] derValueArr = new DerValue[size];
        for (int i2 = 0; i2 < size; i2++) {
            derValueArr[i2] = (DerValue) vector.elementAt(i2);
        }
        return derValueArr;
    }

    public void reset() throws IOException {
        this.buffer.reset();
    }

    public DerInputStream subStream(int i, boolean z) throws IOException {
        DerInputBuffer derInputBufferDup = this.buffer.dup();
        derInputBufferDup.truncate(i);
        if (z) {
            this.buffer.skip(i);
        }
        return new DerInputStream(derInputBufferDup);
    }

    public byte[] toByteArray() {
        return this.buffer.toByteArray();
    }

    static int getLength(InputStream inputStream) throws IOException {
        return getLength(inputStream.read(), inputStream);
    }

    public DerInputStream(byte[] bArr, int i, int i2) throws IOException {
        init(bArr, i, i2);
    }

    static int getLength(int i, InputStream inputStream) throws IOException {
        if ((i & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
            return i;
        }
        int i2 = i & 127;
        if (i2 == 0) {
            return -1;
        }
        if (i2 >= 0 && i2 <= 4) {
            int i3 = 0;
            while (i2 > 0) {
                i3 = (i3 << 8) + (inputStream.read() & 255);
                i2--;
            }
            return i3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("DerInputStream.getLength(): lengthTag=");
        sb.append(i2);
        sb.append(", ");
        sb.append(i2 < 0 ? "incorrect DER encoding." : "too big.");
        throw new IOException(sb.toString());
    }

    public DerValue[] getSet(int i, boolean z) throws IOException {
        byte b = (byte) this.buffer.read();
        this.tag = b;
        if (!z && b != 49) {
            throw new IOException("Set tag error");
        }
        return readVector(i);
    }

    DerInputStream(DerInputBuffer derInputBuffer) {
        this.buffer = derInputBuffer;
        derInputBuffer.mark(Integer.MAX_VALUE);
    }
}
