package p010;

import p002.AbstractC1872;
import p005.C1956;
import p005.C1974;
import p008.C2024;
import p015.InterfaceC2146;

/* JADX INFO: renamed from: ʻˋ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2068 extends AbstractC1872 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6343;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6344;

    public C2068(C1974 c1974, int i) {
        this.f6343 = (C1956) c1974.f6094;
        this.f6344 = c1974.m5701(i + 1);
    }

    @Override // p016.InterfaceC2160
    public InterfaceC2146 getValue() {
        return new C2024(this.f6343, this.f6344);
    }
}
