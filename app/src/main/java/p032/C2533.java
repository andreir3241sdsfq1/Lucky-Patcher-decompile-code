package p032;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: ʼˆ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2533 implements InterfaceC2534 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f6859;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C2532 f6860;

    public C2533(String str) {
        this.f6859 = str;
        this.f6860 = str != null ? null : new C2532();
    }

    @Override // p032.InterfaceC2534
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String mo6770(byte[] bArr) throws IOException {
        String str = this.f6859;
        if (str != null) {
            return new String(bArr, str);
        }
        this.f6860.m6768(bArr);
        return new String(bArr, this.f6860.m6767());
    }

    @Override // p032.InterfaceC2534
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo6771(String str) {
        return true;
    }

    @Override // p032.InterfaceC2534
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public ByteBuffer mo6772(String str) throws IOException {
        String str2 = this.f6859;
        return str2 == null ? ByteBuffer.wrap(str.getBytes(this.f6860.m6767())) : ByteBuffer.wrap(str.getBytes(str2));
    }
}
