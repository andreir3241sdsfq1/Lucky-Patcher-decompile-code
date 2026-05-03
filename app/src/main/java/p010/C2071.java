package p010;

import p002.AbstractC1880;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˋ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2071 extends AbstractC1880 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6349;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6350;

    public C2071(C1974 c1974, int i) {
        this.f6349 = (C1956) c1974.f6094;
        this.f6350 = c1974.m5701(i + 1);
    }

    @Override // p016.InterfaceC2168
    public String getValue() {
        return this.f6349.m5747(this.f6350);
    }
}
