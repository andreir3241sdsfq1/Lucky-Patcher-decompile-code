package p006;

import p005.C1956;
import p008.AbstractC2029;
import p011.InterfaceC2081;
import p014.InterfaceC2131;
import p015.InterfaceC2149;
import p023.C2288;
import p027.AbstractC2336;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2010 extends AbstractC1982 implements InterfaceC2131, InterfaceC2081 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private InterfaceC2149 f6253;

    public C2010(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
        this.f6253 = null;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        InterfaceC2149 interfaceC2149 = this.f6253;
        if (interfaceC2149 != null) {
            return interfaceC2149;
        }
        C1956 c1956 = this.f6232;
        return AbstractC2029.m5789(c1956, this.f6233.f12323, c1956.m5688(this.f6234 + 2));
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f6233.f12323;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return AbstractC2336.m6257(this.f6232.m5681(this.f6234 + 1));
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return AbstractC2336.m6256(this.f6232.m5681(this.f6234 + 1));
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6253 = c2288.m6156(getReference());
    }
}
