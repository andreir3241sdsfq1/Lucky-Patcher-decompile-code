package p004;

import p003.AbstractC1885;
import p014.InterfaceC2132;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʿʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1913 extends AbstractC1885 implements InterfaceC2132 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4441 f6000 = EnumC4441.Format51l;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final int f6001;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final long f6002;

    public C1913(EnumC4442 enumC4442, int i, long j) {
        super(enumC4442);
        this.f6001 = C2207.m5864(i);
        this.f6002 = j;
    }

    @Override // p013.InterfaceC2099
    public int getRegisterA() {
        return this.f6001;
    }

    @Override // p013.InterfaceC2109
    public long getWideLiteral() {
        return this.f6002;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6000;
    }
}
