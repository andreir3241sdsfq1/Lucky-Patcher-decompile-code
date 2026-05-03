package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0736;
import androidx.lifecycle.C0761;
import androidx.lifecycle.InterfaceC0762;
import androidx.savedstate.C0879;
import androidx.savedstate.InterfaceC0880;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: renamed from: androidx.fragment.app.ᵢᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0692 implements InterfaceC0880, InterfaceC0762 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Fragment f2434;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0761 f2435;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C0736 f2436 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C0879 f2437 = null;

    C0692(Fragment fragment, C0761 c0761) {
        this.f2434 = fragment;
        this.f2435 = c0761;
    }

    @Override // androidx.lifecycle.InterfaceC0735
    public AbstractC0729 getLifecycle() {
        m2280();
        return this.f2436;
    }

    @Override // androidx.savedstate.InterfaceC0880
    public SavedStateRegistry getSavedStateRegistry() {
        m2280();
        return this.f2437.m3404();
    }

    @Override // androidx.lifecycle.InterfaceC0762
    public C0761 getViewModelStore() {
        m2280();
        return this.f2435;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m2279(AbstractC0729.EnumC0731 enumC0731) {
        this.f2436.m2431(enumC0731);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m2280() {
        if (this.f2436 == null) {
            this.f2436 = new C0736(this);
            this.f2437 = C0879.m3403(this);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean m2281() {
        return this.f2436 != null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m2282(Bundle bundle) {
        this.f2437.m3405(bundle);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2283(Bundle bundle) {
        this.f2437.m3406(bundle);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m2284(AbstractC0729.EnumC0732 enumC0732) {
        this.f2436.m2433(enumC0732);
    }
}
