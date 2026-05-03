package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.C1166;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1172;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p001.C1825;
import p053.C2805;
import p054.C2813;
import p056.C2827;
import p060.C2841;
import p062.C2843;
import p068.C2852;
import p068.C2853;
import p069.C2861;
import p071.C2872;
import p078.C2966;
import p137.C4416;
import p139.C4470;
import p139.InterfaceC4450;

/* JADX INFO: renamed from: com.google.android.material.chip.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1044 extends C2872 implements InterfaceC4450, Drawable.Callback, C1166.InterfaceC1168 {

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    private static final int[] f3620 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    private static final ShapeDrawable f3621 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private float f3622;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private float f3623;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private float f3624;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private float f3625;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private float f3626;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private float f3627;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private float f3628;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private float f3629;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private float f3630;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private final Context f3631;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private final Paint f3632;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private final Paint f3633;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private final Paint.FontMetrics f3634;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private final RectF f3635;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private final PointF f3636;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private final Path f3637;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private final C1166 f3638;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private int f3639;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private int f3640;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private int f3641;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    private int f3642;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private int f3643;

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private int f3644;

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private boolean f3645;

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    private int f3646;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private int f3647;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private float f3648;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    private ColorFilter f3649;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private PorterDuffColorFilter f3650;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private ColorStateList f3651;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private PorterDuff.Mode f3652;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private int[] f3653;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private boolean f3654;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    private ColorStateList f3655;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    private WeakReference<InterfaceC1045> f3656;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    private TextUtils.TruncateAt f3657;

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    private boolean f3658;

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    private int f3659;

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    private boolean f3660;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private ColorStateList f3661;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private CharSequence f3662;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private ColorStateList f3663;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private Drawable f3664;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private float f3665;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private ColorStateList f3666;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private boolean f3667;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean f3668;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private Drawable f3669;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private Drawable f3670;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private ColorStateList f3671;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private CharSequence f3672;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private boolean f3673;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private C2813 f3674;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private ColorStateList f3675;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private float f3676;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private boolean f3677;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private float f3678;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private boolean f3679;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private Drawable f3680;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private ColorStateList f3681;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private C2813 f3682;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private ColorStateList f3683;

    /* JADX INFO: renamed from: com.google.android.material.chip.ˊ$ʻ, reason: contains not printable characters */
    public interface InterfaceC1045 {
        /* JADX INFO: renamed from: ʻ */
        void mo3945();
    }

    private C1044(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f3622 = -1.0f;
        this.f3632 = new Paint(1);
        this.f3634 = new Paint.FontMetrics();
        this.f3635 = new RectF();
        this.f3636 = new PointF();
        this.f3637 = new Path();
        this.f3647 = 255;
        this.f3652 = PorterDuff.Mode.SRC_IN;
        this.f3656 = new WeakReference<>(null);
        m7667(context);
        this.f3631 = context;
        C1166 c1166 = new C1166(this);
        this.f3638 = c1166;
        this.f3662 = "";
        c1166.m4546().density = context.getResources().getDisplayMetrics().density;
        this.f3633 = null;
        int[] iArr = f3620;
        setState(iArr);
        m4095(iArr);
        this.f3658 = true;
        if (C2861.f8808) {
            f3621.setTint(-1);
        }
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private void m3983(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C4470.m10024(drawable, C4470.m10017(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f3670) {
            if (drawable.isStateful()) {
                drawable.setState(m4038());
            }
            C4470.m10026(drawable, this.f3671);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.f3664;
        if (drawable == drawable2 && this.f3668) {
            C4470.m10026(drawable2, this.f3666);
        }
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m3984(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m4012() || m4011()) {
            float f = this.f3623 + this.f3624;
            float fM4002 = m4002();
            if (C4470.m10017(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fM4002;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fM4002;
            }
            float fM4001 = m4001();
            float fExactCenterY = rect.exactCenterY() - (fM4001 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM4001;
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private void m3985(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m4013()) {
            float f = this.f3630 + this.f3629 + this.f3678 + this.f3628 + this.f3627;
            if (C4470.m10017(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private void m3986(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m4013()) {
            float f = this.f3630 + this.f3629;
            if (C4470.m10017(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f3678;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f3678;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.f3678;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private void m3987(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m4013()) {
            float f = this.f3630 + this.f3629 + this.f3678 + this.f3628 + this.f3627;
            if (C4470.m10017(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private void m3988(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f3662 != null) {
            float fM4018 = this.f3623 + m4018() + this.f3626;
            float fM4019 = this.f3630 + m4019() + this.f3627;
            if (C4470.m10017(this) == 0) {
                rectF.left = rect.left + fM4018;
                rectF.right = rect.right - fM4019;
            } else {
                rectF.left = rect.left + fM4019;
                rectF.right = rect.right - fM4018;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private float m3989() {
        this.f3638.m4546().getFontMetrics(this.f3634);
        Paint.FontMetrics fontMetrics = this.f3634;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private boolean m3990() {
        return this.f3679 && this.f3680 != null && this.f3677;
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    public static C1044 m3991(Context context, AttributeSet attributeSet, int i, int i2) {
        C1044 c1044 = new C1044(context, attributeSet, i, i2);
        c1044.m4008(attributeSet, i, i2);
        return c1044;
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private void m3992(Canvas canvas, Rect rect) {
        if (m4011()) {
            m3984(rect, this.f3635);
            RectF rectF = this.f3635;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f3680.setBounds(0, 0, (int) this.f3635.width(), (int) this.f3635.height());
            this.f3680.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    private void m3993(Canvas canvas, Rect rect) {
        if (this.f3660) {
            return;
        }
        this.f3632.setColor(this.f3640);
        this.f3632.setStyle(Paint.Style.FILL);
        this.f3632.setColorFilter(m4003());
        this.f3635.set(rect);
        canvas.drawRoundRect(this.f3635, m4024(), m4024(), this.f3632);
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private void m3994(Canvas canvas, Rect rect) {
        if (m4012()) {
            m3984(rect, this.f3635);
            RectF rectF = this.f3635;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f3664.setBounds(0, 0, (int) this.f3635.width(), (int) this.f3635.height());
            this.f3664.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    private void m3995(Canvas canvas, Rect rect) {
        if (this.f3648 <= 0.0f || this.f3660) {
            return;
        }
        this.f3632.setColor(this.f3642);
        this.f3632.setStyle(Paint.Style.STROKE);
        if (!this.f3660) {
            this.f3632.setColorFilter(m4003());
        }
        RectF rectF = this.f3635;
        float f = rect.left;
        float f2 = this.f3648;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.f3622 - (this.f3648 / 2.0f);
        canvas.drawRoundRect(this.f3635, f3, f3, this.f3632);
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private void m3996(Canvas canvas, Rect rect) {
        if (this.f3660) {
            return;
        }
        this.f3632.setColor(this.f3639);
        this.f3632.setStyle(Paint.Style.FILL);
        this.f3635.set(rect);
        canvas.drawRoundRect(this.f3635, m4024(), m4024(), this.f3632);
    }

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private void m3997(Canvas canvas, Rect rect) {
        if (m4013()) {
            m3986(rect, this.f3635);
            RectF rectF = this.f3635;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f3670.setBounds(0, 0, (int) this.f3635.width(), (int) this.f3635.height());
            if (C2861.f8808) {
                this.f3669.setBounds(this.f3670.getBounds());
                this.f3669.jumpToCurrentState();
                this.f3669.draw(canvas);
            } else {
                this.f3670.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private void m3998(Canvas canvas, Rect rect) {
        this.f3632.setColor(this.f3643);
        this.f3632.setStyle(Paint.Style.FILL);
        this.f3635.set(rect);
        if (!this.f3660) {
            canvas.drawRoundRect(this.f3635, m4024(), m4024(), this.f3632);
        } else {
            m7666(new RectF(rect), this.f3637);
            super.m7672(canvas, this.f3632, this.f3637, m7678());
        }
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private void m3999(Canvas canvas, Rect rect) {
        Paint paint = this.f3633;
        if (paint != null) {
            paint.setColor(C4416.m9883(-16777216, 127));
            canvas.drawRect(rect, this.f3633);
            if (m4012() || m4011()) {
                m3984(rect, this.f3635);
                canvas.drawRect(this.f3635, this.f3633);
            }
            if (this.f3662 != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f3633);
            }
            if (m4013()) {
                m3986(rect, this.f3635);
                canvas.drawRect(this.f3635, this.f3633);
            }
            this.f3633.setColor(C4416.m9883(-65536, 127));
            m3985(rect, this.f3635);
            canvas.drawRect(this.f3635, this.f3633);
            this.f3633.setColor(C4416.m9883(-16711936, 127));
            m3987(rect, this.f3635);
            canvas.drawRect(this.f3635, this.f3633);
        }
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private void m4000(Canvas canvas, Rect rect) {
        if (this.f3662 != null) {
            Paint.Align alignM4020 = m4020(rect, this.f3636);
            m3988(rect, this.f3635);
            if (this.f3638.m4545() != null) {
                this.f3638.m4546().drawableState = getState();
                this.f3638.m4551(this.f3631);
            }
            this.f3638.m4546().setTextAlign(alignM4020);
            int iSave = 0;
            boolean z = Math.round(this.f3638.m4547(m4047().toString())) > Math.round(this.f3635.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.f3635);
            }
            CharSequence charSequenceEllipsize = this.f3662;
            if (z && this.f3657 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f3638.m4546(), this.f3635.width(), this.f3657);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f3636;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f3638.m4546());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: ʽʿ, reason: contains not printable characters */
    private float m4001() {
        Drawable drawable = this.f3645 ? this.f3680 : this.f3664;
        float fCeil = this.f3665;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(C1172.m4565(this.f3631, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: ʽˆ, reason: contains not printable characters */
    private float m4002() {
        Drawable drawable = this.f3645 ? this.f3680 : this.f3664;
        float f = this.f3665;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: ʽᐧ, reason: contains not printable characters */
    private ColorFilter m4003() {
        ColorFilter colorFilter = this.f3649;
        return colorFilter != null ? colorFilter : this.f3650;
    }

    /* JADX INFO: renamed from: ʽᵎ, reason: contains not printable characters */
    private static boolean m4004(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʽﹳ, reason: contains not printable characters */
    private static boolean m4005(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: ʽﹶ, reason: contains not printable characters */
    private static boolean m4006(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: ʽﾞ, reason: contains not printable characters */
    private static boolean m4007(C2853 c2853) {
        ColorStateList colorStateList;
        return (c2853 == null || (colorStateList = c2853.f8782) == null || !colorStateList.isStateful()) ? false : true;
    }

    /* JADX INFO: renamed from: ʾʻ, reason: contains not printable characters */
    private void m4008(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayM4559 = C1170.m4559(this.f3631, attributeSet, C2805.f8713, i, i2, new int[0]);
        this.f3660 = typedArrayM4559.hasValue(C2805.f8374);
        m4010(C2852.m7593(this.f3631, typedArrayM4559, C2805.f8359));
        m4064(C2852.m7593(this.f3631, typedArrayM4559, C2805.f8346));
        m4078(typedArrayM4559.getDimension(C2805.f8354, 0.0f));
        int i3 = C2805.f8347;
        if (typedArrayM4559.hasValue(i3)) {
            m4066(typedArrayM4559.getDimension(i3, 0.0f));
        }
        m4082(C2852.m7593(this.f3631, typedArrayM4559, C2805.f8357));
        m4084(typedArrayM4559.getDimension(C2805.f8358, 0.0f));
        m4108(C2852.m7593(this.f3631, typedArrayM4559, C2805.f8373));
        m4113(typedArrayM4559.getText(C2805.f8340));
        C2853 c2853M7598 = C2852.m7598(this.f3631, typedArrayM4559, C2805.f8717);
        c2853M7598.f8795 = typedArrayM4559.getDimension(C2805.f8719, c2853M7598.f8795);
        m4114(c2853M7598);
        int i4 = typedArrayM4559.getInt(C2805.f8707, 0);
        if (i4 == 1) {
            m4100(TextUtils.TruncateAt.START);
        } else if (i4 == 2) {
            m4100(TextUtils.TruncateAt.MIDDLE);
        } else if (i4 == 3) {
            m4100(TextUtils.TruncateAt.END);
        }
        m4077(typedArrayM4559.getBoolean(C2805.f8353, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m4077(typedArrayM4559.getBoolean(C2805.f8350, false));
        }
        m4070(C2852.m7596(this.f3631, typedArrayM4559, C2805.f8349));
        int i5 = C2805.f8352;
        if (typedArrayM4559.hasValue(i5)) {
            m4074(C2852.m7593(this.f3631, typedArrayM4559, i5));
        }
        m4072(typedArrayM4559.getDimension(C2805.f8351, -1.0f));
        m4098(typedArrayM4559.getBoolean(C2805.f8368, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m4098(typedArrayM4559.getBoolean(C2805.f8361, false));
        }
        m4086(C2852.m7596(this.f3631, typedArrayM4559, C2805.f8360));
        m4096(C2852.m7593(this.f3631, typedArrayM4559, C2805.f8367));
        m4091(typedArrayM4559.getDimension(C2805.f8363, 0.0f));
        m4056(typedArrayM4559.getBoolean(C2805.f8341, false));
        m4063(typedArrayM4559.getBoolean(C2805.f8345, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m4063(typedArrayM4559.getBoolean(C2805.f8343, false));
        }
        m4058(C2852.m7596(this.f3631, typedArrayM4559, C2805.f8342));
        int i6 = C2805.f8344;
        if (typedArrayM4559.hasValue(i6)) {
            m4060(C2852.m7593(this.f3631, typedArrayM4559, i6));
        }
        m4111(C2813.m7525(this.f3631, typedArrayM4559, C2805.f8375));
        m4101(C2813.m7525(this.f3631, typedArrayM4559, C2805.f8370));
        m4080(typedArrayM4559.getDimension(C2805.f8356, 0.0f));
        m4105(typedArrayM4559.getDimension(C2805.f8372, 0.0f));
        m4103(typedArrayM4559.getDimension(C2805.f8371, 0.0f));
        m4118(typedArrayM4559.getDimension(C2805.f8377, 0.0f));
        m4116(typedArrayM4559.getDimension(C2805.f8376, 0.0f));
        m4093(typedArrayM4559.getDimension(C2805.f8365, 0.0f));
        m4088(typedArrayM4559.getDimension(C2805.f8362, 0.0f));
        m4068(typedArrayM4559.getDimension(C2805.f8348, 0.0f));
        m4107(typedArrayM4559.getDimensionPixelSize(C2805.f8723, Integer.MAX_VALUE));
        typedArrayM4559.recycle();
    }

    /* JADX INFO: renamed from: ʾʽ, reason: contains not printable characters */
    private boolean m4009(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f3683;
        int iM7669 = m7669(colorStateList != null ? colorStateList.getColorForState(iArr, this.f3639) : 0);
        boolean state = true;
        if (this.f3639 != iM7669) {
            this.f3639 = iM7669;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f3675;
        int iM76692 = m7669(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f3640) : 0);
        if (this.f3640 != iM76692) {
            this.f3640 = iM76692;
            zOnStateChange = true;
        }
        int iM7573 = C2841.m7573(iM7669, iM76692);
        if ((this.f3641 != iM7573) | (m7683() == null)) {
            this.f3641 = iM7573;
            m7673(ColorStateList.valueOf(iM7573));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f3661;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f3642) : 0;
        if (this.f3642 != colorForState) {
            this.f3642 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f3655 == null || !C2861.m7617(iArr)) ? 0 : this.f3655.getColorForState(iArr, this.f3643);
        if (this.f3643 != colorForState2) {
            this.f3643 = colorForState2;
            if (this.f3654) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f3638.m4545() == null || this.f3638.m4545().f8782 == null) ? 0 : this.f3638.m4545().f8782.getColorForState(iArr, this.f3644);
        if (this.f3644 != colorForState3) {
            this.f3644 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = m4004(getState(), R.attr.state_checked) && this.f3677;
        if (this.f3645 == z2 || this.f3680 == null) {
            z = false;
        } else {
            float fM4018 = m4018();
            this.f3645 = z2;
            if (fM4018 != m4018()) {
                zOnStateChange = true;
                z = true;
            } else {
                zOnStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.f3651;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f3646) : 0;
        if (this.f3646 != colorForState4) {
            this.f3646 = colorForState4;
            this.f3650 = C2843.m7576(this, this.f3651, this.f3652);
        } else {
            state = zOnStateChange;
        }
        if (m4006(this.f3664)) {
            state |= this.f3664.setState(iArr);
        }
        if (m4006(this.f3680)) {
            state |= this.f3680.setState(iArr);
        }
        if (m4006(this.f3670)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f3670.setState(iArr3);
        }
        if (C2861.f8808 && m4006(this.f3669)) {
            state |= this.f3669.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            m4055();
        }
        return state;
    }

    /* JADX INFO: renamed from: ʿˎ, reason: contains not printable characters */
    private void m4010(ColorStateList colorStateList) {
        if (this.f3683 != colorStateList) {
            this.f3683 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ˆﹶ, reason: contains not printable characters */
    private boolean m4011() {
        return this.f3679 && this.f3680 != null && this.f3645;
    }

    /* JADX INFO: renamed from: ˆﾞ, reason: contains not printable characters */
    private boolean m4012() {
        return this.f3673 && this.f3664 != null;
    }

    /* JADX INFO: renamed from: ˈʻ, reason: contains not printable characters */
    private boolean m4013() {
        return this.f3667 && this.f3670 != null;
    }

    /* JADX INFO: renamed from: ˈʼ, reason: contains not printable characters */
    private void m4014(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: ˈʽ, reason: contains not printable characters */
    private void m4015() {
        this.f3655 = this.f3654 ? C2861.m7616(this.f3663) : null;
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: ˈʾ, reason: contains not printable characters */
    private void m4016() {
        this.f3669 = new RippleDrawable(C2861.m7616(m4045()), this.f3670, f3621);
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.f3647;
        int iM7557 = i < 255 ? C2827.m7557(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        m3996(canvas, bounds);
        m3993(canvas, bounds);
        if (this.f3660) {
            super.draw(canvas);
        }
        m3995(canvas, bounds);
        m3998(canvas, bounds);
        m3994(canvas, bounds);
        m3992(canvas, bounds);
        if (this.f3658) {
            m4000(canvas, bounds);
        }
        m3997(canvas, bounds);
        m3999(canvas, bounds);
        if (this.f3647 < 255) {
            canvas.restoreToCount(iM7557);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3647;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f3649;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f3676;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f3623 + m4018() + this.f3626 + this.f3638.m4547(m4047().toString()) + this.f3627 + m4019() + this.f3630), this.f3659);
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f3660) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f3622);
        } else {
            outline.setRoundRect(bounds, this.f3622);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m4005(this.f3683) || m4005(this.f3675) || m4005(this.f3661) || (this.f3654 && m4005(this.f3655)) || m4007(this.f3638.m4545()) || m3990() || m4006(this.f3664) || m4006(this.f3680) || m4005(this.f3651);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m4012()) {
            zOnLayoutDirectionChanged |= C4470.m10024(this.f3664, i);
        }
        if (m4011()) {
            zOnLayoutDirectionChanged |= C4470.m10024(this.f3680, i);
        }
        if (m4013()) {
            zOnLayoutDirectionChanged |= C4470.m10024(this.f3670, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (m4012()) {
            zOnLevelChange |= this.f3664.setLevel(i);
        }
        if (m4011()) {
            zOnLevelChange |= this.f3680.setLevel(i);
        }
        if (m4013()) {
            zOnLevelChange |= this.f3670.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable, com.google.android.material.internal.C1166.InterfaceC1168
    public boolean onStateChange(int[] iArr) {
        if (this.f3660) {
            super.onStateChange(iArr);
        }
        return m4009(iArr, m4038());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f3647 != i) {
            this.f3647 = i;
            invalidateSelf();
        }
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f3649 != colorFilter) {
            this.f3649 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        if (this.f3651 != colorStateList) {
            this.f3651 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p071.C2872, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f3652 != mode) {
            this.f3652 = mode;
            this.f3650 = C2843.m7576(this, this.f3651, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m4012()) {
            visible |= this.f3664.setVisible(z, z2);
        }
        if (m4011()) {
            visible |= this.f3680.setVisible(z, z2);
        }
        if (m4013()) {
            visible |= this.f3670.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    @Override // com.google.android.material.internal.C1166.InterfaceC1168
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo4017() {
        m4055();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    float m4018() {
        if (m4012() || m4011()) {
            return this.f3624 + m4002() + this.f3625;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    float m4019() {
        if (m4013()) {
            return this.f3628 + this.f3678 + this.f3629;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    Paint.Align m4020(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f3662 != null) {
            float fM4018 = this.f3623 + m4018() + this.f3626;
            if (C4470.m10017(this) == 0) {
                pointF.x = rect.left + fM4018;
            } else {
                pointF.x = rect.right - fM4018;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m3989();
        }
        return align;
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    public Drawable m4021() {
        return this.f3680;
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    public ColorStateList m4022() {
        return this.f3681;
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    public ColorStateList m4023() {
        return this.f3675;
    }

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    public float m4024() {
        return this.f3660 ? m7664() : this.f3622;
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public float m4025() {
        return this.f3630;
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public Drawable m4026() {
        Drawable drawable = this.f3664;
        if (drawable != null) {
            return C4470.m10028(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public float m4027() {
        return this.f3665;
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    public ColorStateList m4028() {
        return this.f3666;
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public float m4029() {
        return this.f3676;
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public float m4030() {
        return this.f3623;
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public ColorStateList m4031() {
        return this.f3661;
    }

    /* JADX INFO: renamed from: ʼᵔ, reason: contains not printable characters */
    public float m4032() {
        return this.f3648;
    }

    /* JADX INFO: renamed from: ʼᵢ, reason: contains not printable characters */
    public Drawable m4033() {
        Drawable drawable = this.f3670;
        if (drawable != null) {
            return C4470.m10028(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼⁱ, reason: contains not printable characters */
    public CharSequence m4034() {
        return this.f3672;
    }

    /* JADX INFO: renamed from: ʼﹳ, reason: contains not printable characters */
    public float m4035() {
        return this.f3629;
    }

    /* JADX INFO: renamed from: ʼﹶ, reason: contains not printable characters */
    public float m4036() {
        return this.f3678;
    }

    /* JADX INFO: renamed from: ʼﾞ, reason: contains not printable characters */
    public float m4037() {
        return this.f3628;
    }

    /* JADX INFO: renamed from: ʽʻ, reason: contains not printable characters */
    public int[] m4038() {
        return this.f3653;
    }

    /* JADX INFO: renamed from: ʽʼ, reason: contains not printable characters */
    public ColorStateList m4039() {
        return this.f3671;
    }

    /* JADX INFO: renamed from: ʽʾ, reason: contains not printable characters */
    public void m4040(RectF rectF) {
        m3987(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: ʽˈ, reason: contains not printable characters */
    public TextUtils.TruncateAt m4041() {
        return this.f3657;
    }

    /* JADX INFO: renamed from: ʽˉ, reason: contains not printable characters */
    public C2813 m4042() {
        return this.f3682;
    }

    /* JADX INFO: renamed from: ʽˊ, reason: contains not printable characters */
    public float m4043() {
        return this.f3625;
    }

    /* JADX INFO: renamed from: ʽˋ, reason: contains not printable characters */
    public float m4044() {
        return this.f3624;
    }

    /* JADX INFO: renamed from: ʽˎ, reason: contains not printable characters */
    public ColorStateList m4045() {
        return this.f3663;
    }

    /* JADX INFO: renamed from: ʽˏ, reason: contains not printable characters */
    public C2813 m4046() {
        return this.f3674;
    }

    /* JADX INFO: renamed from: ʽˑ, reason: contains not printable characters */
    public CharSequence m4047() {
        return this.f3662;
    }

    /* JADX INFO: renamed from: ʽי, reason: contains not printable characters */
    public C2853 m4048() {
        return this.f3638.m4545();
    }

    /* JADX INFO: renamed from: ʽـ, reason: contains not printable characters */
    public float m4049() {
        return this.f3627;
    }

    /* JADX INFO: renamed from: ʽٴ, reason: contains not printable characters */
    public float m4050() {
        return this.f3626;
    }

    /* JADX INFO: renamed from: ʽᴵ, reason: contains not printable characters */
    public boolean m4051() {
        return this.f3654;
    }

    /* JADX INFO: renamed from: ʽᵔ, reason: contains not printable characters */
    public boolean m4052() {
        return this.f3677;
    }

    /* JADX INFO: renamed from: ʽᵢ, reason: contains not printable characters */
    public boolean m4053() {
        return m4006(this.f3670);
    }

    /* JADX INFO: renamed from: ʽⁱ, reason: contains not printable characters */
    public boolean m4054() {
        return this.f3667;
    }

    /* JADX INFO: renamed from: ʾʼ, reason: contains not printable characters */
    protected void m4055() {
        InterfaceC1045 interfaceC1045 = this.f3656.get();
        if (interfaceC1045 != null) {
            interfaceC1045.mo3945();
        }
    }

    /* JADX INFO: renamed from: ʾʿ, reason: contains not printable characters */
    public void m4056(boolean z) {
        if (this.f3677 != z) {
            this.f3677 = z;
            float fM4018 = m4018();
            if (!z && this.f3645) {
                this.f3645 = false;
            }
            float fM40182 = m4018();
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˆ, reason: contains not printable characters */
    public void m4057(int i) {
        m4056(this.f3631.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: ʾˈ, reason: contains not printable characters */
    public void m4058(Drawable drawable) {
        if (this.f3680 != drawable) {
            float fM4018 = m4018();
            this.f3680 = drawable;
            float fM40182 = m4018();
            m4014(this.f3680);
            m3983(this.f3680);
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ, reason: contains not printable characters */
    public void m4059(int i) {
        m4058(C2966.m7943(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʾˊ, reason: contains not printable characters */
    public void m4060(ColorStateList colorStateList) {
        if (this.f3681 != colorStateList) {
            this.f3681 = colorStateList;
            if (m3990()) {
                C4470.m10026(this.f3680, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʾˋ, reason: contains not printable characters */
    public void m4061(int i) {
        m4060(C2966.m7942(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʾˎ, reason: contains not printable characters */
    public void m4062(int i) {
        m4063(this.f3631.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: ʾˏ, reason: contains not printable characters */
    public void m4063(boolean z) {
        if (this.f3679 != z) {
            boolean zM4011 = m4011();
            this.f3679 = z;
            boolean zM40112 = m4011();
            if (zM4011 != zM40112) {
                if (zM40112) {
                    m3983(this.f3680);
                } else {
                    m4014(this.f3680);
                }
                invalidateSelf();
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˑ, reason: contains not printable characters */
    public void m4064(ColorStateList colorStateList) {
        if (this.f3675 != colorStateList) {
            this.f3675 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʾי, reason: contains not printable characters */
    public void m4065(int i) {
        m4064(C2966.m7942(this.f3631, i));
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public void m4066(float f) {
        if (this.f3622 != f) {
            this.f3622 = f;
            setShapeAppearanceModel(m7654().m7718(f));
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public void m4067(int i) {
        m4066(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    public void m4068(float f) {
        if (this.f3630 != f) {
            this.f3630 = f;
            invalidateSelf();
            m4055();
        }
    }

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public void m4069(int i) {
        m4068(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    public void m4070(Drawable drawable) {
        Drawable drawableM4026 = m4026();
        if (drawableM4026 != drawable) {
            float fM4018 = m4018();
            this.f3664 = drawable != null ? C4470.m10029(drawable).mutate() : null;
            float fM40182 = m4018();
            m4014(drawableM4026);
            if (m4012()) {
                m3983(this.f3664);
            }
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
    public void m4071(int i) {
        m4070(C2966.m7943(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public void m4072(float f) {
        if (this.f3665 != f) {
            float fM4018 = m4018();
            this.f3665 = f;
            float fM40182 = m4018();
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    public void m4073(int i) {
        m4072(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    public void m4074(ColorStateList colorStateList) {
        this.f3668 = true;
        if (this.f3666 != colorStateList) {
            this.f3666 = colorStateList;
            if (m4012()) {
                C4470.m10026(this.f3664, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    public void m4075(int i) {
        m4074(C2966.m7942(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    public void m4076(int i) {
        m4077(this.f3631.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    public void m4077(boolean z) {
        if (this.f3673 != z) {
            boolean zM4012 = m4012();
            this.f3673 = z;
            boolean zM40122 = m4012();
            if (zM4012 != zM40122) {
                if (zM40122) {
                    m3983(this.f3664);
                } else {
                    m4014(this.f3664);
                }
                invalidateSelf();
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    public void m4078(float f) {
        if (this.f3676 != f) {
            this.f3676 = f;
            invalidateSelf();
            m4055();
        }
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public void m4079(int i) {
        m4078(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    public void m4080(float f) {
        if (this.f3623 != f) {
            this.f3623 = f;
            invalidateSelf();
            m4055();
        }
    }

    /* JADX INFO: renamed from: ʿˆ, reason: contains not printable characters */
    public void m4081(int i) {
        m4080(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿˈ, reason: contains not printable characters */
    public void m4082(ColorStateList colorStateList) {
        if (this.f3661 != colorStateList) {
            this.f3661 = colorStateList;
            if (this.f3660) {
                m7660(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʿˉ, reason: contains not printable characters */
    public void m4083(int i) {
        m4082(C2966.m7942(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʿˊ, reason: contains not printable characters */
    public void m4084(float f) {
        if (this.f3648 != f) {
            this.f3648 = f;
            this.f3632.setStrokeWidth(f);
            if (this.f3660) {
                super.m7661(f);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʿˋ, reason: contains not printable characters */
    public void m4085(int i) {
        m4084(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿˏ, reason: contains not printable characters */
    public void m4086(Drawable drawable) {
        Drawable drawableM4033 = m4033();
        if (drawableM4033 != drawable) {
            float fM4019 = m4019();
            this.f3670 = drawable != null ? C4470.m10029(drawable).mutate() : null;
            if (C2861.f8808) {
                m4016();
            }
            float fM40192 = m4019();
            m4014(drawableM4033);
            if (m4013()) {
                m3983(this.f3670);
            }
            invalidateSelf();
            if (fM4019 != fM40192) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿˑ, reason: contains not printable characters */
    public void m4087(CharSequence charSequence) {
        if (this.f3672 != charSequence) {
            this.f3672 = C1825.m5518().m5523(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    public void m4088(float f) {
        if (this.f3629 != f) {
            this.f3629 = f;
            invalidateSelf();
            if (m4013()) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    public void m4089(int i) {
        m4088(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    public void m4090(int i) {
        m4086(C2966.m7943(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    public void m4091(float f) {
        if (this.f3678 != f) {
            this.f3678 = f;
            invalidateSelf();
            if (m4013()) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public void m4092(int i) {
        m4091(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    public void m4093(float f) {
        if (this.f3628 != f) {
            this.f3628 = f;
            invalidateSelf();
            if (m4013()) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    public void m4094(int i) {
        m4093(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    public boolean m4095(int[] iArr) {
        if (Arrays.equals(this.f3653, iArr)) {
            return false;
        }
        this.f3653 = iArr;
        if (m4013()) {
            return m4009(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    public void m4096(ColorStateList colorStateList) {
        if (this.f3671 != colorStateList) {
            this.f3671 = colorStateList;
            if (m4013()) {
                C4470.m10026(this.f3670, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    public void m4097(int i) {
        m4096(C2966.m7942(this.f3631, i));
    }

    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    public void m4098(boolean z) {
        if (this.f3667 != z) {
            boolean zM4013 = m4013();
            this.f3667 = z;
            boolean zM40132 = m4013();
            if (zM4013 != zM40132) {
                if (zM40132) {
                    m3983(this.f3670);
                } else {
                    m4014(this.f3670);
                }
                invalidateSelf();
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public void m4099(InterfaceC1045 interfaceC1045) {
        this.f3656 = new WeakReference<>(interfaceC1045);
    }

    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    public void m4100(TextUtils.TruncateAt truncateAt) {
        this.f3657 = truncateAt;
    }

    /* JADX INFO: renamed from: ˆʼ, reason: contains not printable characters */
    public void m4101(C2813 c2813) {
        this.f3682 = c2813;
    }

    /* JADX INFO: renamed from: ˆʽ, reason: contains not printable characters */
    public void m4102(int i) {
        m4101(C2813.m7526(this.f3631, i));
    }

    /* JADX INFO: renamed from: ˆʾ, reason: contains not printable characters */
    public void m4103(float f) {
        if (this.f3625 != f) {
            float fM4018 = m4018();
            this.f3625 = f;
            float fM40182 = m4018();
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ˆʿ, reason: contains not printable characters */
    public void m4104(int i) {
        m4103(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ˆˈ, reason: contains not printable characters */
    public void m4105(float f) {
        if (this.f3624 != f) {
            float fM4018 = m4018();
            this.f3624 = f;
            float fM40182 = m4018();
            invalidateSelf();
            if (fM4018 != fM40182) {
                m4055();
            }
        }
    }

    /* JADX INFO: renamed from: ˆˉ, reason: contains not printable characters */
    public void m4106(int i) {
        m4105(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ˆˊ, reason: contains not printable characters */
    public void m4107(int i) {
        this.f3659 = i;
    }

    /* JADX INFO: renamed from: ˆˋ, reason: contains not printable characters */
    public void m4108(ColorStateList colorStateList) {
        if (this.f3663 != colorStateList) {
            this.f3663 = colorStateList;
            m4015();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ˆˎ, reason: contains not printable characters */
    public void m4109(int i) {
        m4108(C2966.m7942(this.f3631, i));
    }

    /* JADX INFO: renamed from: ˆˏ, reason: contains not printable characters */
    void m4110(boolean z) {
        this.f3658 = z;
    }

    /* JADX INFO: renamed from: ˆˑ, reason: contains not printable characters */
    public void m4111(C2813 c2813) {
        this.f3674 = c2813;
    }

    /* JADX INFO: renamed from: ˆי, reason: contains not printable characters */
    public void m4112(int i) {
        m4111(C2813.m7526(this.f3631, i));
    }

    /* JADX INFO: renamed from: ˆـ, reason: contains not printable characters */
    public void m4113(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f3662, charSequence)) {
            return;
        }
        this.f3662 = charSequence;
        this.f3638.m4550(true);
        invalidateSelf();
        m4055();
    }

    /* JADX INFO: renamed from: ˆٴ, reason: contains not printable characters */
    public void m4114(C2853 c2853) {
        this.f3638.m4549(c2853, this.f3631);
    }

    /* JADX INFO: renamed from: ˆᐧ, reason: contains not printable characters */
    public void m4115(int i) {
        m4114(new C2853(this.f3631, i));
    }

    /* JADX INFO: renamed from: ˆᴵ, reason: contains not printable characters */
    public void m4116(float f) {
        if (this.f3627 != f) {
            this.f3627 = f;
            invalidateSelf();
            m4055();
        }
    }

    /* JADX INFO: renamed from: ˆᵎ, reason: contains not printable characters */
    public void m4117(int i) {
        m4116(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ˆᵔ, reason: contains not printable characters */
    public void m4118(float f) {
        if (this.f3626 != f) {
            this.f3626 = f;
            invalidateSelf();
            m4055();
        }
    }

    /* JADX INFO: renamed from: ˆᵢ, reason: contains not printable characters */
    public void m4119(int i) {
        m4118(this.f3631.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ˆⁱ, reason: contains not printable characters */
    public void m4120(boolean z) {
        if (this.f3654 != z) {
            this.f3654 = z;
            m4015();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ˆﹳ, reason: contains not printable characters */
    boolean m4121() {
        return this.f3658;
    }
}
