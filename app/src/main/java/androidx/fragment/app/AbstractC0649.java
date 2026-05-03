package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.AbstractC0023;
import androidx.activity.InterfaceC0024;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.AbstractC0015;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.C0012;
import androidx.activity.result.C0017;
import androidx.activity.result.InterfaceC0014;
import androidx.activity.result.InterfaceC0016;
import androidx.fragment.app.AbstractC0695;
import androidx.fragment.app.C0623;
import androidx.fragment.app.C0706;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.C0761;
import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0762;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p026.AbstractC2322;
import p026.C2324;
import p026.C2325;
import p112.C4114;
import p115.C4131;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0649 {

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private static boolean f2304 = false;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    static boolean f2305 = true;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f2308;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean f2309;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f2311;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    ArrayList<C0590> f2312;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private boolean f2313;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ArrayList<Fragment> f2314;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean f2315;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private ArrayList<C0590> f2317;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private OnBackPressedDispatcher f2318;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private ArrayList<Fragment> f2319;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private ArrayList<Boolean> f2321;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private C0673 f2323;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private ArrayList<C0666> f2325;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ArrayList<InterfaceC0663> f2327;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private boolean f2332;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private AbstractC0015<C0017> f2335;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private AbstractC0641<?> f2336;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private AbstractC0015<String[]> f2337;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private AbstractC0631 f2338;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private Fragment f2339;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    Fragment f2340;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private AbstractC0015<Intent> f2345;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ArrayList<InterfaceC0664> f2306 = new ArrayList<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0693 f2310 = new C0693();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final LayoutInflaterFactory2C0643 f2316 = new LayoutInflaterFactory2C0643(this);

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final AbstractC0023 f2320 = new C0652(false);

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final AtomicInteger f2322 = new AtomicInteger();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Map<String, Bundle> f2324 = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Map<String, Object> f2326 = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Map<Fragment, HashSet<C4222>> f2329 = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private final C0706.InterfaceC0713 f2330 = new C0653();

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final C0646 f2331 = new C0646(this);

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private final CopyOnWriteArrayList<InterfaceC0676> f2333 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    int f2334 = -1;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private C0639 f2341 = null;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private C0639 f2342 = new C0654();

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private InterfaceC0669 f2343 = null;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private InterfaceC0669 f2344 = new C0655();

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    ArrayDeque<C0661> f2307 = new ArrayDeque<>();

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private Runnable f2328 = new RunnableC0656();

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ʻ, reason: contains not printable characters */
    class C0650 implements InterfaceC0014<C0012> {
        C0650() {
        }

        @Override // androidx.activity.result.InterfaceC0014
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo28(C0012 c0012) {
            C0661 c0661PollFirst = AbstractC0649.this.f2307.pollFirst();
            if (c0661PollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = c0661PollFirst.f2360;
            int i = c0661PollFirst.f2361;
            Fragment fragmentM2293 = AbstractC0649.this.f2310.m2293(str);
            if (fragmentM2293 != null) {
                fragmentM2293.mo1807(i, c0012.m25(), c0012.m24());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ʼ, reason: contains not printable characters */
    class C0651 implements InterfaceC0014<Map<String, Boolean>> {
        C0651() {
        }

        @Override // androidx.activity.result.InterfaceC0014
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo28(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            C0661 c0661PollFirst = AbstractC0649.this.f2307.pollFirst();
            if (c0661PollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = c0661PollFirst.f2360;
            int i2 = c0661PollFirst.f2361;
            Fragment fragmentM2293 = AbstractC0649.this.f2310.m2293(str);
            if (fragmentM2293 != null) {
                fragmentM2293.mo1834(i2, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ʽ, reason: contains not printable characters */
    class C0652 extends AbstractC0023 {
        C0652(boolean z) {
            super(z);
        }

        @Override // androidx.activity.AbstractC0023
        /* JADX INFO: renamed from: ʼ */
        public void mo42() {
            AbstractC0649.this.m2128();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ʾ, reason: contains not printable characters */
    class C0653 implements C0706.InterfaceC0713 {
        C0653() {
        }

        @Override // androidx.fragment.app.C0706.InterfaceC0713
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo2194(Fragment fragment, C4222 c4222) {
            AbstractC0649.this.m2163(fragment, c4222);
        }

        @Override // androidx.fragment.app.C0706.InterfaceC0713
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo2195(Fragment fragment, C4222 c4222) {
            if (c4222.m9500()) {
                return;
            }
            AbstractC0649.this.m2150(fragment, c4222);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ʿ, reason: contains not printable characters */
    class C0654 extends C0639 {
        C0654() {
        }

        @Override // androidx.fragment.app.C0639
        /* JADX INFO: renamed from: ʻ */
        public Fragment mo2046(ClassLoader classLoader, String str) {
            return AbstractC0649.this.m2120().m2012(AbstractC0649.this.m2120().m2049(), str, null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˆ, reason: contains not printable characters */
    class C0655 implements InterfaceC0669 {
        C0655() {
        }

        @Override // androidx.fragment.app.InterfaceC0669
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public AbstractC0697 mo2196(ViewGroup viewGroup) {
            return new C0595(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˈ, reason: contains not printable characters */
    class RunnableC0656 implements Runnable {
        RunnableC0656() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0649.this.m2108(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˉ, reason: contains not printable characters */
    class C0657 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2353;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2354;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2355;

        C0657(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f2353 = viewGroup;
            this.f2354 = view;
            this.f2355 = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2353.endViewTransition(this.f2354);
            animator.removeListener(this);
            Fragment fragment = this.f2355;
            View view = fragment.f2114;
            if (view == null || !fragment.f2136) {
                return;
            }
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˊ, reason: contains not printable characters */
    class C0658 implements InterfaceC0676 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2357;

        C0658(Fragment fragment) {
            this.f2357 = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC0676
        /* JADX INFO: renamed from: ʻ */
        public void mo2000(AbstractC0649 abstractC0649, Fragment fragment) {
            this.f2357.m1810(fragment);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˋ, reason: contains not printable characters */
    class C0659 implements InterfaceC0014<C0012> {
        C0659() {
        }

        @Override // androidx.activity.result.InterfaceC0014
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo28(C0012 c0012) {
            C0661 c0661PollFirst = AbstractC0649.this.f2307.pollFirst();
            if (c0661PollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = c0661PollFirst.f2360;
            int i = c0661PollFirst.f2361;
            Fragment fragmentM2293 = AbstractC0649.this.f2310.m2293(str);
            if (fragmentM2293 != null) {
                fragmentM2293.mo1807(i, c0012.m25(), c0012.m24());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˎ, reason: contains not printable characters */
    static class C0660 extends AbstractC2322<C0017, C0012> {
        C0660() {
        }

        @Override // p026.AbstractC2322
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Intent mo2198(Context context, C0017 c0017) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentM30 = c0017.m30();
            if (intentM30 != null && (bundleExtra = intentM30.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentM30.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentM30.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    c0017 = new C0017.C0019(c0017.m33()).m37(null).m38(c0017.m32(), c0017.m31()).m36();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c0017);
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p026.AbstractC2322
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C0012 mo2199(int i, Intent intent) {
            return new C0012(i, intent);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˑ, reason: contains not printable characters */
    public interface InterfaceC0663 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m2204();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$י, reason: contains not printable characters */
    interface InterfaceC0664 {
        /* JADX INFO: renamed from: ʻ */
        boolean mo1938(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ـ, reason: contains not printable characters */
    private class C0665 implements InterfaceC0664 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final String f2362;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f2363;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final int f2364;

        C0665(String str, int i, int i2) {
            this.f2362 = str;
            this.f2363 = i;
            this.f2364 = i2;
        }

        @Override // androidx.fragment.app.AbstractC0649.InterfaceC0664
        /* JADX INFO: renamed from: ʻ */
        public boolean mo1938(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = AbstractC0649.this.f2340;
            if (fragment == null || this.f2363 >= 0 || this.f2362 != null || !fragment.m1907().m2148()) {
                return AbstractC0649.this.m2149(arrayList, arrayList2, this.f2362, this.f2363, this.f2364);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ٴ, reason: contains not printable characters */
    static class C0666 implements Fragment.InterfaceC0589 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final boolean f2366;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final C0590 f2367;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f2368;

        C0666(C0590 c0590, boolean z) {
            this.f2366 = z;
            this.f2367 = c0590;
        }

        @Override // androidx.fragment.app.Fragment.InterfaceC0589
        /* JADX INFO: renamed from: ʻ */
        public void mo1935() {
            int i = this.f2368 - 1;
            this.f2368 = i;
            if (i != 0) {
                return;
            }
            this.f2367.f2185.m2155();
        }

        @Override // androidx.fragment.app.Fragment.InterfaceC0589
        /* JADX INFO: renamed from: ʼ */
        public void mo1936() {
            this.f2368++;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m2205() {
            C0590 c0590 = this.f2367;
            c0590.f2185.m2184(c0590, this.f2366, false, false);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m2206() {
            boolean z = this.f2368 > 0;
            for (Fragment fragment : this.f2367.f2185.m2119()) {
                fragment.m1882(null);
                if (z && fragment.m1929()) {
                    fragment.m1892();
                }
            }
            C0590 c0590 = this.f2367;
            c0590.f2185.m2184(c0590, this.f2366, !z, true);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public boolean m2207() {
            return this.f2368 == 0;
        }
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private void m2072(boolean z) {
        if (this.f2308) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f2336 == null) {
            if (!this.f2313) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f2336.m2050().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            m2097();
        }
        if (this.f2317 == null) {
            this.f2317 = new ArrayList<>();
            this.f2321 = new ArrayList<>();
        }
        this.f2308 = true;
        try {
            m2075(null, null);
        } finally {
            this.f2308 = false;
        }
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private static void m2073(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            C0590 c0590 = arrayList.get(i);
            if (arrayList2.get(i).booleanValue()) {
                c0590.m1947(-1);
                c0590.m1954(i == i2 + (-1));
            } else {
                c0590.m1947(1);
                c0590.m1953();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private void m2074(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        ?? r1;
        boolean z;
        int i3;
        int i4;
        ArrayList<Boolean> arrayList3;
        int i5;
        int iM2087;
        ArrayList<Boolean> arrayList4;
        int i6;
        boolean z2;
        boolean z3 = arrayList.get(i).f2460;
        ArrayList<Fragment> arrayList5 = this.f2319;
        if (arrayList5 == null) {
            this.f2319 = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        this.f2319.addAll(this.f2310.m2298());
        Fragment fragmentM2125 = m2125();
        boolean z4 = false;
        for (int i7 = i; i7 < i2; i7++) {
            C0590 c0590 = arrayList.get(i7);
            fragmentM2125 = !arrayList2.get(i7).booleanValue() ? c0590.m1955(this.f2319, fragmentM2125) : c0590.m1940(this.f2319, fragmentM2125);
            z4 = z4 || c0590.f2451;
        }
        this.f2319.clear();
        if (z3 || this.f2334 < 1) {
            r1 = 1;
        } else if (f2305) {
            for (int i8 = i; i8 < i2; i8++) {
                Iterator<AbstractC0695.C0696> it = arrayList.get(i8).f2445.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f2463;
                    if (fragment != null && fragment.f2141 != null) {
                        this.f2310.m2300(m2187(fragment));
                    }
                }
            }
            r1 = 1;
        } else {
            r1 = 1;
            C0706.m2369(this.f2336.m2049(), this.f2338, arrayList, arrayList2, i, i2, false, this.f2330);
        }
        m2073(arrayList, arrayList2, i, i2);
        if (f2305) {
            boolean zBooleanValue = arrayList2.get(i2 - 1).booleanValue();
            for (int i9 = i; i9 < i2; i9++) {
                C0590 c05902 = arrayList.get(i9);
                if (zBooleanValue) {
                    for (int size = c05902.f2445.size() - r1; size >= 0; size--) {
                        Fragment fragment2 = c05902.f2445.get(size).f2463;
                        if (fragment2 != null) {
                            m2187(fragment2).m2270();
                        }
                    }
                } else {
                    Iterator<AbstractC0695.C0696> it2 = c05902.f2445.iterator();
                    while (it2.hasNext()) {
                        Fragment fragment3 = it2.next().f2463;
                        if (fragment3 != null) {
                            m2187(fragment3).m2270();
                        }
                    }
                }
            }
            m2140(this.f2334, r1);
            for (AbstractC0697 abstractC0697 : m2100(arrayList, i, i2)) {
                abstractC0697.m2334(zBooleanValue);
                abstractC0697.m2333();
                abstractC0697.m2328();
            }
            i6 = i2;
            arrayList4 = arrayList2;
        } else {
            if (z3) {
                C4131 c4131 = new C4131();
                m2094(c4131);
                i5 = 1;
                z = z3;
                i3 = i2;
                i4 = i;
                arrayList3 = arrayList2;
                iM2087 = m2087(arrayList, arrayList2, i, i2, c4131);
                m2084(c4131);
            } else {
                z = z3;
                i3 = i2;
                i4 = i;
                arrayList3 = arrayList2;
                i5 = 1;
                iM2087 = i3;
            }
            if (iM2087 == i4 || !z) {
                arrayList4 = arrayList3;
                i6 = i3;
            } else {
                if (this.f2334 >= i5) {
                    arrayList4 = arrayList3;
                    int i10 = iM2087;
                    i6 = i3;
                    z2 = true;
                    C0706.m2369(this.f2336.m2049(), this.f2338, arrayList, arrayList2, i, i10, true, this.f2330);
                } else {
                    arrayList4 = arrayList3;
                    i6 = i3;
                    z2 = true;
                }
                m2140(this.f2334, z2);
            }
        }
        for (int i11 = i; i11 < i6; i11++) {
            C0590 c05903 = arrayList.get(i11);
            if (arrayList4.get(i11).booleanValue() && c05903.f2187 >= 0) {
                c05903.f2187 = -1;
            }
            c05903.m1951();
        }
        if (z4) {
            m2089();
        }
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private void m2075(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<C0666> arrayList3 = this.f2325;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0666 c0666 = this.f2325.get(i);
            if (arrayList != null && !c0666.f2366 && (iIndexOf2 = arrayList.indexOf(c0666.f2367)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf2).booleanValue()) {
                this.f2325.remove(i);
                i--;
                size--;
                c0666.m2205();
            } else if (c0666.m2207() || (arrayList != null && c0666.f2367.m1958(arrayList, 0, arrayList.size()))) {
                this.f2325.remove(i);
                i--;
                size--;
                if (arrayList == null || c0666.f2366 || (iIndexOf = arrayList.indexOf(c0666.f2367)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                    c0666.m2206();
                } else {
                    c0666.m2205();
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m2076() {
        if (f2305) {
            Iterator<AbstractC0697> it = m2099().iterator();
            while (it.hasNext()) {
                it.next().m2330();
            }
        } else if (this.f2325 != null) {
            while (!this.f2325.isEmpty()) {
                this.f2325.remove(0).m2206();
            }
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private boolean m2077(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f2306) {
            try {
                if (this.f2306.isEmpty()) {
                    return false;
                }
                int size = this.f2306.size();
                boolean zMo1938 = false;
                for (int i = 0; i < size; i++) {
                    zMo1938 |= this.f2306.get(i).mo1938(arrayList, arrayList2);
                }
                this.f2306.clear();
                this.f2336.m2050().removeCallbacks(this.f2328);
                return zMo1938;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private C0673 m2078(Fragment fragment) {
        return this.f2323.m2217(fragment);
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private ViewGroup m2079(Fragment fragment) {
        ViewGroup viewGroup = fragment.f2132;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f2151 > 0 && this.f2338.mo1933()) {
            View viewMo1932 = this.f2338.mo1932(fragment.f2151);
            if (viewMo1932 instanceof ViewGroup) {
                return (ViewGroup) viewMo1932;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    static Fragment m2081(View view) {
        Object tag = view.getTag(C4114.f11072);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    static boolean m2082(int i) {
        return f2304 || Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    private boolean m2083(Fragment fragment) {
        return (fragment.f2106 && fragment.f2112) || fragment.f2145.m2179();
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    private void m2084(C4131<Fragment> c4131) {
        int size = c4131.size();
        for (int i = 0; i < size; i++) {
            Fragment fragmentM9119 = c4131.m9119(i);
            if (!fragmentM9119.f2127) {
                View viewM1870 = fragmentM9119.m1870();
                fragmentM9119.f2128 = viewM1870.getAlpha();
                viewM1870.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    private boolean m2086(String str, int i, int i2) {
        m2108(false);
        m2072(true);
        Fragment fragment = this.f2340;
        if (fragment != null && i < 0 && str == null && fragment.m1907().m2148()) {
            return true;
        }
        boolean zM2149 = m2149(this.f2317, this.f2321, str, i, i2);
        if (zM2149) {
            this.f2308 = true;
            try {
                m2088(this.f2317, this.f2321);
            } finally {
                m2098();
            }
        }
        m2093();
        m2104();
        this.f2310.m2286();
        return zM2149;
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    private int m2087(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, C4131<Fragment> c4131) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            C0590 c0590 = arrayList.get(i4);
            boolean zBooleanValue = arrayList2.get(i4).booleanValue();
            if (c0590.m1949() && !c0590.m1958(arrayList, i4 + 1, i2)) {
                if (this.f2325 == null) {
                    this.f2325 = new ArrayList<>();
                }
                C0666 c0666 = new C0666(c0590, zBooleanValue);
                this.f2325.add(c0666);
                c0590.m1939(c0666);
                if (zBooleanValue) {
                    c0590.m1953();
                } else {
                    c0590.m1954(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, c0590);
                }
                m2094(c4131);
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    private void m2088(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        m2075(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).f2460) {
                if (i2 != i) {
                    m2074(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f2460) {
                        i2++;
                    }
                }
                m2074(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m2074(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    private void m2089() {
        if (this.f2327 != null) {
            for (int i = 0; i < this.f2327.size(); i++) {
                this.f2327.get(i).m2204();
            }
        }
    }

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    static int m2090(int i) {
        if (i == 4097) {
            return ItemType.STRING_DATA_ITEM;
        }
        if (i == 4099) {
            return ItemType.ANNOTATION_SET_ITEM;
        }
        if (i != 8194) {
            return 0;
        }
        return ItemType.TYPE_LIST;
    }

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    private void m2091(Fragment fragment) {
        ViewGroup viewGroupM2079 = m2079(fragment);
        if (viewGroupM2079 == null || fragment.m1910() + fragment.m1915() + fragment.m1918() + fragment.m1801() <= 0) {
            return;
        }
        int i = C4114.f11074;
        if (viewGroupM2079.getTag(i) == null) {
            viewGroupM2079.setTag(i, fragment);
        }
        ((Fragment) viewGroupM2079.getTag(i)).m1883(fragment.m1916());
    }

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    private void m2092() {
        Iterator<C0689> it = this.f2310.m2295().iterator();
        while (it.hasNext()) {
            m2145(it.next());
        }
    }

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    private void m2093() {
        synchronized (this.f2306) {
            try {
                if (this.f2306.isEmpty()) {
                    this.f2320.m46(m2115() > 0 && m2133(this.f2339));
                } else {
                    this.f2320.m46(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m2094(C4131<Fragment> c4131) {
        int i = this.f2334;
        if (i < 1) {
            return;
        }
        int iMin = Math.min(i, 5);
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment.f2105 < iMin) {
                m2142(fragment, iMin);
                if (fragment.f2114 != null && !fragment.f2136 && fragment.f2126) {
                    c4131.add(fragment);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private void m2095(Fragment fragment) {
        if (fragment == null || !fragment.equals(m2111(fragment.f2115))) {
            return;
        }
        fragment.m1861();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m2096(Fragment fragment) {
        HashSet<C4222> hashSet = this.f2329.get(fragment);
        if (hashSet != null) {
            Iterator<C4222> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().m9499();
            }
            hashSet.clear();
            m2103(fragment);
            this.f2329.remove(fragment);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m2097() {
        if (m2135()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m2098() {
        this.f2308 = false;
        this.f2321.clear();
        this.f2317.clear();
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Set<AbstractC0697> m2099() {
        HashSet hashSet = new HashSet();
        Iterator<C0689> it = this.f2310.m2295().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().m2269().f2132;
            if (viewGroup != null) {
                hashSet.add(AbstractC0697.m2322(viewGroup, m2126()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private Set<AbstractC0697> m2100(ArrayList<C0590> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<AbstractC0695.C0696> it = arrayList.get(i).f2445.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f2463;
                if (fragment != null && (viewGroup = fragment.f2132) != null) {
                    hashSet.add(AbstractC0697.m2321(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m2101(int i) {
        try {
            this.f2308 = true;
            this.f2310.m2288(i);
            m2140(i, false);
            if (f2305) {
                Iterator<AbstractC0697> it = m2099().iterator();
                while (it.hasNext()) {
                    it.next().m2329();
                }
            }
            this.f2308 = false;
            m2108(true);
        } catch (Throwable th) {
            this.f2308 = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m2102(Fragment fragment) {
        Animator animator;
        if (fragment.f2114 != null) {
            C0623.C0628 c0628M2009 = C0623.m2009(this.f2336.m2049(), fragment, !fragment.f2136, fragment.m1916());
            if (c0628M2009 == null || (animator = c0628M2009.f2281) == null) {
                if (c0628M2009 != null) {
                    fragment.f2114.startAnimation(c0628M2009.f2280);
                    c0628M2009.f2280.start();
                }
                fragment.f2114.setVisibility((!fragment.f2136 || fragment.m1926()) ? 0 : 8);
                if (fragment.m1926()) {
                    fragment.m1879(false);
                }
            } else {
                animator.setTarget(fragment.f2114);
                if (!fragment.f2136) {
                    fragment.f2114.setVisibility(0);
                } else if (fragment.m1926()) {
                    fragment.m1879(false);
                } else {
                    ViewGroup viewGroup = fragment.f2132;
                    View view = fragment.f2114;
                    viewGroup.startViewTransition(view);
                    c0628M2009.f2281.addListener(new C0657(viewGroup, view, fragment));
                }
                c0628M2009.f2281.start();
            }
        }
        m2130(fragment);
        fragment.f2124 = false;
        fragment.m1822(fragment.f2136);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m2103(Fragment fragment) {
        fragment.m1849();
        this.f2331.m2069(fragment, false);
        fragment.f2132 = null;
        fragment.f2114 = null;
        fragment.f2146 = null;
        fragment.f2148.mo2388(null);
        fragment.f2133 = false;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m2104() {
        if (this.f2332) {
            this.f2332 = false;
            m2092();
        }
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m2105() {
        if (f2305) {
            Iterator<AbstractC0697> it = m2099().iterator();
            while (it.hasNext()) {
                it.next().m2329();
            }
        } else {
            if (this.f2329.isEmpty()) {
                return;
            }
            for (Fragment fragment : this.f2329.keySet()) {
                m2096(fragment);
                m2141(fragment);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f2339;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f2339)));
            sb.append("}");
        } else {
            AbstractC0641<?> abstractC0641 = this.f2336;
            if (abstractC0641 != null) {
                sb.append(abstractC0641.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f2336)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void m2106() {
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        m2101(1);
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    void m2107(InterfaceC0664 interfaceC0664, boolean z) {
        if (!z) {
            if (this.f2336 == null) {
                if (!this.f2313) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m2097();
        }
        synchronized (this.f2306) {
            try {
                if (this.f2336 == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f2306.add(interfaceC0664);
                    m2155();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    boolean m2108(boolean z) {
        m2072(z);
        boolean z2 = false;
        while (m2077(this.f2317, this.f2321)) {
            z2 = true;
            this.f2308 = true;
            try {
                m2088(this.f2317, this.f2321);
            } finally {
                m2098();
            }
        }
        m2093();
        m2104();
        this.f2310.m2286();
        return z2;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    void m2109(InterfaceC0664 interfaceC0664, boolean z) {
        if (z && (this.f2336 == null || this.f2313)) {
            return;
        }
        m2072(z);
        if (interfaceC0664.mo1938(this.f2317, this.f2321)) {
            this.f2308 = true;
            try {
                m2088(this.f2317, this.f2321);
            } finally {
                m2098();
            }
        }
        m2093();
        m2104();
        this.f2310.m2286();
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public boolean m2110() {
        boolean zM2108 = m2108(true);
        m2076();
        return zM2108;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    Fragment m2111(String str) {
        return this.f2310.m2290(str);
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public Fragment m2112(int i) {
        return this.f2310.m2291(i);
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public Fragment m2113(String str) {
        return this.f2310.m2292(str);
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    Fragment m2114(String str) {
        return this.f2310.m2293(str);
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public int m2115() {
        ArrayList<C0590> arrayList = this.f2312;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    AbstractC0631 m2116() {
        return this.f2338;
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public C0639 m2117() {
        C0639 c0639 = this.f2341;
        if (c0639 != null) {
            return c0639;
        }
        Fragment fragment = this.f2339;
        return fragment != null ? fragment.f2141.m2117() : this.f2342;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    C0693 m2118() {
        return this.f2310;
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    public List<Fragment> m2119() {
        return this.f2310.m2298();
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    AbstractC0641<?> m2120() {
        return this.f2336;
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    LayoutInflater.Factory2 m2121() {
        return this.f2316;
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    C0646 m2122() {
        return this.f2331;
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    Fragment m2123() {
        return this.f2339;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    void m2124() {
        this.f2313 = true;
        m2108(true);
        m2105();
        m2101(-1);
        this.f2336 = null;
        this.f2338 = null;
        this.f2339 = null;
        if (this.f2318 != null) {
            this.f2320.m44();
            this.f2318 = null;
        }
        AbstractC0015<Intent> abstractC0015 = this.f2345;
        if (abstractC0015 != null) {
            abstractC0015.mo20();
            this.f2335.mo20();
            this.f2337.mo20();
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public Fragment m2125() {
        return this.f2340;
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    InterfaceC0669 m2126() {
        InterfaceC0669 interfaceC0669 = this.f2343;
        if (interfaceC0669 != null) {
            return interfaceC0669;
        }
        Fragment fragment = this.f2339;
        return fragment != null ? fragment.f2141.m2126() : this.f2344;
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    C0761 m2127(Fragment fragment) {
        return this.f2323.m2219(fragment);
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    void m2128() {
        m2108(true);
        if (this.f2320.m43()) {
            m2148();
        } else {
            this.f2318.m7();
        }
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    void m2129(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f2136) {
            return;
        }
        fragment.f2136 = true;
        fragment.f2124 = true ^ fragment.f2124;
        m2091(fragment);
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    void m2130(Fragment fragment) {
        if (fragment.f2127 && m2083(fragment)) {
            this.f2311 = true;
        }
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public boolean m2131() {
        return this.f2313;
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    boolean m2132(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.m1914();
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    boolean m2133(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0649 abstractC0649 = fragment.f2141;
        return fragment.equals(abstractC0649.m2125()) && m2133(abstractC0649.f2339);
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    boolean m2134(int i) {
        return this.f2334 >= i;
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public boolean m2135() {
        return this.f2309 || this.f2315;
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    void m2136(Fragment fragment, String[] strArr, int i) {
        if (this.f2337 == null) {
            this.f2336.m2051(fragment, strArr, i);
            return;
        }
        this.f2307.addLast(new C0661(fragment.f2115, i));
        this.f2337.m29(strArr);
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    void m2137(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (this.f2345 == null) {
            this.f2336.m2052(fragment, intent, i, bundle);
            return;
        }
        this.f2307.addLast(new C0661(fragment.f2115, i));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f2345.m29(intent);
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    void m2138(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        if (this.f2335 == null) {
            this.f2336.m2053(fragment, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (m2082(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        C0017 c0017M36 = new C0017.C0019(intentSender).m37(intent2).m38(i3, i2).m36();
        this.f2307.addLast(new C0661(fragment.f2115, i));
        if (m2082(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f2335.m29(c0017M36);
    }

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    void m2139(Fragment fragment) {
        if (!this.f2310.m2287(fragment.f2115)) {
            if (m2082(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f2334 + "since it is not added to " + this);
                return;
            }
            return;
        }
        m2141(fragment);
        View view = fragment.f2114;
        if (view != null && fragment.f2126 && fragment.f2132 != null) {
            float f = fragment.f2128;
            if (f > 0.0f) {
                view.setAlpha(f);
            }
            fragment.f2128 = 0.0f;
            fragment.f2126 = false;
            C0623.C0628 c0628M2009 = C0623.m2009(this.f2336.m2049(), fragment, true, fragment.m1916());
            if (c0628M2009 != null) {
                Animation animation = c0628M2009.f2280;
                if (animation != null) {
                    fragment.f2114.startAnimation(animation);
                } else {
                    c0628M2009.f2281.setTarget(fragment.f2114);
                    c0628M2009.f2281.start();
                }
            }
        }
        if (fragment.f2124) {
            m2102(fragment);
        }
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    void m2140(int i, boolean z) {
        AbstractC0641<?> abstractC0641;
        if (this.f2336 == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.f2334) {
            this.f2334 = i;
            if (f2305) {
                this.f2310.m2302();
            } else {
                Iterator<Fragment> it = this.f2310.m2298().iterator();
                while (it.hasNext()) {
                    m2139(it.next());
                }
                for (C0689 c0689 : this.f2310.m2295()) {
                    Fragment fragmentM2269 = c0689.m2269();
                    if (!fragmentM2269.f2126) {
                        m2139(fragmentM2269);
                    }
                    if (fragmentM2269.f2129 && !fragmentM2269.m1927()) {
                        this.f2310.m2301(c0689);
                    }
                }
            }
            m2092();
            if (this.f2311 && (abstractC0641 = this.f2336) != null && this.f2334 == 7) {
                abstractC0641.mo2004();
                this.f2311 = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    void m2141(Fragment fragment) {
        m2142(fragment, this.f2334);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015e  */
    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m2142(androidx.fragment.app.Fragment r11, int r12) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.AbstractC0649.m2142(androidx.fragment.app.Fragment, int):void");
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    void m2143() {
        if (this.f2336 == null) {
            return;
        }
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1805();
            }
        }
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    void m2144(C0635 c0635) {
        View view;
        for (C0689 c0689 : this.f2310.m2295()) {
            Fragment fragmentM2269 = c0689.m2269();
            if (fragmentM2269.f2151 == c0635.getId() && (view = fragmentM2269.f2114) != null && view.getParent() == null) {
                fragmentM2269.f2132 = c0635;
                c0689.m2260();
            }
        }
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    void m2145(C0689 c0689) {
        Fragment fragmentM2269 = c0689.m2269();
        if (fragmentM2269.f2118) {
            if (this.f2308) {
                this.f2332 = true;
                return;
            }
            fragmentM2269.f2118 = false;
            if (f2305) {
                c0689.m2270();
            } else {
                m2141(fragmentM2269);
            }
        }
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    boolean m2146(Menu menu, MenuInflater menuInflater) {
        if (this.f2334 < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null && m2132(fragment) && fragment.m1846(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f2314 != null) {
            for (int i = 0; i < this.f2314.size(); i++) {
                Fragment fragment2 = this.f2314.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.m1818();
                }
            }
        }
        this.f2314 = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public void m2147(int i, int i2) {
        if (i >= 0) {
            m2107(new C0665(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    public boolean m2148() {
        return m2086(null, -1, 0);
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    boolean m2149(ArrayList<C0590> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<C0590> arrayList3 = this.f2312;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f2312.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    C0590 c0590 = this.f2312.get(size2);
                    if ((str != null && str.equals(c0590.m1956())) || (i >= 0 && i == c0590.f2187)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        C0590 c05902 = this.f2312.get(size2);
                        if (str == null || !str.equals(c05902.m1956())) {
                            if (i < 0 || i != c05902.f2187) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            } else {
                i3 = -1;
            }
            if (i3 == this.f2312.size() - 1) {
                return false;
            }
            for (int size3 = this.f2312.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f2312.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    void m2150(Fragment fragment, C4222 c4222) {
        HashSet<C4222> hashSet = this.f2329.get(fragment);
        if (hashSet != null && hashSet.remove(c4222) && hashSet.isEmpty()) {
            this.f2329.remove(fragment);
            if (fragment.f2105 < 5) {
                m2103(fragment);
                m2141(fragment);
            }
        }
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    void m2151(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f2139);
        }
        boolean z = !fragment.m1927();
        if (!fragment.f2138 || z) {
            this.f2310.m2303(fragment);
            if (m2083(fragment)) {
                this.f2311 = true;
            }
            fragment.f2129 = true;
            m2091(fragment);
        }
    }

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    void m2152(Fragment fragment) {
        this.f2323.m2221(fragment);
    }

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    void m2153(Parcelable parcelable) {
        C0689 c0689;
        if (parcelable == null) {
            return;
        }
        C0670 c0670 = (C0670) parcelable;
        if (c0670.f2369 == null) {
            return;
        }
        this.f2310.m2304();
        for (C0681 c0681 : c0670.f2369) {
            if (c0681 != null) {
                Fragment fragmentM2216 = this.f2323.m2216(c0681.f2398);
                if (fragmentM2216 != null) {
                    if (m2082(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM2216);
                    }
                    c0689 = new C0689(this.f2331, this.f2310, fragmentM2216, c0681);
                } else {
                    c0689 = new C0689(this.f2331, this.f2310, this.f2336.m2049().getClassLoader(), m2117(), c0681);
                }
                Fragment fragmentM2269 = c0689.m2269();
                fragmentM2269.f2141 = this;
                if (m2082(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM2269.f2115 + "): " + fragmentM2269);
                }
                c0689.m2272(this.f2336.m2049().getClassLoader());
                this.f2310.m2300(c0689);
                c0689.m2276(this.f2334);
            }
        }
        for (Fragment fragment : this.f2323.m2218()) {
            if (!this.f2310.m2287(fragment.f2115)) {
                if (m2082(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + c0670.f2369);
                }
                this.f2323.m2221(fragment);
                fragment.f2141 = this;
                C0689 c06892 = new C0689(this.f2331, this.f2310, fragment);
                c06892.m2276(1);
                c06892.m2270();
                fragment.f2129 = true;
                c06892.m2270();
            }
        }
        this.f2310.m2305(c0670.f2370);
        if (c0670.f2371 != null) {
            this.f2312 = new ArrayList<>(c0670.f2371.length);
            int i = 0;
            while (true) {
                C0592[] c0592Arr = c0670.f2371;
                if (i >= c0592Arr.length) {
                    break;
                }
                C0590 c0590M1960 = c0592Arr[i].m1960(this);
                if (m2082(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + c0590M1960.f2187 + "): " + c0590M1960);
                    PrintWriter printWriter = new PrintWriter(new C0694("FragmentManager"));
                    c0590M1960.m1952("  ", printWriter, false);
                    printWriter.close();
                }
                this.f2312.add(c0590M1960);
                i++;
            }
        } else {
            this.f2312 = null;
        }
        this.f2322.set(c0670.f2372);
        String str = c0670.f2373;
        if (str != null) {
            Fragment fragmentM2111 = m2111(str);
            this.f2340 = fragmentM2111;
            m2095(fragmentM2111);
        }
        ArrayList<String> arrayList = c0670.f2374;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Bundle bundle = c0670.f2375.get(i2);
                bundle.setClassLoader(this.f2336.m2049().getClassLoader());
                this.f2324.put(arrayList.get(i2), bundle);
            }
        }
        this.f2307 = new ArrayDeque<>(c0670.f2376);
    }

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    Parcelable m2154() {
        int size;
        m2076();
        m2105();
        m2108(true);
        this.f2309 = true;
        this.f2323.m2222(true);
        ArrayList<C0681> arrayListM2306 = this.f2310.m2306();
        C0592[] c0592Arr = null;
        if (arrayListM2306.isEmpty()) {
            if (m2082(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListM2307 = this.f2310.m2307();
        ArrayList<C0590> arrayList = this.f2312;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            c0592Arr = new C0592[size];
            for (int i = 0; i < size; i++) {
                c0592Arr[i] = new C0592(this.f2312.get(i));
                if (m2082(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.f2312.get(i));
                }
            }
        }
        C0670 c0670 = new C0670();
        c0670.f2369 = arrayListM2306;
        c0670.f2370 = arrayListM2307;
        c0670.f2371 = c0592Arr;
        c0670.f2372 = this.f2322.get();
        Fragment fragment = this.f2340;
        if (fragment != null) {
            c0670.f2373 = fragment.f2115;
        }
        c0670.f2374.addAll(this.f2324.keySet());
        c0670.f2375.addAll(this.f2324.values());
        c0670.f2376 = new ArrayList<>(this.f2307);
        return c0670;
    }

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    void m2155() {
        synchronized (this.f2306) {
            try {
                ArrayList<C0666> arrayList = this.f2325;
                boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
                boolean z2 = this.f2306.size() == 1;
                if (z || z2) {
                    this.f2336.m2050().removeCallbacks(this.f2328);
                    this.f2336.m2050().post(this.f2328);
                    m2093();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    void m2156(Fragment fragment, boolean z) {
        ViewGroup viewGroupM2079 = m2079(fragment);
        if (viewGroupM2079 == null || !(viewGroupM2079 instanceof C0635)) {
            return;
        }
        ((C0635) viewGroupM2079).setDrawDisappearingViewsLast(!z);
    }

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    void m2157(Fragment fragment, AbstractC0729.EnumC0732 enumC0732) {
        if (fragment.equals(m2111(fragment.f2115)) && (fragment.f2143 == null || fragment.f2141 == this)) {
            fragment.f2140 = enumC0732;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    void m2158(Fragment fragment) {
        if (fragment == null || (fragment.equals(m2111(fragment.f2115)) && (fragment.f2143 == null || fragment.f2141 == this))) {
            Fragment fragment2 = this.f2340;
            this.f2340 = fragment;
            m2095(fragment2);
            m2095(this.f2340);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    void m2159(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f2136) {
            fragment.f2136 = false;
            fragment.f2124 = !fragment.f2124;
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m2160() {
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1853();
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2161(C0590 c0590) {
        if (this.f2312 == null) {
            this.f2312 = new ArrayList<>();
        }
        this.f2312.add(c0590);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    void m2162() {
        m2101(1);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    void m2163(Fragment fragment, C4222 c4222) {
        if (this.f2329.get(fragment) == null) {
            this.f2329.put(fragment, new HashSet<>());
        }
        this.f2329.get(fragment).add(c4222);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    void m2164(Fragment fragment) {
        Iterator<InterfaceC0676> it = this.f2333.iterator();
        while (it.hasNext()) {
            it.next().mo2000(this, fragment);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    C0689 m2165(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C0689 c0689M2187 = m2187(fragment);
        fragment.f2141 = this;
        this.f2310.m2300(c0689M2187);
        if (!fragment.f2138) {
            this.f2310.m2285(fragment);
            fragment.f2129 = false;
            if (fragment.f2114 == null) {
                fragment.f2124 = false;
            }
            if (m2083(fragment)) {
                this.f2311 = true;
            }
        }
        return c0689M2187;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    void m2166(Menu menu) {
        if (this.f2334 < 1) {
            return;
        }
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1857(menu);
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m2167(InterfaceC0676 interfaceC0676) {
        this.f2333.add(interfaceC0676);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    boolean m2168(MenuItem menuItem) {
        if (this.f2334 < 1) {
            return false;
        }
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null && fragment.m1856(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m2169(Fragment fragment) {
        this.f2323.m2214(fragment);
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    void m2170() {
        m2101(5);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int m2171() {
        return this.f2322.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m2172(AbstractC0641<?> abstractC0641, AbstractC0631 abstractC0631, Fragment fragment) {
        String str;
        if (this.f2336 != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f2336 = abstractC0641;
        this.f2338 = abstractC0631;
        this.f2339 = fragment;
        if (fragment != null) {
            m2167(new C0658(fragment));
        } else if (abstractC0641 instanceof InterfaceC0676) {
            m2167((InterfaceC0676) abstractC0641);
        }
        if (this.f2339 != null) {
            m2093();
        }
        if (abstractC0641 instanceof InterfaceC0024) {
            InterfaceC0024 interfaceC0024 = (InterfaceC0024) abstractC0641;
            OnBackPressedDispatcher onBackPressedDispatcher = interfaceC0024.getOnBackPressedDispatcher();
            this.f2318 = onBackPressedDispatcher;
            InterfaceC0735 interfaceC0735 = interfaceC0024;
            if (fragment != null) {
                interfaceC0735 = fragment;
            }
            onBackPressedDispatcher.m5(interfaceC0735, this.f2320);
        }
        if (fragment != null) {
            this.f2323 = fragment.f2141.m2078(fragment);
        } else if (abstractC0641 instanceof InterfaceC0762) {
            this.f2323 = C0673.m2212(((InterfaceC0762) abstractC0641).getViewModelStore());
        } else {
            this.f2323 = new C0673(false);
        }
        this.f2323.m2222(m2135());
        this.f2310.m2308(this.f2323);
        Object obj = this.f2336;
        if (obj instanceof InterfaceC0016) {
            ActivityResultRegistry activityResultRegistry = ((InterfaceC0016) obj).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.f2115 + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f2345 = activityResultRegistry.m17(str2 + "StartActivityForResult", new C2325(), new C0659());
            this.f2335 = activityResultRegistry.m17(str2 + "StartIntentSenderForResult", new C0660(), new C0650());
            this.f2337 = activityResultRegistry.m17(str2 + "RequestPermissions", new C2324(), new C0651());
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    boolean m2173(Menu menu) {
        boolean z = false;
        if (this.f2334 < 1) {
            return false;
        }
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null && m2132(fragment) && fragment.m1860(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m2174(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f2138) {
            fragment.f2138 = false;
            if (fragment.f2127) {
                return;
            }
            this.f2310.m2285(fragment);
            if (m2082(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m2083(fragment)) {
                this.f2311 = true;
            }
        }
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m2175(boolean z) {
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1859(z);
            }
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public AbstractC0695 m2176() {
        return new C0590(this);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    void m2177() {
        m2093();
        m2095(this.f2340);
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    void m2178() {
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        m2101(5);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean m2179() {
        boolean zM2083 = false;
        for (Fragment fragment : this.f2310.m2296()) {
            if (fragment != null) {
                zM2083 = m2083(fragment);
            }
            if (zM2083) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m2180(boolean z) {
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1854(z);
            }
        }
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m2181(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f2310.m2289(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f2314;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment = this.f2314.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<C0590> arrayList2 = this.f2312;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                C0590 c0590 = this.f2312.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(c0590.toString());
                c0590.m1950(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f2322.get());
        synchronized (this.f2306) {
            try {
                int size3 = this.f2306.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        InterfaceC0664 interfaceC0664 = this.f2306.get(i3);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(interfaceC0664);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2336);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2338);
        if (this.f2339 != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2339);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2334);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f2309);
        printWriter.print(" mStopped=");
        printWriter.print(this.f2315);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f2313);
        if (this.f2311) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f2311);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    void m2182(Configuration configuration) {
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null) {
                fragment.m1843(configuration);
            }
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    boolean m2183(MenuItem menuItem) {
        if (this.f2334 < 1) {
            return false;
        }
        for (Fragment fragment : this.f2310.m2298()) {
            if (fragment != null && fragment.m1844(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m2184(C0590 c0590, boolean z, boolean z2, boolean z3) {
        if (z) {
            c0590.m1954(z3);
        } else {
            c0590.m1953();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(c0590);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.f2334 >= 1) {
            C0706.m2369(this.f2336.m2049(), this.f2338, arrayList, arrayList2, 0, 1, true, this.f2330);
        }
        if (z3) {
            m2140(this.f2334, true);
        }
        for (Fragment fragment : this.f2310.m2296()) {
            if (fragment != null && fragment.f2114 != null && fragment.f2126 && c0590.m1957(fragment.f2151)) {
                float f = fragment.f2128;
                if (f > 0.0f) {
                    fragment.f2114.setAlpha(f);
                }
                if (z3) {
                    fragment.f2128 = 0.0f;
                } else {
                    fragment.f2128 = -1.0f;
                    fragment.f2126 = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    void m2185() {
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        m2101(7);
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    void m2186() {
        this.f2315 = true;
        this.f2323.m2222(true);
        m2101(4);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    C0689 m2187(Fragment fragment) {
        C0689 c0689M2297 = this.f2310.m2297(fragment.f2115);
        if (c0689M2297 != null) {
            return c0689M2297;
        }
        C0689 c0689 = new C0689(this.f2331, this.f2310, fragment);
        c0689.m2272(this.f2336.m2049().getClassLoader());
        c0689.m2276(this.f2334);
        return c0689;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    void m2188() {
        m2101(2);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m2189(Fragment fragment) {
        if (m2082(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.f2138) {
            return;
        }
        fragment.f2138 = true;
        if (fragment.f2127) {
            if (m2082(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f2310.m2303(fragment);
            if (m2083(fragment)) {
                this.f2311 = true;
            }
            m2091(fragment);
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m2190() {
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        m2101(4);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m2191() {
        this.f2309 = false;
        this.f2315 = false;
        this.f2323.m2222(false);
        m2101(0);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˏ, reason: contains not printable characters */
    @SuppressLint({"BanParcelableUsage"})
    static class C0661 implements Parcelable {
        public static final Parcelable.Creator<C0661> CREATOR = new C0662();

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        String f2360;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f2361;

        /* JADX INFO: renamed from: androidx.fragment.app.ـ$ˏ$ʻ, reason: contains not printable characters */
        class C0662 implements Parcelable.Creator<C0661> {
            C0662() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0661 createFromParcel(Parcel parcel) {
                return new C0661(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0661[] newArray(int i) {
                return new C0661[i];
            }
        }

        C0661(String str, int i) {
            this.f2360 = str;
            this.f2361 = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2360);
            parcel.writeInt(this.f2361);
        }

        C0661(Parcel parcel) {
            this.f2360 = parcel.readString();
            this.f2361 = parcel.readInt();
        }
    }
}
