package p004;

import p003.AbstractC1885;
import p014.InterfaceC2134;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1928 extends AbstractC1885 implements InterfaceC2134 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6042 = EnumC4441.Format22s;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6043;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6044;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6045;

    public C1928(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f6043 = C2207.m5869(i);
        this.f6044 = C2207.m5869(i2);
        this.f6045 = C2207.m5871(i3);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6045;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6043;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6044;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6042;
    }
}
