package p023;

import p140.AbstractC4483;

/* JADX INFO: renamed from: ʻﹳ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2278 extends AbstractC4483 implements InterfaceC2300 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2310 f6527;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C2303 f6528;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2310 f6529;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f6530 = -1;

    C2278(C2310 c2310, C2303 c2303, C2310 c23102) {
        this.f6527 = c2310;
        this.f6528 = c2303;
        this.f6529 = c23102;
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getDefiningClass() {
        return this.f6527.getType();
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getName() {
        return this.f6528.getString();
    }

    @Override // p015.InterfaceC2146, p011.InterfaceC2076
    public String getType() {
        return this.f6529.getType();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m6116() {
        return this.f6530;
    }
}
