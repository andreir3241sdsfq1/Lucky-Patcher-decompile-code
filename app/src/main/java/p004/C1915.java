package p004;

import p003.AbstractC1887;
import p003.C1889;
import p013.InterfaceC2102;

/* JADX INFO: renamed from: ʻʾ.ˆˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1915 implements InterfaceC2102 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    AbstractC1887 f6006;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6007;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C1889 f6008;

    public C1915(AbstractC1887 abstractC1887, int i, C1889 c1889) {
        this.f6006 = abstractC1887;
        this.f6007 = i;
        this.f6008 = c1889;
    }

    @Override // p013.InterfaceC2102
    public int getKey() {
        return this.f6007;
    }

    @Override // p013.InterfaceC2102
    public int getOffset() {
        return this.f6008.m5608() - this.f6006.m5607().m5618();
    }
}
