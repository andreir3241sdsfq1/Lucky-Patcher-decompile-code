package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.material.internal.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1159 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ArrayList<C1161> f4043 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C1161 f4044 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ValueAnimator f4045 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Animator.AnimatorListener f4046 = new C1160();

    /* JADX INFO: renamed from: com.google.android.material.internal.ˑ$ʻ, reason: contains not printable characters */
    class C1160 extends AnimatorListenerAdapter {
        C1160() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1159 c1159 = C1159.this;
            if (c1159.f4045 == animator) {
                c1159.f4045 = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ˑ$ʼ, reason: contains not printable characters */
    static class C1161 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final int[] f4048;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final ValueAnimator f4049;

        C1161(int[] iArr, ValueAnimator valueAnimator) {
            this.f4048 = iArr;
            this.f4049 = valueAnimator;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m4525() {
        ValueAnimator valueAnimator = this.f4045;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f4045 = null;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m4526(C1161 c1161) {
        ValueAnimator valueAnimator = c1161.f4049;
        this.f4045 = valueAnimator;
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m4527(int[] iArr, ValueAnimator valueAnimator) {
        C1161 c1161 = new C1161(iArr, valueAnimator);
        valueAnimator.addListener(this.f4046);
        this.f4043.add(c1161);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m4528() {
        ValueAnimator valueAnimator = this.f4045;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f4045 = null;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m4529(int[] iArr) {
        C1161 c1161;
        int size = this.f4043.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c1161 = null;
                break;
            }
            c1161 = this.f4043.get(i);
            if (StateSet.stateSetMatches(c1161.f4048, iArr)) {
                break;
            } else {
                i++;
            }
        }
        C1161 c11612 = this.f4044;
        if (c1161 == c11612) {
            return;
        }
        if (c11612 != null) {
            m4525();
        }
        this.f4044 = c1161;
        if (c1161 != null) {
            m4526(c1161);
        }
    }
}
