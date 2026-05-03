package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.List;
import p028.C2377;
import p028.C2426;
import p028.InterfaceC2513;
import p053.C2796;
import p053.C2798;
import p053.C2801;
import p053.C2804;
import p053.C2805;
import p054.C2806;
import p071.C2872;
import p071.C2876;
import p078.C2966;
import p102.C3968;
import p102.InterfaceC3984;
import p104.AbstractC4043;
import p139.C4470;
import p142.C4491;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC0406 {

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static final int f3309 = C2804.f8319;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3310;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3311;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f3312;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f3313;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3314;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3315;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C2426 f3316;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private List<InterfaceC0976> f3317;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f3318;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f3319;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f3320;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f3321;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f3322;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private WeakReference<View> f3323;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private ValueAnimator f3324;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int[] f3325;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Drawable f3326;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻˋ */
        public /* bridge */ /* synthetic */ boolean mo1336(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo1336(coordinatorLayout, appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻˎ */
        public /* bridge */ /* synthetic */ boolean mo1337(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo1337(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻˏ */
        public /* bridge */ /* synthetic */ void mo1341(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo1341(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻˑ */
        public /* bridge */ /* synthetic */ void mo1346(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.mo1346(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻי */
        public /* bridge */ /* synthetic */ void mo1350(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo1350(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻـ */
        public /* bridge */ /* synthetic */ Parcelable mo1351(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo1351(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻٴ */
        public /* bridge */ /* synthetic */ boolean mo1342(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo1342(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ʻᐧ */
        public /* bridge */ /* synthetic */ void mo1324(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo1324(coordinatorLayout, appBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.C0981
        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        public /* bridge */ /* synthetic */ int mo3656() {
            return super.mo3656();
        }

        @Override // com.google.android.material.appbar.C0981
        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        public /* bridge */ /* synthetic */ boolean mo3657(int i) {
            return super.mo3657(i);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC0980 {
        public ScrollingViewBehavior() {
        }

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        private static int m3658(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0407 abstractC0407M1361 = ((CoordinatorLayout.C0410) appBarLayout.getLayoutParams()).m1361();
            if (abstractC0407M1361 instanceof BaseBehavior) {
                return ((BaseBehavior) abstractC0407M1361).mo3646();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        private void m3659(View view, View view2) {
            CoordinatorLayout.AbstractC0407 abstractC0407M1361 = ((CoordinatorLayout.C0410) view2.getLayoutParams()).m1361();
            if (abstractC0407M1361 instanceof BaseBehavior) {
                C2377.m6300(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC0407M1361).f3327) + m3682()) - m3680(view2));
            }
        }

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        private void m3660(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m3612()) {
                    appBarLayout.m3616(appBarLayout.m3617(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʿ */
        public boolean mo1329(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˉ */
        public boolean mo1332(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m3659(view, view2);
            m3660(view, view2);
            return false;
        }

        @Override // com.google.android.material.appbar.AbstractC0980
        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        float mo3661(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM3658 = m3658(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM3658 > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM3658 / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˊ */
        public void mo1333(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C2377.m6309(coordinatorLayout, C3968.C3969.f10840.m8796());
                C2377.m6309(coordinatorLayout, C3968.C3969.f10842.m8796());
            }
        }

        @Override // com.google.android.material.appbar.AbstractC0980
        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        int mo3662(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo3662(view);
        }

        @Override // com.google.android.material.appbar.C0981, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˏ */
        public /* bridge */ /* synthetic */ boolean mo1336(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo1336(coordinatorLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AbstractC0980, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˑ */
        public /* bridge */ /* synthetic */ boolean mo1337(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo1337(coordinatorLayout, view, i, i2, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0980
        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AppBarLayout mo3663(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ﹳ */
        public boolean mo1349(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutMo3663 = mo3663(coordinatorLayout.m1316(view));
            if (appBarLayoutMo3663 != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f3366;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutMo3663.m3615(false, !z);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8566);
            m3683(typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8567, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$ʻ, reason: contains not printable characters */
    class C0975 implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C2872 f3348;

        C0975(C2872 c2872) {
            this.f3348 = c2872;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f3348.m7682(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$ʼ, reason: contains not printable characters */
    public interface InterfaceC0976<T extends AppBarLayout> {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3665(T t, int i);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m3597() {
        WeakReference<View> weakReference = this.f3323;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3323 = null;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private View m3598(View view) {
        int i;
        if (this.f3323 == null && (i = this.f3322) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f3322);
            }
            if (viewFindViewById != null) {
                this.f3323 = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f3323;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m3599() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0977) getChildAt(i).getLayoutParams()).m3668()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m3600() {
        this.f3311 = -1;
        this.f3312 = -1;
        this.f3313 = -1;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m3601(boolean z, boolean z2, boolean z3) {
        this.f3315 = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean m3602(boolean z) {
        if (this.f3319 == z) {
            return false;
        }
        this.f3319 = z;
        refreshDrawableState();
        return true;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean m3603() {
        return this.f3326 != null && getTopInset() > 0;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean m3604() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || C2377.m6381(childAt)) ? false : true;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private void m3605(C2872 c2872, boolean z) {
        float dimension = getResources().getDimension(C2798.f8183);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f3324;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, dimension);
        this.f3324 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(C2801.f8277));
        this.f3324.setInterpolator(C2806.f8726);
        this.f3324.addUpdateListener(new C0975(c2872));
        this.f3324.start();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m3606() {
        setWillNotDraw(!m3603());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0977;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m3603()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f3310);
            this.f3326.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3326;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0406
    public CoordinatorLayout.AbstractC0407<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int iM6337;
        int i = this.f3312;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C0977 c0977 = (C0977) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = c0977.f3350;
            if ((i3 & 5) != 5) {
                if (i2 > 0) {
                    break;
                }
            } else {
                int i4 = ((LinearLayout.LayoutParams) c0977).topMargin + ((LinearLayout.LayoutParams) c0977).bottomMargin;
                if ((i3 & 8) != 0) {
                    iM6337 = C2377.m6337(childAt);
                } else if ((i3 & 2) != 0) {
                    iM6337 = measuredHeight - C2377.m6337(childAt);
                } else {
                    iMin = i4 + measuredHeight;
                    if (childCount == 0 && C2377.m6381(childAt)) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i2 += iMin;
                }
                iMin = i4 + iM6337;
                if (childCount == 0) {
                    iMin = Math.min(iMin, measuredHeight - getTopInset());
                }
                i2 += iMin;
            }
        }
        int iMax = Math.max(0, i2);
        this.f3312 = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i = this.f3313;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int iM6337 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C0977 c0977 = (C0977) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c0977).topMargin + ((LinearLayout.LayoutParams) c0977).bottomMargin;
            int i3 = c0977.f3350;
            if ((i3 & 1) == 0) {
                break;
            }
            iM6337 += measuredHeight;
            if ((i3 & 2) != 0) {
                iM6337 -= C2377.m6337(childAt);
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, iM6337);
        this.f3313 = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f3322;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM6337 = C2377.m6337(this);
        if (iM6337 == 0) {
            int childCount = getChildCount();
            iM6337 = childCount >= 1 ? C2377.m6337(getChildAt(childCount - 1)) : 0;
            if (iM6337 == 0) {
                return getHeight() / 3;
            }
        }
        return (iM6337 * 2) + topInset;
    }

    int getPendingAction() {
        return this.f3315;
    }

    public Drawable getStatusBarForeground() {
        return this.f3326;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C2426 c2426 = this.f3316;
        if (c2426 != null) {
            return c2426.m6482();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f3311;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int iM6337 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C0977 c0977 = (C0977) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = c0977.f3350;
            if ((i3 & 1) == 0) {
                break;
            }
            iM6337 += measuredHeight + ((LinearLayout.LayoutParams) c0977).topMargin + ((LinearLayout.LayoutParams) c0977).bottomMargin;
            if (i2 == 0 && C2377.m6381(childAt)) {
                iM6337 -= getTopInset();
            }
            if ((i3 & 2) != 0) {
                iM6337 -= C2377.m6337(childAt);
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, iM6337);
        this.f3311 = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2876.m7694(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f3325 == null) {
            this.f3325 = new int[4];
        }
        int[] iArr = this.f3325;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f3319;
        int i2 = C2796.f8166;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (z && this.f3320) ? C2796.f8168 : -C2796.f8168;
        int i3 = C2796.f8175;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (z && this.f3320) ? C2796.f8174 : -C2796.f8174;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3597();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (C2377.m6381(this) && m3604()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C2377.m6300(getChildAt(childCount), topInset);
            }
        }
        m3600();
        this.f3314 = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((C0977) getChildAt(i5).getLayoutParams()).m3667() != null) {
                this.f3314 = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.f3326;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f3318) {
            return;
        }
        if (!this.f3321 && !m3599()) {
            z2 = false;
        }
        m3602(z2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && C2377.m6381(this) && m3604()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C4491.m10044(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m3600();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2876.m7693(this, f);
    }

    public void setExpanded(boolean z) {
        m3615(z, C2377.m6375(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.f3321 = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f3322 = i;
        m3597();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f3326;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3326 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3326.setState(getDrawableState());
                }
                C4470.m10024(this.f3326, C2377.m6297(this));
                this.f3326.setVisible(getVisibility() == 0, false);
                this.f3326.setCallback(this);
            }
            m3606();
            C2377.m6306(this);
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(C2966.m7943(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            C0985.m3692(this, f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f3326;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3326;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0977 generateDefaultLayoutParams() {
        return new C0977(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0977 generateLayoutParams(AttributeSet attributeSet) {
        return new C0977(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0977 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (Build.VERSION.SDK_INT < 19 || !(layoutParams instanceof LinearLayout.LayoutParams)) ? layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0977((ViewGroup.MarginLayoutParams) layoutParams) : new C0977(layoutParams) : new C0977((LinearLayout.LayoutParams) layoutParams);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean m3610() {
        return this.f3314;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean m3611() {
        return getTotalScrollRange() != 0;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m3612() {
        return this.f3321;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m3613(int i) {
        this.f3310 = i;
        if (!willNotDraw()) {
            C2377.m6306(this);
        }
        List<InterfaceC0976> list = this.f3317;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0976 interfaceC0976 = this.f3317.get(i2);
                if (interfaceC0976 != null) {
                    interfaceC0976.m3665(this, i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void m3614() {
        this.f3315 = 0;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m3615(boolean z, boolean z2) {
        m3601(z, z2, true);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean m3616(boolean z) {
        if (this.f3320 == z) {
            return false;
        }
        this.f3320 = z;
        refreshDrawableState();
        if (!this.f3321 || !(getBackground() instanceof C2872)) {
            return true;
        }
        m3605((C2872) getBackground(), z);
        return true;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean m3617(View view) {
        View viewM3598 = m3598(view);
        if (viewM3598 != null) {
            view = viewM3598;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    protected static class BaseBehavior<T extends AppBarLayout> extends AbstractC0978<T> {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private int f3327;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private int f3328;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private ValueAnimator f3329;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private int f3330;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private boolean f3331;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private float f3332;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private WeakReference<View> f3333;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ʻ, reason: contains not printable characters */
        class C0970 implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ CoordinatorLayout f3334;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ AppBarLayout f3335;

            C0970(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f3334 = coordinatorLayout;
                this.f3335 = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m3677(this.f3334, this.f3335, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ʼ, reason: contains not printable characters */
        class C0971 implements InterfaceC3984 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ CoordinatorLayout f3337;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ AppBarLayout f3338;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ View f3339;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ int f3340;

            C0971(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
                this.f3337 = coordinatorLayout;
                this.f3338 = appBarLayout;
                this.f3339 = view;
                this.f3340 = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // p102.InterfaceC3984
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            public boolean mo3652(View view, InterfaceC3984.AbstractC3985 abstractC3985) {
                BaseBehavior.this.mo1341(this.f3337, this.f3338, this.f3339, 0, this.f3340, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ʽ, reason: contains not printable characters */
        class C0972 implements InterfaceC3984 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ AppBarLayout f3342;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ boolean f3343;

            C0972(AppBarLayout appBarLayout, boolean z) {
                this.f3342 = appBarLayout;
                this.f3343 = z;
            }

            @Override // p102.InterfaceC3984
            /* JADX INFO: renamed from: ʻ */
            public boolean mo3652(View view, InterfaceC3984.AbstractC3985 abstractC3985) {
                this.f3342.setExpanded(this.f3343);
                return true;
            }
        }

        public BaseBehavior() {
            this.f3330 = -1;
        }

        /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
        private static boolean m3618(int i, int i2) {
            return (i & i2) == i2;
        }

        /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
        private View m3619(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof InterfaceC2513) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
        private static View m3620(AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
        private int m3621(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C0977 c0977 = (C0977) childAt.getLayoutParams();
                if (m3618(c0977.m3666(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c0977).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c0977).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
        private int m3622(T t, int i) {
            int iAbs = Math.abs(i);
            int childCount = t.getChildCount();
            int topInset = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i2);
                C0977 c0977 = (C0977) childAt.getLayoutParams();
                Interpolator interpolatorM3667 = c0977.m3667();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i2++;
                } else if (interpolatorM3667 != null) {
                    int iM3666 = c0977.m3666();
                    if ((iM3666 & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c0977).topMargin + ((LinearLayout.LayoutParams) c0977).bottomMargin;
                        if ((iM3666 & 2) != 0) {
                            topInset -= C2377.m6337(childAt);
                        }
                    }
                    if (C2377.m6381(childAt)) {
                        topInset -= t.getTopInset();
                    }
                    if (topInset > 0) {
                        float f = topInset;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * interpolatorM3667.getInterpolation((iAbs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
        private boolean m3623(CoordinatorLayout coordinatorLayout, T t) {
            List<View> listM1318 = coordinatorLayout.m1318(t);
            int size = listM1318.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.AbstractC0407 abstractC0407M1361 = ((CoordinatorLayout.C0410) listM1318.get(i).getLayoutParams()).m1361();
                if (abstractC0407M1361 instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) abstractC0407M1361).m3681() != 0;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
        private void m3624(CoordinatorLayout coordinatorLayout, T t) {
            int iMo3646 = mo3646();
            int iM3621 = m3621(t, iMo3646);
            if (iM3621 >= 0) {
                View childAt = t.getChildAt(iM3621);
                C0977 c0977 = (C0977) childAt.getLayoutParams();
                int iM3666 = c0977.m3666();
                if ((iM3666 & 17) == 17) {
                    int i = -childAt.getTop();
                    int iM6337 = -childAt.getBottom();
                    if (iM3621 == t.getChildCount() - 1) {
                        iM6337 += t.getTopInset();
                    }
                    if (m3618(iM3666, 2)) {
                        iM6337 += C2377.m6337(childAt);
                    } else if (m3618(iM3666, 5)) {
                        int iM63372 = C2377.m6337(childAt) + iM6337;
                        if (iMo3646 < iM63372) {
                            i = iM63372;
                        } else {
                            iM6337 = iM63372;
                        }
                    }
                    if (m3618(iM3666, 32)) {
                        i += ((LinearLayout.LayoutParams) c0977).topMargin;
                        iM6337 -= ((LinearLayout.LayoutParams) c0977).bottomMargin;
                    }
                    if (iMo3646 < (iM6337 + i) / 2) {
                        i = iM6337;
                    }
                    m3630(coordinatorLayout, t, C4491.m10044(i, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
        private void m3625(CoordinatorLayout coordinatorLayout, T t) {
            C2377.m6309(coordinatorLayout, C3968.C3969.f10840.m8796());
            C2377.m6309(coordinatorLayout, C3968.C3969.f10842.m8796());
            View viewM3619 = m3619(coordinatorLayout);
            if (viewM3619 == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.C0410) viewM3619.getLayoutParams()).m1361() instanceof ScrollingViewBehavior)) {
                return;
            }
            m3628(coordinatorLayout, t, viewM3619);
        }

        /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
        private void m3626(CoordinatorLayout coordinatorLayout, T t, int i, int i2, boolean z) {
            View viewM3620 = m3620(t, i);
            if (viewM3620 != null) {
                int iM3666 = ((C0977) viewM3620.getLayoutParams()).m3666();
                boolean zM3617 = false;
                if ((iM3666 & 1) != 0) {
                    int iM6337 = C2377.m6337(viewM3620);
                    if (i2 <= 0 || (iM3666 & 12) == 0 ? !((iM3666 & 2) == 0 || (-i) < (viewM3620.getBottom() - iM6337) - t.getTopInset()) : (-i) >= (viewM3620.getBottom() - iM6337) - t.getTopInset()) {
                        zM3617 = true;
                    }
                }
                if (t.m3612()) {
                    zM3617 = t.m3617(m3619(coordinatorLayout));
                }
                boolean zM3616 = t.m3616(zM3617);
                if (z || (zM3616 && m3623(coordinatorLayout, t))) {
                    t.jumpDrawablesToCurrentState();
                }
            }
        }

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        private void m3628(CoordinatorLayout coordinatorLayout, T t, View view) {
            if (mo3646() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                m3629(coordinatorLayout, t, C3968.C3969.f10840, false);
            }
            if (mo3646() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m3629(coordinatorLayout, t, C3968.C3969.f10842, true);
                    return;
                }
                int i = -t.getDownNestedPreScrollRange();
                if (i != 0) {
                    C2377.m6311(coordinatorLayout, C3968.C3969.f10842, null, new C0971(coordinatorLayout, t, view, i));
                }
            }
        }

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        private void m3629(CoordinatorLayout coordinatorLayout, T t, C3968.C3969 c3969, boolean z) {
            C2377.m6311(coordinatorLayout, c3969, null, new C0972(t, z));
        }

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        private void m3630(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int iAbs = Math.abs(mo3646() - i);
            float fAbs = Math.abs(f);
            m3631(coordinatorLayout, t, i, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t.getHeight()) + 1.0f) * 150.0f));
        }

        /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
        private void m3631(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int iMo3646 = mo3646();
            if (iMo3646 == i) {
                ValueAnimator valueAnimator = this.f3329;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f3329.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f3329;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f3329 = valueAnimator3;
                valueAnimator3.setInterpolator(C2806.f8730);
                this.f3329.addUpdateListener(new C0970(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.f3329.setDuration(Math.min(i2, 600));
            this.f3329.setIntValues(iMo3646, i);
            this.f3329.start();
        }

        /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
        private boolean m3632(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m3611() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo3645(T t) {
            return -t.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo3647(T t) {
            return t.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3648(CoordinatorLayout coordinatorLayout, T t) {
            m3624(coordinatorLayout, t);
            if (t.m3612()) {
                t.m3616(t.m3617(m3619(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C0981, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1336(CoordinatorLayout coordinatorLayout, T t, int i) {
            boolean zMo1336 = super.mo1336(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            int i2 = this.f3330;
            if (i2 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i2);
                m3677(coordinatorLayout, t, (-childAt.getBottom()) + (this.f3331 ? C2377.m6337(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.f3332)));
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i3 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m3630(coordinatorLayout, t, i3, 0.0f);
                    } else {
                        m3677(coordinatorLayout, t, i3);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m3630(coordinatorLayout, t, 0, 0.0f);
                    } else {
                        m3677(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m3614();
            this.f3330 = -1;
            mo3657(C4491.m10044(mo3656(), -t.getTotalScrollRange(), 0));
            m3626(coordinatorLayout, t, mo3656(), 0, true);
            t.m3613(mo3656());
            m3625(coordinatorLayout, t);
            return zMo1336;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1337(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0410) t.getLayoutParams())).height != -2) {
                return super.mo1337(coordinatorLayout, t, i, i2, i3, i4);
            }
            coordinatorLayout.m1307(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1341(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int downNestedPreScrollRange;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i5 = -t.getTotalScrollRange();
                    i4 = i5;
                    downNestedPreScrollRange = t.getDownNestedPreScrollRange() + i5;
                } else {
                    i4 = -t.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i4 != downNestedPreScrollRange) {
                    iArr[1] = m3676(coordinatorLayout, t, i2, i4, downNestedPreScrollRange);
                }
            }
            if (t.m3612()) {
                t.m3616(t.m3617(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1346(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = m3676(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                m3625(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻי, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1350(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (!(parcelable instanceof C0973)) {
                super.mo1350(coordinatorLayout, t, parcelable);
                this.f3330 = -1;
                return;
            }
            C0973 c0973 = (C0973) parcelable;
            super.mo1350(coordinatorLayout, t, c0973.m8868());
            this.f3330 = c0973.f3345;
            this.f3332 = c0973.f3346;
            this.f3331 = c0973.f3347;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Parcelable mo1351(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable parcelableMo1351 = super.mo1351(coordinatorLayout, t);
            int iMo3656 = mo3656();
            int childCount = t.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + iMo3656;
                if (childAt.getTop() + iMo3656 <= 0 && bottom >= 0) {
                    C0973 c0973 = new C0973(parcelableMo1351);
                    c0973.f3345 = i;
                    c0973.f3347 = bottom == C2377.m6337(childAt) + t.getTopInset();
                    c0973.f3346 = bottom / childAt.getHeight();
                    return c0973;
                }
            }
            return parcelableMo1351;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1342(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m3612() || m3632(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.f3329) != null) {
                valueAnimator.cancel();
            }
            this.f3333 = null;
            this.f3328 = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1324(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f3328 == 0 || i == 1) {
                m3624(coordinatorLayout, t);
                if (t.m3612()) {
                    t.m3616(t.m3617(view));
                }
            }
            this.f3333 = new WeakReference<>(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo3651(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int iMo3646 = mo3646();
            int i4 = 0;
            if (i2 == 0 || iMo3646 < i2 || iMo3646 > i3) {
                this.f3327 = 0;
            } else {
                int iM10044 = C4491.m10044(i, i2, i3);
                if (iMo3646 != iM10044) {
                    int iM3622 = t.m3610() ? m3622(t, iM10044) : iM10044;
                    boolean zMo3657 = mo3657(iM3622);
                    i4 = iMo3646 - iM10044;
                    this.f3327 = iM10044 - iM3622;
                    if (!zMo3657 && t.m3610()) {
                        coordinatorLayout.m1304(t);
                    }
                    t.m3613(mo3656());
                    m3626(coordinatorLayout, t, iM10044, iM10044 < iMo3646 ? -1 : 1, false);
                }
            }
            m3625(coordinatorLayout, t);
            return i4;
        }

        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        int mo3646() {
            return mo3656() + this.f3327;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC0978
        /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo3649(T t) {
            WeakReference<View> weakReference = this.f3333;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3330 = -1;
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ʾ, reason: contains not printable characters */
        protected static class C0973 extends AbstractC4043 {
            public static final Parcelable.Creator<C0973> CREATOR = new C0974();

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            int f3345;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            float f3346;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            boolean f3347;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$ʾ$ʻ, reason: contains not printable characters */
            static class C0974 implements Parcelable.ClassLoaderCreator<C0973> {
                C0974() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public C0973 createFromParcel(Parcel parcel) {
                    return new C0973(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public C0973 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C0973(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public C0973[] newArray(int i) {
                    return new C0973[i];
                }
            }

            public C0973(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f3345 = parcel.readInt();
                this.f3346 = parcel.readFloat();
                this.f3347 = parcel.readByte() != 0;
            }

            @Override // p104.AbstractC4043, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f3345);
                parcel.writeFloat(this.f3346);
                parcel.writeByte(this.f3347 ? (byte) 1 : (byte) 0);
            }

            public C0973(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$ʽ, reason: contains not printable characters */
    public static class C0977 extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3350;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        Interpolator f3351;

        public C0977(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3350 = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8650);
            this.f3350 = typedArrayObtainStyledAttributes.getInt(C2805.f8676, 0);
            int i = C2805.f8702;
            if (typedArrayObtainStyledAttributes.hasValue(i)) {
                this.f3351 = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int m3666() {
            return this.f3350;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public Interpolator m3667() {
            return this.f3351;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean m3668() {
            int i = this.f3350;
            return (i & 1) == 1 && (i & 10) != 0;
        }

        public C0977(int i, int i2) {
            super(i, i2);
            this.f3350 = 1;
        }

        public C0977(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3350 = 1;
        }

        public C0977(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3350 = 1;
        }

        public C0977(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3350 = 1;
        }
    }
}
