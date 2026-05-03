package p034;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: ʼˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2546 extends InputStream {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C2547 f6885;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f6886;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long f6887;

    public C2546(C2547 c2547, long j, long j2) {
        this.f6885 = c2547;
        this.f6886 = j2;
        this.f6887 = j;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) (this.f6886 & 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int iM6805;
        long j = this.f6886;
        this.f6886 = j - 1;
        if (j <= 0) {
            return -1;
        }
        synchronized (this.f6885) {
            C2547 c2547 = this.f6885;
            long j2 = this.f6887;
            this.f6887 = 1 + j2;
            c2547.m6809(j2);
            iM6805 = this.f6885.m6805();
        }
        return iM6805;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iM6806;
        long j = this.f6886;
        if (j <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        synchronized (this.f6885) {
            this.f6885.m6809(this.f6887);
            iM6806 = this.f6885.m6806(bArr, i, i2);
        }
        if (iM6806 > 0) {
            long j2 = iM6806;
            this.f6887 += j2;
            this.f6886 -= j2;
        }
        return iM6806;
    }
}
