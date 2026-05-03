package p004;

import p003.AbstractC1886;
import p003.C1889;
import p014.InterfaceC2136;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1930 extends AbstractC1886 implements InterfaceC2136 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final EnumC4441 f6054 = EnumC4441.Format22t;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6055;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected final int f6056;

    public C1930(EnumC4442 enumC4442, int i, int i2, C1889 c1889) {
        super(enumC4442, c1889);
        this.f6055 = C2207.m5869(i);
        this.f6056 = C2207.m5869(i2);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6055;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6056;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6054;
    }
}
