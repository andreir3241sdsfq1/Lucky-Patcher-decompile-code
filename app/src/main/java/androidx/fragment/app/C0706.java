package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p028.C2377;
import p028.ViewTreeObserverOnPreDrawListenerC2494;
import p115.C4129;
import p126.C4222;
import p130.C4302;

/* JADX INFO: renamed from: androidx.fragment.app.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0706 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f2499 = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static final AbstractC0677 f2500;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final AbstractC0677 f2501;

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ʻ, reason: contains not printable characters */
    class RunnableC0707 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC0713 f2502;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2503;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C4222 f2504;

        RunnableC0707(InterfaceC0713 interfaceC0713, Fragment fragment, C4222 c4222) {
            this.f2502 = interfaceC0713;
            this.f2503 = fragment;
            this.f2504 = c4222;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2502.mo2195(this.f2503, this.f2504);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ʼ, reason: contains not printable characters */
    class RunnableC0708 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2505;

        RunnableC0708(ArrayList arrayList) {
            this.f2505 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0706.m2367(this.f2505, 4);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ʽ, reason: contains not printable characters */
    class RunnableC0709 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC0713 f2506;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2507;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C4222 f2508;

        RunnableC0709(InterfaceC0713 interfaceC0713, Fragment fragment, C4222 c4222) {
            this.f2506 = interfaceC0713;
            this.f2507 = fragment;
            this.f2508 = c4222;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2506.mo2195(this.f2507, this.f2508);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ʾ, reason: contains not printable characters */
    class RunnableC0710 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Object f2509;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0677 f2510;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f2511;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2512;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2513;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2514;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2515;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ Object f2516;

        RunnableC0710(Object obj, AbstractC0677 abstractC0677, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f2509 = obj;
            this.f2510 = abstractC0677;
            this.f2511 = view;
            this.f2512 = fragment;
            this.f2513 = arrayList;
            this.f2514 = arrayList2;
            this.f2515 = arrayList3;
            this.f2516 = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f2509;
            if (obj != null) {
                this.f2510.mo2241(obj, this.f2511);
                this.f2514.addAll(C0706.m2360(this.f2510, this.f2509, this.f2512, this.f2513, this.f2511));
            }
            if (this.f2515 != null) {
                if (this.f2516 != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f2511);
                    this.f2510.mo2242(this.f2516, this.f2515, arrayList);
                }
                this.f2515.clear();
                this.f2515.add(this.f2511);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ʿ, reason: contains not printable characters */
    class RunnableC0711 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2517;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2518;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f2519;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C4129 f2520;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ View f2521;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0677 f2522;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ Rect f2523;

        RunnableC0711(Fragment fragment, Fragment fragment2, boolean z, C4129 c4129, View view, AbstractC0677 abstractC0677, Rect rect) {
            this.f2517 = fragment;
            this.f2518 = fragment2;
            this.f2519 = z;
            this.f2520 = c4129;
            this.f2521 = view;
            this.f2522 = abstractC0677;
            this.f2523 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0706.m2355(this.f2517, this.f2518, this.f2519, this.f2520, false);
            View view = this.f2521;
            if (view != null) {
                this.f2522.m2237(view, this.f2523);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ˆ, reason: contains not printable characters */
    class RunnableC0712 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0677 f2524;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C4129 f2525;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Object f2526;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C0714 f2527;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2528;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ View f2529;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2530;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2531;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ boolean f2532;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2533;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ Object f2534;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final /* synthetic */ Rect f2535;

        RunnableC0712(AbstractC0677 abstractC0677, C4129 c4129, Object obj, C0714 c0714, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f2524 = abstractC0677;
            this.f2525 = c4129;
            this.f2526 = obj;
            this.f2527 = c0714;
            this.f2528 = arrayList;
            this.f2529 = view;
            this.f2530 = fragment;
            this.f2531 = fragment2;
            this.f2532 = z;
            this.f2533 = arrayList2;
            this.f2534 = obj2;
            this.f2535 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4129<String, View> c4129M2357 = C0706.m2357(this.f2524, this.f2525, this.f2526, this.f2527);
            if (c4129M2357 != null) {
                this.f2528.addAll(c4129M2357.values());
                this.f2528.add(this.f2529);
            }
            C0706.m2355(this.f2530, this.f2531, this.f2532, c4129M2357, false);
            Object obj = this.f2526;
            if (obj != null) {
                this.f2524.mo2243(obj, this.f2533, this.f2528);
                View viewM2370 = C0706.m2370(c4129M2357, this.f2527, this.f2534, this.f2532);
                if (viewM2370 != null) {
                    this.f2524.m2237(viewM2370, this.f2535);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ˈ, reason: contains not printable characters */
    interface InterfaceC0713 {
        /* JADX INFO: renamed from: ʻ */
        void mo2194(Fragment fragment, C4222 c4222);

        /* JADX INFO: renamed from: ʼ */
        void mo2195(Fragment fragment, C4222 c4222);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹶ$ˉ, reason: contains not printable characters */
    static class C0714 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public Fragment f2536;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean f2537;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C0590 f2538;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Fragment f2539;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public boolean f2540;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C0590 f2541;

        C0714() {
        }
    }

    static {
        f2500 = Build.VERSION.SDK_INT >= 21 ? new C0683() : null;
        f2501 = m2374();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m2350(ArrayList<View> arrayList, C4129<String, View> c4129, Collection<String> collection) {
        for (int size = c4129.size() - 1; size >= 0; size--) {
            View viewM9169 = c4129.m9169(size);
            if (collection.contains(C2377.m6349(viewM9169))) {
                arrayList.add(viewM9169);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0089  */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m2351(androidx.fragment.app.C0590 r8, androidx.fragment.app.AbstractC0695.C0696 r9, android.util.SparseArray<androidx.fragment.app.C0706.C0714> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0706.m2351(androidx.fragment.app.ʻ, androidx.fragment.app.ﹳ$ʻ, android.util.SparseArray, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m2352(C0590 c0590, SparseArray<C0714> sparseArray, boolean z) {
        int size = c0590.f2445.size();
        for (int i = 0; i < size; i++) {
            m2351(c0590, c0590.f2445.get(i), sparseArray, false, z);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C4129<String, String> m2353(int i, ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        C4129<String, String> c4129 = new C4129<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            C0590 c0590 = arrayList.get(i4);
            if (c0590.m1957(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = c0590.f2458;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = c0590.f2458;
                        arrayList4 = c0590.f2459;
                    } else {
                        ArrayList<String> arrayList6 = c0590.f2458;
                        arrayList3 = c0590.f2459;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String strRemove = c4129.remove(str2);
                        if (strRemove != null) {
                            c4129.put(str, strRemove);
                        } else {
                            c4129.put(str, str2);
                        }
                    }
                }
            }
        }
        return c4129;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m2354(C0590 c0590, SparseArray<C0714> sparseArray, boolean z) {
        if (c0590.f2185.m2116().mo1933()) {
            for (int size = c0590.f2445.size() - 1; size >= 0; size--) {
                m2351(c0590, c0590.f2445.get(size), sparseArray, true, z);
            }
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static void m2355(Fragment fragment, Fragment fragment2, boolean z, C4129<String, View> c4129, boolean z2) {
        if (z) {
            fragment2.m1913();
        } else {
            fragment.m1913();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean m2356(AbstractC0677 abstractC0677, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!abstractC0677.mo2233(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static C4129<String, View> m2357(AbstractC0677 abstractC0677, C4129<String, String> c4129, Object obj, C0714 c0714) {
        ArrayList<String> arrayList;
        Fragment fragment = c0714.f2536;
        View viewM1908 = fragment.m1908();
        if (c4129.isEmpty() || obj == null || viewM1908 == null) {
            c4129.clear();
            return null;
        }
        C4129<String, View> c41292 = new C4129<>();
        abstractC0677.m2236(c41292, viewM1908);
        C0590 c0590 = c0714.f2538;
        if (c0714.f2537) {
            fragment.m1919();
            arrayList = c0590.f2458;
        } else {
            fragment.m1913();
            arrayList = c0590.f2459;
        }
        if (arrayList != null) {
            c41292.m9102(arrayList);
            c41292.m9102(c4129.values());
        }
        m2375(c4129, c41292);
        return c41292;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static C4129<String, View> m2358(AbstractC0677 abstractC0677, C4129<String, String> c4129, Object obj, C0714 c0714) {
        ArrayList<String> arrayList;
        if (c4129.isEmpty() || obj == null) {
            c4129.clear();
            return null;
        }
        Fragment fragment = c0714.f2539;
        C4129<String, View> c41292 = new C4129<>();
        abstractC0677.m2236(c41292, fragment.m1870());
        C0590 c0590 = c0714.f2541;
        if (c0714.f2540) {
            fragment.m1913();
            arrayList = c0590.f2459;
        } else {
            fragment.m1919();
            arrayList = c0590.f2458;
        }
        if (arrayList != null) {
            c41292.m9102(arrayList);
        }
        c4129.m9102(c41292.keySet());
        return c41292;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static AbstractC0677 m2359(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objM1917 = fragment.m1917();
            if (objM1917 != null) {
                arrayList.add(objM1917);
            }
            Object objM1880 = fragment.m1880();
            if (objM1880 != null) {
                arrayList.add(objM1880);
            }
            Object objM1896 = fragment.m1896();
            if (objM1896 != null) {
                arrayList.add(objM1896);
            }
        }
        if (fragment2 != null) {
            Object objM1911 = fragment2.m1911();
            if (objM1911 != null) {
                arrayList.add(objM1911);
            }
            Object objM1828 = fragment2.m1828();
            if (objM1828 != null) {
                arrayList.add(objM1828);
            }
            Object objM1912 = fragment2.m1912();
            if (objM1912 != null) {
                arrayList.add(objM1912);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC0677 abstractC0677 = f2500;
        if (abstractC0677 != null && m2356(abstractC0677, arrayList)) {
            return abstractC0677;
        }
        AbstractC0677 abstractC06772 = f2501;
        if (abstractC06772 != null && m2356(abstractC06772, arrayList)) {
            return abstractC06772;
        }
        if (abstractC0677 == null && abstractC06772 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static ArrayList<View> m2360(AbstractC0677 abstractC0677, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View viewM1908 = fragment.m1908();
        if (viewM1908 != null) {
            abstractC0677.m2234(arrayList2, viewM1908);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        abstractC0677.mo2231(obj, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Object m2361(AbstractC0677 abstractC0677, ViewGroup viewGroup, View view, C4129<String, String> c4129, C0714 c0714, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object objM2371;
        C4129<String, String> c41292;
        Object obj3;
        Rect rect;
        Fragment fragment = c0714.f2536;
        Fragment fragment2 = c0714.f2539;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0714.f2537;
        if (c4129.isEmpty()) {
            c41292 = c4129;
            objM2371 = null;
        } else {
            objM2371 = m2371(abstractC0677, fragment, fragment2, z);
            c41292 = c4129;
        }
        C4129<String, View> c4129M2358 = m2358(abstractC0677, c41292, objM2371, c0714);
        if (c4129.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(c4129M2358.values());
            obj3 = objM2371;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m2355(fragment, fragment2, z, c4129M2358, true);
        if (obj3 != null) {
            rect = new Rect();
            abstractC0677.mo2253(obj3, view, arrayList);
            m2377(abstractC0677, obj3, obj2, c4129M2358, c0714.f2540, c0714.f2541);
            if (obj != null) {
                abstractC0677.mo2248(obj, rect);
            }
        } else {
            rect = null;
        }
        ViewTreeObserverOnPreDrawListenerC2494.m6596(viewGroup, new RunnableC0712(abstractC0677, c4129, obj3, c0714, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj3;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static Object m2362(AbstractC0677 abstractC0677, ViewGroup viewGroup, View view, C4129<String, String> c4129, C0714 c0714, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = c0714.f2536;
        Fragment fragment2 = c0714.f2539;
        if (fragment != null) {
            fragment.m1870().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = c0714.f2537;
        Object objM2371 = c4129.isEmpty() ? null : m2371(abstractC0677, fragment, fragment2, z);
        C4129<String, View> c4129M2358 = m2358(abstractC0677, c4129, objM2371, c0714);
        C4129<String, View> c4129M2357 = m2357(abstractC0677, c4129, objM2371, c0714);
        if (c4129.isEmpty()) {
            if (c4129M2358 != null) {
                c4129M2358.clear();
            }
            if (c4129M2357 != null) {
                c4129M2357.clear();
            }
            obj3 = null;
        } else {
            m2350(arrayList, c4129M2358, c4129.keySet());
            m2350(arrayList2, c4129M2357, c4129.values());
            obj3 = objM2371;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m2355(fragment, fragment2, z, c4129M2358, true);
        if (obj3 != null) {
            arrayList2.add(view);
            abstractC0677.mo2253(obj3, view, arrayList);
            m2377(abstractC0677, obj3, obj2, c4129M2358, c0714.f2540, c0714.f2541);
            Rect rect2 = new Rect();
            View viewM2370 = m2370(c4129M2357, c0714, obj, z);
            if (viewM2370 != null) {
                abstractC0677.mo2248(obj, rect2);
            }
            rect = rect2;
            view2 = viewM2370;
        } else {
            view2 = null;
            rect = null;
        }
        ViewTreeObserverOnPreDrawListenerC2494.m6596(viewGroup, new RunnableC0711(fragment, fragment2, z, c4129M2357, view2, abstractC0677, rect));
        return obj3;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static void m2363(ViewGroup viewGroup, C0714 c0714, View view, C4129<String, String> c4129, InterfaceC0713 interfaceC0713) {
        Object obj;
        Fragment fragment = c0714.f2536;
        Fragment fragment2 = c0714.f2539;
        AbstractC0677 abstractC0677M2359 = m2359(fragment2, fragment);
        if (abstractC0677M2359 == null) {
            return;
        }
        boolean z = c0714.f2537;
        boolean z2 = c0714.f2540;
        Object objM2366 = m2366(abstractC0677M2359, fragment, z);
        Object objM2368 = m2368(abstractC0677M2359, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objM2361 = m2361(abstractC0677M2359, viewGroup, view, c4129, c0714, arrayList, arrayList2, objM2366, objM2368);
        if (objM2366 == null && objM2361 == null) {
            obj = objM2368;
            if (obj == null) {
                return;
            }
        } else {
            obj = objM2368;
        }
        ArrayList<View> arrayListM2360 = m2360(abstractC0677M2359, obj, fragment2, arrayList, view);
        if (arrayListM2360 == null || arrayListM2360.isEmpty()) {
            obj = null;
        }
        Object obj2 = obj;
        abstractC0677M2359.mo2230(objM2366, view);
        Object objM2372 = m2372(abstractC0677M2359, objM2366, obj2, objM2361, fragment, c0714.f2537);
        if (fragment2 != null && arrayListM2360 != null && (arrayListM2360.size() > 0 || arrayList.size() > 0)) {
            C4222 c4222 = new C4222();
            interfaceC0713.mo2194(fragment2, c4222);
            abstractC0677M2359.mo2250(fragment2, objM2372, c4222, new RunnableC0709(interfaceC0713, fragment2, c4222));
        }
        if (objM2372 != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            abstractC0677M2359.mo2247(objM2372, objM2366, arrayList3, obj2, arrayListM2360, objM2361, arrayList2);
            m2376(abstractC0677M2359, viewGroup, fragment, view, arrayList2, objM2366, arrayList3, obj2, arrayListM2360);
            abstractC0677M2359.m2251(viewGroup, arrayList2, c4129);
            abstractC0677M2359.mo2232(viewGroup, objM2372);
            abstractC0677M2359.m2246(viewGroup, arrayList2, c4129);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static void m2364(ViewGroup viewGroup, C0714 c0714, View view, C4129<String, String> c4129, InterfaceC0713 interfaceC0713) {
        Object obj;
        Fragment fragment = c0714.f2536;
        Fragment fragment2 = c0714.f2539;
        AbstractC0677 abstractC0677M2359 = m2359(fragment2, fragment);
        if (abstractC0677M2359 == null) {
            return;
        }
        boolean z = c0714.f2537;
        boolean z2 = c0714.f2540;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objM2366 = m2366(abstractC0677M2359, fragment, z);
        Object objM2368 = m2368(abstractC0677M2359, fragment2, z2);
        Object objM2362 = m2362(abstractC0677M2359, viewGroup, view, c4129, c0714, arrayList2, arrayList, objM2366, objM2368);
        if (objM2366 == null && objM2362 == null) {
            obj = objM2368;
            if (obj == null) {
                return;
            }
        } else {
            obj = objM2368;
        }
        ArrayList<View> arrayListM2360 = m2360(abstractC0677M2359, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListM23602 = m2360(abstractC0677M2359, objM2366, fragment, arrayList, view);
        m2367(arrayListM23602, 4);
        Object objM2372 = m2372(abstractC0677M2359, objM2366, obj, objM2362, fragment, z);
        if (fragment2 != null && arrayListM2360 != null && (arrayListM2360.size() > 0 || arrayList2.size() > 0)) {
            C4222 c4222 = new C4222();
            interfaceC0713.mo2194(fragment2, c4222);
            abstractC0677M2359.mo2250(fragment2, objM2372, c4222, new RunnableC0707(interfaceC0713, fragment2, c4222));
        }
        if (objM2372 != null) {
            m2373(abstractC0677M2359, obj, fragment2, arrayListM2360);
            ArrayList<String> arrayListM2240 = abstractC0677M2359.m2240(arrayList);
            abstractC0677M2359.mo2247(objM2372, objM2366, arrayListM23602, obj, arrayListM2360, objM2362, arrayList);
            abstractC0677M2359.mo2232(viewGroup, objM2372);
            abstractC0677M2359.m2252(viewGroup, arrayList2, arrayList, arrayListM2240, c4129);
            m2367(arrayListM23602, 0);
            abstractC0677M2359.mo2243(objM2362, arrayList2, arrayList);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static C0714 m2365(C0714 c0714, SparseArray<C0714> sparseArray, int i) {
        if (c0714 != null) {
            return c0714;
        }
        C0714 c07142 = new C0714();
        sparseArray.put(i, c07142);
        return c07142;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static Object m2366(AbstractC0677 abstractC0677, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0677.mo2235(z ? fragment.m1828() : fragment.m1911());
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    static void m2367(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static Object m2368(AbstractC0677 abstractC0677, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0677.mo2235(z ? fragment.m1880() : fragment.m1917());
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    static void m2369(Context context, AbstractC0631 abstractC0631, ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, InterfaceC0713 interfaceC0713) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            C0590 c0590 = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                m2354(c0590, sparseArray, z);
            } else {
                m2352(c0590, sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                C4129<String, String> c4129M2353 = m2353(iKeyAt, arrayList, arrayList2, i, i2);
                C0714 c0714 = (C0714) sparseArray.valueAt(i4);
                if (abstractC0631.mo1933() && (viewGroup = (ViewGroup) abstractC0631.mo1932(iKeyAt)) != null) {
                    if (z) {
                        m2364(viewGroup, c0714, view, c4129M2353, interfaceC0713);
                    } else {
                        m2363(viewGroup, c0714, view, c4129M2353, interfaceC0713);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    static View m2370(C4129<String, View> c4129, C0714 c0714, Object obj, boolean z) {
        ArrayList<String> arrayList;
        C0590 c0590 = c0714.f2538;
        if (obj == null || c4129 == null || (arrayList = c0590.f2458) == null || arrayList.isEmpty()) {
            return null;
        }
        return c4129.get(z ? c0590.f2458.get(0) : c0590.f2459.get(0));
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static Object m2371(AbstractC0677 abstractC0677, Fragment fragment, Fragment fragment2, boolean z) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return abstractC0677.mo2245(abstractC0677.mo2235(z ? fragment2.m1896() : fragment.m1912()));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static Object m2372(AbstractC0677 abstractC0677, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        return (obj == null || obj2 == null || fragment == null) ? true : z ? fragment.m1899() : fragment.m1897() ? abstractC0677.mo2239(obj2, obj, obj3) : abstractC0677.mo2238(obj2, obj, obj3);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private static void m2373(AbstractC0677 abstractC0677, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f2127 && fragment.f2136 && fragment.f2124) {
            fragment.m1879(true);
            abstractC0677.mo2244(obj, fragment.m1908(), arrayList);
            ViewTreeObserverOnPreDrawListenerC2494.m6596(fragment.f2132, new RunnableC0708(arrayList));
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static AbstractC0677 m2374() {
        try {
            return (AbstractC0677) C4302.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    static void m2375(C4129<String, String> c4129, C4129<String, View> c41292) {
        for (int size = c4129.size() - 1; size >= 0; size--) {
            if (!c41292.containsKey(c4129.m9169(size))) {
                c4129.m9167(size);
            }
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static void m2376(AbstractC0677 abstractC0677, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        ViewTreeObserverOnPreDrawListenerC2494.m6596(viewGroup, new RunnableC0710(obj, abstractC0677, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static void m2377(AbstractC0677 abstractC0677, Object obj, Object obj2, C4129<String, View> c4129, boolean z, C0590 c0590) {
        ArrayList<String> arrayList = c0590.f2458;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = c4129.get(z ? c0590.f2459.get(0) : c0590.f2458.get(0));
        abstractC0677.mo2249(obj, view);
        if (obj2 != null) {
            abstractC0677.mo2249(obj2, view);
        }
    }
}
