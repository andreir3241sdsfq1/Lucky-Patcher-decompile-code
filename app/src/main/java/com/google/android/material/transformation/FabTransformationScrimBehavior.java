package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p054.C2807;
import p054.C2814;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C2814 f4396;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C2814 f4397;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$ʻ, reason: contains not printable characters */
    class C1281 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f4398;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f4399;

        C1281(boolean z, View view) {
            this.f4398 = z;
            this.f4399 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4398) {
                return;
            }
            this.f4399.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f4398) {
                this.f4399.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f4396 = new C2814(75L, 150L);
        this.f4397 = new C2814(0L, 150L);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private void m4880(View view, boolean z, boolean z2, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        C2814 c2814 = z ? this.f4396 : this.f4397;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c2814.m7535(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʽʽ */
    public boolean mo1327(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo1327(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
    /* JADX INFO: renamed from: ʿ */
    public boolean mo1329(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: ˉˉ */
    protected AnimatorSet mo4857(View view, View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        m4880(view2, z, z2, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C2807.m7515(animatorSet, arrayList);
        animatorSet.addListener(new C1281(z, view2));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4396 = new C2814(75L, 150L);
        this.f4397 = new C2814(0L, 150L);
    }
}
