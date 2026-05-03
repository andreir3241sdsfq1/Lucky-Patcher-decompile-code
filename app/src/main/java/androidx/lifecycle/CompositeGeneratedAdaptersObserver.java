package androidx.lifecycle;

import androidx.lifecycle.AbstractC0729;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0728[] f2542;

    CompositeGeneratedAdaptersObserver(InterfaceC0728[] interfaceC0728Arr) {
        this.f2542 = interfaceC0728Arr;
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        C0740 c0740 = new C0740();
        for (InterfaceC0728 interfaceC0728 : this.f2542) {
            interfaceC0728.m2413(interfaceC0735, enumC0731, false, c0740);
        }
        for (InterfaceC0728 interfaceC07282 : this.f2542) {
            interfaceC07282.m2413(interfaceC0735, enumC0731, true, c0740);
        }
    }
}
