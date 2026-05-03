package p004;

import p003.AbstractC1885;
import p014.InterfaceC2144;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1938 extends AbstractC1885 implements InterfaceC2144 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6081 = EnumC4441.Format32x;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6082;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6083;

    public C1938(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6082 = C2207.m5872(i);
        this.f6083 = C2207.m5872(i2);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6082;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6083;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6081;
    }
}
