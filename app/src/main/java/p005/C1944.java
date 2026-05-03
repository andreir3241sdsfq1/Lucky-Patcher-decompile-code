package p005;

import p010.AbstractC2066;
import p016.InterfaceC2158;
import p124.AbstractC4192;

/* JADX INFO: renamed from: ʻʿ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1944 extends AbstractC4192 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1956 f6101;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6102;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final InterfaceC2158 f6103;

    public C1944(C1974 c1974) {
        this.f6101 = (C1956) c1974.f6094;
        this.f6102 = c1974.m5703();
        this.f6103 = AbstractC2066.m5824(c1974);
    }

    @Override // p011.InterfaceC2073
    public String getName() {
        return this.f6101.m5745(this.f6102);
    }

    @Override // p011.InterfaceC2073
    public InterfaceC2158 getValue() {
        return this.f6103;
    }
}
