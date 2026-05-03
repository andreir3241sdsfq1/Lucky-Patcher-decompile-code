package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;
import androidx.savedstate.InterfaceC0880;
import androidx.savedstate.SavedStateRegistry;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final String f2568;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f2569 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0751 f2570;

    /* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleController$ʻ, reason: contains not printable characters */
    static final class C0722 implements SavedStateRegistry.InterfaceC0876 {
        C0722() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0876
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2398(InterfaceC0880 interfaceC0880) {
            if (!(interfaceC0880 instanceof InterfaceC0762)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            C0761 viewModelStore = ((InterfaceC0762) interfaceC0880).getViewModelStore();
            SavedStateRegistry savedStateRegistry = interfaceC0880.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.m2472().iterator();
            while (it.hasNext()) {
                SavedStateHandleController.m2392(viewModelStore.m2471(it.next()), savedStateRegistry, interfaceC0880.getLifecycle());
            }
            if (viewModelStore.m2472().isEmpty()) {
                return;
            }
            savedStateRegistry.m3402(C0722.class);
        }
    }

    SavedStateHandleController(String str, C0751 c0751) {
        this.f2568 = str;
        this.f2570 = c0751;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static void m2392(AbstractC0754 abstractC0754, SavedStateRegistry savedStateRegistry, AbstractC0729 abstractC0729) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC0754.m2464("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.m2397()) {
            return;
        }
        savedStateHandleController.m2395(savedStateRegistry, abstractC0729);
        m2394(savedStateRegistry, abstractC0729);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static SavedStateHandleController m2393(SavedStateRegistry savedStateRegistry, AbstractC0729 abstractC0729, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C0751.m2455(savedStateRegistry.m3398(str), bundle));
        savedStateHandleController.m2395(savedStateRegistry, abstractC0729);
        m2394(savedStateRegistry, abstractC0729);
        return savedStateHandleController;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static void m2394(final SavedStateRegistry savedStateRegistry, final AbstractC0729 abstractC0729) {
        AbstractC0729.EnumC0732 enumC0732Mo2415 = abstractC0729.mo2415();
        if (enumC0732Mo2415 == AbstractC0729.EnumC0732.INITIALIZED || enumC0732Mo2415.m2420(AbstractC0729.EnumC0732.STARTED)) {
            savedStateRegistry.m3402(C0722.class);
        } else {
            abstractC0729.mo2414(new InterfaceC0733() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.InterfaceC0733
                /* JADX INFO: renamed from: ʾ */
                public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                    if (enumC0731 == AbstractC0729.EnumC0731.ON_START) {
                        abstractC0729.mo2416(this);
                        savedStateRegistry.m3402(C0722.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        if (enumC0731 == AbstractC0729.EnumC0731.ON_DESTROY) {
            this.f2569 = false;
            interfaceC0735.getLifecycle().mo2416(this);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m2395(SavedStateRegistry savedStateRegistry, AbstractC0729 abstractC0729) {
        if (this.f2569) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f2569 = true;
        abstractC0729.mo2414(this);
        savedStateRegistry.m3401(this.f2568, this.f2570.m2457());
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    C0751 m2396() {
        return this.f2570;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean m2397() {
        return this.f2569;
    }
}
