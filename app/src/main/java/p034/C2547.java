package p034;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: ʼˉ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2547 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f6888;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f6889;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long f6890;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private long f6891;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private long f6892;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private byte[] f6893;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private long f6894;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f6895;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private long f6896;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private RandomAccessFile f6897;

    C2547(RandomAccessFile randomAccessFile) {
        this.f6897 = randomAccessFile;
        m6798();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int m6796() throws IOException {
        int length = this.f6893.length;
        int i = 0;
        while (length > 0) {
            int i2 = this.f6897.read(this.f6893, i, length);
            if (i2 < 0) {
                break;
            }
            i += i2;
            length -= i2;
        }
        byte[] bArr = this.f6893;
        boolean z = i < bArr.length;
        this.f6895 = z;
        if (z) {
            Arrays.fill(bArr, i, bArr.length, (byte) -1);
        }
        this.f6896 += (long) i;
        return i;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m6797() throws IOException {
        if (this.f6888) {
            long j = this.f6896;
            long j2 = this.f6891;
            if (j != j2) {
                this.f6897.seek(j2);
            }
            this.f6897.write(this.f6893, 0, (int) (this.f6890 - this.f6891));
            this.f6896 = this.f6890;
            this.f6888 = false;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m6798() {
        this.f6889 = false;
        this.f6888 = false;
        this.f6892 = 0L;
        this.f6890 = 0L;
        this.f6891 = 0L;
        this.f6893 = new byte[65536];
        this.f6894 = 65536L;
        this.f6895 = false;
        this.f6896 = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m6799(byte[] r8, int r9, int r10) throws java.io.IOException {
        /*
            r7 = this;
            long r0 = r7.f6890
            long r2 = r7.f6892
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L24
            boolean r4 = r7.f6895
            if (r4 == 0) goto L15
            long r4 = r7.f6894
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L15
            r7.f6892 = r4
            goto L24
        L15:
            r7.m6809(r0)
            long r0 = r7.f6890
            long r2 = r7.f6892
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L24
            long r0 = r7.f6894
            r7.f6892 = r0
        L24:
            long r0 = r7.f6892
            long r2 = r7.f6890
            long r0 = r0 - r2
            int r1 = (int) r0
            int r10 = java.lang.Math.min(r10, r1)
            long r0 = r7.f6890
            long r2 = r7.f6891
            long r0 = r0 - r2
            int r1 = (int) r0
            byte[] r0 = r7.f6893
            java.lang.System.arraycopy(r8, r9, r0, r1, r10)
            long r8 = r7.f6890
            long r0 = (long) r10
            long r8 = r8 + r0
            r7.f6890 = r8
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p034.C2547.m6799(byte[], int, int):int");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m6800() throws IOException {
        m6801();
        this.f6889 = true;
        this.f6897.close();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m6801() throws IOException {
        m6797();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public long m6802() {
        return this.f6890;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m6803() {
        return this.f6889;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public long m6804() throws IOException {
        return Math.max(this.f6890, this.f6897.length());
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public int m6805() throws IOException {
        long j = this.f6890;
        if (j >= this.f6892) {
            if (this.f6895) {
                return -1;
            }
            m6809(j);
            if (this.f6890 == this.f6892) {
                return -1;
            }
        }
        byte[] bArr = this.f6893;
        long j2 = this.f6890;
        byte b = bArr[(int) (j2 - this.f6891)];
        this.f6890 = j2 + 1;
        return b & 255;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public int m6806(byte[] bArr, int i, int i2) throws IOException {
        long j = this.f6890;
        if (j >= this.f6892) {
            if (this.f6895) {
                return -1;
            }
            m6809(j);
            if (this.f6890 == this.f6892) {
                return -1;
            }
        }
        int iMin = Math.min(i2, (int) (this.f6892 - this.f6890));
        System.arraycopy(this.f6893, (int) (this.f6890 - this.f6891), bArr, i, iMin);
        this.f6890 += (long) iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m6807(byte[] bArr) throws IOException {
        m6808(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m6808(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int iM6806 = m6806(bArr, i + i3, i2 - i3);
            if (iM6806 < 0) {
                throw new EOFException();
            }
            i3 += iM6806;
        } while (i3 < i2);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m6809(long j) throws IOException {
        if (j >= this.f6892 || j < this.f6891) {
            m6797();
            long j2 = (-65536) & j;
            this.f6891 = j2;
            this.f6894 = ((long) this.f6893.length) + j2;
            if (this.f6896 != j2) {
                this.f6897.seek(j2);
                this.f6896 = this.f6891;
            }
            this.f6892 = this.f6891 + ((long) m6796());
        } else if (j < this.f6890) {
            m6797();
        }
        this.f6890 = j;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m6810(int i) throws IOException {
        long j = this.f6890;
        long j2 = this.f6892;
        if (j >= j2) {
            if (!this.f6895 || j2 >= this.f6894) {
                m6809(j);
                long j3 = this.f6890;
                long j4 = this.f6892;
                if (j3 == j4) {
                    this.f6892 = j4 + 1;
                }
            } else {
                this.f6892 = j2 + 1;
            }
        }
        byte[] bArr = this.f6893;
        long j5 = this.f6890;
        bArr[(int) (j5 - this.f6891)] = (byte) i;
        this.f6890 = j5 + 1;
        this.f6888 = true;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m6811(byte[] bArr) throws IOException {
        m6812(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m6812(byte[] bArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            int iM6799 = m6799(bArr, i, i2);
            i += iM6799;
            i2 -= iM6799;
            this.f6888 = true;
        }
    }
}
