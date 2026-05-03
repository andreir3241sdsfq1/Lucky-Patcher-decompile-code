package p004;

import p003.AbstractC1885;
import p014.InterfaceC2142;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1936 extends AbstractC1885 implements InterfaceC2142 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6076 = EnumC4441.Format31i;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6077;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6078;

    public C1936(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6077 = C2207.m5864(i);
        this.f6078 = i2;
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6078;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6077;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6076;
    }
}
