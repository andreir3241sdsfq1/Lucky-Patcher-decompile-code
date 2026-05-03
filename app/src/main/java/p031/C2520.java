package p031;

import java.util.zip.ZipException;
import p033.InterfaceC2545;

/* JADX INFO: renamed from: ʼʿ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2520 implements InterfaceC2545 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final C2530 f6763 = new C2530(51966);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final C2530 f6764 = new C2530(0);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final byte[] f6765 = new byte[0];

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final C2520 f6766 = new C2520();

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public C2530 mo6683() {
        return f6763;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C2530 mo6684() {
        return f6764;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public byte[] mo6685() {
        return f6765;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo6686(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public byte[] mo6687() {
        return f6765;
    }

    @Override // p033.InterfaceC2545
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public C2530 mo6688() {
        return f6764;
    }
}
