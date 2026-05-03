package p023;

import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻﹳ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2297 extends AbstractC4485 implements InterfaceC2300 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2310 f6574;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C2303 f6575;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2287 f6576;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f6577 = -1;

    C2297(C2310 c2310, C2303 c2303, C2287 c2287) {
        this.f6574 = c2310;
        this.f6575 = c2303;
        this.f6576 = c2287;
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getDefiningClass() {
        return this.f6574.getType();
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getName() {
        return this.f6575.getString();
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getReturnType() {
        return this.f6576.f6554.getType();
    }

    @Override // p015.InterfaceC2148
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2304 getParameterTypes() {
        return this.f6576.f6553;
    }
}
