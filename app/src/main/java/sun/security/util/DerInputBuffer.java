package sun.security.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
class DerInputBuffer extends ByteArrayInputStream implements Cloneable {
    DerInputBuffer(byte[] bArr) {
        super(bArr);
    }

    private Date getTime(int i, boolean z) throws IOException {
        String str;
        int iDigit;
        int i2;
        int i3;
        int iDigit2;
        byte[] bArr;
        if (z) {
            byte[] bArr2 = ((ByteArrayInputStream) this).buf;
            int i4 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i4 + 1;
            int iDigit3 = Character.digit((char) bArr2[i4], 10) * 1000;
            byte[] bArr3 = ((ByteArrayInputStream) this).buf;
            int i5 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i5 + 1;
            int iDigit4 = iDigit3 + (Character.digit((char) bArr3[i5], 10) * 100);
            byte[] bArr4 = ((ByteArrayInputStream) this).buf;
            int i6 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i6 + 1;
            int iDigit5 = iDigit4 + (Character.digit((char) bArr4[i6], 10) * 10);
            byte[] bArr5 = ((ByteArrayInputStream) this).buf;
            int i7 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i7 + 1;
            iDigit = iDigit5 + Character.digit((char) bArr5[i7], 10);
            i2 = i - 2;
            str = "Generalized";
        } else {
            byte[] bArr6 = ((ByteArrayInputStream) this).buf;
            int i8 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i8 + 1;
            int iDigit6 = Character.digit((char) bArr6[i8], 10) * 10;
            byte[] bArr7 = ((ByteArrayInputStream) this).buf;
            int i9 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i9 + 1;
            int iDigit7 = iDigit6 + Character.digit((char) bArr7[i9], 10);
            str = "UTC";
            iDigit = iDigit7 < 50 ? iDigit7 + 2000 : iDigit7 + 1900;
            i2 = i;
        }
        byte[] bArr8 = ((ByteArrayInputStream) this).buf;
        int i10 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i10 + 1;
        int iDigit8 = Character.digit((char) bArr8[i10], 10) * 10;
        byte[] bArr9 = ((ByteArrayInputStream) this).buf;
        int i11 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i11 + 1;
        int iDigit9 = iDigit8 + Character.digit((char) bArr9[i11], 10);
        byte[] bArr10 = ((ByteArrayInputStream) this).buf;
        int i12 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i12 + 1;
        int iDigit10 = Character.digit((char) bArr10[i12], 10) * 10;
        byte[] bArr11 = ((ByteArrayInputStream) this).buf;
        int i13 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i13 + 1;
        int iDigit11 = iDigit10 + Character.digit((char) bArr11[i13], 10);
        byte[] bArr12 = ((ByteArrayInputStream) this).buf;
        int i14 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i14 + 1;
        int iDigit12 = Character.digit((char) bArr12[i14], 10) * 10;
        byte[] bArr13 = ((ByteArrayInputStream) this).buf;
        int i15 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i15 + 1;
        int iDigit13 = iDigit12 + Character.digit((char) bArr13[i15], 10);
        byte[] bArr14 = ((ByteArrayInputStream) this).buf;
        int i16 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i16 + 1;
        int iDigit14 = Character.digit((char) bArr14[i16], 10) * 10;
        byte[] bArr15 = ((ByteArrayInputStream) this).buf;
        int i17 = ((ByteArrayInputStream) this).pos;
        ((ByteArrayInputStream) this).pos = i17 + 1;
        int iDigit15 = iDigit14 + Character.digit((char) bArr15[i17], 10);
        int i18 = i2 - 10;
        byte b = 90;
        if (i18 <= 2 || i18 >= 12) {
            i3 = 0;
        } else {
            byte[] bArr16 = ((ByteArrayInputStream) this).buf;
            int i19 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i19 + 1;
            int iDigit16 = Character.digit((char) bArr16[i19], 10) * 10;
            byte[] bArr17 = ((ByteArrayInputStream) this).buf;
            int i20 = ((ByteArrayInputStream) this).pos;
            ((ByteArrayInputStream) this).pos = i20 + 1;
            int iDigit17 = iDigit16 + Character.digit((char) bArr17[i20], 10);
            int i21 = i2 - 12;
            byte[] bArr18 = ((ByteArrayInputStream) this).buf;
            int i22 = ((ByteArrayInputStream) this).pos;
            byte b2 = bArr18[i22];
            if (b2 == 46 || b2 == 44) {
                int i23 = i2 - 13;
                int i24 = i22 + 1;
                ((ByteArrayInputStream) this).pos = i24;
                int i25 = 0;
                while (true) {
                    bArr = ((ByteArrayInputStream) this).buf;
                    byte b3 = bArr[i24];
                    if (b3 == b || b3 == 43 || b3 == 45) {
                        break;
                    }
                    i24++;
                    i25++;
                    b = 90;
                }
                if (i25 == 1) {
                    int i26 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i26 + 1;
                    iDigit2 = Character.digit((char) bArr[i26], 10) * 100;
                } else if (i25 == 2) {
                    int i27 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i27 + 1;
                    int iDigit18 = Character.digit((char) bArr[i27], 10) * 100;
                    byte[] bArr19 = ((ByteArrayInputStream) this).buf;
                    int i28 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i28 + 1;
                    iDigit2 = iDigit18 + (Character.digit((char) bArr19[i28], 10) * 10);
                } else {
                    if (i25 != 3) {
                        throw new IOException("Parse " + str + " time, unsupported precision for seconds value");
                    }
                    int i29 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i29 + 1;
                    int iDigit19 = Character.digit((char) bArr[i29], 10) * 100;
                    byte[] bArr20 = ((ByteArrayInputStream) this).buf;
                    int i30 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i30 + 1;
                    int iDigit20 = iDigit19 + (Character.digit((char) bArr20[i30], 10) * 10);
                    byte[] bArr21 = ((ByteArrayInputStream) this).buf;
                    int i31 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i31 + 1;
                    iDigit2 = iDigit20 + Character.digit((char) bArr21[i31], 10);
                }
                i18 = i23 - i25;
                i3 = iDigit17;
                if (iDigit9 != 0 || iDigit11 == 0 || iDigit9 > 12 || iDigit11 > 31 || iDigit13 >= 24 || iDigit15 >= 60 || i3 >= 60) {
                    throw new IOException("Parse " + str + " time, invalid format");
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                gregorianCalendar.set(1, iDigit);
                gregorianCalendar.set(2, iDigit9);
                gregorianCalendar.set(5, iDigit11);
                gregorianCalendar.set(10, iDigit13);
                gregorianCalendar.set(12, iDigit15);
                gregorianCalendar.set(13, i3);
                gregorianCalendar.set(14, iDigit2);
                long timeInMillis = gregorianCalendar.getTimeInMillis();
                if (i18 != 1 && i18 != 5) {
                    throw new IOException("Parse " + str + " time, invalid offset");
                }
                byte[] bArr22 = ((ByteArrayInputStream) this).buf;
                int i32 = ((ByteArrayInputStream) this).pos;
                int i33 = i32 + 1;
                ((ByteArrayInputStream) this).pos = i33;
                byte b4 = bArr22[i32];
                if (b4 == 43) {
                    ((ByteArrayInputStream) this).pos = i32 + 2;
                    int iDigit21 = Character.digit((char) bArr22[i33], 10) * 10;
                    byte[] bArr23 = ((ByteArrayInputStream) this).buf;
                    int i34 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i34 + 1;
                    int iDigit22 = iDigit21 + Character.digit((char) bArr23[i34], 10);
                    byte[] bArr24 = ((ByteArrayInputStream) this).buf;
                    int i35 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i35 + 1;
                    int iDigit23 = Character.digit((char) bArr24[i35], 10) * 10;
                    byte[] bArr25 = ((ByteArrayInputStream) this).buf;
                    int i36 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i36 + 1;
                    int iDigit24 = iDigit23 + Character.digit((char) bArr25[i36], 10);
                    if (iDigit22 >= 24 || iDigit24 >= 60) {
                        throw new IOException("Parse " + str + " time, +hhmm");
                    }
                    timeInMillis -= (long) (((iDigit22 * 60) + iDigit24) * 60000);
                } else if (b4 == 45) {
                    ((ByteArrayInputStream) this).pos = i32 + 2;
                    int iDigit25 = Character.digit((char) bArr22[i33], 10) * 10;
                    byte[] bArr26 = ((ByteArrayInputStream) this).buf;
                    int i37 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i37 + 1;
                    int iDigit26 = iDigit25 + Character.digit((char) bArr26[i37], 10);
                    byte[] bArr27 = ((ByteArrayInputStream) this).buf;
                    int i38 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i38 + 1;
                    int iDigit27 = Character.digit((char) bArr27[i38], 10) * 10;
                    byte[] bArr28 = ((ByteArrayInputStream) this).buf;
                    int i39 = ((ByteArrayInputStream) this).pos;
                    ((ByteArrayInputStream) this).pos = i39 + 1;
                    int iDigit28 = iDigit27 + Character.digit((char) bArr28[i39], 10);
                    if (iDigit26 >= 24 || iDigit28 >= 60) {
                        throw new IOException("Parse " + str + " time, -hhmm");
                    }
                    timeInMillis += (long) (((iDigit26 * 60) + iDigit28) * 60000);
                } else if (b4 != 90) {
                    throw new IOException("Parse " + str + " time, garbage offset");
                }
                return new Date(timeInMillis);
            }
            i3 = iDigit17;
            i18 = i21;
        }
        iDigit2 = 0;
        if (iDigit9 != 0) {
        }
        throw new IOException("Parse " + str + " time, invalid format");
    }

    DerInputBuffer dup() {
        try {
            DerInputBuffer derInputBuffer = (DerInputBuffer) clone();
            derInputBuffer.mark(Integer.MAX_VALUE);
            return derInputBuffer;
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException(e.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof DerInputBuffer) {
            return equals((DerInputBuffer) obj);
        }
        return false;
    }

    BigInteger getBigInteger(int i, boolean z) throws IOException {
        if (i > available()) {
            throw new IOException("short read of integer");
        }
        if (i == 0) {
            throw new IOException("Invalid encoding: zero length Int value");
        }
        byte[] bArr = new byte[i];
        System.arraycopy(((ByteArrayInputStream) this).buf, ((ByteArrayInputStream) this).pos, bArr, 0, i);
        skip(i);
        return z ? new BigInteger(1, bArr) : new BigInteger(bArr);
    }

    public byte[] getBitString(int i) throws IOException {
        if (i > available()) {
            throw new IOException("short read of bit string");
        }
        if (i == 0) {
            throw new IOException("Invalid encoding: zero length bit string");
        }
        byte[] bArr = ((ByteArrayInputStream) this).buf;
        int i2 = ((ByteArrayInputStream) this).pos;
        byte b = bArr[i2];
        if (b < 0 || b > 7) {
            throw new IOException("Invalid number of padding bits");
        }
        int i3 = i - 1;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2 + 1, bArr2, 0, i3);
        if (b != 0) {
            int i4 = i - 2;
            bArr2[i4] = (byte) (bArr2[i4] & (255 << b));
        }
        skip(i);
        return bArr2;
    }

    public Date getGeneralizedTime(int i) throws IOException {
        if (i > available()) {
            throw new IOException("short read of DER Generalized Time");
        }
        if (i < 13 || i > 23) {
            throw new IOException("DER Generalized Time length error");
        }
        return getTime(i, true);
    }

    public int getInteger(int i) throws IOException {
        BigInteger bigInteger = getBigInteger(i, false);
        if (bigInteger.compareTo(BigInteger.valueOf(-2147483648L)) < 0) {
            throw new IOException("Integer below minimum valid value");
        }
        if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) <= 0) {
            return bigInteger.intValue();
        }
        throw new IOException("Integer exceeds maximum valid value");
    }

    public Date getUTCTime(int i) throws IOException {
        if (i > available()) {
            throw new IOException("short read of DER UTC Time");
        }
        if (i < 11 || i > 17) {
            throw new IOException("DER UTC Time length error");
        }
        return getTime(i, false);
    }

    BitArray getUnalignedBitString() throws IOException {
        if (((ByteArrayInputStream) this).pos >= ((ByteArrayInputStream) this).count) {
            return null;
        }
        int iAvailable = available();
        byte[] bArr = ((ByteArrayInputStream) this).buf;
        int i = ((ByteArrayInputStream) this).pos;
        int i2 = bArr[i] & 255;
        if (i2 > 7) {
            throw new IOException("Invalid value for unused bits: " + i2);
        }
        int i3 = iAvailable - 1;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 == 0 ? 0 : (i3 * 8) - i2;
        System.arraycopy(bArr, i + 1, bArr2, 0, i3);
        BitArray bitArray = new BitArray(i4, bArr2);
        ((ByteArrayInputStream) this).pos = ((ByteArrayInputStream) this).count;
        return bitArray;
    }

    public int hashCode() throws IOException {
        int iAvailable = available();
        int i = ((ByteArrayInputStream) this).pos;
        int i2 = 0;
        for (int i3 = 0; i3 < iAvailable; i3++) {
            i2 += ((ByteArrayInputStream) this).buf[i + i3] * i3;
        }
        return i2;
    }

    int peek() throws IOException {
        int i = ((ByteArrayInputStream) this).pos;
        if (i < ((ByteArrayInputStream) this).count) {
            return ((ByteArrayInputStream) this).buf[i];
        }
        throw new IOException("out of data");
    }

    byte[] toByteArray() throws IOException {
        int iAvailable = available();
        if (iAvailable <= 0) {
            return null;
        }
        byte[] bArr = new byte[iAvailable];
        System.arraycopy(((ByteArrayInputStream) this).buf, ((ByteArrayInputStream) this).pos, bArr, 0, iAvailable);
        return bArr;
    }

    void truncate(int i) throws IOException {
        if (i > available()) {
            throw new IOException("insufficient data");
        }
        ((ByteArrayInputStream) this).count = ((ByteArrayInputStream) this).pos + i;
    }

    DerInputBuffer(byte[] bArr, int i, int i2) {
        super(bArr, i, i2);
    }

    boolean equals(DerInputBuffer derInputBuffer) throws IOException {
        if (this == derInputBuffer) {
            return true;
        }
        int iAvailable = available();
        if (derInputBuffer.available() != iAvailable) {
            return false;
        }
        for (int i = 0; i < iAvailable; i++) {
            if (((ByteArrayInputStream) this).buf[((ByteArrayInputStream) this).pos + i] != ((ByteArrayInputStream) derInputBuffer).buf[((ByteArrayInputStream) derInputBuffer).pos + i]) {
                return false;
            }
        }
        return true;
    }

    byte[] getBitString() throws IOException {
        return getBitString(available());
    }
}
