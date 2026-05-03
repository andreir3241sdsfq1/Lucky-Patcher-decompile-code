package p004;

import p003.AbstractC1885;
import p014.InterfaceC2126;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1919 extends AbstractC1885 implements InterfaceC2126 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6016 = EnumC4441.Format21ih;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6017;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6018;

    public C1919(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f6017 = C2207.m5864(i);
        this.f6018 = C2207.m5866(i2);
    }

    @Override // p013.InterfaceC2094
    public short getHatLiteral() {
        return (short) (this.f6018 >>> 16);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f6018;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6017;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6016;
    }
}
