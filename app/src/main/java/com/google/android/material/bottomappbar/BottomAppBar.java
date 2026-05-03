package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C1172;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p028.C2377;
import p053.C2798;
import p053.C2804;
import p071.C2872;
import p071.C2876;
import p104.AbstractC4043;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC0406 {

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private static final int f3402 = C2804.f8326;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private ArrayList<InterfaceC0998> f3403;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private int f3404;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private boolean f3405;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private boolean f3406;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private Behavior f3407;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private int f3408;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private int f3409;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private int f3410;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    AnimatorListenerAdapter f3411;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private final C2872 f3412;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private boolean f3413;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private Animator f3414;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private final int f3415;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private Animator f3416;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private int f3417;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private int f3418;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private int f3419;

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʻ, reason: contains not printable characters */
    class C0991 extends AnimatorListenerAdapter {
        C0991() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m3720();
            BottomAppBar.this.f3414 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m3721();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʼ, reason: contains not printable characters */
    class C0992 extends FloatingActionButton.AbstractC1106 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f3426;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʼ$ʻ, reason: contains not printable characters */
        class C0993 extends FloatingActionButton.AbstractC1106 {
            C0993() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC1106
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            public void mo3752(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m3720();
            }
        }

        C0992(int i) {
            this.f3426 = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC1106
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo3751(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m3724(this.f3426));
            floatingActionButton.m4314(new C0993());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʽ, reason: contains not printable characters */
    class C0994 extends AnimatorListenerAdapter {
        C0994() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m3720();
            BottomAppBar.this.f3405 = false;
            BottomAppBar.this.f3416 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m3721();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʾ, reason: contains not printable characters */
    class C0995 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean f3430;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ActionMenuView f3431;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f3432;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f3433;

        C0995(ActionMenuView actionMenuView, int i, boolean z) {
            this.f3431 = actionMenuView;
            this.f3432 = i;
            this.f3433 = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3430 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3430) {
                return;
            }
            boolean z = BottomAppBar.this.f3404 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m3743(bottomAppBar.f3404);
            BottomAppBar.this.m3731(this.f3431, this.f3432, this.f3433, z);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ʿ, reason: contains not printable characters */
    class RunnableC0996 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ActionMenuView f3435;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f3436;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f3437;

        RunnableC0996(ActionMenuView actionMenuView, int i, boolean z) {
            this.f3435 = actionMenuView;
            this.f3436 = i;
            this.f3437 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3435.setTranslationX(BottomAppBar.this.m3742(r0, this.f3436, this.f3437));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ˆ, reason: contains not printable characters */
    class C0997 extends AnimatorListenerAdapter {
        C0997() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f3411.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonM3722 = BottomAppBar.this.m3722();
            if (floatingActionButtonM3722 != null) {
                floatingActionButtonM3722.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ˈ, reason: contains not printable characters */
    interface InterfaceC0998 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3753(BottomAppBar bottomAppBar);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m3754(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ˉ, reason: contains not printable characters */
    static class C0999 extends AbstractC4043 {
        public static final Parcelable.Creator<C0999> CREATOR = new C1000();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f3440;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f3441;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$ˉ$ʻ, reason: contains not printable characters */
        static class C1000 implements Parcelable.ClassLoaderCreator<C0999> {
            C1000() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0999 createFromParcel(Parcel parcel) {
                return new C0999(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0999 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0999(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C0999[] newArray(int i) {
                return new C0999[i];
            }
        }

        public C0999(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3440);
            parcel.writeInt(this.f3441 ? 1 : 0);
        }

        public C0999(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3440 = parcel.readInt();
            this.f3441 = parcel.readInt() != 0;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f3408;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m3724(this.f3417);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().m3759();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f3410;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f3409;
    }

    private C1001 getTopEdgeTreatment() {
        return (C1001) this.f3412.m7654().m7711();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public void m3716(FloatingActionButton floatingActionButton) {
        floatingActionButton.m4305(this.f3411);
        floatingActionButton.m4306(new C0997());
        floatingActionButton.m4307(null);
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private void m3717() {
        Animator animator = this.f3416;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f3414;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m3718(int i, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m3722(), "translationX", m3724(i));
        objectAnimatorOfFloat.setDuration(300L);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m3719(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - m3742(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.addListener(new C0995(actionMenuView, i, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    public void m3720() {
        ArrayList<InterfaceC0998> arrayList;
        int i = this.f3419 - 1;
        this.f3419 = i;
        if (i != 0 || (arrayList = this.f3403) == null) {
            return;
        }
        Iterator<InterfaceC0998> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m3753(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public void m3721() {
        ArrayList<InterfaceC0998> arrayList;
        int i = this.f3419;
        this.f3419 = i + 1;
        if (i != 0 || (arrayList = this.f3403) == null) {
            return;
        }
        Iterator<InterfaceC0998> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m3754(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    public FloatingActionButton m3722() {
        View viewM3723 = m3723();
        if (viewM3723 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM3723;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    public View m3723() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m1318(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    public float m3724(int i) {
        boolean zM4567 = C1172.m4567(this);
        if (i == 1) {
            return ((getMeasuredWidth() / 2) - (this.f3415 + (zM4567 ? this.f3410 : this.f3409))) * (zM4567 ? -1 : 1);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    private boolean m3725() {
        FloatingActionButton floatingActionButtonM3722 = m3722();
        return floatingActionButtonM3722 != null && floatingActionButtonM3722.m4313();
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private void m3726(int i, boolean z) {
        if (!C2377.m6375(this)) {
            this.f3405 = false;
            m3743(this.f3404);
            return;
        }
        Animator animator = this.f3416;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m3725()) {
            i = 0;
            z = false;
        }
        m3719(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f3416 = animatorSet;
        animatorSet.addListener(new C0994());
        this.f3416.start();
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private void m3727(int i) {
        if (this.f3417 == i || !C2377.m6375(this)) {
            return;
        }
        Animator animator = this.f3414;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f3418 == 1) {
            m3718(i, arrayList);
        } else {
            m3741(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f3414 = animatorSet;
        animatorSet.addListener(new C0991());
        this.f3414.start();
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    private void m3728() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f3416 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m3725()) {
            m3730(actionMenuView, this.f3417, this.f3406);
        } else {
            m3730(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    public void m3729() {
        getTopEdgeTreatment().m3769(getFabTranslationX());
        View viewM3723 = m3723();
        this.f3412.m7684((this.f3406 && m3725()) ? 1.0f : 0.0f);
        if (viewM3723 != null) {
            viewM3723.setTranslationY(getFabTranslationY());
            viewM3723.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private void m3730(ActionMenuView actionMenuView, int i, boolean z) {
        m3731(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    public void m3731(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        RunnableC0996 runnableC0996 = new RunnableC0996(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(runnableC0996);
        } else {
            runnableC0996.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f3412.m7662();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m3759();
    }

    public int getFabAlignmentMode() {
        return this.f3417;
    }

    public int getFabAnimationMode() {
        return this.f3418;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m3761();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m3762();
    }

    public boolean getHideOnScroll() {
        return this.f3413;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2876.m7695(this, this.f3412);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m3717();
            m3729();
        }
        m3728();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0999)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0999 c0999 = (C0999) parcelable;
        super.onRestoreInstanceState(c0999.m8868());
        this.f3417 = c0999.f3440;
        this.f3406 = c0999.f3441;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        C0999 c0999 = new C0999(super.onSaveInstanceState());
        c0999.f3440 = this.f3417;
        c0999.f3441 = this.f3406;
        return c0999;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C4470.m10026(this.f3412, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m3764(f);
            this.f3412.invalidateSelf();
            m3729();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.f3412.m7682(f);
        getBehavior().m3695(this, this.f3412.m7675() - this.f3412.m7674());
    }

    public void setFabAlignmentMode(int i) {
        m3744(i, 0);
    }

    public void setFabAnimationMode(int i) {
        this.f3418 = i;
    }

    void setFabCornerSize(float f) {
        if (f != getTopEdgeTreatment().m3760()) {
            getTopEdgeTreatment().m3765(f);
            this.f3412.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().m3766(f);
            this.f3412.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m3767(f);
            this.f3412.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f3413 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    protected void m3741(int i, List<Animator> list) {
        FloatingActionButton floatingActionButtonM3722 = m3722();
        if (floatingActionButtonM3722 == null || floatingActionButtonM3722.m4312()) {
            return;
        }
        m3721();
        floatingActionButtonM3722.m4310(new C0992(i));
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    protected int m3742(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean zM4567 = C1172.m4567(this);
        int measuredWidth = zM4567 ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0179) && (((Toolbar.C0179) childAt.getLayoutParams()).f178 & 8388615) == 8388611) {
                measuredWidth = zM4567 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zM4567 ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zM4567 ? this.f3409 : -this.f3410));
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    public void m3743(int i) {
        if (i != 0) {
            this.f3404 = 0;
            getMenu().clear();
            m683(i);
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    public void m3744(int i, int i2) {
        this.f3404 = i2;
        this.f3405 = true;
        m3726(i, this.f3406);
        m3727(i);
        this.f3417 = i;
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    boolean m3745(int i) {
        float f = i;
        if (f == getTopEdgeTreatment().m3763()) {
            return false;
        }
        getTopEdgeTreatment().m3768(f);
        this.f3412.invalidateSelf();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0406
    public Behavior getBehavior() {
        if (this.f3407 == null) {
            this.f3407 = new Behavior();
        }
        return this.f3407;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private final Rect f3420;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private WeakReference<BottomAppBar> f3421;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private int f3422;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private final View.OnLayoutChangeListener f3423;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$ʻ, reason: contains not printable characters */
        class ViewOnLayoutChangeListenerC0990 implements View.OnLayoutChangeListener {
            ViewOnLayoutChangeListenerC0990() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f3421.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.m4309(Behavior.this.f3420);
                int iHeight = Behavior.this.f3420.height();
                bottomAppBar.m3745(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m7713().mo7622(new RectF(Behavior.this.f3420)));
                CoordinatorLayout.C0410 c0410 = (CoordinatorLayout.C0410) view.getLayoutParams();
                if (Behavior.this.f3422 == 0) {
                    ((ViewGroup.MarginLayoutParams) c0410).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C2798.f8229) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) c0410).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0410).rightMargin = bottomAppBar.getRightInset();
                    if (C1172.m4567(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) c0410).leftMargin += bottomAppBar.f3415;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0410).rightMargin += bottomAppBar.f3415;
                    }
                }
            }
        }

        public Behavior() {
            this.f3423 = new ViewOnLayoutChangeListenerC0990();
            this.f3420 = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1336(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f3421 = new WeakReference<>(bottomAppBar);
            View viewM3723 = bottomAppBar.m3723();
            if (viewM3723 != null && !C2377.m6375(viewM3723)) {
                CoordinatorLayout.C0410 c0410 = (CoordinatorLayout.C0410) viewM3723.getLayoutParams();
                c0410.f1822 = 49;
                this.f3422 = ((ViewGroup.MarginLayoutParams) c0410).bottomMargin;
                if (viewM3723 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM3723;
                    floatingActionButton.addOnLayoutChangeListener(this.f3423);
                    bottomAppBar.m3716(floatingActionButton);
                }
                bottomAppBar.m3729();
            }
            coordinatorLayout.m1305(bottomAppBar, i);
            return super.mo1336(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1342(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo1342(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3423 = new ViewOnLayoutChangeListenerC0990();
            this.f3420 = new Rect();
        }
    }
}
