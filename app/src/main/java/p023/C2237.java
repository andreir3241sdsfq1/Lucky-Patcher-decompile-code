package p023;

import p016.InterfaceC2158;
import p023.AbstractC2257;
import p124.AbstractC4192;

/* JADX INFO: renamed from: ʻﹳ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2237 extends AbstractC4192 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C2303 f6469;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final AbstractC2257.InterfaceC2264 f6470;

    public C2237(C2303 c2303, AbstractC2257.InterfaceC2264 interfaceC2264) {
        this.f6469 = c2303;
        this.f6470 = interfaceC2264;
    }

    @Override // p011.InterfaceC2073
    public String getName() {
        return this.f6469.getString();
    }

    @Override // p011.InterfaceC2073
    public InterfaceC2158 getValue() {
        return this.f6470;
    }
}
