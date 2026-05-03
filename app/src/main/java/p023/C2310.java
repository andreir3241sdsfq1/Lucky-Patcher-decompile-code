package p023;

import p140.AbstractC4487;

/* JADX INFO: renamed from: ʻﹳ.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2310 extends AbstractC4487 implements InterfaceC2300 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2303 f6592;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6593 = -1;

    C2310(C2303 c2303) {
        this.f6592 = c2303;
    }

    @Override // p015.InterfaceC2151, p011.InterfaceC2074
    public String getType() {
        return this.f6592.getString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m6210() {
        return this.f6593;
    }
}
