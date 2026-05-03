package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.C0249;
import java.util.ArrayList;
import java.util.List;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0683 extends AbstractC0677 {

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ$ʻ, reason: contains not printable characters */
    class C0684 extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Rect f2410;

        C0684(Rect rect) {
            this.f2410 = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f2410;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ$ʼ, reason: contains not printable characters */
    class C0685 implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ View f2412;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2413;

        C0685(View view, ArrayList arrayList) {
            this.f2412 = view;
            this.f2413 = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f2412.setVisibility(8);
            int size = this.f2413.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f2413.get(i)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ$ʽ, reason: contains not printable characters */
    class C0686 implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Object f2415;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2416;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Object f2417;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2418;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ Object f2419;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2420;

        C0686(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f2415 = obj;
            this.f2416 = arrayList;
            this.f2417 = obj2;
            this.f2418 = arrayList2;
            this.f2419 = obj3;
            this.f2420 = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f2415;
            if (obj != null) {
                C0683.this.mo2242(obj, this.f2416, null);
            }
            Object obj2 = this.f2417;
            if (obj2 != null) {
                C0683.this.mo2242(obj2, this.f2418, null);
            }
            Object obj3 = this.f2419;
            if (obj3 != null) {
                C0683.this.mo2242(obj3, this.f2420, null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ$ʾ, reason: contains not printable characters */
    class C0687 implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Runnable f2422;

        C0687(Runnable runnable) {
            this.f2422 = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f2422.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ᵔᵔ$ʿ, reason: contains not printable characters */
    class C0688 extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Rect f2424;

        C0688(Rect rect) {
            this.f2424 = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f2424;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f2424;
        }
    }

    C0683() {
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static boolean m2256(Transition transition) {
        return (AbstractC0677.m2229(transition.getTargetIds()) && AbstractC0677.m2229(transition.getTargetNames()) && AbstractC0677.m2229(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʻ */
    public void mo2230(Object obj, View view) {
        if (obj != null) {
            C0249.m898(obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʼ */
    public void mo2231(Object obj, ArrayList<View> arrayList) {
        Transition transitionM898 = C0249.m898(obj);
        if (transitionM898 == null) {
            return;
        }
        int i = 0;
        if (C0667.m2208(transitionM898)) {
            TransitionSet transitionSetM2011 = C0630.m2011(transitionM898);
            int transitionCount = transitionSetM2011.getTransitionCount();
            while (i < transitionCount) {
                mo2231(transitionSetM2011.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (m2256(transitionM898) || !AbstractC0677.m2229(transitionM898.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transitionM898.addTarget(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʽ */
    public void mo2232(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, C0249.m898(obj));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ʿ */
    public boolean mo2233(Object obj) {
        return C0610.m1983(obj);
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ˈ */
    public Object mo2235(Object obj) {
        if (obj != null) {
            return C0249.m898(obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ˑ */
    public Object mo2238(Object obj, Object obj2, Object obj3) {
        Transition transitionM898 = C0249.m898(obj);
        Transition transitionM8982 = C0249.m898(obj2);
        Transition transitionM8983 = C0249.m898(obj3);
        if (transitionM898 != null && transitionM8982 != null) {
            transitionM898 = new TransitionSet().addTransition(transitionM898).addTransition(transitionM8982).setOrdering(1);
        } else if (transitionM898 == null) {
            transitionM898 = transitionM8982 != null ? transitionM8982 : null;
        }
        if (transitionM8983 == null) {
            return transitionM898;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transitionM898 != null) {
            transitionSet.addTransition(transitionM898);
        }
        transitionSet.addTransition(transitionM8983);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: י */
    public Object mo2239(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition(C0249.m898(obj));
        }
        if (obj2 != null) {
            transitionSet.addTransition(C0249.m898(obj2));
        }
        if (obj3 != null) {
            transitionSet.addTransition(C0249.m898(obj3));
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ٴ */
    public void mo2241(Object obj, View view) {
        if (obj != null) {
            C0249.m898(obj).removeTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᐧ */
    public void mo2242(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List targets;
        Transition transitionM898 = C0249.m898(obj);
        int i = 0;
        if (C0667.m2208(transitionM898)) {
            TransitionSet transitionSetM2011 = C0630.m2011(transitionM898);
            int transitionCount = transitionSetM2011.getTransitionCount();
            while (i < transitionCount) {
                mo2242(transitionSetM2011.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m2256(transitionM898) || (targets = transitionM898.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            transitionM898.addTarget(arrayList2.get(i));
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transitionM898.removeTarget(arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᐧᐧ */
    public void mo2243(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSetM2011 = C0630.m2011(obj);
        if (transitionSetM2011 != null) {
            transitionSetM2011.getTargets().clear();
            transitionSetM2011.getTargets().addAll(arrayList2);
            mo2242(transitionSetM2011, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᴵ */
    public void mo2244(Object obj, View view, ArrayList<View> arrayList) {
        C0249.m898(obj).addListener(new C0685(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᴵᴵ */
    public Object mo2245(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(C0249.m898(obj));
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᵔ */
    public void mo2247(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        C0249.m898(obj).addListener(new C0686(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ᵢ */
    public void mo2248(Object obj, Rect rect) {
        if (obj != null) {
            C0249.m898(obj).setEpicenterCallback(new C0688(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ⁱ */
    public void mo2249(Object obj, View view) {
        if (view != null) {
            Transition transitionM898 = C0249.m898(obj);
            Rect rect = new Rect();
            m2237(view, rect);
            transitionM898.setEpicenterCallback(new C0684(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ﹳ */
    public void mo2250(Fragment fragment, Object obj, C4222 c4222, Runnable runnable) {
        C0249.m898(obj).addListener(new C0687(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0677
    /* JADX INFO: renamed from: ﾞﾞ */
    public void mo2253(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSetM2011 = C0630.m2011(obj);
        List targets = transitionSetM2011.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0677.m2226(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        mo2231(transitionSetM2011, arrayList);
    }
}
