package p004;

import p003.AbstractC1885;
import p014.InterfaceC2116;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1910 extends AbstractC1885 implements InterfaceC2116 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f5993 = EnumC4441.Format11n;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5994;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f5995;

    public C1910(EnumC4442 enumC4442, int i, int i2) {
        super(enumC4442);
        this.f5994 = C2207.m5869(i);
        this.f5995 = C2207.m5868(i2);
    }

    @Override // p013.InterfaceC2097
    public int getNarrowLiteral() {
        return this.f5995;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f5994;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5993;
    }
}
