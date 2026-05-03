package p020;

import p002.AbstractC1867;
import p016.InterfaceC2158;

/* JADX INFO: renamed from: ʻᵔ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2187 extends AbstractC1867 implements InterfaceC2158 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final C2187 f6385 = new C2187(true);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final C2187 f6386 = new C2187(false);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final boolean f6387;

    private C2187(boolean z) {
        this.f6387 = z;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C2187 m5846(boolean z) {
        return z ? f6385 : f6386;
    }

    @Override // p016.InterfaceC2154
    public boolean getValue() {
        return this.f6387;
    }
}
