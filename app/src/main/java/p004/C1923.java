package p004;

import p003.AbstractC1885;
import p014.InterfaceC2130;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1923 extends AbstractC1885 implements InterfaceC2130 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6027 = EnumC4441.Format22b;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6028;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6029;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6030;

    public C1923(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f6028 = C2207.m5864(i);
        this.f6029 = C2207.m5864(i2);
        this.f6030 = C2207.m5863(i3);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6030;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6028;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6029;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6027;
    }
}
