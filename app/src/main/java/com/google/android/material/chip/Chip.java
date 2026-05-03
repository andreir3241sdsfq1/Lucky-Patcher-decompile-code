package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.C0330;
import com.google.android.material.chip.C1044;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1172;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p028.C2377;
import p053.C2796;
import p053.C2803;
import p053.C2804;
import p053.C2805;
import p054.C2813;
import p068.AbstractC2857;
import p068.C2852;
import p068.C2853;
import p069.C2861;
import p071.C2876;
import p071.C2879;
import p071.InterfaceC2900;
import p073.C2903;
import p102.C3968;
import p108.AbstractC4082;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends C0330 implements C1044.InterfaceC1045, InterfaceC2900 {

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static final int f3585 = C2804.f8330;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private static final Rect f3586 = new Rect();

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static final int[] f3587 = {R.attr.state_selected};

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static final int[] f3588 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C1044 f3589;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private InsetDrawable f3590;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private RippleDrawable f3591;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private View.OnClickListener f3592;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private CompoundButton.OnCheckedChangeListener f3593;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f3594;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f3595;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f3596;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f3597;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f3598;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f3599;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f3600;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private final C1030 f3601;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private final Rect f3602;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private final RectF f3603;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private final AbstractC2857 f3604;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$ʻ, reason: contains not printable characters */
    class C1028 extends AbstractC2857 {
        C1028() {
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo3951(int i) {
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public void mo3952(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.f3589.m4121() ? Chip.this.f3589.m4047() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$ʼ, reason: contains not printable characters */
    class C1029 extends ViewOutlineProvider {
        C1029() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f3589 != null) {
                Chip.this.f3589.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$ʽ, reason: contains not printable characters */
    private class C1030 extends AbstractC4082 {
        C1030(Chip chip) {
            super(chip);
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        protected void mo3953(List<Integer> list) {
            list.add(0);
            if (Chip.this.m3934() && Chip.this.m3948() && Chip.this.f3592 != null) {
                list.add(1);
            }
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        protected boolean mo3954(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.m3949();
            }
            return false;
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        protected void mo3955(C3968 c3968) {
            c3968.m8732(Chip.this.m3947());
            c3968.m8735(Chip.this.isClickable());
            if (Chip.this.m3947() || Chip.this.isClickable()) {
                c3968.m8734(Chip.this.m3947() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                c3968.m8734("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c3968.m8760(text);
            } else {
                c3968.m8738(text);
            }
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        protected void mo3956(int i, boolean z) {
            if (i == 1) {
                Chip.this.f3597 = z;
                Chip.this.refreshDrawableState();
            }
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        protected void mo3957(int i, C3968 c3968) {
            if (i != 1) {
                c3968.m8738("");
                c3968.m8783(Chip.f3586);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c3968.m8738(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c3968.m8738(Chip.this.getContext().getString(C2803.f8308, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c3968.m8783(Chip.this.getCloseIconTouchBoundsInt());
            c3968.m8756(C3968.C3969.f10826);
            c3968.m8739(Chip.this.isEnabled());
        }

        @Override // p108.AbstractC4082
        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        protected int mo3958(float f, float f2) {
            return (Chip.this.m3934() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8152);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f3603.setEmpty();
        if (m3934() && this.f3592 != null) {
            this.f3589.m4040(this.f3603);
        }
        return this.f3603;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f3602.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f3602;
    }

    private C2853 getTextAppearance() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4048();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f3596 != z) {
            this.f3596 = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f3595 != z) {
            this.f3595 = z;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m3922(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m3930(C1044 c1044) {
        c1044.m4099(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int[] m3931() {
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.f3597) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.f3596) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.f3595) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.f3597) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.f3596) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.f3595) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m3932() {
        if (getBackgroundDrawable() == this.f3590 && this.f3589.getCallback() == null) {
            this.f3589.setCallback(this.f3590);
        }
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean m3933(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = AbstractC4082.class.getDeclaredField("ˑ");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f3601)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = AbstractC4082.class.getDeclaredMethod("ﹳﹳ", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f3601, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            } catch (NoSuchFieldException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchMethodException e3) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e3);
            } catch (InvocationTargetException e4) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e4);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m3934() {
        C1044 c1044 = this.f3589;
        return (c1044 == null || c1044.m4033() == null) ? false : true;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m3935(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayM4559 = C1170.m4559(context, attributeSet, C2805.f8713, i, f3585, new int[0]);
        this.f3598 = typedArrayM4559.getBoolean(C2805.f8369, false);
        this.f3600 = (int) Math.ceil(typedArrayM4559.getDimension(C2805.f8355, (float) Math.ceil(C1172.m4565(getContext(), 48))));
        typedArrayM4559.recycle();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m3936() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C1029());
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m3937(int i, int i2, int i3, int i4) {
        this.f3590 = new InsetDrawable((Drawable) this.f3589, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m3938() {
        C1044 c1044;
        if (TextUtils.isEmpty(getText()) || (c1044 = this.f3589) == null) {
            return;
        }
        int iM4025 = (int) (c1044.m4025() + this.f3589.m4049() + this.f3589.m4019());
        int iM4030 = (int) (this.f3589.m4030() + this.f3589.m4050() + this.f3589.m4018());
        if (this.f3590 != null) {
            Rect rect = new Rect();
            this.f3590.getPadding(rect);
            iM4030 += rect.left;
            iM4025 += rect.right;
        }
        C2377.m6329(this, iM4030, getPaddingTop(), iM4025, getPaddingBottom());
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m3939() {
        TextPaint paint = getPaint();
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            paint.drawableState = c1044.getState();
        }
        C2853 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m7610(getContext(), paint, this.f3604);
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private void m3940() {
        if (this.f3590 != null) {
            this.f3590 = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m3943();
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m3941(C1044 c1044) {
        if (c1044 != null) {
            c1044.m4099(null);
        }
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m3942() {
        if (m3934() && m3948() && this.f3592 != null) {
            C2377.m6315(this, this.f3601);
        } else {
            C2377.m6315(this, null);
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m3943() {
        if (C2861.f8808) {
            m3944();
            return;
        }
        this.f3589.m4120(true);
        C2377.m6318(this, getBackgroundDrawable());
        m3938();
        m3932();
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m3944() {
        this.f3591 = new RippleDrawable(C2861.m7616(this.f3589.m4045()), getBackgroundDrawable(), null);
        this.f3589.m4120(false);
        C2377.m6318(this, this.f3591);
        m3938();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m3933(motionEvent) || this.f3601.m8959(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f3601.m8961(keyEvent) || this.f3601.m8957() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.C0330, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1044 c1044 = this.f3589;
        if ((c1044 == null || !c1044.m4053()) ? false : this.f3589.m4095(m3931())) {
            invalidate();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f3590;
        return insetDrawable == null ? this.f3589 : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4021();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4022();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4023();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return Math.max(0.0f, c1044.m4024());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f3589;
    }

    public float getChipEndPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4025();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4026();
        }
        return null;
    }

    public float getChipIconSize() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4027();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4028();
        }
        return null;
    }

    public float getChipMinHeight() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4029();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4030();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4031();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4032();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4033();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4034();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4035();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4036();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4037();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4039();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4041();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f3601.m8957() == 1 || this.f3601.m8962() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C2813 getHideMotionSpec() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4042();
        }
        return null;
    }

    public float getIconEndPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4043();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4044();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4045();
        }
        return null;
    }

    public C2879 getShapeAppearanceModel() {
        return this.f3589.m7654();
    }

    public C2813 getShowMotionSpec() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4046();
        }
        return null;
    }

    public float getTextEndPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4049();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            return c1044.m4050();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2876.m7695(this, this.f3589);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3587);
        }
        if (m3947()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3588);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.f3601.m8951(z, i, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (m3947() || isClickable()) {
            accessibilityNodeInfo.setClassName(m3947() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(m3947());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C3968.m8714(accessibilityNodeInfo).m8737(C3968.C3971.m8801(chipGroup.m4477(this), 1, chipGroup.mo3969() ? chipGroup.m3972(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f3599 != i) {
            this.f3599 = i;
            m3938();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f3595
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = 1
            goto L41
        L2c:
            boolean r0 = r5.f3595
            if (r0 == 0) goto L35
            r5.m3949()
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            r2 = 0
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3591) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.C0330, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3591) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.C0330, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4056(z);
        }
    }

    public void setCheckableResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4057(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        C1044 c1044 = this.f3589;
        if (c1044 == null) {
            this.f3594 = z;
            return;
        }
        if (c1044.m4052()) {
            boolean zIsChecked = isChecked();
            super.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.f3593) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4058(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4059(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4060(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4061(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4062(i);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4064(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4065(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4066(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4067(i);
        }
    }

    public void setChipDrawable(C1044 c1044) {
        C1044 c10442 = this.f3589;
        if (c10442 != c1044) {
            m3941(c10442);
            this.f3589 = c1044;
            c1044.m4110(false);
            m3930(this.f3589);
            m3946(this.f3600);
        }
    }

    public void setChipEndPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4068(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4069(i);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4070(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4071(i);
        }
    }

    public void setChipIconSize(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4072(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4073(i);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4074(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4075(i);
        }
    }

    public void setChipIconVisible(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4076(i);
        }
    }

    public void setChipMinHeight(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4078(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4079(i);
        }
    }

    public void setChipStartPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4080(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4081(i);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4082(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4083(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4084(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4085(i);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4086(drawable);
        }
        m3942();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4087(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4088(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4089(i);
        }
    }

    public void setCloseIconResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4090(i);
        }
        m3942();
    }

    public void setCloseIconSize(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4091(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4092(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4093(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4094(i);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4096(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4097(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m7682(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f3589 == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4100(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f3598 = z;
        m3946(this.f3600);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C2813 c2813) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4101(c2813);
        }
    }

    public void setHideMotionSpecResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4102(i);
        }
    }

    public void setIconEndPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4103(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4104(i);
        }
    }

    public void setIconStartPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4105(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4106(i);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f3589 != null && Build.VERSION.SDK_INT >= 17) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4107(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f3593 = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f3592 = onClickListener;
        m3942();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4108(colorStateList);
        }
        if (this.f3589.m4051()) {
            return;
        }
        m3944();
    }

    public void setRippleColorResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4109(i);
            if (this.f3589.m4051()) {
                return;
            }
            m3944();
        }
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        this.f3589.setShapeAppearanceModel(c2879);
    }

    public void setShowMotionSpec(C2813 c2813) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4111(c2813);
        }
    }

    public void setShowMotionSpecResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4112(i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C1044 c1044 = this.f3589;
        if (c1044 == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c1044.m4121() ? null : charSequence, bufferType);
        C1044 c10442 = this.f3589;
        if (c10442 != null) {
            c10442.m4113(charSequence);
        }
    }

    public void setTextAppearance(C2853 c2853) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4114(c2853);
        }
        m3939();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4116(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4117(i);
        }
    }

    public void setTextStartPadding(float f) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4118(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4119(i);
        }
    }

    @Override // com.google.android.material.chip.C1044.InterfaceC1045
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo3945() {
        m3946(this.f3600);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m3946(int i) {
        this.f3600 = i;
        if (!m3950()) {
            if (this.f3590 != null) {
                m3940();
            } else {
                m3943();
            }
            return false;
        }
        int iMax = Math.max(0, i - this.f3589.getIntrinsicHeight());
        int iMax2 = Math.max(0, i - this.f3589.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f3590 != null) {
                m3940();
            } else {
                m3943();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f3590 != null) {
            Rect rect = new Rect();
            this.f3590.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                m3943();
                return true;
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (getMinHeight() != i) {
                setMinHeight(i);
            }
            if (getMinWidth() != i) {
                setMinWidth(i);
            }
        } else {
            setMinHeight(i);
            setMinWidth(i);
        }
        m3937(i2, i3, i2, i3);
        m3943();
        return true;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public boolean m3947() {
        C1044 c1044 = this.f3589;
        return c1044 != null && c1044.m4052();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public boolean m3948() {
        C1044 c1044 = this.f3589;
        return c1044 != null && c1044.m4054();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public boolean m3949() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f3592;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.f3601.m8960(1, 1);
        return z;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public boolean m3950() {
        return this.f3598;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        int i2 = f3585;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        this.f3602 = new Rect();
        this.f3603 = new RectF();
        this.f3604 = new C1028();
        Context context2 = getContext();
        m3922(attributeSet);
        C1044 c1044M3991 = C1044.m3991(context2, attributeSet, i, i2);
        m3935(context2, attributeSet, i);
        setChipDrawable(c1044M3991);
        c1044M3991.m7682(C2377.m6376(this));
        TypedArray typedArrayM4559 = C1170.m4559(context2, attributeSet, C2805.f8713, i, i2, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(C2852.m7593(context2, typedArrayM4559, C2805.f8721));
        }
        boolean zHasValue = typedArrayM4559.hasValue(C2805.f8374);
        typedArrayM4559.recycle();
        this.f3601 = new C1030(this);
        m3942();
        if (!zHasValue) {
            m3936();
        }
        setChecked(this.f3594);
        setText(c1044M3991.m4047());
        setEllipsize(c1044M3991.m4041());
        m3939();
        if (!this.f3589.m4121()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m3938();
        if (m3950()) {
            setMinHeight(this.f3600);
        }
        this.f3599 = C2377.m6297(this);
    }

    public void setCloseIconVisible(boolean z) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4098(z);
        }
        m3942();
    }

    public void setCheckedIconVisible(boolean z) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4063(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4077(z);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4115(i);
        }
        m3939();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C1044 c1044 = this.f3589;
        if (c1044 != null) {
            c1044.m4115(i);
        }
        m3939();
    }
}
