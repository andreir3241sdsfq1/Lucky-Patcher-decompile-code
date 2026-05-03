package p004;

import p003.AbstractC1885;
import p014.InterfaceC2128;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1921 extends AbstractC1885 implements InterfaceC2128 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6022 = EnumC4441.Format21s;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6023;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6024;

    public C1921(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6023 = C2207.m5864(i);
        this.f6024 = C2207.m5871(i2);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6024;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6023;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6022;
    }
}
