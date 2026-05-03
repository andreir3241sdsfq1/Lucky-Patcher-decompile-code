package p004;

import p003.AbstractC1885;
import p011.InterfaceC2081;
import p014.InterfaceC2125;
import p015.InterfaceC2149;
import p021.C2207;
import p023.C2288;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1918 extends AbstractC1885 implements InterfaceC2125, InterfaceC2081 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6013 = EnumC4441.Format21c;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6014;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected InterfaceC2149 f6015;

    public C1918(EnumC4442 enumC4442, int i, InterfaceC2149 interfaceC2149) {
        super(enumC4442);
        this.f6014 = C2207.m5864(i);
        this.f6015 = interfaceC2149;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        return this.f6015;
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f5937.f12323;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6014;
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6015 = c2288.m6156(getReference());
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6013;
    }
}
