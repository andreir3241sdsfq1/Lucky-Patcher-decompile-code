package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.C0755;
import androidx.savedstate.InterfaceC0880;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.lifecycle.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0753 extends C0755.AbstractC0758 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final Class<?>[] f2609 = {Application.class, C0751.class};

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final Class<?>[] f2610 = {C0751.class};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Application f2611;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0755.InterfaceC0757 f2612;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Bundle f2613;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final AbstractC0729 f2614;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final SavedStateRegistry f2615;

    @SuppressLint({"LambdaLast"})
    public C0753(Application application, InterfaceC0880 interfaceC0880, Bundle bundle) {
        this.f2615 = interfaceC0880.getSavedStateRegistry();
        this.f2614 = interfaceC0880.getLifecycle();
        this.f2613 = bundle;
        this.f2611 = application;
        this.f2612 = application != null ? C0755.C0756.m2468(application) : C0755.C0759.m2469();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static <T> Constructor<T> m2459(Class<T> cls, Class<?>[] clsArr) {
        for (Object obj : cls.getConstructors()) {
            Constructor<T> constructor = (Constructor<T>) obj;
            if (Arrays.equals(clsArr, constructor.getParameterTypes())) {
                return constructor;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.C0755.AbstractC0758, androidx.lifecycle.C0755.InterfaceC0757
    /* JADX INFO: renamed from: ʻ */
    public <T extends AbstractC0754> T mo2224(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo2461(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C0755.C0760
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void mo2460(AbstractC0754 abstractC0754) {
        SavedStateHandleController.m2392(abstractC0754, this.f2615, this.f2614);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c A[Catch: InvocationTargetException -> 0x0046, InstantiationException -> 0x0048, IllegalAccessException -> 0x004a, TryCatch #2 {IllegalAccessException -> 0x004a, InstantiationException -> 0x0048, InvocationTargetException -> 0x0046, blocks: (B:13:0x0030, B:15:0x0034, B:23:0x005a, B:22:0x004c), top: B:31:0x0030 }] */
    @Override // androidx.lifecycle.C0755.AbstractC0758
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.lifecycle.AbstractC0754> T mo2461(java.lang.String r8, java.lang.Class<T> r9) {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            java.lang.Class<androidx.lifecycle.ʻ> r2 = androidx.lifecycle.C0723.class
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L15
            android.app.Application r3 = r7.f2611
            if (r3 == 0) goto L15
            java.lang.Class<?>[] r3 = androidx.lifecycle.C0753.f2609
            java.lang.reflect.Constructor r3 = m2459(r9, r3)
            goto L1b
        L15:
            java.lang.Class<?>[] r3 = androidx.lifecycle.C0753.f2610
            java.lang.reflect.Constructor r3 = m2459(r9, r3)
        L1b:
            if (r3 != 0) goto L24
            androidx.lifecycle.ﹳ$ʼ r8 = r7.f2612
            androidx.lifecycle.ⁱ r8 = r8.mo2224(r9)
            return r8
        L24:
            androidx.savedstate.SavedStateRegistry r4 = r7.f2615
            androidx.lifecycle.ʿ r5 = r7.f2614
            android.os.Bundle r6 = r7.f2613
            androidx.lifecycle.SavedStateHandleController r8 = androidx.lifecycle.SavedStateHandleController.m2393(r4, r5, r8, r6)
            if (r2 == 0) goto L4c
            android.app.Application r2 = r7.f2611     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            if (r2 == 0) goto L4c
            androidx.lifecycle.ᵔ r4 = r8.m2396()     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            r5[r1] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            r5[r0] = r4     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            java.lang.Object r0 = r3.newInstance(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            androidx.lifecycle.ⁱ r0 = (androidx.lifecycle.AbstractC0754) r0     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            goto L5a
        L46:
            r8 = move-exception
            goto L60
        L48:
            r8 = move-exception
            goto L7b
        L4a:
            r8 = move-exception
            goto L97
        L4c:
            androidx.lifecycle.ᵔ r2 = r8.m2396()     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            r0[r1] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            java.lang.Object r0 = r3.newInstance(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            androidx.lifecycle.ⁱ r0 = (androidx.lifecycle.AbstractC0754) r0     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
        L5a:
            java.lang.String r1 = "androidx.lifecycle.savedstate.vm.tag"
            r0.m2465(r1, r8)     // Catch: java.lang.reflect.InvocationTargetException -> L46 java.lang.InstantiationException -> L48 java.lang.IllegalAccessException -> L4a
            return r0
        L60:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "An exception happened in constructor of "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            java.lang.Throwable r8 = r8.getCause()
            r0.<init>(r9, r8)
            throw r0
        L7b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "A "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = " cannot be instantiated."
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9, r8)
            throw r0
        L97:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to access "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0753.mo2461(java.lang.String, java.lang.Class):androidx.lifecycle.ⁱ");
    }
}
