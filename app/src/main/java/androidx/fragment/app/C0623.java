package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.fragment.app.C0706;
import p028.ViewTreeObserverOnPreDrawListenerC2494;
import p112.C4113;
import p126.C4222;

/* JADX INFO: renamed from: androidx.fragment.app.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0623 {

    /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʻ, reason: contains not printable characters */
    class C0624 implements C4222.InterfaceC4223 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2269;

        C0624(Fragment fragment) {
            this.f2269 = fragment;
        }

        @Override // p126.C4222.InterfaceC4223
        /* JADX INFO: renamed from: ʻ */
        public void mo1971() {
            if (this.f2269.m1901() != null) {
                View viewM1901 = this.f2269.m1901();
                this.f2269.m1873(null);
                viewM1901.clearAnimation();
            }
            this.f2269.m1875(null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʼ, reason: contains not printable characters */
    class AnimationAnimationListenerC0625 implements Animation.AnimationListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2270;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2271;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C0706.InterfaceC0713 f2272;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C4222 f2273;

        /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC0626 implements Runnable {
            RunnableC0626() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AnimationAnimationListenerC0625.this.f2271.m1901() != null) {
                    AnimationAnimationListenerC0625.this.f2271.m1873(null);
                    AnimationAnimationListenerC0625 animationAnimationListenerC0625 = AnimationAnimationListenerC0625.this;
                    animationAnimationListenerC0625.f2272.mo2195(animationAnimationListenerC0625.f2271, animationAnimationListenerC0625.f2273);
                }
            }
        }

        AnimationAnimationListenerC0625(ViewGroup viewGroup, Fragment fragment, C0706.InterfaceC0713 interfaceC0713, C4222 c4222) {
            this.f2270 = viewGroup;
            this.f2271 = fragment;
            this.f2272 = interfaceC0713;
            this.f2273 = c4222;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2270.post(new RunnableC0626());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʽ, reason: contains not printable characters */
    class C0627 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ViewGroup f2275;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f2276;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Fragment f2277;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C0706.InterfaceC0713 f2278;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ C4222 f2279;

        C0627(ViewGroup viewGroup, View view, Fragment fragment, C0706.InterfaceC0713 interfaceC0713, C4222 c4222) {
            this.f2275 = viewGroup;
            this.f2276 = view;
            this.f2277 = fragment;
            this.f2278 = interfaceC0713;
            this.f2279 = c4222;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2275.endViewTransition(this.f2276);
            Animator animatorM1903 = this.f2277.m1903();
            this.f2277.m1875(null);
            if (animatorM1903 == null || this.f2275.indexOfChild(this.f2276) >= 0) {
                return;
            }
            this.f2278.mo2195(this.f2277, this.f2279);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m2007(Fragment fragment, C0628 c0628, C0706.InterfaceC0713 interfaceC0713) {
        View view = fragment.f2114;
        ViewGroup viewGroup = fragment.f2132;
        viewGroup.startViewTransition(view);
        C4222 c4222 = new C4222();
        c4222.m9501(new C0624(fragment));
        interfaceC0713.mo2194(fragment, c4222);
        if (c0628.f2280 != null) {
            RunnableC0629 runnableC0629 = new RunnableC0629(c0628.f2280, viewGroup, view);
            fragment.m1873(fragment.f2114);
            runnableC0629.setAnimationListener(new AnimationAnimationListenerC0625(viewGroup, fragment, interfaceC0713, c4222));
            fragment.f2114.startAnimation(runnableC0629);
            return;
        }
        Animator animator = c0628.f2281;
        fragment.m1875(animator);
        animator.addListener(new C0627(viewGroup, view, fragment, interfaceC0713, c4222));
        animator.setTarget(fragment.f2114);
        animator.start();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m2008(Fragment fragment, boolean z, boolean z2) {
        return z2 ? z ? fragment.m1918() : fragment.m1801() : z ? fragment.m1910() : fragment.m1915();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f A[Catch: RuntimeException -> 0x0075, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0075, blocks: (B:32:0x0069, B:34:0x006f), top: B:45:0x0069 }] */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.fragment.app.C0623.C0628 m2009(android.content.Context r4, androidx.fragment.app.Fragment r5, boolean r6, boolean r7) {
        /*
            int r0 = r5.m1928()
            int r7 = m2008(r5, r6, r7)
            r1 = 0
            r5.m1874(r1, r1, r1, r1)
            android.view.ViewGroup r1 = r5.f2132
            r2 = 0
            if (r1 == 0) goto L1e
            int r3 = p112.C4114.f11074
            java.lang.Object r1 = r1.getTag(r3)
            if (r1 == 0) goto L1e
            android.view.ViewGroup r1 = r5.f2132
            r1.setTag(r3, r2)
        L1e:
            android.view.ViewGroup r1 = r5.f2132
            if (r1 == 0) goto L29
            android.animation.LayoutTransition r1 = r1.getLayoutTransition()
            if (r1 == 0) goto L29
            return r2
        L29:
            android.view.animation.Animation r1 = r5.m1813(r0, r6, r7)
            if (r1 == 0) goto L35
            androidx.fragment.app.ˆ$ʾ r4 = new androidx.fragment.app.ˆ$ʾ
            r4.<init>(r1)
            return r4
        L35:
            android.animation.Animator r5 = r5.m1814(r0, r6, r7)
            if (r5 == 0) goto L41
            androidx.fragment.app.ˆ$ʾ r4 = new androidx.fragment.app.ˆ$ʾ
            r4.<init>(r5)
            return r4
        L41:
            if (r7 != 0) goto L49
            if (r0 == 0) goto L49
            int r7 = m2010(r0, r6)
        L49:
            if (r7 == 0) goto L85
            android.content.res.Resources r5 = r4.getResources()
            java.lang.String r5 = r5.getResourceTypeName(r7)
            java.lang.String r6 = "anim"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L69
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r4, r7)     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            if (r6 == 0) goto L85
            androidx.fragment.app.ˆ$ʾ r0 = new androidx.fragment.app.ˆ$ʾ     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            r0.<init>(r6)     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            return r0
        L67:
            r4 = move-exception
            throw r4
        L69:
            android.animation.Animator r6 = android.animation.AnimatorInflater.loadAnimator(r4, r7)     // Catch: java.lang.RuntimeException -> L75
            if (r6 == 0) goto L85
            androidx.fragment.app.ˆ$ʾ r0 = new androidx.fragment.app.ˆ$ʾ     // Catch: java.lang.RuntimeException -> L75
            r0.<init>(r6)     // Catch: java.lang.RuntimeException -> L75
            return r0
        L75:
            r6 = move-exception
            if (r5 != 0) goto L84
            android.view.animation.Animation r4 = android.view.animation.AnimationUtils.loadAnimation(r4, r7)
            if (r4 == 0) goto L85
            androidx.fragment.app.ˆ$ʾ r5 = new androidx.fragment.app.ˆ$ʾ
            r5.<init>(r4)
            return r5
        L84:
            throw r6
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0623.m2009(android.content.Context, androidx.fragment.app.Fragment, boolean, boolean):androidx.fragment.app.ˆ$ʾ");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int m2010(int i, boolean z) {
        if (i == 4097) {
            return z ? C4113.f11070 : C4113.f11071;
        }
        if (i == 4099) {
            return z ? C4113.f11068 : C4113.f11069;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? C4113.f11066 : C4113.f11067;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʾ, reason: contains not printable characters */
    static class C0628 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public final Animation f2280;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public final Animator f2281;

        C0628(Animation animation) {
            this.f2280 = animation;
            this.f2281 = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        C0628(Animator animator) {
            this.f2280 = null;
            this.f2281 = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ˆ$ʿ, reason: contains not printable characters */
    static class RunnableC0629 extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final ViewGroup f2282;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final View f2283;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f2284;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f2285;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f2286;

        RunnableC0629(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f2286 = true;
            this.f2282 = viewGroup;
            this.f2283 = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f2286 = true;
            if (this.f2284) {
                return !this.f2285;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f2284 = true;
                ViewTreeObserverOnPreDrawListenerC2494.m6596(this.f2282, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2284 || !this.f2286) {
                this.f2282.endViewTransition(this.f2283);
                this.f2285 = true;
            } else {
                this.f2286 = false;
                this.f2282.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f2286 = true;
            if (this.f2284) {
                return !this.f2285;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f2284 = true;
                ViewTreeObserverOnPreDrawListenerC2494.m6596(this.f2282, this);
            }
            return true;
        }
    }
}
