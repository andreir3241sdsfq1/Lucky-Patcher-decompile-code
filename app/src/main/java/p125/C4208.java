package p125;

import p125.C4206;

/* JADX INFO: renamed from: ᐧ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4208 extends C4206 {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int f11514;

    public C4208(AbstractC4216 abstractC4216) {
        super(abstractC4216);
        if (abstractC4216 instanceof C4211) {
            this.f11497 = C4206.EnumC4207.HORIZONTAL_DIMENSION;
        } else {
            this.f11497 = C4206.EnumC4207.VERTICAL_DIMENSION;
        }
    }

    @Override // p125.C4206
    /* JADX INFO: renamed from: ʾ */
    public void mo9475(int i) {
        if (this.f11502) {
            return;
        }
        this.f11502 = true;
        this.f11499 = i;
        for (InterfaceC4204 interfaceC4204 : this.f11503) {
            interfaceC4204.mo9453(interfaceC4204);
        }
    }
}
