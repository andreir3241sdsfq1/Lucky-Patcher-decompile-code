package p004;

import p003.AbstractC1885;
import p014.InterfaceC2120;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1914 extends AbstractC1885 implements InterfaceC2120 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6003 = EnumC4441.Format12x;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6004;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6005;

    public C1914(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6004 = C2207.m5869(i);
        this.f6005 = C2207.m5869(i2);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6004;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6005;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6003;
    }
}
