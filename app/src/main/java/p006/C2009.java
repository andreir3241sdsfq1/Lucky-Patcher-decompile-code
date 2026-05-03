package p006;

import p005.C1956;
import p008.AbstractC2029;
import p011.InterfaceC2081;
import p014.InterfaceC2117;
import p015.InterfaceC2149;
import p023.C2288;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2009 extends AbstractC1982 implements InterfaceC2117, InterfaceC2081 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private InterfaceC2149 f6251;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private InterfaceC2149 f6252;

    public C2009(C1956 c1956, EnumC4442 enumC4442, int i) {
        super(c1956, enumC4442, i);
        this.f6251 = null;
        this.f6252 = null;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        InterfaceC2149 interfaceC2149 = this.f6251;
        if (interfaceC2149 != null) {
            return interfaceC2149;
        }
        C1956 c1956 = this.f6232;
        return AbstractC2029.m5789(c1956, this.f6233.f12323, c1956.m5688(this.f6234 + 2));
    }

    @Override // p013.InterfaceC2091
    public InterfaceC2149 getReference2() {
        InterfaceC2149 interfaceC2149 = this.f6252;
        if (interfaceC2149 != null) {
            return interfaceC2149;
        }
        C1956 c1956 = this.f6232;
        return AbstractC2029.m5789(c1956, this.f6233.f12326, c1956.m5688(this.f6234 + 3));
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f6233.f12323;
    }

    @Override // p013.InterfaceC2091
    public int getReferenceType2() {
        return this.f6233.f12326;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f6232.m5687(this.f6234 + 1);
    }

    @Override // p013.InterfaceC2101
    public int getStartRegister() {
        return this.f6232.m5688(this.f6234 + 4);
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6251 = c2288.m6156(getReference());
        this.f6252 = c2288.m6156(getReference2());
    }
}
