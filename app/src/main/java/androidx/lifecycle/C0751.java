package androidx.lifecycle;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.savedstate.SavedStateRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.lifecycle.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0751 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Class[] f2603;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Map<String, Object> f2604;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final Map<String, SavedStateRegistry.InterfaceC0877> f2605;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Map<String, Object> f2606;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final SavedStateRegistry.InterfaceC0877 f2607;

    /* JADX INFO: renamed from: androidx.lifecycle.ᵔ$ʻ, reason: contains not printable characters */
    class C0752 implements SavedStateRegistry.InterfaceC0877 {
        C0752() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.InterfaceC0877
        /* JADX INFO: renamed from: ʻ */
        public Bundle mo2() {
            for (Map.Entry entry : new HashMap(C0751.this.f2605).entrySet()) {
                C0751.this.m2458((String) entry.getKey(), ((SavedStateRegistry.InterfaceC0877) entry.getValue()).mo2());
            }
            Set<String> setKeySet = C0751.this.f2604.keySet();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(setKeySet.size());
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
            for (String str : setKeySet) {
                arrayList.add(str);
                arrayList2.add(C0751.this.f2604.get(str));
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("keys", arrayList);
            bundle.putParcelableArrayList("values", arrayList2);
            return bundle;
        }
    }

    static {
        Class cls = Integer.TYPE;
        int i = Build.VERSION.SDK_INT;
        f2603 = new Class[]{Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, cls, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, i >= 21 ? C0749.m2453() : cls, i >= 21 ? C0750.m2454() : cls};
    }

    public C0751(Map<String, Object> map) {
        this.f2605 = new HashMap();
        this.f2606 = new HashMap();
        this.f2607 = new C0752();
        this.f2604 = new HashMap(map);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C0751 m2455(Bundle bundle, Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return new C0751();
        }
        HashMap map = new HashMap();
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                map.put(str, bundle2.get(str));
            }
        }
        if (bundle == null) {
            return new C0751(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            map.put((String) parcelableArrayList.get(i), parcelableArrayList2.get(i));
        }
        return new C0751(map);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m2456(Object obj) {
        if (obj == null) {
            return;
        }
        for (Class cls : f2603) {
            if (cls.isInstance(obj)) {
                return;
            }
        }
        throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    SavedStateRegistry.InterfaceC0877 m2457() {
        return this.f2607;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public <T> void m2458(String str, T t) {
        m2456(t);
        C0741 c0741 = (C0741) this.f2606.get(str);
        if (c0741 != null) {
            c0741.mo2388(t);
        } else {
            this.f2604.put(str, t);
        }
    }

    public C0751() {
        this.f2605 = new HashMap();
        this.f2606 = new HashMap();
        this.f2607 = new C0752();
        this.f2604 = new HashMap();
    }
}
