package p033;

import p031.AbstractC2531;
import p031.C2530;

/* JADX INFO: renamed from: ʼˈ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2543 implements InterfaceC2538 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final C2530 f6879 = new C2530(44225);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private byte[] f6880;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] f6881;

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʻ */
    public C2530 mo6683() {
        return f6879;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʼ */
    public C2530 mo6684() {
        byte[] bArr = this.f6880;
        return new C2530(bArr == null ? 0 : bArr.length);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʽ */
    public byte[] mo6685() {
        byte[] bArr = this.f6881;
        return bArr == null ? mo6687() : AbstractC2531.m6758(bArr);
    }

    @Override // p033.InterfaceC2538
    /* JADX INFO: renamed from: ʾ */
    public void mo6786(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f6881 = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        if (this.f6880 == null) {
            mo6686(bArr, i, i2);
        }
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʿ */
    public void mo6686(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f6880 = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˆ */
    public byte[] mo6687() {
        return AbstractC2531.m6758(this.f6880);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˈ */
    public C2530 mo6688() {
        byte[] bArr = this.f6881;
        return bArr == null ? mo6684() : new C2530(bArr.length);
    }
}
