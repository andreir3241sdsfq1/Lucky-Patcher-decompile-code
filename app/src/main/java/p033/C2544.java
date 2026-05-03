package p033;

import p031.AbstractC2531;
import p031.C2530;

/* JADX INFO: renamed from: ʼˈ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2544 implements InterfaceC2538 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C2530 f6882;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private byte[] f6883;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private byte[] f6884;

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʻ */
    public C2530 mo6683() {
        return this.f6882;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʼ */
    public C2530 mo6684() {
        return new C2530(this.f6883.length);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʽ */
    public byte[] mo6685() {
        byte[] bArr = this.f6884;
        return bArr != null ? AbstractC2531.m6758(bArr) : mo6687();
    }

    @Override // p033.InterfaceC2538
    /* JADX INFO: renamed from: ʾ */
    public void mo6786(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        m6793(bArr2);
        if (this.f6883 == null) {
            m6795(bArr2);
        }
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʿ */
    public void mo6686(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        m6795(bArr2);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˆ */
    public byte[] mo6687() {
        return AbstractC2531.m6758(this.f6883);
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˈ */
    public C2530 mo6688() {
        byte[] bArr = this.f6884;
        return bArr != null ? new C2530(bArr.length) : mo6684();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m6793(byte[] bArr) {
        this.f6884 = AbstractC2531.m6758(bArr);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m6794(C2530 c2530) {
        this.f6882 = c2530;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m6795(byte[] bArr) {
        this.f6883 = AbstractC2531.m6758(bArr);
    }
}
