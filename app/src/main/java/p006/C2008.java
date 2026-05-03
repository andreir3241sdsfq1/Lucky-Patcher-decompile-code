package p006;

import p005.C1956;
import p014.InterfaceC2130;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2008 extends AbstractC1982 implements InterfaceC2130 {
    public C2008(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6232.m5681(this.f6234 + 3);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6232.m5687(this.f6234 + 1);
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6232.m5687(this.f6234 + 2);
    }
}
