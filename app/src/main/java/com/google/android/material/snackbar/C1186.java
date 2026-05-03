package com.google.android.material.snackbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.C1172;
import p028.C2377;
import p053.C2796;
import p053.C2798;
import p053.C2805;
import p060.C2841;
import p068.C2852;
import p073.C2903;
import p139.C4470;

/* JADX INFO: renamed from: com.google.android.material.snackbar.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1186 extends FrameLayout {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final View.OnTouchListener f4101 = new ViewOnTouchListenerC1187();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f4102;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final float f4103;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final float f4104;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ColorStateList f4105;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private PorterDuff.Mode f4106;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.ʾ$ʻ, reason: contains not printable characters */
    static class ViewOnTouchListenerC1187 implements View.OnTouchListener {
        ViewOnTouchListenerC1187() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    protected C1186(Context context, AttributeSet attributeSet) {
        super(C2903.m7826(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2805.f8585);
        if (typedArrayObtainStyledAttributes.hasValue(C2805.f8592)) {
            C2377.m6323(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
        }
        this.f4102 = typedArrayObtainStyledAttributes.getInt(C2805.f8588, 0);
        this.f4103 = typedArrayObtainStyledAttributes.getFloat(C2805.f8589, 1.0f);
        setBackgroundTintList(C2852.m7593(context2, typedArrayObtainStyledAttributes, C2805.f8590));
        setBackgroundTintMode(C1172.m4568(typedArrayObtainStyledAttributes.getInt(C2805.f8591, -1), PorterDuff.Mode.SRC_IN));
        this.f4104 = typedArrayObtainStyledAttributes.getFloat(C2805.f8587, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f4101);
        setFocusable(true);
        if (getBackground() == null) {
            C2377.m6318(this, m4586());
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Drawable m4586() {
        float dimension = getResources().getDimension(C2798.f8221);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(C2841.m7575(this, C2796.f8159, C2796.f8156, getBackgroundOverlayColorAlpha()));
        if (this.f4105 == null) {
            return C4470.m10029(gradientDrawable);
        }
        Drawable drawableM10029 = C4470.m10029(gradientDrawable);
        C4470.m10026(drawableM10029, this.f4105);
        return drawableM10029;
    }

    float getActionTextColorAlpha() {
        return this.f4104;
    }

    int getAnimationMode() {
        return this.f4102;
    }

    float getBackgroundOverlayColorAlpha() {
        return this.f4103;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2377.m6312(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    void setAnimationMode(int i) {
        this.f4102 = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f4105 != null) {
            drawable = C4470.m10029(drawable.mutate());
            C4470.m10026(drawable, this.f4105);
            C4470.m10027(drawable, this.f4106);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f4105 = colorStateList;
        if (getBackground() != null) {
            Drawable drawableM10029 = C4470.m10029(getBackground().mutate());
            C4470.m10026(drawableM10029, colorStateList);
            C4470.m10027(drawableM10029, this.f4106);
            if (drawableM10029 != getBackground()) {
                super.setBackgroundDrawable(drawableM10029);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f4106 = mode;
        if (getBackground() != null) {
            Drawable drawableM10029 = C4470.m10029(getBackground().mutate());
            C4470.m10027(drawableM10029, mode);
            if (drawableM10029 != getBackground()) {
                super.setBackgroundDrawable(drawableM10029);
            }
        }
    }

    void setOnAttachStateChangeListener(InterfaceC1184 interfaceC1184) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f4101);
        super.setOnClickListener(onClickListener);
    }

    void setOnLayoutChangeListener(InterfaceC1185 interfaceC1185) {
    }
}
