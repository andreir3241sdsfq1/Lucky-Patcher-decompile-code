package p004;

import p003.AbstractC1885;
import p014.InterfaceC2118;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1912 extends AbstractC1885 implements InterfaceC2118 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static final EnumC4441 f5998 = EnumC4441.Format11x;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f5999;

    public C1912(EnumC4442 enumC4442, int i) {
        super(enumC4442);
        this.f5999 = C2207.m5864(i);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f5999;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5998;
    }
}
