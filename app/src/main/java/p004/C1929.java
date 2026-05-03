package p004;

import p003.AbstractC1885;
import p014.InterfaceC2135;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1929 extends AbstractC1885 implements InterfaceC2135 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static final EnumC4441 f6046 = EnumC4441.Format35mi;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6047;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6048;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6049;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected final int f6050;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected final int f6051;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final int f6052;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final int f6053;

    public C1929(EnumC4442 enumC4442, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(enumC4442);
        this.f6047 = C2207.m5862(i);
        this.f6048 = i > 0 ? C2207.m5869(i2) : 0;
        this.f6049 = i > 1 ? C2207.m5869(i3) : 0;
        this.f6050 = i > 2 ? C2207.m5869(i4) : 0;
        this.f6051 = i > 3 ? C2207.m5869(i5) : 0;
        this.f6052 = i > 4 ? C2207.m5869(i6) : 0;
        this.f6053 = i7;
    }

    @Override // p013.InterfaceC2095
    public int getInlineIndex() {
        return this.f6053;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterC() {
        return this.f6048;
    }

    @Override // p013.InterfaceC2106
    public int getRegisterCount() {
        return this.f6047;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterD() {
        return this.f6049;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterE() {
        return this.f6050;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterF() {
        return this.f6051;
    }

    @Override // p013.InterfaceC2093
    public int getRegisterG() {
        return this.f6052;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6046;
    }
}
