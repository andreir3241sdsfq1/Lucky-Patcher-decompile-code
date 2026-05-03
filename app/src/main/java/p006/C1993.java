package p006;

import p005.C1956;
import p014.InterfaceC2120;
import p027.AbstractC2336;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1993 extends AbstractC1982 implements InterfaceC2120 {
    public C1993(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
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
