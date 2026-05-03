package p058;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import p058.InterfaceC2834;

/* JADX INFO: renamed from: ʽˆ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2830 {

    /* JADX INFO: renamed from: ʽˆ.ʼ$ʻ, reason: contains not printable characters */
    static class C2831 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC2834 f8758;

        C2831(InterfaceC2834 interfaceC2834) {
            this.f8758 = interfaceC2834;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8758.mo7562();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f8758.mo7561();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Animator m7559(InterfaceC2834 interfaceC2834, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC2834, (Property<InterfaceC2834, V>) InterfaceC2834.C2837.f8762, (TypeEvaluator) InterfaceC2834.C2836.f8760, (Object[]) new InterfaceC2834.C2839[]{new InterfaceC2834.C2839(f, f2, f3)});
        if (Build.VERSION.SDK_INT < 21) {
            return objectAnimatorOfObject;
        }
        InterfaceC2834.C2839 revealInfo = interfaceC2834.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC2834, (int) f, (int) f2, revealInfo.f8766, f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Animator.AnimatorListener m7560(InterfaceC2834 interfaceC2834) {
        return new C2831(interfaceC2834);
    }
}
