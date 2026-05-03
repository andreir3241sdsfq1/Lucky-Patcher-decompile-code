package p091;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import p088.C3868;
import p088.InterfaceC3867;

/* JADX INFO: renamed from: ʾˑ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3876 extends InputStream {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    RandomAccessFile f10628;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f10629;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f10630;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    InterfaceC3867 f10631;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f10632;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f10633 = false;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    OutputStream f10634 = null;

    public C3876(C3875 c3875) throws IOException {
        InterfaceC3867 interfaceC3867M8416 = C3868.m8416(getClass().getName());
        this.f10631 = interfaceC3867M8416;
        this.f10632 = interfaceC3867M8416.mo8412();
        this.f10630 = 0;
        this.f10629 = c3875.m8428();
        this.f10628 = c3875.m8438().f10637;
        if (c3875.m8432() < 0) {
            c3875.m8440();
            return;
        }
        if (this.f10632) {
            this.f10631.mo8413(String.format("Seeking to %d", Long.valueOf(c3875.m8432())));
        }
        this.f10628.seek(c3875.m8432());
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m8441(byte[] bArr, int i, int i2) throws IOException {
        if (this.f10629 - this.f10630 == 0) {
            if (!this.f10633) {
                return -1;
            }
            this.f10633 = false;
            bArr[i] = 0;
            return 1;
        }
        int i3 = this.f10628.read(bArr, i, Math.min(i2, available()));
        if (i3 > 0) {
            OutputStream outputStream = this.f10634;
            if (outputStream != null) {
                outputStream.write(bArr, i, i3);
            }
            this.f10630 += i3;
        }
        if (this.f10632) {
            this.f10631.mo8413(String.format("Read %d bytes for read(b,%d,%d)", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        int i = this.f10629 - this.f10630;
        if (this.f10632) {
            this.f10631.mo8413(String.format("Available = %d", Integer.valueOf(i)));
        }
        if (i == 0 && this.f10633) {
            return 1;
        }
        return i;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f10629 - this.f10630 == 0) {
            if (!this.f10633) {
                return -1;
            }
            this.f10633 = false;
            return 0;
        }
        int i = this.f10628.read();
        if (i >= 0) {
            OutputStream outputStream = this.f10634;
            if (outputStream != null) {
                outputStream.write(i);
            }
            if (this.f10632) {
                this.f10631.mo8413("Read 1 byte");
            }
            this.f10630++;
        } else if (this.f10632) {
            this.f10631.mo8413("Read 0 bytes");
        }
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long jMin = Math.min(j, available());
        RandomAccessFile randomAccessFile = this.f10628;
        randomAccessFile.seek(randomAccessFile.getFilePointer() + jMin);
        if (this.f10632) {
            this.f10631.mo8413(String.format("Skipped %d bytes", Long.valueOf(jMin)));
        }
        return jMin;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8442(OutputStream outputStream) {
        this.f10634 = outputStream;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8443(boolean z) {
        this.f10633 = z;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return m8441(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return m8441(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
