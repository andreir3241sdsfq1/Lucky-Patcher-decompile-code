package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028.C2377;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0833 extends AbstractC0866 {

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static TimeInterpolator f2962;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ArrayList<RecyclerView.AbstractC0781> f2963 = new ArrayList<>();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ArrayList<RecyclerView.AbstractC0781> f2964 = new ArrayList<>();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ArrayList<C0843> f2965 = new ArrayList<>();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ArrayList<C0842> f2966 = new ArrayList<>();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    ArrayList<ArrayList<RecyclerView.AbstractC0781>> f2967 = new ArrayList<>();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    ArrayList<ArrayList<C0843>> f2968 = new ArrayList<>();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    ArrayList<ArrayList<C0842>> f2969 = new ArrayList<>();

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    ArrayList<RecyclerView.AbstractC0781> f2970 = new ArrayList<>();

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    ArrayList<RecyclerView.AbstractC0781> f2971 = new ArrayList<>();

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    ArrayList<RecyclerView.AbstractC0781> f2972 = new ArrayList<>();

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    ArrayList<RecyclerView.AbstractC0781> f2973 = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ʻ, reason: contains not printable characters */
    class RunnableC0834 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2974;

        RunnableC0834(ArrayList arrayList) {
            this.f2974 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (C0843 c0843 : this.f2974) {
                C0833.this.m3242(c0843.f3008, c0843.f3009, c0843.f3010, c0843.f3011, c0843.f3012);
            }
            this.f2974.clear();
            C0833.this.f2968.remove(this.f2974);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ʼ, reason: contains not printable characters */
    class RunnableC0835 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2976;

        RunnableC0835(ArrayList arrayList) {
            this.f2976 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f2976.iterator();
            while (it.hasNext()) {
                C0833.this.m3241((C0842) it.next());
            }
            this.f2976.clear();
            C0833.this.f2969.remove(this.f2976);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ʽ, reason: contains not printable characters */
    class RunnableC0836 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f2978;

        RunnableC0836(ArrayList arrayList) {
            this.f2978 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f2978.iterator();
            while (it.hasNext()) {
                C0833.this.m3243((RecyclerView.AbstractC0781) it.next());
            }
            this.f2978.clear();
            C0833.this.f2967.remove(this.f2978);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ʾ, reason: contains not printable characters */
    class C0837 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ RecyclerView.AbstractC0781 f2980;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewPropertyAnimator f2981;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f2982;

        C0837(RecyclerView.AbstractC0781 abstractC0781, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2980 = abstractC0781;
            this.f2981 = viewPropertyAnimator;
            this.f2982 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2981.setListener(null);
            this.f2982.setAlpha(1.0f);
            C0833.this.m3350(this.f2980);
            C0833.this.f2972.remove(this.f2980);
            C0833.this.m3246();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0833.this.m3360(this.f2980);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ʿ, reason: contains not printable characters */
    class C0838 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ RecyclerView.AbstractC0781 f2984;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2985;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ViewPropertyAnimator f2986;

        C0838(RecyclerView.AbstractC0781 abstractC0781, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f2984 = abstractC0781;
            this.f2985 = view;
            this.f2986 = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2985.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2986.setListener(null);
            C0833.this.m3361(this.f2984);
            C0833.this.f2970.remove(this.f2984);
            C0833.this.m3246();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0833.this.m3362(this.f2984);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ˆ, reason: contains not printable characters */
    class C0839 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ RecyclerView.AbstractC0781 f2988;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f2989;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f2990;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f2991;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ ViewPropertyAnimator f2992;

        C0839(RecyclerView.AbstractC0781 abstractC0781, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.f2988 = abstractC0781;
            this.f2989 = i;
            this.f2990 = view;
            this.f2991 = i2;
            this.f2992 = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f2989 != 0) {
                this.f2990.setTranslationX(0.0f);
            }
            if (this.f2991 != 0) {
                this.f2990.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2992.setListener(null);
            C0833.this.m3348(this.f2988);
            C0833.this.f2971.remove(this.f2988);
            C0833.this.m3246();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0833.this.m3351(this.f2988);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ˈ, reason: contains not printable characters */
    class C0840 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0842 f2994;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewPropertyAnimator f2995;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f2996;

        C0840(C0842 c0842, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2994 = c0842;
            this.f2995 = viewPropertyAnimator;
            this.f2996 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2995.setListener(null);
            this.f2996.setAlpha(1.0f);
            this.f2996.setTranslationX(0.0f);
            this.f2996.setTranslationY(0.0f);
            C0833.this.m3347(this.f2994.f3002, true);
            C0833.this.f2973.remove(this.f2994.f3002);
            C0833.this.m3246();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0833.this.m3349(this.f2994.f3002, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ˉ, reason: contains not printable characters */
    class C0841 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C0842 f2998;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ViewPropertyAnimator f2999;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ View f3000;

        C0841(C0842 c0842, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2998 = c0842;
            this.f2999 = viewPropertyAnimator;
            this.f3000 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2999.setListener(null);
            this.f3000.setAlpha(1.0f);
            this.f3000.setTranslationX(0.0f);
            this.f3000.setTranslationY(0.0f);
            C0833.this.m3347(this.f2998.f3003, false);
            C0833.this.f2973.remove(this.f2998.f3003);
            C0833.this.m3246();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0833.this.m3349(this.f2998.f3003, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ˋ, reason: contains not printable characters */
    private static class C0843 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public RecyclerView.AbstractC0781 f3008;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f3009;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f3010;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f3011;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f3012;

        C0843(RecyclerView.AbstractC0781 abstractC0781, int i, int i2, int i3, int i4) {
            this.f3008 = abstractC0781;
            this.f3009 = i;
            this.f3010 = i2;
            this.f3011 = i3;
            this.f3012 = i4;
        }
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private boolean m3236(C0842 c0842, RecyclerView.AbstractC0781 abstractC0781) {
        boolean z = false;
        if (c0842.f3003 == abstractC0781) {
            c0842.f3003 = null;
        } else {
            if (c0842.f3002 != abstractC0781) {
                return false;
            }
            c0842.f3002 = null;
            z = true;
        }
        abstractC0781.f2779.setAlpha(1.0f);
        abstractC0781.f2779.setTranslationX(0.0f);
        abstractC0781.f2779.setTranslationY(0.0f);
        m3347(abstractC0781, z);
        return true;
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private void m3237(RecyclerView.AbstractC0781 abstractC0781) {
        if (f2962 == null) {
            f2962 = new ValueAnimator().getInterpolator();
        }
        abstractC0781.f2779.animate().setInterpolator(f2962);
        mo2849(abstractC0781);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private void m3238(List<C0842> list, RecyclerView.AbstractC0781 abstractC0781) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0842 c0842 = list.get(size);
            if (m3236(c0842, abstractC0781) && c0842.f3002 == null && c0842.f3003 == null) {
                list.remove(c0842);
            }
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private void m3239(RecyclerView.AbstractC0781 abstractC0781) {
        View view = abstractC0781.f2779;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2972.add(abstractC0781);
        viewPropertyAnimatorAnimate.setDuration(m2854()).alpha(0.0f).setListener(new C0837(abstractC0781, viewPropertyAnimatorAnimate, view)).start();
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m3240(C0842 c0842) {
        RecyclerView.AbstractC0781 abstractC0781 = c0842.f3002;
        if (abstractC0781 != null) {
            m3236(c0842, abstractC0781);
        }
        RecyclerView.AbstractC0781 abstractC07812 = c0842.f3003;
        if (abstractC07812 != null) {
            m3236(c0842, abstractC07812);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ˈ */
    public boolean mo2846(RecyclerView.AbstractC0781 abstractC0781, List<Object> list) {
        return !list.isEmpty() || super.mo2846(abstractC0781, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ˋ */
    public void mo2849(RecyclerView.AbstractC0781 abstractC0781) {
        View view = abstractC0781.f2779;
        view.animate().cancel();
        int size = this.f2965.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f2965.get(size).f3008 == abstractC0781) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m3348(abstractC0781);
                this.f2965.remove(size);
            }
        }
        m3238(this.f2966, abstractC0781);
        if (this.f2963.remove(abstractC0781)) {
            view.setAlpha(1.0f);
            m3350(abstractC0781);
        }
        if (this.f2964.remove(abstractC0781)) {
            view.setAlpha(1.0f);
            m3361(abstractC0781);
        }
        for (int size2 = this.f2969.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0842> arrayList = this.f2969.get(size2);
            m3238(arrayList, abstractC0781);
            if (arrayList.isEmpty()) {
                this.f2969.remove(size2);
            }
        }
        for (int size3 = this.f2968.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0843> arrayList2 = this.f2968.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f3008 == abstractC0781) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m3348(abstractC0781);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f2968.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f2967.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0781> arrayList3 = this.f2967.get(size5);
            if (arrayList3.remove(abstractC0781)) {
                view.setAlpha(1.0f);
                m3361(abstractC0781);
                if (arrayList3.isEmpty()) {
                    this.f2967.remove(size5);
                }
            }
        }
        this.f2972.remove(abstractC0781);
        this.f2970.remove(abstractC0781);
        this.f2973.remove(abstractC0781);
        this.f2971.remove(abstractC0781);
        m3246();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ˎ */
    public void mo2850() {
        int size = this.f2965.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0843 c0843 = this.f2965.get(size);
            View view = c0843.f3008.f2779;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m3348(c0843.f3008);
            this.f2965.remove(size);
        }
        for (int size2 = this.f2963.size() - 1; size2 >= 0; size2--) {
            m3350(this.f2963.get(size2));
            this.f2963.remove(size2);
        }
        int size3 = this.f2964.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0781 abstractC0781 = this.f2964.get(size3);
            abstractC0781.f2779.setAlpha(1.0f);
            m3361(abstractC0781);
            this.f2964.remove(size3);
        }
        for (int size4 = this.f2966.size() - 1; size4 >= 0; size4--) {
            m3240(this.f2966.get(size4));
        }
        this.f2966.clear();
        if (mo2855()) {
            for (int size5 = this.f2968.size() - 1; size5 >= 0; size5--) {
                ArrayList<C0843> arrayList = this.f2968.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C0843 c08432 = arrayList.get(size6);
                    View view2 = c08432.f3008.f2779;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m3348(c08432.f3008);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f2968.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f2967.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0781> arrayList2 = this.f2967.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0781 abstractC07812 = arrayList2.get(size8);
                    abstractC07812.f2779.setAlpha(1.0f);
                    m3361(abstractC07812);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f2967.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f2969.size() - 1; size9 >= 0; size9--) {
                ArrayList<C0842> arrayList3 = this.f2969.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m3240(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f2969.remove(arrayList3);
                    }
                }
            }
            m3244(this.f2972);
            m3244(this.f2971);
            m3244(this.f2970);
            m3244(this.f2973);
            m2848();
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    void m3241(C0842 c0842) {
        RecyclerView.AbstractC0781 abstractC0781 = c0842.f3002;
        View view = abstractC0781 == null ? null : abstractC0781.f2779;
        RecyclerView.AbstractC0781 abstractC07812 = c0842.f3003;
        View view2 = abstractC07812 != null ? abstractC07812.f2779 : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m2852());
            this.f2973.add(c0842.f3002);
            duration.translationX(c0842.f3006 - c0842.f3004);
            duration.translationY(c0842.f3007 - c0842.f3005);
            duration.alpha(0.0f).setListener(new C0840(c0842, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f2973.add(c0842.f3003);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m2852()).alpha(1.0f).setListener(new C0841(c0842, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ٴ */
    public boolean mo2855() {
        return (this.f2964.isEmpty() && this.f2966.isEmpty() && this.f2965.isEmpty() && this.f2963.isEmpty() && this.f2971.isEmpty() && this.f2972.isEmpty() && this.f2970.isEmpty() && this.f2973.isEmpty() && this.f2968.isEmpty() && this.f2967.isEmpty() && this.f2969.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    void m3242(RecyclerView.AbstractC0781 abstractC0781, int i, int i2, int i3, int i4) {
        View view = abstractC0781.f2779;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2971.add(abstractC0781);
        viewPropertyAnimatorAnimate.setDuration(m2853()).setListener(new C0839(abstractC0781, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    void m3243(RecyclerView.AbstractC0781 abstractC0781) {
        View view = abstractC0781.f2779;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2970.add(abstractC0781);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m2851()).setListener(new C0838(abstractC0781, view, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ᵢ */
    public void mo2860() {
        boolean z = !this.f2963.isEmpty();
        boolean z2 = !this.f2965.isEmpty();
        boolean z3 = !this.f2966.isEmpty();
        boolean z4 = !this.f2964.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0781> it = this.f2963.iterator();
            while (it.hasNext()) {
                m3239(it.next());
            }
            this.f2963.clear();
            if (z2) {
                ArrayList<C0843> arrayList = new ArrayList<>();
                arrayList.addAll(this.f2965);
                this.f2968.add(arrayList);
                this.f2965.clear();
                RunnableC0834 runnableC0834 = new RunnableC0834(arrayList);
                if (z) {
                    C2377.m6308(arrayList.get(0).f3008.f2779, runnableC0834, m2854());
                } else {
                    runnableC0834.run();
                }
            }
            if (z3) {
                ArrayList<C0842> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f2966);
                this.f2969.add(arrayList2);
                this.f2966.clear();
                RunnableC0835 runnableC0835 = new RunnableC0835(arrayList2);
                if (z) {
                    C2377.m6308(arrayList2.get(0).f3002.f2779, runnableC0835, m2854());
                } else {
                    runnableC0835.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.AbstractC0781> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f2964);
                this.f2967.add(arrayList3);
                this.f2964.clear();
                RunnableC0836 runnableC0836 = new RunnableC0836(arrayList3);
                if (z || z2 || z3) {
                    C2377.m6308(arrayList3.get(0).f2779, runnableC0836, (z ? m2854() : 0L) + Math.max(z2 ? m2853() : 0L, z3 ? m2852() : 0L));
                } else {
                    runnableC0836.run();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    void m3244(List<RecyclerView.AbstractC0781> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f2779.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0866
    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public boolean mo3245(RecyclerView.AbstractC0781 abstractC0781) {
        m3237(abstractC0781);
        abstractC0781.f2779.setAlpha(0.0f);
        this.f2964.add(abstractC0781);
        return true;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    void m3246() {
        if (mo2855()) {
            return;
        }
        m2848();
    }

    @Override // androidx.recyclerview.widget.AbstractC0866
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public boolean mo3247(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0781 abstractC07812, int i, int i2, int i3, int i4) {
        if (abstractC0781 == abstractC07812) {
            return mo3248(abstractC0781, i, i2, i3, i4);
        }
        float translationX = abstractC0781.f2779.getTranslationX();
        float translationY = abstractC0781.f2779.getTranslationY();
        float alpha = abstractC0781.f2779.getAlpha();
        m3237(abstractC0781);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        abstractC0781.f2779.setTranslationX(translationX);
        abstractC0781.f2779.setTranslationY(translationY);
        abstractC0781.f2779.setAlpha(alpha);
        if (abstractC07812 != null) {
            m3237(abstractC07812);
            abstractC07812.f2779.setTranslationX(-i5);
            abstractC07812.f2779.setTranslationY(-i6);
            abstractC07812.f2779.setAlpha(0.0f);
        }
        this.f2966.add(new C0842(abstractC0781, abstractC07812, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0866
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public boolean mo3248(RecyclerView.AbstractC0781 abstractC0781, int i, int i2, int i3, int i4) {
        View view = abstractC0781.f2779;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC0781.f2779.getTranslationY());
        m3237(abstractC0781);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m3348(abstractC0781);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f2965.add(new C0843(abstractC0781, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0866
    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public boolean mo3249(RecyclerView.AbstractC0781 abstractC0781) {
        m3237(abstractC0781);
        this.f2963.add(abstractC0781);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʽ$ˊ, reason: contains not printable characters */
    private static class C0842 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public RecyclerView.AbstractC0781 f3002;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public RecyclerView.AbstractC0781 f3003;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f3004;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f3005;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f3006;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int f3007;

        private C0842(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0781 abstractC07812) {
            this.f3002 = abstractC0781;
            this.f3003 = abstractC07812;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3002 + ", newHolder=" + this.f3003 + ", fromX=" + this.f3004 + ", fromY=" + this.f3005 + ", toX=" + this.f3006 + ", toY=" + this.f3007 + '}';
        }

        C0842(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0781 abstractC07812, int i, int i2, int i3, int i4) {
            this(abstractC0781, abstractC07812);
            this.f3004 = i;
            this.f3005 = i2;
            this.f3006 = i3;
            this.f3007 = i4;
        }
    }
}
