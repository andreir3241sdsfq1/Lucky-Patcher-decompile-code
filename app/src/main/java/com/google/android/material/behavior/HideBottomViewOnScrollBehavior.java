package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p054.C2806;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0407<V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f3381;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3382;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3383;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private ViewPropertyAnimator f3384;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$ʻ, reason: contains not printable characters */
    class C0986 extends AnimatorListenerAdapter {
        C0986() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f3384 = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f3381 = 0;
        this.f3382 = 2;
        this.f3383 = 0;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m3694(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f3384 = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new C0986());
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m3695(V v, int i) {
        this.f3383 = i;
        if (this.f3382 == 1) {
            v.setTranslationY(this.f3381 + i);
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m3696(V v) {
        if (this.f3382 == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f3384;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f3382 = 2;
        m3694(v, 0, 225L, C2806.f8729);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ˏ */
    public boolean mo1336(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f3381 = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return super.mo1336(coordinatorLayout, v, i);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m3697(V v) {
        if (this.f3382 == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f3384;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f3382 = 1;
        m3694(v, this.f3381 + this.f3383, 175L, C2806.f8728);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ᐧᐧ */
    public boolean mo1342(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ᵔ */
    public void mo1346(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            m3697(v);
        } else if (i2 < 0) {
            m3696(v);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3381 = 0;
        this.f3382 = 2;
        this.f3383 = 0;
    }
}
