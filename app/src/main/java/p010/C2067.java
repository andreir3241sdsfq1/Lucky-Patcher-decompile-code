package p010;

import p002.AbstractC1871;
import p005.C1956;
import p005.C1974;
import p008.C2024;
import p015.InterfaceC2146;

/* JADX INFO: renamed from: ʻˋ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2067 extends AbstractC1871 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6341;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6342;

    public C2067(C1974 c1974, int i) {
        this.f6341 = (C1956) c1974.f6094;
        this.f6342 = c1974.m5701(i + 1);
    }

    @Override // p016.InterfaceC2159
    public InterfaceC2146 getValue() {
        return new C2024(this.f6341, this.f6342);
    }
}
