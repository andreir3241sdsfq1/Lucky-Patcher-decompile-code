package p004;

import p003.AbstractC1885;
import p011.InterfaceC2081;
import p014.InterfaceC2122;
import p015.InterfaceC2149;
import p021.C2207;
import p023.C2288;
import p138.C4445;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1916 extends AbstractC1885 implements InterfaceC2122, InterfaceC2081 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6009 = EnumC4441.Format20bc;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6010;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected InterfaceC2149 f6011;

    public C1916(EnumC4442 enumC4442, int i, InterfaceC2149 interfaceC2149) {
        super(enumC4442);
        this.f6010 = C2207.m5874(i);
        this.f6011 = interfaceC2149;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        return this.f6011;
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return C4445.m9983(this.f6011);
    }

    @Override // p013.InterfaceC2107
    public int getVerificationError() {
        return this.f6010;
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6011 = c2288.m6156(getReference());
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6009;
    }
}
