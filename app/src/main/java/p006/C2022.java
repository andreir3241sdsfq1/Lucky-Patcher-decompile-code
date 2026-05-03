package p006;

import p005.C1956;
import p014.InterfaceC2144;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2022 extends AbstractC1982 implements InterfaceC2144 {
    public C2022(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6232.m5688(this.f6234 + 2);
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6232.m5688(this.f6234 + 4);
    }
}
