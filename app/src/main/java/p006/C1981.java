package p006;

import p005.C1956;
import p014.InterfaceC2137;
import p027.AbstractC2336;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1981 extends AbstractC1982 implements InterfaceC2137 {
    public C1981(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
    }

    @Override // p013.InterfaceC2093
    public int getRegisterC() {
        return AbstractC2336.m6257(this.f6232.m5687(this.f6234 + 4));
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return AbstractC2336.m6256(this.f6232.m5687(this.f6234 + 1));
    }

    @Override // p013.InterfaceC2093
    public int getRegisterD() {
        return AbstractC2336.m6256(this.f6232.m5687(this.f6234 + 4));
    }

    @Override // p013.InterfaceC2093
    public int getRegisterE() {
        return AbstractC2336.m6257(this.f6232.m5687(this.f6234 + 5));
    }

    @Override // p013.InterfaceC2093
    public int getRegisterF() {
        return AbstractC2336.m6256(this.f6232.m5687(this.f6234 + 5));
    }

    @Override // p013.InterfaceC2093
    public int getRegisterG() {
        return AbstractC2336.m6257(this.f6232.m5687(this.f6234 + 1));
    }

    @Override // p013.InterfaceC2108
    public int getVtableIndex() {
        return this.f6232.m5688(this.f6234 + 2);
    }
}
