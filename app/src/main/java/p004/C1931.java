package p004;

import p003.AbstractC1885;
import p014.InterfaceC2137;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᴵᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1931 extends AbstractC1885 implements InterfaceC2137 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static final EnumC4441 f6057 = EnumC4441.Format35ms;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6058;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6059;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6060;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final int f6061;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected final int f6062;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final int f6063;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final int f6064;

    public C1931(EnumC4442 enumC4442, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(enumC4442);
        this.f6058 = C2207.m5862(i);
        this.f6059 = i > 0 ? C2207.m5869(i2) : 0;
        this.f6060 = i > 1 ? C2207.m5869(i3) : 0;
        this.f6061 = i > 2 ? C2207.m5869(i4) : 0;
        this.f6062 = i > 3 ? C2207.m5869(i5) : 0;
        this.f6063 = i > 4 ? C2207.m5869(i6) : 0;
        this.f6064 = i7;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterC() {
        return this.f6059;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f6058;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterD() {
        return this.f6060;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterE() {
        return this.f6061;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterF() {
        return this.f6062;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterG() {
        return this.f6063;
    }

    @Override // p013.InterfaceC2108
    public int getVtableIndex() {
        return this.f6064;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6057;
    }
}
