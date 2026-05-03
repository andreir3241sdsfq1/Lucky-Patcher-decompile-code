package p006;

import p005.C1956;
import p014.InterfaceC2134;
import p027.AbstractC2336;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2013 extends AbstractC1982 implements InterfaceC2134 {
    public C2013(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6232.m5685(this.f6234 + 2);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return AbstractC2336.m6257(this.f6232.m5681(this.f6234 + 1));
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return AbstractC2336.m6256(this.f6232.m5681(this.f6234 + 1));
    }
}
