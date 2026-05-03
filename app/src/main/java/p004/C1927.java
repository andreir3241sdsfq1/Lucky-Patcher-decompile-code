package p004;

import p003.AbstractC1885;
import p014.InterfaceC2133;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1927 extends AbstractC1885 implements InterfaceC2133 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6038 = EnumC4441.Format22cs;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6039;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6040;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6041;

    public C1927(EnumC4442 enumC4442, int i, int i2, int i3) {
        super(enumC4442);
        this.f6039 = C2207.m5869(i);
        this.f6040 = C2207.m5869(i2);
        this.f6041 = i3;
    }

    @Override // p013.InterfaceC2092
    public int getFieldOffset() {
        return this.f6041;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6039;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6040;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6038;
    }
}
