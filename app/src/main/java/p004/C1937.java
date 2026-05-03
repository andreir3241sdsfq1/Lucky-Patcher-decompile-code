package p004;

import p003.AbstractC1886;
import p003.C1889;
import p014.InterfaceC2143;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1937 extends AbstractC1886 implements InterfaceC2143 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6079 = EnumC4441.Format31t;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final int f6080;

    public C1937(EnumC4442 enumC4442, int i, C1889 c1889) {
        super(enumC4442, c1889);
        this.f6080 = C2207.m5864(i);
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6080;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6079;
    }
}
