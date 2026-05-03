package p010;

import p002.AbstractC1876;
import p005.C1956;
import p005.C1974;
import p008.C2027;
import p015.InterfaceC2148;

/* JADX INFO: renamed from: ʻˋ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2069 extends AbstractC1876 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6345;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6346;

    public C2069(C1974 c1974, int i) {
        this.f6345 = (C1956) c1974.f6094;
        this.f6346 = c1974.m5701(i + 1);
    }

    @Override // p016.InterfaceC2164
    public InterfaceC2148 getValue() {
        return new C2027(this.f6345, this.f6346);
    }
}
