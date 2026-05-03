package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private AnimatorSet f4375;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$ʻ, reason: contains not printable characters */
    class C1275 extends AnimatorListenerAdapter {
        C1275() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.f4375 = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    protected abstract AnimatorSet mo4857(View view, View view2, boolean z, boolean z2);

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: ــ */
    protected boolean mo4855(View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = this.f4375;
        boolean z3 = animatorSet != null;
        if (z3) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo4857 = mo4857(view, view2, z, z3);
        this.f4375 = animatorSetMo4857;
        animatorSetMo4857.addListener(new C1275());
        this.f4375.start();
        if (!z2) {
            this.f4375.end();
        }
        return true;
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
