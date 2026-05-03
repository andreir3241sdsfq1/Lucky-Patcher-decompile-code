package p024;

import com.google.common.collect.C1465;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ʻﹶ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2315 extends AbstractC2311 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final List<byte[]> f6595 = C1465.m5258();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] f6596;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f6597;

    /* JADX INFO: renamed from: ʻﹶ.ʿ$ʻ, reason: contains not printable characters */
    class C2316 implements InterfaceC2312 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6598;

        C2316(int i) {
            this.f6598 = i;
        }

        @Override // p024.InterfaceC2312
        public AbstractC2311 makeDeferredOutputStream() {
            return new C2315(this.f6598);
        }
    }

    public C2315(int i) {
        this.f6596 = new byte[i];
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static InterfaceC2312 m6212() {
        return m6213(16384);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static InterfaceC2312 m6213(int i) {
        return new C2316(i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int m6214() {
        return this.f6596.length - this.f6597;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (m6214() == 0) {
            this.f6595.add(this.f6596);
            this.f6596 = new byte[this.f6596.length];
            this.f6597 = 0;
        }
        byte[] bArr = this.f6596;
        int i2 = this.f6597;
        this.f6597 = i2 + 1;
        bArr[i2] = (byte) i;
    }

    @Override // p024.AbstractC2311
    /* JADX INFO: renamed from: ʻ */
    public void mo6211(OutputStream outputStream) throws IOException {
        Iterator<byte[]> it = this.f6595.iterator();
        while (it.hasNext()) {
            outputStream.write(it.next());
        }
        int i = this.f6597;
        if (i > 0) {
            outputStream.write(this.f6596, 0, i);
        }
        this.f6595.clear();
        this.f6597 = 0;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int iM6214 = m6214();
        int i3 = 0;
        while (true) {
            int i4 = i2 - i3;
            if (i4 <= 0) {
                return;
            }
            int iMin = Math.min(iM6214, i4);
            System.arraycopy(bArr, i + i3, this.f6596, this.f6597, iMin);
            i3 += iMin;
            this.f6597 += iMin;
            iM6214 = m6214();
            if (iM6214 == 0) {
                this.f6595.add(this.f6596);
                byte[] bArr2 = new byte[this.f6596.length];
                this.f6596 = bArr2;
                this.f6597 = 0;
                iM6214 = bArr2.length;
            }
        }
    }
}
