package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.C0336;
import androidx.appcompat.widget.C0347;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.InterfaceC0568;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.C1109;
import com.google.android.material.internal.C1136;
import com.google.android.material.internal.C1177;
import java.util.List;
import p028.C2377;
import p028.InterfaceC2475;
import p053.C2798;
import p053.C2804;
import p053.C2805;
import p054.C2813;
import p054.InterfaceC2816;
import p055.C2825;
import p064.InterfaceC2845;
import p070.InterfaceC2863;
import p071.C2879;
import p071.InterfaceC2900;
import p072.C2901;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends C1177 implements InterfaceC2475, InterfaceC0568, InterfaceC2845, InterfaceC2900, CoordinatorLayout.InterfaceC0406 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static final int f3832 = C2804.f8321;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ColorStateList f3833;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private PorterDuff.Mode f3834;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ColorStateList f3835;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private PorterDuff.Mode f3836;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private ColorStateList f3837;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f3838;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f3839;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f3840;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3841;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean f3842;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    final Rect f3843;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private final Rect f3844;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final C0347 f3845;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C1109 f3846;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ʼʼ */
        public /* bridge */ /* synthetic */ boolean mo1325(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo1325(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ˆˆ */
        public /* bridge */ /* synthetic */ boolean mo1336(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo1336(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˈ */
        public /* bridge */ /* synthetic */ void mo1331(CoordinatorLayout.C0410 c0410) {
            super.mo1331(c0410);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ــ */
        public /* bridge */ /* synthetic */ boolean mo1332(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo1332(coordinatorLayout, floatingActionButton, view);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$ʻ, reason: contains not printable characters */
    class C1105 implements C1109.InterfaceC1119 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC1106 f3850;

        C1105(AbstractC1106 abstractC1106) {
            this.f3850 = abstractC1106;
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.InterfaceC1119
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4324() {
            this.f3850.mo3752(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.InterfaceC1119
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo4325() {
            this.f3850.mo3751(FloatingActionButton.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$ʼ, reason: contains not printable characters */
    public static abstract class AbstractC1106 {
        /* JADX INFO: renamed from: ʻ */
        public void mo3751(FloatingActionButton floatingActionButton) {
        }

        /* JADX INFO: renamed from: ʼ */
        public void mo3752(FloatingActionButton floatingActionButton) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$ʽ, reason: contains not printable characters */
    private class C1107 implements InterfaceC2863 {
        C1107() {
        }

        @Override // p070.InterfaceC2863
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4326(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f3843.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f3840, i2 + FloatingActionButton.this.f3840, i3 + FloatingActionButton.this.f3840, i4 + FloatingActionButton.this.f3840);
        }

        @Override // p070.InterfaceC2863
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public boolean mo4327() {
            return FloatingActionButton.this.f3842;
        }

        @Override // p070.InterfaceC2863
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo4328(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$ʾ, reason: contains not printable characters */
    class C1108<T extends FloatingActionButton> implements C1109.InterfaceC1118 {
        C1108(InterfaceC2816<T> interfaceC2816) {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1108)) {
                return false;
            }
            ((C1108) obj).getClass();
            throw null;
        }

        public int hashCode() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.InterfaceC1118
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4329() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.C1109.InterfaceC1118
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo4330() {
            throw null;
        }
    }

    private C1109 getImpl() {
        if (this.f3846 == null) {
            this.f3846 = m4298();
        }
        return this.f3846;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private C1109 m4298() {
        return Build.VERSION.SDK_INT >= 21 ? new C1126(this, new C1107()) : new C1109(this, new C1107());
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int m4299(int i) {
        int i2 = this.f3839;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        return i != -1 ? i != 1 ? resources.getDimensionPixelSize(C2798.f8189) : resources.getDimensionPixelSize(C2798.f8187) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m4299(1) : m4299(0);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m4300(Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f3843;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m4301() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f3835;
        if (colorStateList == null) {
            C4470.m10014(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f3836;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0336.m1122(colorForState, mode));
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static int m4302(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i, size);
        }
        if (mode == 0) {
            return i;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private C1109.InterfaceC1119 m4303(AbstractC1106 abstractC1106) {
        if (abstractC1106 == null) {
            return null;
        }
        return new C1105(abstractC1106);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo4342(getDrawableState());
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f3833;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f3834;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0406
    public CoordinatorLayout.AbstractC0407<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo4363();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m4369();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m4373();
    }

    public Drawable getContentBackground() {
        return getImpl().m4359();
    }

    public int getCustomSize() {
        return this.f3839;
    }

    public int getExpandedComponentIdHint() {
        throw null;
    }

    public C2813 getHideMotionSpec() {
        return getImpl().m4367();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f3837;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f3837;
    }

    public C2879 getShapeAppearanceModel() {
        return (C2879) C2825.m7553(getImpl().m4375());
    }

    public C2813 getShowMotionSpec() {
        return getImpl().m4377();
    }

    public int getSize() {
        return this.f3838;
    }

    int getSizeDimension() {
        return m4299(this.f3838);
    }

    @Override // p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.InterfaceC0568
    public ColorStateList getSupportImageTintList() {
        return this.f3835;
    }

    @Override // androidx.core.widget.InterfaceC0568
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f3836;
    }

    public boolean getUseCompatPadding() {
        return this.f3842;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo4385();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m4386();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m4372();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f3840 = (sizeDimension - this.f3841) / 2;
        getImpl().m4346();
        int iMin = Math.min(m4302(sizeDimension, i), m4302(sizeDimension, i2));
        Rect rect = this.f3843;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2901)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2901 c2901 = (C2901) parcelable;
        super.onRestoreInstanceState(c2901.m8868());
        throw null;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        new C2901(parcelableOnSaveInstanceState);
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && m4308(this.f3844) && !this.f3844.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f3833 != colorStateList) {
            this.f3833 = colorStateList;
            getImpl().m4357(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f3834 != mode) {
            this.f3834 = mode;
            getImpl().m4356(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().m4360(f);
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().m4361(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m4376(f);
    }

    public void setCompatPressedTranslationZResource(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i != this.f3839) {
            this.f3839 = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().m4347(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().m4365()) {
            getImpl().m4358(z);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        throw null;
    }

    public void setHideMotionSpec(C2813 c2813) {
        getImpl().m4362(c2813);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2813.m7526(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m4345();
            if (this.f3835 != null) {
                m4301();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f3845.m1152(i);
        m4301();
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().m4351();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().m4351();
    }

    public void setShadowPaddingEnabled(boolean z) {
        getImpl().m4374(z);
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        getImpl().m4378(c2879);
    }

    public void setShowMotionSpec(C2813 c2813) {
        getImpl().m4380(c2813);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2813.m7526(getContext(), i));
    }

    public void setSize(int i) {
        this.f3839 = 0;
        if (i != this.f3838) {
            this.f3838 = i;
            requestLayout();
        }
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.InterfaceC0568
    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f3835 != colorStateList) {
            this.f3835 = colorStateList;
            m4301();
        }
    }

    @Override // androidx.core.widget.InterfaceC0568
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f3836 != mode) {
            this.f3836 = mode;
            m4301();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m4368();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m4368();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m4368();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f3842 != z) {
            this.f3842 = z;
            getImpl().mo4370();
        }
    }

    @Override // com.google.android.material.internal.C1177, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // p064.InterfaceC2845
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean mo4304() {
        throw null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m4305(Animator.AnimatorListener animatorListener) {
        getImpl().m4350(animatorListener);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m4306(Animator.AnimatorListener animatorListener) {
        getImpl().m4352(animatorListener);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m4307(InterfaceC2816<? extends FloatingActionButton> interfaceC2816) {
        getImpl().m4354(new C1108(interfaceC2816));
    }

    @Deprecated
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean m4308(Rect rect) {
        if (!C2377.m6375(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m4300(rect);
        return true;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m4309(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m4300(rect);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m4310(AbstractC1106 abstractC1106) {
        m4311(abstractC1106, true);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void m4311(AbstractC1106 abstractC1106, boolean z) {
        getImpl().m4379(m4303(abstractC1106), z);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m4312() {
        return getImpl().m4381();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean m4313() {
        return getImpl().m4383();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m4314(AbstractC1106 abstractC1106) {
        m4315(abstractC1106, true);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m4315(AbstractC1106 abstractC1106, boolean z) {
        getImpl().m4343(m4303(abstractC1106), z);
    }

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0407<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Rect f3847;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private AbstractC1106 f3848;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean f3849;

        public BaseBehavior() {
            this.f3849 = true;
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        private void m4316(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f3843;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0410 c0410 = (CoordinatorLayout.C0410) floatingActionButton.getLayoutParams();
            int i = 0;
            int i2 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0410).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0410).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0410).bottomMargin) {
                i = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0410).topMargin) {
                i = -rect.top;
            }
            if (i != 0) {
                C2377.m6300(floatingActionButton, i);
            }
            if (i2 != 0) {
                C2377.m6299(floatingActionButton, i2);
            }
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        private static boolean m4317(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0410) {
                return ((CoordinatorLayout.C0410) layoutParams).m1361() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        private boolean m4318(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m4319(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f3847 == null) {
                this.f3847 = new Rect();
            }
            Rect rect = this.f3847;
            C1136.m4472(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m4311(this.f3848, false);
                return true;
            }
            floatingActionButton.m4315(this.f3848, false);
            return true;
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        private boolean m4319(View view, FloatingActionButton floatingActionButton) {
            return this.f3849 && ((CoordinatorLayout.C0410) floatingActionButton.getLayoutParams()).m1360() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        private boolean m4320(View view, FloatingActionButton floatingActionButton) {
            if (!m4319(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0410) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m4311(this.f3848, false);
                return true;
            }
            floatingActionButton.m4315(this.f3848, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1325(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f3843;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1336(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> listM1316 = coordinatorLayout.m1316(floatingActionButton);
            int size = listM1316.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = listM1316.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m4317(view) && m4320(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m4318(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m1305(floatingActionButton, i);
            m4316(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ˈ */
        public void mo1331(CoordinatorLayout.C0410 c0410) {
            if (c0410.f1826 == 0) {
                c0410.f1826 = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0407
        /* JADX INFO: renamed from: ــ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo1332(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m4318(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m4317(view)) {
                return false;
            }
            m4320(view, floatingActionButton);
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8413);
            this.f3849 = typedArrayObtainStyledAttributes.getBoolean(C2805.f8414, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f3837 != colorStateList) {
            this.f3837 = colorStateList;
            getImpl().mo4366(this.f3837);
        }
    }
}
