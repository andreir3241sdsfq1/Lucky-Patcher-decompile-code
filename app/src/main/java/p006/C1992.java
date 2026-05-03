package p006;

import p005.C1956;
import p014.InterfaceC2132;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ˆˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1992 extends AbstractC1982 implements InterfaceC2132 {
    public C1992(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6232.m5687(this.f6234 + 1);
    }

    @Override // p013.InterfaceC2109
    public long getWideLiteral() {
        return this.f6232.m5683(this.f6234 + 2);
    }
}
