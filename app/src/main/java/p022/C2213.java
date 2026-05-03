package p022;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.jf.dexlib2.Opcode;
import p027.C2332;

/* JADX INFO: renamed from: ʻⁱ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2213 extends BufferedOutputStream {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6406;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] f6407;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private byte[] f6408;

    public C2213(OutputStream outputStream, int i) {
        this(outputStream, i, 262144);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m5895(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i);
        outputStream.write(i >> 8);
        outputStream.write(i >> 16);
        outputStream.write(i >> 24);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static void m5896(OutputStream outputStream, int i) throws IOException {
        if (i >= 0) {
            while (i > 63) {
                outputStream.write((i & 127) | Opcode.VOLATILE_FIELD_ACCESSOR);
                i >>>= 7;
            }
            outputStream.write(i & 127);
            return;
        }
        while (i < -64) {
            outputStream.write((i & 127) | Opcode.VOLATILE_FIELD_ACCESSOR);
            i >>= 7;
        }
        outputStream.write(i & 127);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static void m5897(OutputStream outputStream, int i) throws IOException {
        while (i > 127) {
            outputStream.write((i & 127) | Opcode.VOLATILE_FIELD_ACCESSOR);
            i >>>= 7;
        }
        outputStream.write(i);
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        this.f6406++;
        super.write(i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5898() throws IOException {
        int i = (-m5899()) & 3;
        if (i > 0) {
            write(this.f6408, 0, i);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m5899() {
        return this.f6406;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m5900(int i, double d) throws IOException {
        m5909(i, Double.doubleToRawLongBits(d));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m5901(int i, float f) throws IOException {
        m5908(i, Float.floatToRawIntBits(f));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5902(int i, int i2) throws IOException {
        int i3 = 0;
        if (i2 >= 0) {
            while (i2 > 127) {
                this.f6407[i3] = (byte) i2;
                i2 >>= 8;
                i3++;
            }
        } else {
            while (i2 < -128) {
                this.f6407[i3] = (byte) i2;
                i2 >>= 8;
                i3++;
            }
        }
        this.f6407[i3] = (byte) i2;
        m5905(i, i3);
        write(this.f6407, 0, i3 + 1);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m5903(int i, long j) throws IOException {
        int i2 = 0;
        if (j >= 0) {
            while (j > 127) {
                this.f6407[i2] = (byte) j;
                j >>= 8;
                i2++;
            }
        } else {
            while (j < -128) {
                this.f6407[i2] = (byte) j;
                j >>= 8;
                i2++;
            }
        }
        this.f6407[i2] = (byte) j;
        m5905(i, i2);
        write(this.f6407, 0, i2 + 1);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m5904(int i, int i2) throws IOException {
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            this.f6407[i3] = (byte) i2;
            i2 >>>= 8;
            if (i2 == 0) {
                m5905(i, i3);
                write(this.f6407, 0, i4);
                return;
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m5905(int i, int i2) throws IOException {
        write(i | (i2 << 5));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m5906(int i) throws IOException {
        m5895(this, i);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m5907(long j) throws IOException {
        m5906((int) j);
        m5906((int) (j >> 32));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected void m5908(int i, int i2) throws IOException {
        int i3 = 3;
        while (true) {
            int i4 = i3 - 1;
            this.f6407[i3] = (byte) (((-16777216) & i2) >>> 24);
            i2 <<= 8;
            if (i2 == 0) {
                m5905(i, 3 - i3);
                write(this.f6407, i3, 4 - i3);
                return;
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    protected void m5909(int i, long j) throws IOException {
        int i2 = 7;
        while (true) {
            int i3 = i2 - 1;
            this.f6407[i2] = (byte) (((-72057594037927936L) & j) >>> 56);
            j <<= 8;
            if (j == 0) {
                m5905(i, 7 - i2);
                write(this.f6407, i2, 8 - i2);
                return;
            }
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m5910(int i) throws IOException {
        if (i < -32768 || i > 32767) {
            throw new C2332("Short value out of range: %d", Integer.valueOf(i));
        }
        write(i);
        write(i >> 8);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m5911(int i) throws IOException {
        m5896(this, i);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m5912(String str) throws IOException {
        int length = str.length();
        if (this.f6407.length <= str.length() * 3) {
            this.f6407 = new byte[str.length() * 3];
        }
        byte[] bArr = this.f6407;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != 0 && cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i3 = i + 1;
                bArr[i] = (byte) (((cCharAt >> 6) & 31) | 192);
                i += 2;
                bArr[i3] = (byte) ((cCharAt & '?') | Opcode.VOLATILE_FIELD_ACCESSOR);
            } else {
                bArr[i] = (byte) (((cCharAt >> '\f') & 15) | 224);
                int i4 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >> 6) & 63) | Opcode.VOLATILE_FIELD_ACCESSOR);
                i += 3;
                bArr[i4] = (byte) ((cCharAt & '?') | Opcode.VOLATILE_FIELD_ACCESSOR);
            }
        }
        write(bArr, 0, i);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m5913(int i) throws IOException {
        if (i < 0 || i > 255) {
            throw new C2332("Unsigned byte value out of range: %d", Integer.valueOf(i));
        }
        write(i);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m5914(int i) throws IOException {
        m5897(this, i);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void m5915(int i) throws IOException {
        if (i < 0 || i > 65535) {
            throw new C2332("Unsigned short value out of range: %d", Integer.valueOf(i));
        }
        write(i);
        write(i >> 8);
    }

    public C2213(OutputStream outputStream, int i, int i2) {
        super(outputStream, i2);
        this.f6407 = new byte[8];
        this.f6408 = new byte[3];
        this.f6406 = i;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f6406 += i2;
        super.write(bArr, i, i2);
    }
}
