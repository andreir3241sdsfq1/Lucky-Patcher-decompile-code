package p004;

import p003.AbstractC1885;
import p014.InterfaceC2139;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1933 extends AbstractC1885 implements InterfaceC2139 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6068 = EnumC4441.Format23x;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6069;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6070;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6071;

    public C1933(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f6069 = C2207.m5864(i);
        this.f6070 = C2207.m5864(i2);
        this.f6071 = C2207.m5864(i3);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6069;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6070;
    }

    @Override // p013.InterfaceC2104
    public int getRegisterC() {
        return this.f6071;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6068;
    }
}
