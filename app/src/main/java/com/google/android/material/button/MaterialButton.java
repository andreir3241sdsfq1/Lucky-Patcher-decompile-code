package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C0328;
import androidx.core.widget.C0563;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1172;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p028.C2377;
import p053.C2796;
import p053.C2804;
import p053.C2805;
import p068.C2852;
import p071.C2876;
import p071.C2879;
import p071.InterfaceC2900;
import p073.C2903;
import p078.C2966;
import p104.AbstractC4043;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends C0328 implements Checkable, InterfaceC2900 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static final int[] f3520 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static final int[] f3521 = {R.attr.state_checked};

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static final int f3522 = C2804.f8327;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C1024 f3523;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final LinkedHashSet<InterfaceC1012> f3524;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private InterfaceC1013 f3525;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private PorterDuff.Mode f3526;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ColorStateList f3527;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Drawable f3528;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f3529;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3530;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f3531;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f3532;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f3533;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f3534;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f3535;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$ʻ, reason: contains not printable characters */
    public interface InterfaceC1012 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo3842(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$ʼ, reason: contains not printable characters */
    interface InterfaceC1013 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo3843(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$ʽ, reason: contains not printable characters */
    static class C1014 extends AbstractC4043 {
        public static final Parcelable.Creator<C1014> CREATOR = new C1015();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f3536;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$ʽ$ʻ, reason: contains not printable characters */
        static class C1015 implements Parcelable.ClassLoaderCreator<C1014> {
            C1015() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1014 createFromParcel(Parcel parcel) {
                return new C1014(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1014 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C1014(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1014[] newArray(int i) {
                return new C1014[i];
            }
        }

        public C1014(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private void m3844(Parcel parcel) {
            this.f3536 = parcel.readInt() == 1;
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3536 ? 1 : 0);
        }

        public C1014(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m3844(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8164);
    }

    private String getA11yClassName() {
        return (m3840() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean m3831() {
        int i = this.f3535;
        return i == 3 || i == 4;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean m3832() {
        int i = this.f3535;
        return i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean m3833() {
        int i = this.f3535;
        return i == 16 || i == 32;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m3834() {
        return C2377.m6297(this) == 1;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m3835() {
        C1024 c1024 = this.f3523;
        return (c1024 == null || c1024.m3902()) ? false : true;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m3836() {
        if (m3832()) {
            C0563.m1702(this, this.f3528, null, null, null);
        } else if (m3831()) {
            C0563.m1702(this, null, null, this.f3528, null);
        } else if (m3833()) {
            C0563.m1702(this, null, this.f3528, null, null);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m3837(boolean z) {
        Drawable drawable = this.f3528;
        if (drawable != null) {
            Drawable drawableMutate = C4470.m10029(drawable).mutate();
            this.f3528 = drawableMutate;
            C4470.m10026(drawableMutate, this.f3527);
            PorterDuff.Mode mode = this.f3526;
            if (mode != null) {
                C4470.m10027(this.f3528, mode);
            }
            int intrinsicWidth = this.f3529;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f3528.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f3529;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f3528.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f3528;
            int i = this.f3530;
            int i2 = this.f3531;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
        }
        if (z) {
            m3836();
            return;
        }
        Drawable[] drawableArrM1694 = C0563.m1694(this);
        Drawable drawable3 = drawableArrM1694[0];
        Drawable drawable4 = drawableArrM1694[1];
        Drawable drawable5 = drawableArrM1694[2];
        if ((!m3832() || drawable3 == this.f3528) && ((!m3831() || drawable5 == this.f3528) && (!m3833() || drawable4 == this.f3528))) {
            return;
        }
        m3836();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m3838(int i, int i2) {
        if (this.f3528 == null || getLayout() == null) {
            return;
        }
        if (!m3832() && !m3831()) {
            if (m3833()) {
                this.f3530 = 0;
                if (this.f3535 == 16) {
                    this.f3531 = 0;
                    m3837(false);
                    return;
                }
                int intrinsicHeight = this.f3529;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f3528.getIntrinsicHeight();
                }
                int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f3532) - getPaddingBottom()) / 2;
                if (this.f3531 != textHeight) {
                    this.f3531 = textHeight;
                    m3837(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f3531 = 0;
        int i3 = this.f3535;
        if (i3 == 1 || i3 == 3) {
            this.f3530 = 0;
            m3837(false);
            return;
        }
        int intrinsicWidth = this.f3529;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f3528.getIntrinsicWidth();
        }
        int textWidth = (((((i - getTextWidth()) - C2377.m6361(this)) - intrinsicWidth) - this.f3532) - C2377.m6343(this)) / 2;
        if (m3834() != (this.f3535 == 4)) {
            textWidth = -textWidth;
        }
        if (this.f3530 != textWidth) {
            this.f3530 = textWidth;
            m3837(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m3835()) {
            return this.f3523.m3890();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f3528;
    }

    public int getIconGravity() {
        return this.f3535;
    }

    public int getIconPadding() {
        return this.f3532;
    }

    public int getIconSize() {
        return this.f3529;
    }

    public ColorStateList getIconTint() {
        return this.f3527;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f3526;
    }

    public int getInsetBottom() {
        return this.f3523.m3891();
    }

    public int getInsetTop() {
        return this.f3523.m3893();
    }

    public ColorStateList getRippleColor() {
        if (m3835()) {
            return this.f3523.m3896();
        }
        return null;
    }

    public C2879 getShapeAppearanceModel() {
        if (m3835()) {
            return this.f3523.m3897();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m3835()) {
            return this.f3523.m3898();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m3835()) {
            return this.f3523.m3899();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C0328, p028.InterfaceC2475
    public ColorStateList getSupportBackgroundTintList() {
        return m3835() ? this.f3523.m3900() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C0328, p028.InterfaceC2475
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m3835() ? this.f3523.m3901() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f3533;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m3835()) {
            C2876.m7695(this, this.f3523.m3895());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m3840()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3520);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3521);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C0328, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C0328, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m3840());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C0328, android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1024 c1024;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT != 21 || (c1024 = this.f3523) == null) {
            return;
        }
        c1024.m3903(i4 - i2, i3 - i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1014)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1014 c1014 = (C1014) parcelable;
        super.onRestoreInstanceState(c1014.m8868());
        setChecked(c1014.f3536);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C1014 c1014 = new C1014(super.onSaveInstanceState());
        c1014.f3536 = this.f3533;
        return c1014;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m3838(i, i2);
    }

    @Override // androidx.appcompat.widget.C0328, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m3838(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (m3835()) {
            this.f3523.m3907(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.C0328, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m3835()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f3523.m3909();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C0328, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? C2966.m7943(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m3835()) {
            this.f3523.m3910(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (m3840() && isEnabled() && this.f3533 != z) {
            this.f3533 = z;
            refreshDrawableState();
            if (this.f3534) {
                return;
            }
            this.f3534 = true;
            Iterator<InterfaceC1012> it = this.f3524.iterator();
            while (it.hasNext()) {
                it.next().mo3842(this, this.f3533);
            }
            this.f3534 = false;
        }
    }

    public void setCornerRadius(int i) {
        if (m3835()) {
            this.f3523.m3911(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m3835()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m3835()) {
            this.f3523.m3895().m7682(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f3528 != drawable) {
            this.f3528 = drawable;
            m3837(true);
            m3838(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f3535 != i) {
            this.f3535 = i;
            m3838(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f3532 != i) {
            this.f3532 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? C2966.m7943(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f3529 != i) {
            this.f3529 = i;
            m3837(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f3527 != colorStateList) {
            this.f3527 = colorStateList;
            m3837(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f3526 != mode) {
            this.f3526 = mode;
            m3837(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(C2966.m7942(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.f3523.m3912(i);
    }

    public void setInsetTop(int i) {
        this.f3523.m3913(i);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(InterfaceC1013 interfaceC1013) {
        this.f3525 = interfaceC1013;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        InterfaceC1013 interfaceC1013 = this.f3525;
        if (interfaceC1013 != null) {
            interfaceC1013.mo3843(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m3835()) {
            this.f3523.m3914(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m3835()) {
            setRippleColor(C2966.m7942(getContext(), i));
        }
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        if (!m3835()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f3523.m3915(c2879);
    }

    void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m3835()) {
            this.f3523.m3916(z);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m3835()) {
            this.f3523.m3906(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m3835()) {
            setStrokeColor(C2966.m7942(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m3835()) {
            this.f3523.m3908(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m3835()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.C0328, p028.InterfaceC2475
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m3835()) {
            this.f3523.m3889(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C0328, p028.InterfaceC2475
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m3835()) {
            this.f3523.m3892(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f3533);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m3839(InterfaceC1012 interfaceC1012) {
        this.f3524.add(interfaceC1012);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m3840() {
        C1024 c1024 = this.f3523;
        return c1024 != null && c1024.m3904();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m3841(InterfaceC1012 interfaceC1012) {
        this.f3524.remove(interfaceC1012);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        int i2 = f3522;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        this.f3524 = new LinkedHashSet<>();
        this.f3533 = false;
        this.f3534 = false;
        Context context2 = getContext();
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8445, i, i2, new int[0]);
        this.f3532 = typedArrayM4559.getDimensionPixelSize(C2805.f8459, 0);
        this.f3526 = C1172.m4568(typedArrayM4559.getInt(C2805.f8462, -1), PorterDuff.Mode.SRC_IN);
        this.f3527 = C2852.m7593(getContext(), typedArrayM4559, C2805.f8461);
        this.f3528 = C2852.m7596(getContext(), typedArrayM4559, C2805.f8457);
        this.f3535 = typedArrayM4559.getInteger(C2805.f8458, 1);
        this.f3529 = typedArrayM4559.getDimensionPixelSize(C2805.f8460, 0);
        C1024 c1024 = new C1024(this, C2879.m7700(context2, attributeSet, i, i2).m7738());
        this.f3523 = c1024;
        c1024.m3905(typedArrayM4559);
        typedArrayM4559.recycle();
        setCompoundDrawablePadding(this.f3532);
        m3837(this.f3528 != null);
    }
}
