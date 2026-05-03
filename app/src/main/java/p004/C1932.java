package p004;

import p003.AbstractC1885;
import p014.InterfaceC2138;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1932 extends AbstractC1885 implements InterfaceC2138 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6065 = EnumC4441.Format22x;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6066;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6067;

    public C1932(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6066 = C2207.m5864(i);
        this.f6067 = C2207.m5872(i2);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6066;
    }

    @Override // p013.InterfaceC2105
    public int getRegisterB() {
        return this.f6067;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6065;
    }
}
