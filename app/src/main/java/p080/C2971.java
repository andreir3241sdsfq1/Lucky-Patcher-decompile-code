package p080;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p077.C2938;
import p081.C2984;

/* JADX INFO: renamed from: ʾʼ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2971 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final OutputStream f9036 = new C2972();

    /* JADX INFO: renamed from: ʾʼ.ʼ$ʻ, reason: contains not printable characters */
    static class C2972 extends OutputStream {
        C2972() {
        }

        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            C2938.m7895(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            C2938.m7895(bArr);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static byte[] m7950(Deque<byte[]> deque, int i) {
        byte[] bArr = new byte[i];
        int i2 = i;
        while (i2 > 0) {
            byte[] bArrRemoveFirst = deque.removeFirst();
            int iMin = Math.min(i2, bArrRemoveFirst.length);
            System.arraycopy(bArrRemoveFirst, 0, bArr, i - i2, iMin);
            i2 -= iMin;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static long m7951(InputStream inputStream, OutputStream outputStream) throws IOException {
        C2938.m7895(inputStream);
        C2938.m7895(outputStream);
        byte[] bArrM7952 = m7952();
        long j = 0;
        while (true) {
            int i = inputStream.read(bArrM7952);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArrM7952, 0, i);
            j += (long) i;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static byte[] m7952() {
        return new byte[ItemType.CLASS_DATA_ITEM];
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m7953(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        C2938.m7895(inputStream);
        C2938.m7895(bArr);
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m7954(InputStream inputStream, byte[] bArr) throws IOException {
        m7955(inputStream, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7955(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int iM7953 = m7953(inputStream, bArr, i, i2);
        if (iM7953 == i2) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + iM7953 + " bytes; " + i2 + " bytes expected");
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m7956(InputStream inputStream, long j) throws IOException {
        long jM7958 = m7958(inputStream, j);
        if (jM7958 >= j) {
            return;
        }
        throw new EOFException("reached end of stream after skipping " + jM7958 + " bytes; " + j + " bytes expected");
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static long m7957(InputStream inputStream, long j) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable == 0) {
            return 0L;
        }
        return inputStream.skip(Math.min(iAvailable, j));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static long m7958(InputStream inputStream, long j) throws IOException {
        byte[] bArrM7952 = m7952();
        long j2 = 0;
        while (j2 < j) {
            long j3 = j - j2;
            long jM7957 = m7957(inputStream, j3);
            if (jM7957 == 0) {
                jM7957 = inputStream.read(bArrM7952, 0, (int) Math.min(j3, bArrM7952.length));
                if (jM7957 == -1) {
                    break;
                }
            }
            j2 += jM7957;
        }
        return j2;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static byte[] m7959(InputStream inputStream) throws IOException {
        C2938.m7895(inputStream);
        return m7961(inputStream, new ArrayDeque(20), 0);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static byte[] m7960(InputStream inputStream, long j) throws IOException {
        C2938.m7890(j >= 0, "expectedSize (%s) must be non-negative", j);
        if (j > 2147483639) {
            throw new OutOfMemoryError(j + " bytes is too large to fit in a byte array");
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = i;
        while (i2 > 0) {
            int i3 = i - i2;
            int i4 = inputStream.read(bArr, i3, i2);
            if (i4 == -1) {
                return Arrays.copyOf(bArr, i3);
            }
            i2 -= i4;
        }
        int i5 = inputStream.read();
        if (i5 == -1) {
            return bArr;
        }
        ArrayDeque arrayDeque = new ArrayDeque(22);
        arrayDeque.add(bArr);
        arrayDeque.add(new byte[]{(byte) i5});
        return m7961(inputStream, arrayDeque, i + 1);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static byte[] m7961(InputStream inputStream, Deque<byte[]> deque, int i) throws IOException {
        int iM7973 = ItemType.CLASS_DATA_ITEM;
        while (i < 2147483639) {
            int iMin = Math.min(iM7973, 2147483639 - i);
            byte[] bArr = new byte[iMin];
            deque.add(bArr);
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = inputStream.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    return m7950(deque, i);
                }
                i2 += i3;
                i += i3;
            }
            iM7973 = C2984.m7973(iM7973, 2);
        }
        if (inputStream.read() == -1) {
            return m7950(deque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
