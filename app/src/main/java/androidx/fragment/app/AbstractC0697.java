package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p028.C2377;
import p112.C4114;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0697 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ViewGroup f2470;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final ArrayList<C0702> f2471 = new ArrayList<>();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final ArrayList<C0702> f2472 = new ArrayList<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean f2473 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f2474 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʻ, reason: contains not printable characters */
    class RunnableC0698 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0701 f2475;

        RunnableC0698(C0701 c0701) {
            this.f2475 = c0701;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC0697.this.f2471.contains(this.f2475)) {
                this.f2475.m2340().m2349(this.f2475.m2341().f2114);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʼ, reason: contains not printable characters */
    class RunnableC0699 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0701 f2477;

        RunnableC0699(C0701 c0701) {
            this.f2477 = c0701;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0697.this.f2471.remove(this.f2477);
            AbstractC0697.this.f2472.remove(this.f2477);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʽ, reason: contains not printable characters */
    static /* synthetic */ class C0700 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2479;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2480;

        static {
            int[] iArr = new int[C0702.EnumC0704.values().length];
            f2480 = iArr;
            try {
                iArr[C0702.EnumC0704.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2480[C0702.EnumC0704.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2480[C0702.EnumC0704.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C0702.EnumC0705.values().length];
            f2479 = iArr2;
            try {
                iArr2[C0702.EnumC0705.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2479[C0702.EnumC0705.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2479[C0702.EnumC0705.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2479[C0702.EnumC0705.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʾ, reason: contains not printable characters */
    private static class C0701 extends C0702 {

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private final C0689 f2481;

        C0701(C0702.EnumC0705 enumC0705, C0702.EnumC0704 enumC0704, C0689 c0689, C4222 c4222) {
            super(enumC0705, enumC0704, c0689.m2269(), c4222);
            this.f2481 = c0689;
        }

        @Override // androidx.fragment.app.AbstractC0697.C0702
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo2335() {
            super.mo2335();
            this.f2481.m2270();
        }

        @Override // androidx.fragment.app.AbstractC0697.C0702
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        void mo2336() {
            if (m2342() == C0702.EnumC0704.ADDING) {
                Fragment fragmentM2269 = this.f2481.m2269();
                View viewFindFocus = fragmentM2269.f2114.findFocus();
                if (viewFindFocus != null) {
                    fragmentM2269.m1877(viewFindFocus);
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentM2269);
                    }
                }
                View viewM1870 = m2341().m1870();
                if (viewM1870.getParent() == null) {
                    this.f2481.m2260();
                    viewM1870.setAlpha(0.0f);
                }
                if (viewM1870.getAlpha() == 0.0f && viewM1870.getVisibility() == 0) {
                    viewM1870.setVisibility(4);
                }
                viewM1870.setAlpha(fragmentM2269.m1855());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʿ, reason: contains not printable characters */
    static class C0702 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private EnumC0705 f2482;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private EnumC0704 f2483;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Fragment f2484;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final List<Runnable> f2485 = new ArrayList();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final HashSet<C4222> f2486 = new HashSet<>();

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f2487 = false;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private boolean f2488 = false;

        /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʿ$ʻ, reason: contains not printable characters */
        class C0703 implements C4222.InterfaceC4223 {
            C0703() {
            }

            @Override // p126.C4222.InterfaceC4223
            /* JADX INFO: renamed from: ʻ */
            public void mo1971() {
                C0702.this.m2338();
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʿ$ʼ, reason: contains not printable characters */
        enum EnumC0704 {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: androidx.fragment.app.ﹳﹳ$ʿ$ʽ, reason: contains not printable characters */
        enum EnumC0705 {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            static EnumC0705 m2347(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i);
            }

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            static EnumC0705 m2348(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : m2347(view.getVisibility());
            }

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            void m2349(View view) {
                int i = C0700.f2479[ordinal()];
                if (i == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (AbstractC0649.m2082(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        C0702(EnumC0705 enumC0705, EnumC0704 enumC0704, Fragment fragment, C4222 c4222) {
            this.f2482 = enumC0705;
            this.f2483 = enumC0704;
            this.f2484 = fragment;
            c4222.m9501(new C0703());
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f2482 + "} {mLifecycleImpact = " + this.f2483 + "} {mFragment = " + this.f2484 + "}";
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final void m2337(Runnable runnable) {
            this.f2485.add(runnable);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final void m2338() {
            if (m2343()) {
                return;
            }
            this.f2487 = true;
            if (this.f2486.isEmpty()) {
                mo2335();
                return;
            }
            Iterator it = new ArrayList(this.f2486).iterator();
            while (it.hasNext()) {
                ((C4222) it.next()).m9499();
            }
        }

        /* JADX INFO: renamed from: ʽ */
        public void mo2335() {
            if (this.f2488) {
                return;
            }
            if (AbstractC0649.m2082(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f2488 = true;
            Iterator<Runnable> it = this.f2485.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public final void m2339(C4222 c4222) {
            if (this.f2486.remove(c4222) && this.f2486.isEmpty()) {
                mo2335();
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public EnumC0705 m2340() {
            return this.f2482;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public final Fragment m2341() {
            return this.f2484;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        EnumC0704 m2342() {
            return this.f2483;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final boolean m2343() {
            return this.f2487;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final boolean m2344() {
            return this.f2488;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public final void m2345(C4222 c4222) {
            mo2336();
            this.f2486.add(c4222);
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final void m2346(EnumC0705 enumC0705, EnumC0704 enumC0704) {
            int i = C0700.f2480[enumC0704.ordinal()];
            if (i == 1) {
                if (this.f2482 == EnumC0705.REMOVED) {
                    if (AbstractC0649.m2082(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2484 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f2483 + " to ADDING.");
                    }
                    this.f2482 = EnumC0705.VISIBLE;
                    this.f2483 = EnumC0704.ADDING;
                    return;
                }
                return;
            }
            if (i == 2) {
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2484 + " mFinalState = " + this.f2482 + " -> REMOVED. mLifecycleImpact  = " + this.f2483 + " to REMOVING.");
                }
                this.f2482 = EnumC0705.REMOVED;
                this.f2483 = EnumC0704.REMOVING;
                return;
            }
            if (i == 3 && this.f2482 != EnumC0705.REMOVED) {
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2484 + " mFinalState = " + this.f2482 + " -> " + enumC0705 + ". ");
                }
                this.f2482 = enumC0705;
            }
        }

        /* JADX INFO: renamed from: ˏ */
        void mo2336() {
        }
    }

    AbstractC0697(ViewGroup viewGroup) {
        this.f2470 = viewGroup;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m2318(C0702.EnumC0705 enumC0705, C0702.EnumC0704 enumC0704, C0689 c0689) {
        synchronized (this.f2471) {
            try {
                C4222 c4222 = new C4222();
                C0702 c0702M2319 = m2319(c0689.m2269());
                if (c0702M2319 != null) {
                    c0702M2319.m2346(enumC0705, enumC0704);
                    return;
                }
                C0701 c0701 = new C0701(enumC0705, enumC0704, c0689, c4222);
                this.f2471.add(c0701);
                c0701.m2337(new RunnableC0698(c0701));
                c0701.m2337(new RunnableC0699(c0701));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C0702 m2319(Fragment fragment) {
        for (C0702 c0702 : this.f2471) {
            if (c0702.m2341().equals(fragment) && !c0702.m2343()) {
                return c0702;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private C0702 m2320(Fragment fragment) {
        for (C0702 c0702 : this.f2472) {
            if (c0702.m2341().equals(fragment) && !c0702.m2343()) {
                return c0702;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    static AbstractC0697 m2321(ViewGroup viewGroup, AbstractC0649 abstractC0649) {
        return m2322(viewGroup, abstractC0649.m2126());
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    static AbstractC0697 m2322(ViewGroup viewGroup, InterfaceC0669 interfaceC0669) {
        int i = C4114.f11073;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof AbstractC0697) {
            return (AbstractC0697) tag;
        }
        AbstractC0697 abstractC0697Mo2196 = interfaceC0669.mo2196(viewGroup);
        viewGroup.setTag(i, abstractC0697Mo2196);
        return abstractC0697Mo2196;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m2323() {
        for (C0702 c0702 : this.f2471) {
            if (c0702.m2342() == C0702.EnumC0704.ADDING) {
                c0702.m2346(C0702.EnumC0705.m2347(c0702.m2341().m1870().getVisibility()), C0702.EnumC0704.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m2324(C0702.EnumC0705 enumC0705, C0689 c0689) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c0689.m2269());
        }
        m2318(enumC0705, C0702.EnumC0704.ADDING, c0689);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m2325(C0689 c0689) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c0689.m2269());
        }
        m2318(C0702.EnumC0705.GONE, C0702.EnumC0704.NONE, c0689);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m2326(C0689 c0689) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c0689.m2269());
        }
        m2318(C0702.EnumC0705.REMOVED, C0702.EnumC0704.REMOVING, c0689);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m2327(C0689 c0689) {
        if (AbstractC0649.m2082(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c0689.m2269());
        }
        m2318(C0702.EnumC0705.VISIBLE, C0702.EnumC0704.NONE, c0689);
    }

    /* JADX INFO: renamed from: ˆ */
    abstract void mo1966(List<C0702> list, boolean z);

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m2328() {
        if (this.f2474) {
            return;
        }
        if (!C2377.m6373(this.f2470)) {
            m2329();
            this.f2473 = false;
            return;
        }
        synchronized (this.f2471) {
            try {
                if (!this.f2471.isEmpty()) {
                    ArrayList<C0702> arrayList = new ArrayList(this.f2472);
                    this.f2472.clear();
                    for (C0702 c0702 : arrayList) {
                        if (AbstractC0649.m2082(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + c0702);
                        }
                        c0702.m2338();
                        if (!c0702.m2344()) {
                            this.f2472.add(c0702);
                        }
                    }
                    m2323();
                    ArrayList arrayList2 = new ArrayList(this.f2471);
                    this.f2471.clear();
                    this.f2472.addAll(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((C0702) it.next()).mo2336();
                    }
                    mo1966(arrayList2, this.f2473);
                    this.f2473 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m2329() {
        boolean zM6373 = C2377.m6373(this.f2470);
        synchronized (this.f2471) {
            try {
                m2323();
                Iterator<C0702> it = this.f2471.iterator();
                while (it.hasNext()) {
                    it.next().mo2336();
                }
                for (C0702 c0702 : new ArrayList(this.f2472)) {
                    if (AbstractC0649.m2082(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        sb.append(zM6373 ? "" : "Container " + this.f2470 + " is not attached to window. ");
                        sb.append("Cancelling running operation ");
                        sb.append(c0702);
                        Log.v("FragmentManager", sb.toString());
                    }
                    c0702.m2338();
                }
                for (C0702 c07022 : new ArrayList(this.f2471)) {
                    if (AbstractC0649.m2082(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zM6373 ? "" : "Container " + this.f2470 + " is not attached to window. ");
                        sb2.append("Cancelling pending operation ");
                        sb2.append(c07022);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    c07022.m2338();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m2330() {
        if (this.f2474) {
            this.f2474 = false;
            m2328();
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C0702.EnumC0704 m2331(C0689 c0689) {
        C0702 c0702M2319 = m2319(c0689.m2269());
        C0702.EnumC0704 enumC0704M2342 = c0702M2319 != null ? c0702M2319.m2342() : null;
        C0702 c0702M2320 = m2320(c0689.m2269());
        return (c0702M2320 == null || !(enumC0704M2342 == null || enumC0704M2342 == C0702.EnumC0704.NONE)) ? enumC0704M2342 : c0702M2320.m2342();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public ViewGroup m2332() {
        return this.f2470;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m2333() {
        synchronized (this.f2471) {
            try {
                m2323();
                this.f2474 = false;
                int size = this.f2471.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    C0702 c0702 = this.f2471.get(size);
                    C0702.EnumC0705 enumC0705M2348 = C0702.EnumC0705.m2348(c0702.m2341().f2114);
                    C0702.EnumC0705 enumC0705M2340 = c0702.m2340();
                    C0702.EnumC0705 enumC0705 = C0702.EnumC0705.VISIBLE;
                    if (enumC0705M2340 == enumC0705 && enumC0705M2348 != enumC0705) {
                        this.f2474 = c0702.m2341().m1929();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m2334(boolean z) {
        this.f2473 = z;
    }
}
