package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import androidx.savedstate.Recreator;
import java.util.Map;
import p111.C4106;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class SavedStateRegistry {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Bundle f3114;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f3115;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Recreator.C0875 f3116;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C4106<String, InterfaceC0877> f3113 = new C4106<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f3117 = true;

    /* JADX INFO: renamed from: androidx.savedstate.SavedStateRegistry$ʻ, reason: contains not printable characters */
    public interface InterfaceC0876 {
        /* JADX INFO: renamed from: ʻ */
        void mo2398(InterfaceC0880 interfaceC0880);
    }

    /* JADX INFO: renamed from: androidx.savedstate.SavedStateRegistry$ʼ, reason: contains not printable characters */
    public interface InterfaceC0877 {
        /* JADX INFO: renamed from: ʻ */
        Bundle mo2();
    }

    SavedStateRegistry() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Bundle m3398(String str) {
        if (!this.f3115) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f3114;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f3114.remove(str);
        if (this.f3114.isEmpty()) {
            this.f3114 = null;
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m3399(AbstractC0729 abstractC0729, Bundle bundle) {
        if (this.f3115) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            this.f3114 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        abstractC0729.mo2414(new InterfaceC0733() { // from class: androidx.savedstate.SavedStateRegistry.1
            @Override // androidx.lifecycle.InterfaceC0733
            /* JADX INFO: renamed from: ʾ */
            public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
                if (enumC0731 == AbstractC0729.EnumC0731.ON_START) {
                    SavedStateRegistry.this.f3117 = true;
                } else if (enumC0731 == AbstractC0729.EnumC0731.ON_STOP) {
                    SavedStateRegistry.this.f3117 = false;
                }
            }
        });
        this.f3115 = true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m3400(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3114;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C4106<String, InterfaceC0877>.C4110 c4110M9038 = this.f3113.m9038();
        while (c4110M9038.hasNext()) {
            Map.Entry next = c4110M9038.next();
            bundle2.putBundle((String) next.getKey(), ((InterfaceC0877) next.getValue()).mo2());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m3401(String str, InterfaceC0877 interfaceC0877) {
        if (this.f3113.mo9034(str, interfaceC0877) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m3402(Class<? extends InterfaceC0876> cls) {
        if (!this.f3117) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f3116 == null) {
            this.f3116 = new Recreator.C0875(this);
        }
        try {
            cls.getDeclaredConstructor(null);
            this.f3116.m3397(cls.getName());
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
