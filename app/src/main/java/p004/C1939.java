package p004;

import p003.AbstractC1885;
import p011.InterfaceC2081;
import p014.InterfaceC2145;
import p015.InterfaceC2149;
import p021.C2207;
import p023.C2288;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1939 extends AbstractC1885 implements InterfaceC2145, InterfaceC2081 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static final EnumC4441 f6084 = EnumC4441.Format35c;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6085;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6086;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6087;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final int f6088;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected final int f6089;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final int f6090;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected InterfaceC2149 f6091;

    public C1939(EnumC4442 enumC4442, int i, int i2, int i3, int i4, int i5, int i6, InterfaceC2149 interfaceC2149) {
        super(enumC4442);
        this.f6085 = C2207.m5862(i);
        this.f6086 = i > 0 ? C2207.m5869(i2) : 0;
        this.f6087 = i > 1 ? C2207.m5869(i3) : 0;
        this.f6088 = i > 2 ? C2207.m5869(i4) : 0;
        this.f6089 = i > 3 ? C2207.m5869(i5) : 0;
        this.f6090 = i > 4 ? C2207.m5869(i6) : 0;
        this.f6091 = interfaceC2149;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        return this.f6091;
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f5937.f12323;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterC() {
        return this.f6086;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f6085;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterD() {
        return this.f6087;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterE() {
        return this.f6088;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterF() {
        return this.f6089;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterG() {
        return this.f6090;
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ */
    public void mo5679(C2288 c2288) {
        this.f6091 = c2288.m6156(getReference());
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6084;
    }
}
