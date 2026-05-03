package p033;

import java.io.UnsupportedEncodingException;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import p031.C2527;
import p031.C2530;

/* JADX INFO: renamed from: ʼˈ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2536 implements InterfaceC2545 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private long f6862;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] f6863;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private byte[] f6864;

    protected AbstractC2536() {
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m6774() {
        byte[] bArr = this.f6863;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f6864 = bArr2;
        bArr2[0] = 1;
        System.arraycopy(C2527.m6725(this.f6862), 0, this.f6864, 1, 4);
        byte[] bArr3 = this.f6863;
        System.arraycopy(bArr3, 0, this.f6864, 5, bArr3.length);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʼ */
    public C2530 mo6684() {
        return mo6688();
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʽ */
    public byte[] mo6685() {
        if (this.f6864 == null) {
            m6774();
        }
        return this.f6864;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʿ */
    public void mo6686(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b = bArr[i];
        if (b != 1) {
            throw new ZipException("Unsupported version [" + ((int) b) + "] for UniCode path extra data.");
        }
        this.f6862 = C2527.m6727(bArr, i + 1);
        int i3 = i2 - 5;
        byte[] bArr2 = new byte[i3];
        this.f6863 = bArr2;
        System.arraycopy(bArr, i + 5, bArr2, 0, i3);
        this.f6864 = null;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˆ */
    public byte[] mo6687() {
        return mo6685();
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˈ */
    public C2530 mo6688() {
        if (this.f6864 == null) {
            m6774();
        }
        return new C2530(this.f6864.length);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public long m6775() {
        return this.f6862;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public byte[] m6776() {
        return this.f6863;
    }

    protected AbstractC2536(String str, byte[] bArr, int i, int i2) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i, i2);
        this.f6862 = crc32.getValue();
        try {
            this.f6863 = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("FATAL: UTF-8 encoding not supported.", e);
        }
    }
}
