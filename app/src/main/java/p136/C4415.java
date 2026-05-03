package p136;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: ⁱⁱ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4415 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f11958 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private OutputStream f11959;

    public C4415(OutputStream outputStream) {
        this.f11959 = outputStream;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9872() throws IOException {
        this.f11959.close();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final void m9873(int i) throws IOException {
        this.f11959.write(i);
        this.f11958++;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final void m9874(char c) throws IOException {
        this.f11959.write(c & 255);
        this.f11958++;
        this.f11959.write((c >>> '\b') & 255);
        this.f11958++;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final void m9875(byte[] bArr) throws IOException {
        this.f11959.write(bArr, 0, bArr.length);
        this.f11958 += bArr.length;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final void m9876(int i) throws IOException {
        this.f11959.write(i & 255);
        this.f11958++;
        this.f11959.write((i >>> 8) & 255);
        this.f11958++;
        this.f11959.write((i >>> 16) & 255);
        this.f11958++;
        this.f11959.write((i >>> 24) & 255);
        this.f11958++;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final void m9877(int[] iArr) throws IOException {
        m9878(iArr, 0, iArr.length);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final void m9878(int[] iArr, int i, int i2) throws IOException {
        while (i < i2) {
            m9876(iArr[i]);
            i++;
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public final void m9879(short s) throws IOException {
        this.f11959.write(s & 255);
        this.f11958++;
        this.f11959.write((s >>> 8) & 255);
        this.f11958++;
    }
}
