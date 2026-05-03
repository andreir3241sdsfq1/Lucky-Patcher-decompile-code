package p004;

import p003.AbstractC1885;
import p011.InterfaceC2081;
import p014.InterfaceC2111;
import p015.InterfaceC2149;
import p021.C2207;
import p023.C2288;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1905 extends AbstractC1885 implements InterfaceC2111, InterfaceC2081 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f5979 = EnumC4441.Format3rc;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5980;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f5981;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected InterfaceC2149 f5982;

    public C1905(EnumC4442 enumC4442, int i, int i2, InterfaceC2149 interfaceC2149) {
        super(enumC4442);
        this.f5980 = C2207.m5872(i);
        this.f5981 = C2207.m5870(i2);
        this.f5982 = interfaceC2149;
    }

    @Override // p013.InterfaceC2100
    public InterfaceC2149 getReference() {
        return this.f5982;
    }

    @Override // p013.InterfaceC2100
    public int getReferenceType() {
        return this.f5937.f12323;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f5981;
    }

    @Override // p013.InterfaceC2101
    public int getStartRegister() {
        return this.f5980;
    }

    @Override // p011.InterfaceC2081
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo5679(C2288 c2288) {
        this.f5982 = c2288.m6156(getReference());
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5979;
    }
}
