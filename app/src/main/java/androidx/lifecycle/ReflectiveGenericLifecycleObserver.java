package androidx.lifecycle;

import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0724;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object f2566;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0724.C0725 f2567;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f2566 = obj;
        this.f2567 = C0724.f2574.m2402(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        this.f2567.m2405(interfaceC0735, enumC0731, this.f2566);
    }
}
