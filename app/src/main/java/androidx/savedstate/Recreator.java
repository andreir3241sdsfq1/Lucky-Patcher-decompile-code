package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
final class Recreator implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0880 f3111;

    /* JADX INFO: renamed from: androidx.savedstate.Recreator$ʻ, reason: contains not printable characters */
    static final class C0875 implements SavedStateRegistry.InterfaceC0877 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Set<String> f3112 = new HashSet();

        C0875(SavedStateRegistry savedStateRegistry) {
            savedStateRegistry.m3401("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0877
        /* JADX INFO: renamed from: ʻ */
        public Bundle mo2() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f3112));
            return bundle;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3397(String str) {
            this.f3112.add(str);
        }
    }

    Recreator(InterfaceC0880 interfaceC0880) {
        this.f3111 = interfaceC0880;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m3396(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.InterfaceC0876.class);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    ((SavedStateRegistry.InterfaceC0876) declaredConstructor.newInstance(null)).mo2398(this.f3111);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to instantiate " + str, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class" + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Class " + str + " wasn't found", e3);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        if (enumC0731 != AbstractC0729.EnumC0731.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        interfaceC0735.getLifecycle().mo2416(this);
        Bundle bundleM3398 = this.f3111.getSavedStateRegistry().m3398("androidx.savedstate.Restarter");
        if (bundleM3398 == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM3398.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            m3396(it.next());
        }
    }
}
