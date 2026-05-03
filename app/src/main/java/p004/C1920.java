package p004;

import p003.AbstractC1885;
import p014.InterfaceC2127;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1920 extends AbstractC1885 implements InterfaceC2127 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6019 = EnumC4441.Format21lh;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6020;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final long f6021;

    public C1920(EnumC4442 enumC4442, int i, long j) {
        super(enumC4442);
        this.f6020 = C2207.m5864(i);
        this.f6021 = C2207.m5867(j);
    }

    @Override // p013.InterfaceC2094
    public short getHatLiteral() {
        return (short) (this.f6021 >>> 48);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6020;
    }

    @Override // p013.InterfaceC2109
    public long getWideLiteral() {
        return this.f6021;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6019;
    }
}
