package p010;

import p002.AbstractC1879;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˋ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2070 extends AbstractC1879 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6347;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6348;

    public C2070(C1974 c1974, int i) {
        this.f6347 = (C1956) c1974.f6094;
        this.f6348 = c1974.m5701(i + 1);
    }

    @Override // p016.InterfaceC2167
    public String getValue() {
        return this.f6347.m5745(this.f6348);
    }
}
