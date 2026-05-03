package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.AbstractC0697;
import androidx.fragment.app.C0623;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p028.C2377;
import p028.C2406;
import p028.ViewTreeObserverOnPreDrawListenerC2494;
import p055.C2825;
import p115.C4129;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0595 extends AbstractC0697 {

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C0596 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f2202;

        static {
            int[] iArr = new int[AbstractC0697.C0702.EnumC0705.values().length];
            f2202 = iArr;
            try {
                iArr[AbstractC0697.C0702.EnumC0705.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2202[AbstractC0697.C0702.EnumC0705.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2202[AbstractC0697.C0702.EnumC0705.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2202[AbstractC0697.C0702.EnumC0705.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʼ, reason: contains not printable characters */
    class RunnableC0597 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ List f2203;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0697.C0702 f2204;

        RunnableC0597(List list, AbstractC0697.C0702 c0702) {
            this.f2203 = list;
            this.f2204 = c0702;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2203.contains(this.f2204)) {
                this.f2203.remove(this.f2204);
                C0595.this.m1967(this.f2204);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʽ, reason: contains not printable characters */
    class C0598 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2206;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2207;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f2208;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0697.C0702 f2209;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ C0607 f2210;

        C0598(ViewGroup viewGroup, View view, boolean z, AbstractC0697.C0702 c0702, C0607 c0607) {
            this.f2206 = viewGroup;
            this.f2207 = view;
            this.f2208 = z;
            this.f2209 = c0702;
            this.f2210 = c0607;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2206.endViewTransition(this.f2207);
            if (this.f2208) {
                this.f2209.m2340().m2349(this.f2207);
            }
            this.f2210.m1973();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʾ, reason: contains not printable characters */
    class C0599 implements C4222.InterfaceC4223 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Animator f2212;

        C0599(Animator animator) {
            this.f2212 = animator;
        }

        @Override // p126.C4222.InterfaceC4223
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo1971() {
            this.f2212.end();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʿ, reason: contains not printable characters */
    class AnimationAnimationListenerC0600 implements Animation.AnimationListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2214;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2215;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C0607 f2216;

        /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ʿ$ʻ, reason: contains not printable characters */
        class RunnableC0601 implements Runnable {
            RunnableC0601() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnimationAnimationListenerC0600 animationAnimationListenerC0600 = AnimationAnimationListenerC0600.this;
                animationAnimationListenerC0600.f2214.endViewTransition(animationAnimationListenerC0600.f2215);
                AnimationAnimationListenerC0600.this.f2216.m1973();
            }
        }

        AnimationAnimationListenerC0600(ViewGroup viewGroup, View view, C0607 c0607) {
            this.f2214 = viewGroup;
            this.f2215 = view;
            this.f2216 = c0607;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2214.post(new RunnableC0601());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˆ, reason: contains not printable characters */
    class C0602 implements C4222.InterfaceC4223 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f2219;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2220;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C0607 f2221;

        C0602(View view, ViewGroup viewGroup, C0607 c0607) {
            this.f2219 = view;
            this.f2220 = viewGroup;
            this.f2221 = c0607;
        }

        @Override // p126.C4222.InterfaceC4223
        /* JADX INFO: renamed from: ʻ */
        public void mo1971() {
            this.f2219.clearAnimation();
            this.f2220.endViewTransition(this.f2219);
            this.f2221.m1973();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˈ, reason: contains not printable characters */
    class RunnableC0603 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0697.C0702 f2223;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0697.C0702 f2224;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f2225;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C4129 f2226;

        RunnableC0603(AbstractC0697.C0702 c0702, AbstractC0697.C0702 c07022, boolean z, C4129 c4129) {
            this.f2223 = c0702;
            this.f2224 = c07022;
            this.f2225 = z;
            this.f2226 = c4129;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0706.m2355(this.f2223.m2341(), this.f2224.m2341(), this.f2225, this.f2226, false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˉ, reason: contains not printable characters */
    class RunnableC0604 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0677 f2228;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2229;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Rect f2230;

        RunnableC0604(AbstractC0677 abstractC0677, View view, Rect rect) {
            this.f2228 = abstractC0677;
            this.f2229 = view;
            this.f2230 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2228.m2237(this.f2229, this.f2230);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˊ, reason: contains not printable characters */
    class RunnableC0605 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2232;

        RunnableC0605(ArrayList arrayList) {
            this.f2232 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0706.m2367(this.f2232, 4);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˋ, reason: contains not printable characters */
    class RunnableC0606 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0609 f2234;

        RunnableC0606(C0609 c0609) {
            this.f2234 = c0609;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2234.m1973();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˎ, reason: contains not printable characters */
    private static class C0607 extends C0608 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f2236;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f2237;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private C0623.C0628 f2238;

        C0607(AbstractC0697.C0702 c0702, C4222 c4222, boolean z) {
            super(c0702, c4222);
            this.f2237 = false;
            this.f2236 = z;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        C0623.C0628 m1972(Context context) {
            if (this.f2237) {
                return this.f2238;
            }
            C0623.C0628 c0628M2009 = C0623.m2009(context, m1974().m2341(), m1974().m2340() == AbstractC0697.C0702.EnumC0705.VISIBLE, this.f2236);
            this.f2238 = c0628M2009;
            this.f2237 = true;
            return c0628M2009;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˏ, reason: contains not printable characters */
    private static class C0608 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final AbstractC0697.C0702 f2239;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C4222 f2240;

        C0608(AbstractC0697.C0702 c0702, C4222 c4222) {
            this.f2239 = c0702;
            this.f2240 = c4222;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m1973() {
            this.f2239.m2339(this.f2240);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        AbstractC0697.C0702 m1974() {
            return this.f2239;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C4222 m1975() {
            return this.f2240;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean m1976() {
            AbstractC0697.C0702.EnumC0705 enumC0705;
            AbstractC0697.C0702.EnumC0705 enumC0705M2348 = AbstractC0697.C0702.EnumC0705.m2348(this.f2239.m2341().f2114);
            AbstractC0697.C0702.EnumC0705 enumC0705M2340 = this.f2239.m2340();
            return enumC0705M2348 == enumC0705M2340 || !(enumC0705M2348 == (enumC0705 = AbstractC0697.C0702.EnumC0705.VISIBLE) || enumC0705M2340 == enumC0705);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʽ$ˑ, reason: contains not printable characters */
    private static class C0609 extends C0608 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Object f2241;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final boolean f2242;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final Object f2243;

        C0609(AbstractC0697.C0702 c0702, C4222 c4222, boolean z, boolean z2) {
            super(c0702, c4222);
            if (c0702.m2340() == AbstractC0697.C0702.EnumC0705.VISIBLE) {
                this.f2241 = z ? c0702.m2341().m1828() : c0702.m2341().m1911();
                this.f2242 = z ? c0702.m2341().m1899() : c0702.m2341().m1897();
            } else {
                this.f2241 = z ? c0702.m2341().m1880() : c0702.m2341().m1917();
                this.f2242 = true;
            }
            if (!z2) {
                this.f2243 = null;
            } else if (z) {
                this.f2243 = c0702.m2341().m1896();
            } else {
                this.f2243 = c0702.m2341().m1912();
            }
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private AbstractC0677 m1977(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC0677 abstractC0677 = C0706.f2500;
            if (abstractC0677 != null && abstractC0677.mo2233(obj)) {
                return abstractC0677;
            }
            AbstractC0677 abstractC06772 = C0706.f2501;
            if (abstractC06772 != null && abstractC06772.mo2233(obj)) {
                return abstractC06772;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m1974().m2341() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        AbstractC0677 m1978() {
            AbstractC0677 abstractC0677M1977 = m1977(this.f2241);
            AbstractC0677 abstractC0677M19772 = m1977(this.f2243);
            if (abstractC0677M1977 == null || abstractC0677M19772 == null || abstractC0677M1977 == abstractC0677M19772) {
                return abstractC0677M1977 != null ? abstractC0677M1977 : abstractC0677M19772;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m1974().m2341() + " returned Transition " + this.f2241 + " which uses a different Transition  type than its shared element transition " + this.f2243);
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public Object m1979() {
            return this.f2243;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        Object m1980() {
            return this.f2241;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public boolean m1981() {
            return this.f2243 != null;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean m1982() {
            return this.f2242;
        }
    }

    C0595(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m1964(List<C0607> list, List<AbstractC0697.C0702> list2, boolean z, Map<AbstractC0697.C0702, Boolean> map) {
        ViewGroup viewGroupM2332 = m2332();
        Context context = viewGroupM2332.getContext();
        ArrayList<C0607> arrayList = new ArrayList();
        boolean z2 = false;
        for (C0607 c0607 : list) {
            if (c0607.m1976()) {
                c0607.m1973();
            } else {
                C0623.C0628 c0628M1972 = c0607.m1972(context);
                if (c0628M1972 == null) {
                    c0607.m1973();
                } else {
                    Animator animator = c0628M1972.f2281;
                    if (animator == null) {
                        arrayList.add(c0607);
                    } else {
                        AbstractC0697.C0702 c0702M1974 = c0607.m1974();
                        Fragment fragmentM2341 = c0702M1974.m2341();
                        if (Boolean.TRUE.equals(map.get(c0702M1974))) {
                            if (AbstractC0649.m2082(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentM2341 + " as this Fragment was involved in a Transition.");
                            }
                            c0607.m1973();
                        } else {
                            boolean z3 = c0702M1974.m2340() == AbstractC0697.C0702.EnumC0705.GONE;
                            if (z3) {
                                list2.remove(c0702M1974);
                            }
                            View view = fragmentM2341.f2114;
                            viewGroupM2332.startViewTransition(view);
                            animator.addListener(new C0598(viewGroupM2332, view, z3, c0702M1974, c0607));
                            animator.setTarget(view);
                            animator.start();
                            c0607.m1975().m9501(new C0599(animator));
                            z2 = true;
                        }
                    }
                }
            }
        }
        for (C0607 c06072 : arrayList) {
            AbstractC0697.C0702 c0702M19742 = c06072.m1974();
            Fragment fragmentM23412 = c0702M19742.m2341();
            if (z) {
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM23412 + " as Animations cannot run alongside Transitions.");
                }
                c06072.m1973();
            } else if (z2) {
                if (AbstractC0649.m2082(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM23412 + " as Animations cannot run alongside Animators.");
                }
                c06072.m1973();
            } else {
                View view2 = fragmentM23412.f2114;
                Animation animation = (Animation) C2825.m7553(((C0623.C0628) C2825.m7553(c06072.m1972(context))).f2280);
                if (c0702M19742.m2340() != AbstractC0697.C0702.EnumC0705.REMOVED) {
                    view2.startAnimation(animation);
                    c06072.m1973();
                } else {
                    viewGroupM2332.startViewTransition(view2);
                    C0623.RunnableC0629 runnableC0629 = new C0623.RunnableC0629(animation, viewGroupM2332, view2);
                    runnableC0629.setAnimationListener(new AnimationAnimationListenerC0600(viewGroupM2332, view2, c06072));
                    view2.startAnimation(runnableC0629);
                }
                c06072.m1975().m9501(new C0602(view2, viewGroupM2332, c06072));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private Map<AbstractC0697.C0702, Boolean> m1965(List<C0609> list, List<AbstractC0697.C0702> list2, boolean z, AbstractC0697.C0702 c0702, AbstractC0697.C0702 c07022) {
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        AbstractC0697.C0702 c07023;
        AbstractC0697.C0702 c07024;
        View view2;
        Object objMo2239;
        C4129 c4129;
        ArrayList<View> arrayList3;
        AbstractC0697.C0702 c07025;
        ArrayList<View> arrayList4;
        Rect rect;
        View view3;
        AbstractC0677 abstractC0677;
        AbstractC0697.C0702 c07026;
        View view4;
        boolean z2 = z;
        AbstractC0697.C0702 c07027 = c0702;
        AbstractC0697.C0702 c07028 = c07022;
        HashMap map = new HashMap();
        AbstractC0677 abstractC06772 = null;
        for (C0609 c0609 : list) {
            if (!c0609.m1976()) {
                AbstractC0677 abstractC0677M1978 = c0609.m1978();
                if (abstractC06772 == null) {
                    abstractC06772 = abstractC0677M1978;
                } else if (abstractC0677M1978 != null && abstractC06772 != abstractC0677M1978) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + c0609.m1974().m2341() + " returned Transition " + c0609.m1980() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (abstractC06772 == null) {
            for (C0609 c06092 : list) {
                map.put(c06092.m1974(), Boolean.FALSE);
                c06092.m1973();
            }
            return map;
        }
        View view5 = new View(m2332().getContext());
        Rect rect2 = new Rect();
        ArrayList<View> arrayList5 = new ArrayList<>();
        ArrayList<View> arrayList6 = new ArrayList<>();
        C4129 c41292 = new C4129();
        Object obj3 = null;
        View view6 = null;
        boolean z3 = false;
        for (C0609 c06093 : list) {
            if (!c06093.m1981() || c07027 == null || c07028 == null) {
                c4129 = c41292;
                arrayList3 = arrayList6;
                c07025 = c07027;
                arrayList4 = arrayList5;
                rect = rect2;
                view3 = view5;
                abstractC0677 = abstractC06772;
                c07026 = c07028;
                view6 = view6;
            } else {
                Object objMo2245 = abstractC06772.mo2245(abstractC06772.mo2235(c06093.m1979()));
                ArrayList<String> arrayListM1900 = c07022.m2341().m1900();
                ArrayList<String> arrayListM19002 = c0702.m2341().m1900();
                ArrayList<String> arrayListM1898 = c0702.m2341().m1898();
                View view7 = view6;
                int i = 0;
                while (i < arrayListM1898.size()) {
                    int iIndexOf = arrayListM1900.indexOf(arrayListM1898.get(i));
                    ArrayList<String> arrayList7 = arrayListM1898;
                    if (iIndexOf != -1) {
                        arrayListM1900.set(iIndexOf, arrayListM19002.get(i));
                    }
                    i++;
                    arrayListM1898 = arrayList7;
                }
                ArrayList<String> arrayListM18982 = c07022.m2341().m1898();
                if (z2) {
                    c0702.m2341().m1913();
                    c07022.m2341().m1919();
                } else {
                    c0702.m2341().m1919();
                    c07022.m2341().m1913();
                }
                int i2 = 0;
                for (int size = arrayListM1900.size(); i2 < size; size = size) {
                    c41292.put(arrayListM1900.get(i2), arrayListM18982.get(i2));
                    i2++;
                }
                C4129<String, View> c41293 = new C4129<>();
                m1969(c41293, c0702.m2341().f2114);
                c41293.m9102(arrayListM1900);
                c41292.m9102(c41293.keySet());
                C4129<String, View> c41294 = new C4129<>();
                m1969(c41294, c07022.m2341().f2114);
                c41294.m9102(arrayListM18982);
                c41294.m9102(c41292.values());
                C0706.m2375(c41292, c41294);
                m1970(c41293, c41292.keySet());
                m1970(c41294, c41292.values());
                if (c41292.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    c4129 = c41292;
                    arrayList3 = arrayList6;
                    c07025 = c07027;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    abstractC0677 = abstractC06772;
                    view6 = view7;
                    obj3 = null;
                    c07026 = c07028;
                } else {
                    C0706.m2355(c07022.m2341(), c0702.m2341(), z2, c41293, true);
                    c4129 = c41292;
                    ArrayList<View> arrayList8 = arrayList6;
                    ViewTreeObserverOnPreDrawListenerC2494.m6596(m2332(), new RunnableC0603(c07022, c0702, z, c41294));
                    arrayList5.addAll(c41293.values());
                    if (arrayListM1900.isEmpty()) {
                        view6 = view7;
                    } else {
                        view6 = (View) c41293.get(arrayListM1900.get(0));
                        abstractC06772.mo2249(objMo2245, view6);
                    }
                    arrayList3 = arrayList8;
                    arrayList3.addAll(c41294.values());
                    if (!arrayListM18982.isEmpty() && (view4 = (View) c41294.get(arrayListM18982.get(0))) != null) {
                        ViewTreeObserverOnPreDrawListenerC2494.m6596(m2332(), new RunnableC0604(abstractC06772, view4, rect2));
                        z3 = true;
                    }
                    abstractC06772.mo2253(objMo2245, view5, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    abstractC0677 = abstractC06772;
                    abstractC06772.mo2247(objMo2245, null, null, null, null, objMo2245, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    c07025 = c0702;
                    map.put(c07025, bool);
                    c07026 = c07022;
                    map.put(c07026, bool);
                    obj3 = objMo2245;
                }
            }
            c07027 = c07025;
            arrayList5 = arrayList4;
            rect2 = rect;
            view5 = view3;
            c07028 = c07026;
            c41292 = c4129;
            z2 = z;
            arrayList6 = arrayList3;
            abstractC06772 = abstractC0677;
        }
        View view8 = view6;
        C4129 c41295 = c41292;
        ArrayList<View> arrayList9 = arrayList6;
        AbstractC0697.C0702 c07029 = c07027;
        ArrayList<View> arrayList10 = arrayList5;
        Rect rect3 = rect2;
        View view9 = view5;
        AbstractC0677 abstractC06773 = abstractC06772;
        AbstractC0697.C0702 c070210 = c07028;
        ArrayList arrayList11 = new ArrayList();
        Object obj4 = null;
        Object objMo22392 = null;
        for (C0609 c06094 : list) {
            if (c06094.m1976()) {
                map.put(c06094.m1974(), Boolean.FALSE);
                c06094.m1973();
            } else {
                Object objMo2235 = abstractC06773.mo2235(c06094.m1980());
                AbstractC0697.C0702 c0702M1974 = c06094.m1974();
                boolean z4 = obj3 != null && (c0702M1974 == c07029 || c0702M1974 == c070210);
                if (objMo2235 == null) {
                    if (!z4) {
                        map.put(c0702M1974, Boolean.FALSE);
                        c06094.m1973();
                    }
                    arrayList2 = arrayList9;
                    arrayList = arrayList10;
                    view = view9;
                    objMo2239 = obj4;
                    c07023 = c070210;
                    view2 = view8;
                } else {
                    ArrayList<View> arrayList12 = new ArrayList<>();
                    Object obj5 = obj4;
                    m1968(arrayList12, c0702M1974.m2341().f2114);
                    if (z4) {
                        if (c0702M1974 == c07029) {
                            arrayList12.removeAll(arrayList10);
                        } else {
                            arrayList12.removeAll(arrayList9);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        abstractC06773.mo2230(objMo2235, view9);
                        arrayList2 = arrayList9;
                        arrayList = arrayList10;
                        view = view9;
                        c07024 = c0702M1974;
                        obj2 = objMo22392;
                        c07023 = c070210;
                        obj = obj5;
                    } else {
                        abstractC06773.mo2231(objMo2235, arrayList12);
                        view = view9;
                        obj = obj5;
                        arrayList = arrayList10;
                        obj2 = objMo22392;
                        arrayList2 = arrayList9;
                        c07023 = c070210;
                        abstractC06773.mo2247(objMo2235, objMo2235, arrayList12, null, null, null, null);
                        if (c0702M1974.m2340() == AbstractC0697.C0702.EnumC0705.GONE) {
                            c07024 = c0702M1974;
                            list2.remove(c07024);
                            ArrayList<View> arrayList13 = new ArrayList<>(arrayList12);
                            arrayList13.remove(c07024.m2341().f2114);
                            abstractC06773.mo2244(objMo2235, c07024.m2341().f2114, arrayList13);
                            ViewTreeObserverOnPreDrawListenerC2494.m6596(m2332(), new RunnableC0605(arrayList12));
                        } else {
                            c07024 = c0702M1974;
                        }
                    }
                    if (c07024.m2340() == AbstractC0697.C0702.EnumC0705.VISIBLE) {
                        arrayList11.addAll(arrayList12);
                        if (z3) {
                            abstractC06773.mo2248(objMo2235, rect3);
                        }
                        view2 = view8;
                    } else {
                        view2 = view8;
                        abstractC06773.mo2249(objMo2235, view2);
                    }
                    map.put(c07024, Boolean.TRUE);
                    if (c06094.m1982()) {
                        objMo22392 = abstractC06773.mo2239(obj2, objMo2235, null);
                        objMo2239 = obj;
                    } else {
                        objMo2239 = abstractC06773.mo2239(obj, objMo2235, null);
                        objMo22392 = obj2;
                    }
                }
                c070210 = c07023;
                obj4 = objMo2239;
                view8 = view2;
                view9 = view;
                arrayList10 = arrayList;
                arrayList9 = arrayList2;
            }
        }
        ArrayList<View> arrayList14 = arrayList9;
        ArrayList<View> arrayList15 = arrayList10;
        AbstractC0697.C0702 c070211 = c070210;
        Object objMo2238 = abstractC06773.mo2238(objMo22392, obj4, obj3);
        for (C0609 c06095 : list) {
            if (!c06095.m1976()) {
                Object objM1980 = c06095.m1980();
                AbstractC0697.C0702 c0702M19742 = c06095.m1974();
                boolean z5 = obj3 != null && (c0702M19742 == c07029 || c0702M19742 == c070211);
                if (objM1980 != null || z5) {
                    if (C2377.m6375(m2332())) {
                        abstractC06773.mo2250(c06095.m1974().m2341(), objMo2238, c06095.m1975(), new RunnableC0606(c06095));
                    } else {
                        if (AbstractC0649.m2082(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m2332() + " has not been laid out. Completing operation " + c0702M19742);
                        }
                        c06095.m1973();
                    }
                }
            }
        }
        if (!C2377.m6375(m2332())) {
            return map;
        }
        C0706.m2367(arrayList11, 4);
        ArrayList<String> arrayListM2240 = abstractC06773.m2240(arrayList14);
        abstractC06773.mo2232(m2332(), objMo2238);
        abstractC06773.m2252(m2332(), arrayList15, arrayList14, arrayListM2240, c41295);
        C0706.m2367(arrayList11, 0);
        abstractC06773.mo2243(obj3, arrayList15, arrayList14);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    @Override // androidx.fragment.app.AbstractC0697
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo1966(java.util.List<androidx.fragment.app.AbstractC0697.C0702> r11, boolean r12) {
        /*
            r10 = this;
            java.util.Iterator r0 = r11.iterator()
            r1 = 0
            r6 = r1
            r7 = r6
        L7:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.ﹳﹳ$ʿ r1 = (androidx.fragment.app.AbstractC0697.C0702) r1
            androidx.fragment.app.Fragment r3 = r1.m2341()
            android.view.View r3 = r3.f2114
            androidx.fragment.app.ﹳﹳ$ʿ$ʽ r3 = androidx.fragment.app.AbstractC0697.C0702.EnumC0705.m2348(r3)
            int[] r4 = androidx.fragment.app.C0595.C0596.f2202
            androidx.fragment.app.ﹳﹳ$ʿ$ʽ r5 = r1.m2340()
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r2) goto L3c
            r2 = 2
            if (r4 == r2) goto L3c
            r2 = 3
            if (r4 == r2) goto L3c
            r2 = 4
            if (r4 == r2) goto L36
            goto L7
        L36:
            androidx.fragment.app.ﹳﹳ$ʿ$ʽ r2 = androidx.fragment.app.AbstractC0697.C0702.EnumC0705.VISIBLE
            if (r3 == r2) goto L7
            r7 = r1
            goto L7
        L3c:
            androidx.fragment.app.ﹳﹳ$ʿ$ʽ r2 = androidx.fragment.app.AbstractC0697.C0702.EnumC0705.VISIBLE
            if (r3 != r2) goto L7
            if (r6 != 0) goto L7
            r6 = r1
            goto L7
        L44:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r11)
            java.util.Iterator r11 = r11.iterator()
        L57:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L96
            java.lang.Object r4 = r11.next()
            androidx.fragment.app.ﹳﹳ$ʿ r4 = (androidx.fragment.app.AbstractC0697.C0702) r4
            ᐧᐧ.ʾ r5 = new ᐧᐧ.ʾ
            r5.<init>()
            r4.m2345(r5)
            androidx.fragment.app.ʽ$ˎ r8 = new androidx.fragment.app.ʽ$ˎ
            r8.<init>(r4, r5, r12)
            r0.add(r8)
            ᐧᐧ.ʾ r5 = new ᐧᐧ.ʾ
            r5.<init>()
            r4.m2345(r5)
            androidx.fragment.app.ʽ$ˑ r8 = new androidx.fragment.app.ʽ$ˑ
            r9 = 0
            if (r12 == 0) goto L84
            if (r4 != r6) goto L87
        L82:
            r9 = 1
            goto L87
        L84:
            if (r4 != r7) goto L87
            goto L82
        L87:
            r8.<init>(r4, r5, r12, r9)
            r3.add(r8)
            androidx.fragment.app.ʽ$ʼ r5 = new androidx.fragment.app.ʽ$ʼ
            r5.<init>(r1, r4)
            r4.m2337(r5)
            goto L57
        L96:
            r2 = r10
            r4 = r1
            r5 = r12
            java.util.Map r11 = r2.m1965(r3, r4, r5, r6, r7)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r12 = r11.containsValue(r12)
            r10.m1964(r0, r1, r12, r11)
            java.util.Iterator r11 = r1.iterator()
        Laa:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lba
            java.lang.Object r12 = r11.next()
            androidx.fragment.app.ﹳﹳ$ʿ r12 = (androidx.fragment.app.AbstractC0697.C0702) r12
            r10.m1967(r12)
            goto Laa
        Lba:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0595.mo1966(java.util.List, boolean):void");
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m1967(AbstractC0697.C0702 c0702) {
        c0702.m2340().m2349(c0702.m2341().f2114);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m1968(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (C2406.m6437(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                m1968(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m1969(Map<String, View> map, View view) {
        String strM6349 = C2377.m6349(view);
        if (strM6349 != null) {
            map.put(strM6349, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m1969(map, childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m1970(C4129<String, View> c4129, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = c4129.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(C2377.m6349(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
