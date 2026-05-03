package p017;

import p012.InterfaceC2083;

/* JADX INFO: renamed from: ʻᐧ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2171 extends AbstractC2169 implements InterfaceC2083 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6353;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final String f6354;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final String f6355;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final String f6356;

    public C2171(int i, int i2, String str, String str2, String str3) {
        super(i);
        this.f6353 = i2;
        this.f6354 = str;
        this.f6355 = str2;
        this.f6356 = str3;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2171 m5833(InterfaceC2083 interfaceC2083) {
        return interfaceC2083 instanceof C2171 ? (C2171) interfaceC2083 : new C2171(interfaceC2083.getCodeAddress(), interfaceC2083.getRegister(), interfaceC2083.getType(), interfaceC2083.getName(), interfaceC2083.getSignature());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 5;
    }

    @Override // p012.InterfaceC2086
    public String getName() {
        return this.f6354;
    }

    @Override // p012.InterfaceC2083
    public int getRegister() {
        return this.f6353;
    }

    @Override // p012.InterfaceC2086
    public String getSignature() {
        return this.f6356;
    }

    @Override // p012.InterfaceC2086
    public String getType() {
        return this.f6355;
    }
}
