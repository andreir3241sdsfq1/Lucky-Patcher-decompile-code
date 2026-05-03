package com.google.android.material.card;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import p053.C2796;
import p053.C2804;
import p071.C2879;
import p071.InterfaceC2900;
import p078.C2966;
import p113.C4116;

/* JADX INFO: renamed from: com.google.android.material.card.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1026 extends C4116 implements Checkable, InterfaceC2900 {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final int[] f3578 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static final int[] f3579 = {R.attr.state_checked};

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private static final int[] f3580 = {C2796.f8176};

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static final int f3581 = C2804.f8328;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f3582;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f3583;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f3584;

    /* JADX INFO: renamed from: com.google.android.material.card.ʼ$ʻ, reason: contains not printable characters */
    public interface InterfaceC1027 {
    }

    private RectF getBoundsAsRectF() {
        new RectF();
        throw null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m3919() {
        if (Build.VERSION.SDK_INT > 26) {
            throw null;
        }
    }

    @Override // p113.C4116
    public ColorStateList getCardBackgroundColor() {
        throw null;
    }

    public ColorStateList getCardForegroundColor() {
        throw null;
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        throw null;
    }

    public int getCheckedIconMargin() {
        throw null;
    }

    public int getCheckedIconSize() {
        throw null;
    }

    public ColorStateList getCheckedIconTint() {
        throw null;
    }

    @Override // p113.C4116
    public int getContentPaddingBottom() {
        throw null;
    }

    @Override // p113.C4116
    public int getContentPaddingLeft() {
        throw null;
    }

    @Override // p113.C4116
    public int getContentPaddingRight() {
        throw null;
    }

    @Override // p113.C4116
    public int getContentPaddingTop() {
        throw null;
    }

    public float getProgress() {
        throw null;
    }

    @Override // p113.C4116
    public float getRadius() {
        throw null;
    }

    public ColorStateList getRippleColor() {
        throw null;
    }

    public C2879 getShapeAppearanceModel() {
        throw null;
    }

    @Deprecated
    public int getStrokeColor() {
        throw null;
    }

    public ColorStateList getStrokeColorStateList() {
        throw null;
    }

    public int getStrokeWidth() {
        throw null;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f3583;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (m3920()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3578);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3579);
        }
        if (m3921()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3580);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m3920());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // p113.C4116, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        getMeasuredWidth();
        getMeasuredHeight();
        throw null;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f3582) {
            throw null;
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // p113.C4116
    public void setCardBackgroundColor(int i) {
        ColorStateList.valueOf(i);
        throw null;
    }

    @Override // p113.C4116
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        throw null;
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setCheckable(boolean z) {
        throw null;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f3583 != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        throw null;
    }

    public void setCheckedIconMargin(int i) {
        throw null;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i == -1) {
            return;
        }
        getResources().getDimensionPixelSize(i);
        throw null;
    }

    public void setCheckedIconResource(int i) {
        C2966.m7943(getContext(), i);
        throw null;
    }

    public void setCheckedIconSize(int i) {
        throw null;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i == 0) {
            return;
        }
        getResources().getDimensionPixelSize(i);
        throw null;
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        throw null;
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
    }

    public void setDragged(boolean z) {
        if (this.f3584 != z) {
            this.f3584 = z;
            refreshDrawableState();
            m3919();
            invalidate();
        }
    }

    @Override // p113.C4116
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        throw null;
    }

    public void setOnCheckedChangeListener(InterfaceC1027 interfaceC1027) {
    }

    @Override // p113.C4116
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        throw null;
    }

    public void setProgress(float f) {
        throw null;
    }

    @Override // p113.C4116
    public void setRadius(float f) {
        super.setRadius(f);
        throw null;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setRippleColorResource(int i) {
        C2966.m7942(getContext(), i);
        throw null;
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(c2879.m7716(getBoundsAsRectF()));
        }
        throw null;
    }

    public void setStrokeColor(int i) {
        ColorStateList.valueOf(i);
        throw null;
    }

    public void setStrokeWidth(int i) {
        throw null;
    }

    @Override // p113.C4116
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        throw null;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m3920() && isEnabled()) {
            this.f3583 = !this.f3583;
            refreshDrawableState();
            m3919();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m3920() {
        return false;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m3921() {
        return this.f3584;
    }

    @Override // p113.C4116
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        throw null;
    }
}
