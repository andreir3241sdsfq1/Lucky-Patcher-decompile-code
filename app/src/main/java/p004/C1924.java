package p004;

import p003.AbstractC1885;
import p011.InterfaceC2081;
import p014.InterfaceC2131;
import p015.InterfaceC2149;
import p021.C2207;
import p023.C2288;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1924 extends AbstractC1885 implements InterfaceC2131, InterfaceC2081 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6031 = EnumC4441.Format22c;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6032;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6033;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected InterfaceC2149 f6034;

    public C1924(EnumC4442 enumC4442, int i, int i2, InterfaceC2149 interfaceC2149) {
        super(enumC4442);
        this.f6032 = C2207.m5869(i);
        this.f6033 = C2207.m5869(i2);
        this.f6034 = interfaceC2149;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        return this.f6034;
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f5937.f12323;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6032;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6033;
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6034 = c2288.m6156(getReference());
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6031;
    }
}
