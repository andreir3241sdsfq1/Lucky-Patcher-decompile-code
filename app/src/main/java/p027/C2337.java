package p027;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: ʼʻ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2337 extends OutputStream {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6620;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final RandomAccessFile f6621;

    public C2337(RandomAccessFile randomAccessFile, int i) {
        this.f6620 = i;
        this.f6621 = randomAccessFile;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f6621.seek(this.f6620);
        this.f6620++;
        this.f6621.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f6621.seek(this.f6620);
        this.f6620 += bArr.length;
        this.f6621.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f6621.seek(this.f6620);
        this.f6620 += i2;
        this.f6621.write(bArr, i, i2);
    }
}
