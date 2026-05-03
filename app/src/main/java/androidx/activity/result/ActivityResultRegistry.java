package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.C0477;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import p026.AbstractC2322;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Random f28 = new Random();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Map<Integer, String> f29 = new HashMap();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final Map<String, Integer> f30 = new HashMap();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Map<String, C0011> f31 = new HashMap();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    ArrayList<String> f32 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final transient Map<String, C0010<?>> f33 = new HashMap();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final Map<String, Object> f34 = new HashMap();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final Bundle f35 = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$ʻ, reason: contains not printable characters */
    class C0008<I> extends AbstractC0015<I> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f40;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f41;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2322 f42;

        C0008(String str, int i, AbstractC2322 abstractC2322) {
            this.f40 = str;
            this.f41 = i;
            this.f42 = abstractC2322;
        }

        @Override // androidx.activity.result.AbstractC0015
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo19(I i, C0477 c0477) {
            ActivityResultRegistry.this.f32.add(this.f40);
            Integer num = ActivityResultRegistry.this.f30.get(this.f40);
            ActivityResultRegistry.this.mo1(num != null ? num.intValue() : this.f41, this.f42, i, c0477);
        }

        @Override // androidx.activity.result.AbstractC0015
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo20() {
            ActivityResultRegistry.this.m18(this.f40);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$ʼ, reason: contains not printable characters */
    class C0009<I> extends AbstractC0015<I> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f44;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f45;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2322 f46;

        C0009(String str, int i, AbstractC2322 abstractC2322) {
            this.f44 = str;
            this.f45 = i;
            this.f46 = abstractC2322;
        }

        @Override // androidx.activity.result.AbstractC0015
        /* JADX INFO: renamed from: ʼ */
        public void mo19(I i, C0477 c0477) {
            ActivityResultRegistry.this.f32.add(this.f44);
            Integer num = ActivityResultRegistry.this.f30.get(this.f44);
            ActivityResultRegistry.this.mo1(num != null ? num.intValue() : this.f45, this.f46, i, c0477);
        }

        @Override // androidx.activity.result.AbstractC0015
        /* JADX INFO: renamed from: ʽ */
        public void mo20() {
            ActivityResultRegistry.this.m18(this.f44);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$ʽ, reason: contains not printable characters */
    private static class C0010<O> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC0014<O> f48;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final AbstractC2322<?, O> f49;

        C0010(InterfaceC0014<O> interfaceC0014, AbstractC2322<?, O> abstractC2322) {
            this.f48 = interfaceC0014;
            this.f49 = abstractC2322;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$ʾ, reason: contains not printable characters */
    private static class C0011 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final AbstractC0729 f50;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final ArrayList<InterfaceC0733> f51 = new ArrayList<>();

        C0011(AbstractC0729 abstractC0729) {
            this.f50 = abstractC0729;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m21(InterfaceC0733 interfaceC0733) {
            this.f50.mo2414(interfaceC0733);
            this.f51.add(interfaceC0733);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m22() {
            Iterator<InterfaceC0733> it = this.f51.iterator();
            while (it.hasNext()) {
                this.f50.mo2416(it.next());
            }
            this.f51.clear();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m8(int i, String str) {
        this.f29.put(Integer.valueOf(i), str);
        this.f30.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private <O> void m9(String str, int i, Intent intent, C0010<O> c0010) {
        InterfaceC0014<O> interfaceC0014;
        if (c0010 != null && (interfaceC0014 = c0010.f48) != null) {
            interfaceC0014.mo28(c0010.f49.mo2199(i, intent));
        } else {
            this.f34.remove(str);
            this.f35.putParcelable(str, new C0012(i, intent));
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m10() {
        int iNextInt = this.f28.nextInt(2147418112);
        while (true) {
            int i = iNextInt + 65536;
            if (!this.f29.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iNextInt = this.f28.nextInt(2147418112);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int m11(String str) {
        Integer num = this.f30.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iM10 = m10();
        m8(iM10, str);
        return iM10;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final boolean m12(int i, int i2, Intent intent) {
        String str = this.f29.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f32.remove(str);
        m9(str, i2, intent, this.f33.get(str));
        return true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final <O> boolean m13(int i, @SuppressLint({"UnknownNullness"}) O o) {
        InterfaceC0014<?> interfaceC0014;
        String str = this.f29.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f32.remove(str);
        C0010<?> c0010 = this.f33.get(str);
        if (c0010 != null && (interfaceC0014 = c0010.f48) != null) {
            interfaceC0014.mo28(o);
            return true;
        }
        this.f35.remove(str);
        this.f34.put(str, o);
        return true;
    }

    /* JADX INFO: renamed from: ˆ */
    public abstract <I, O> void mo1(int i, AbstractC2322<I, O> abstractC2322, @SuppressLint({"UnknownNullness"}) I i2, C0477 c0477);

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final void m14(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f32 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f28 = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f35.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.f30.containsKey(str)) {
                Integer numRemove = this.f30.remove(str);
                if (!this.f35.containsKey(str)) {
                    this.f29.remove(numRemove);
                }
            }
            m8(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public final void m15(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f30.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f30.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f32));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f35.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f28);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final <I, O> AbstractC0015<I> m16(final String str, InterfaceC0735 interfaceC0735, final AbstractC2322<I, O> abstractC2322, final InterfaceC0014<O> interfaceC0014) {
        AbstractC0729 lifecycle = interfaceC0735.getLifecycle();
        if (lifecycle.mo2415().m2420(AbstractC0729.EnumC0732.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC0735 + " is attempting to register while current state is " + lifecycle.mo2415() + ". LifecycleOwners must call register before they are STARTED.");
        }
        int iM11 = m11(str);
        C0011 c0011 = this.f31.get(str);
        if (c0011 == null) {
            c0011 = new C0011(lifecycle);
        }
        c0011.m21(new InterfaceC0733() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.InterfaceC0733
            /* JADX INFO: renamed from: ʾ */
            public void mo0(InterfaceC0735 interfaceC07352, AbstractC0729.EnumC0731 enumC0731) {
                if (!AbstractC0729.EnumC0731.ON_START.equals(enumC0731)) {
                    if (AbstractC0729.EnumC0731.ON_STOP.equals(enumC0731)) {
                        ActivityResultRegistry.this.f33.remove(str);
                        return;
                    } else {
                        if (AbstractC0729.EnumC0731.ON_DESTROY.equals(enumC0731)) {
                            ActivityResultRegistry.this.m18(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f33.put(str, new C0010<>(interfaceC0014, abstractC2322));
                if (ActivityResultRegistry.this.f34.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f34.get(str);
                    ActivityResultRegistry.this.f34.remove(str);
                    interfaceC0014.mo28(obj);
                }
                C0012 c0012 = (C0012) ActivityResultRegistry.this.f35.getParcelable(str);
                if (c0012 != null) {
                    ActivityResultRegistry.this.f35.remove(str);
                    interfaceC0014.mo28(abstractC2322.mo2199(c0012.m25(), c0012.m24()));
                }
            }
        });
        this.f31.put(str, c0011);
        return new C0008(str, iM11, abstractC2322);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final <I, O> AbstractC0015<I> m17(String str, AbstractC2322<I, O> abstractC2322, InterfaceC0014<O> interfaceC0014) {
        int iM11 = m11(str);
        this.f33.put(str, new C0010<>(interfaceC0014, abstractC2322));
        if (this.f34.containsKey(str)) {
            Object obj = this.f34.get(str);
            this.f34.remove(str);
            interfaceC0014.mo28(obj);
        }
        C0012 c0012 = (C0012) this.f35.getParcelable(str);
        if (c0012 != null) {
            this.f35.remove(str);
            interfaceC0014.mo28(abstractC2322.mo2199(c0012.m25(), c0012.m24()));
        }
        return new C0009(str, iM11, abstractC2322);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m18(String str) {
        Integer numRemove;
        if (!this.f32.contains(str) && (numRemove = this.f30.remove(str)) != null) {
            this.f29.remove(numRemove);
        }
        this.f33.remove(str);
        if (this.f34.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f34.get(str));
            this.f34.remove(str);
        }
        if (this.f35.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f35.getParcelable(str));
            this.f35.remove(str);
        }
        C0011 c0011 = this.f31.get(str);
        if (c0011 != null) {
            c0011.m22();
            this.f31.remove(str);
        }
    }
}
