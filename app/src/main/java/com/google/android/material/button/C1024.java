package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.appcompat.widget.C0345;
import com.google.android.material.internal.C1172;
import p028.C2377;
import p053.C2796;
import p053.C2805;
import p060.C2841;
import p068.C2852;
import p069.C2858;
import p069.C2861;
import p071.C2872;
import p071.C2879;
import p071.InterfaceC2900;
import p139.C4470;

/* JADX INFO: renamed from: com.google.android.material.button.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1024 {

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private static final boolean f3558;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final MaterialButton f3559;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C2879 f3560;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3561;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f3562;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f3563;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f3564;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3565;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f3566;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private PorterDuff.Mode f3567;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ColorStateList f3568;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ColorStateList f3569;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ColorStateList f3570;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Drawable f3571;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f3572 = false;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f3573 = false;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f3574 = false;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f3575;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private LayerDrawable f3576;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f3577;

    static {
        f3558 = Build.VERSION.SDK_INT >= 21;
    }

    C1024(MaterialButton materialButton, C2879 c2879) {
        this.f3559 = materialButton;
        this.f3560 = c2879;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Drawable m3881() {
        C2872 c2872 = new C2872(this.f3560);
        c2872.m7667(this.f3559.getContext());
        C4470.m10026(c2872, this.f3568);
        PorterDuff.Mode mode = this.f3567;
        if (mode != null) {
            C4470.m10027(c2872, mode);
        }
        c2872.m7659(this.f3566, this.f3569);
        C2872 c28722 = new C2872(this.f3560);
        c28722.setTint(0);
        c28722.m7658(this.f3566, this.f3572 ? C2841.m7571(this.f3559, C2796.f8159) : 0);
        if (f3558) {
            C2872 c28723 = new C2872(this.f3560);
            this.f3571 = c28723;
            C4470.m10025(c28723, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C2861.m7616(this.f3570), m3887(new LayerDrawable(new Drawable[]{c28722, c2872})), this.f3571);
            this.f3576 = rippleDrawable;
            return rippleDrawable;
        }
        C2858 c2858 = new C2858(this.f3560);
        this.f3571 = c2858;
        C4470.m10026(c2858, C2861.m7616(this.f3570));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c28722, c2872, this.f3571});
        this.f3576 = layerDrawable;
        return m3887(layerDrawable);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m3882(int i, int i2) {
        int iM6343 = C2377.m6343(this.f3559);
        int paddingTop = this.f3559.getPaddingTop();
        int iM6361 = C2377.m6361(this.f3559);
        int paddingBottom = this.f3559.getPaddingBottom();
        int i3 = this.f3563;
        int i4 = this.f3564;
        this.f3564 = i2;
        this.f3563 = i;
        if (!this.f3573) {
            m3884();
        }
        C2377.m6329(this.f3559, iM6343, (paddingTop + i) - i3, iM6361, (paddingBottom + i2) - i4);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private void m3883(C2879 c2879) {
        if (m3895() != null) {
            m3895().setShapeAppearanceModel(c2879);
        }
        if (m3888() != null) {
            m3888().setShapeAppearanceModel(c2879);
        }
        if (m3894() != null) {
            m3894().setShapeAppearanceModel(c2879);
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m3884() {
        this.f3559.setInternalBackground(m3881());
        C2872 c2872M3895 = m3895();
        if (c2872M3895 != null) {
            c2872M3895.m7682(this.f3577);
        }
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m3885() {
        C2872 c2872M3895 = m3895();
        C2872 c2872M3888 = m3888();
        if (c2872M3895 != null) {
            c2872M3895.m7659(this.f3566, this.f3569);
            if (c2872M3888 != null) {
                c2872M3888.m7658(this.f3566, this.f3572 ? C2841.m7571(this.f3559, C2796.f8159) : 0);
            }
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C2872 m3886(boolean z) {
        LayerDrawable layerDrawable = this.f3576;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f3558 ? (C2872) ((LayerDrawable) ((InsetDrawable) this.f3576.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (C2872) this.f3576.getDrawable(!z ? 1 : 0);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private InsetDrawable m3887(Drawable drawable) {
        return new InsetDrawable(drawable, this.f3561, this.f3563, this.f3562, this.f3564);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C2872 m3888() {
        return m3886(true);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void m3889(ColorStateList colorStateList) {
        if (this.f3568 != colorStateList) {
            this.f3568 = colorStateList;
            if (m3895() != null) {
                C4470.m10026(m3895(), this.f3568);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int m3890() {
        return this.f3565;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m3891() {
        return this.f3564;
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    void m3892(PorterDuff.Mode mode) {
        if (this.f3567 != mode) {
            this.f3567 = mode;
            if (m3895() == null || this.f3567 == null) {
                return;
            }
            C4470.m10027(m3895(), this.f3567);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m3893() {
        return this.f3563;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public InterfaceC2900 m3894() {
        LayerDrawable layerDrawable = this.f3576;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f3576.getNumberOfLayers() > 2 ? (InterfaceC2900) this.f3576.getDrawable(2) : (InterfaceC2900) this.f3576.getDrawable(1);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    C2872 m3895() {
        return m3886(false);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    ColorStateList m3896() {
        return this.f3570;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C2879 m3897() {
        return this.f3560;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    ColorStateList m3898() {
        return this.f3569;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int m3899() {
        return this.f3566;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    ColorStateList m3900() {
        return this.f3568;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    PorterDuff.Mode m3901() {
        return this.f3567;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean m3902() {
        return this.f3573;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m3903(int i, int i2) {
        Drawable drawable = this.f3571;
        if (drawable != null) {
            drawable.setBounds(this.f3561, this.f3563, i2 - this.f3562, i - this.f3564);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean m3904() {
        return this.f3575;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m3905(TypedArray typedArray) {
        this.f3561 = typedArray.getDimensionPixelOffset(C2805.f8448, 0);
        this.f3562 = typedArray.getDimensionPixelOffset(C2805.f8449, 0);
        this.f3563 = typedArray.getDimensionPixelOffset(C2805.f8450, 0);
        this.f3564 = typedArray.getDimensionPixelOffset(C2805.f8451, 0);
        int i = C2805.f8455;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.f3565 = dimensionPixelSize;
            m3915(this.f3560.m7718(dimensionPixelSize));
            this.f3574 = true;
        }
        this.f3566 = typedArray.getDimensionPixelSize(C2805.f8465, 0);
        this.f3567 = C1172.m4568(typedArray.getInt(C2805.f8454, -1), PorterDuff.Mode.SRC_IN);
        this.f3568 = C2852.m7593(this.f3559.getContext(), typedArray, C2805.f8453);
        this.f3569 = C2852.m7593(this.f3559.getContext(), typedArray, C2805.f8464);
        this.f3570 = C2852.m7593(this.f3559.getContext(), typedArray, C2805.f8463);
        this.f3575 = typedArray.getBoolean(C2805.f8452, false);
        this.f3577 = typedArray.getDimensionPixelSize(C2805.f8456, 0);
        int iM6343 = C2377.m6343(this.f3559);
        int paddingTop = this.f3559.getPaddingTop();
        int iM6361 = C2377.m6361(this.f3559);
        int paddingBottom = this.f3559.getPaddingBottom();
        if (typedArray.hasValue(C2805.f8446)) {
            m3909();
        } else {
            m3884();
        }
        C2377.m6329(this.f3559, iM6343 + this.f3561, paddingTop + this.f3563, iM6361 + this.f3562, paddingBottom + this.f3564);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    void m3906(ColorStateList colorStateList) {
        if (this.f3569 != colorStateList) {
            this.f3569 = colorStateList;
            m3885();
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m3907(int i) {
        if (m3895() != null) {
            m3895().setTint(i);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m3908(int i) {
        if (this.f3566 != i) {
            this.f3566 = i;
            m3885();
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m3909() {
        this.f3573 = true;
        this.f3559.setSupportBackgroundTintList(this.f3568);
        this.f3559.setSupportBackgroundTintMode(this.f3567);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m3910(boolean z) {
        this.f3575 = z;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m3911(int i) {
        if (this.f3574 && this.f3565 == i) {
            return;
        }
        this.f3565 = i;
        this.f3574 = true;
        m3915(this.f3560.m7718(i));
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void m3912(int i) {
        m3882(this.f3563, i);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m3913(int i) {
        m3882(i, this.f3564);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    void m3914(ColorStateList colorStateList) {
        if (this.f3570 != colorStateList) {
            this.f3570 = colorStateList;
            boolean z = f3558;
            if (z && C0345.m1143(this.f3559.getBackground())) {
                C1022.m3879(this.f3559.getBackground()).setColor(C2861.m7616(colorStateList));
            } else {
                if (z || !(this.f3559.getBackground() instanceof C2858)) {
                    return;
                }
                ((C2858) this.f3559.getBackground()).setTintList(C2861.m7616(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m3915(C2879 c2879) {
        this.f3560 = c2879;
        m3883(c2879);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m3916(boolean z) {
        this.f3572 = z;
        m3885();
    }
}
