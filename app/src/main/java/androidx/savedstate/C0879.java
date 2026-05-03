package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;

/* JADX INFO: renamed from: androidx.savedstate.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0879 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0880 f3120;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final SavedStateRegistry f3121 = new SavedStateRegistry();

    private C0879(InterfaceC0880 interfaceC0880) {
        this.f3120 = interfaceC0880;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C0879 m3403(InterfaceC0880 interfaceC0880) {
        return new C0879(interfaceC0880);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public SavedStateRegistry m3404() {
        return this.f3121;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m3405(Bundle bundle) {
        AbstractC0729 lifecycle = this.f3120.getLifecycle();
        if (lifecycle.mo2415() != AbstractC0729.EnumC0732.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo2414(new Recreator(this.f3120));
        this.f3121.m3399(lifecycle, bundle);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m3406(Bundle bundle) {
        this.f3121.m3400(bundle);
    }
}
