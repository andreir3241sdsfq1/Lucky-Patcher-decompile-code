package p017;

import p012.InterfaceC2088;

/* JADX INFO: renamed from: ʻᐧ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2175 extends AbstractC2169 implements InterfaceC2088 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6358;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final String f6359;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final String f6360;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final String f6361;

    public C2175(int i, int i2, String str, String str2, String str3) {
        super(i);
        this.f6358 = i2;
        this.f6359 = str;
        this.f6360 = str2;
        this.f6361 = str3;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2175 m5837(InterfaceC2088 interfaceC2088) {
        return interfaceC2088 instanceof C2175 ? (C2175) interfaceC2088 : new C2175(interfaceC2088.getCodeAddress(), interfaceC2088.getRegister(), interfaceC2088.getType(), interfaceC2088.getName(), interfaceC2088.getSignature());
    }

    @Override // p012.InterfaceC2082
    public int getDebugItemType() {
        return 6;
    }

    @Override // p012.InterfaceC2086
    public String getName() {
        return this.f6359;
    }

    @Override // p012.InterfaceC2088
    public int getRegister() {
        return this.f6358;
    }

    @Override // p012.InterfaceC2086
    public String getSignature() {
        return this.f6361;
    }

    @Override // p012.InterfaceC2086
    public String getType() {
        return this.f6360;
    }
}
