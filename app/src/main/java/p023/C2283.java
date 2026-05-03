package p023;

import p124.AbstractC4197;

/* JADX INFO: renamed from: ʻﹳ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2283 extends AbstractC4197 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2310 f6543;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C2303 f6544;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2240 f6545;

    public C2283(C2310 c2310, C2303 c2303, C2240 c2240) {
        this.f6543 = c2310;
        this.f6544 = c2303;
        this.f6545 = c2240;
    }

    @Override // p011.InterfaceC2079, p012.InterfaceC2086
    public String getName() {
        C2303 c2303 = this.f6544;
        if (c2303 == null) {
            return null;
        }
        return c2303.getString();
    }

    @Override // p015.InterfaceC2151, p011.InterfaceC2074
    public String getType() {
        return this.f6543.getType();
    }

    @Override // p011.InterfaceC2079
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getAnnotations() {
        return this.f6545;
    }
}
