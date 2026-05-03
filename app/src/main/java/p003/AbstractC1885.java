package p003;

import p013.InterfaceC2096;
import p021.C2207;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʽ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1885 implements InterfaceC2096 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final EnumC4442 f5937;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C1891 f5938;

    protected AbstractC1885(EnumC4442 enumC4442) {
        C2207.m5865(enumC4442, mo5603());
        this.f5937 = enumC4442;
    }

    @Override // p013.InterfaceC2096
    public int getCodeUnits() {
        return mo5603().f12057 / 2;
    }

    @Override // p013.InterfaceC2096
    public EnumC4442 getOpcode() {
        return this.f5937;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract EnumC4441 mo5603();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C1891 m5604() {
        C1891 c1891 = this.f5938;
        if (c1891 != null) {
            return c1891;
        }
        throw new IllegalStateException("Cannot get the location of an instruction that hasn't been added to a method.");
    }
}
