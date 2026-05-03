package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.material.internal.C1164;
import p001.C1848;
import p028.C2377;
import p028.C2480;
import p054.C2806;
import p055.C2825;
import p068.C2849;
import p068.C2853;
import p142.C4491;

/* JADX INFO: renamed from: com.google.android.material.internal.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1133 {

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private static final boolean f3929;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private static final Paint f3930;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final View f3931;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private CharSequence f3932;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private float f3933;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private float f3934;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private StaticLayout f3935;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private float f3936;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private float f3937;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private float f3938;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private CharSequence f3939;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f3944;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f3946;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f3947;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f3948;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private Bitmap f3949;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f3950;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean f3951;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float f3952;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private float f3953;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f3954;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private int[] f3955;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Rect f3956;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private float f3957;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final Rect f3958;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private final TextPaint f3959;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final RectF f3960;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean f3961;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private TimeInterpolator f3963;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private final TextPaint f3965;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private TimeInterpolator f3967;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private float f3969;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private ColorStateList f3970;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private Paint f3971;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private ColorStateList f3972;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private float f3973;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private float f3974;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private C2849 f3975;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private float f3976;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private CharSequence f3977;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private float f3978;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private float f3979;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private float f3980;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private float f3981;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private float f3982;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private ColorStateList f3983;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private float f3984;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private float f3985;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private Typeface f3986;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private float f3987;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private Typeface f3988;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private ColorStateList f3989;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private Typeface f3990;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private C2849 f3991;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f3962 = 16;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f3964 = 16;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private float f3966 = 15.0f;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private float f3968 = 15.0f;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private boolean f3945 = true;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private int f3940 = 1;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private float f3941 = 0.0f;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private float f3942 = 1.0f;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private int f3943 = C1164.f4050;

    /* JADX INFO: renamed from: com.google.android.material.internal.ʼ$ʻ, reason: contains not printable characters */
    class C1134 implements C2849.InterfaceC2850 {
        C1134() {
        }

        @Override // p068.C2849.InterfaceC2850
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4470(Typeface typeface) {
            C1133.this.m4457(typeface);
        }
    }

    static {
        f3929 = Build.VERSION.SDK_INT < 18;
        f3930 = null;
    }

    public C1133(View view) {
        this.f3931 = view;
        TextPaint textPaint = new TextPaint(129);
        this.f3959 = textPaint;
        this.f3965 = new TextPaint(textPaint);
        this.f3958 = new Rect();
        this.f3956 = new Rect();
        this.f3960 = new RectF();
        this.f3952 = m4421();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m4410(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private static boolean m4411(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private boolean m4412(Typeface typeface) {
        C2849 c2849 = this.f3991;
        if (c2849 != null) {
            c2849.m7588();
        }
        if (this.f3988 == typeface) {
            return false;
        }
        this.f3988 = typeface;
        return true;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private void m4413(float f) {
        m4425(f);
        boolean z = f3929 && this.f3953 != 1.0f;
        this.f3951 = z;
        if (z) {
            m4431();
        }
        C2377.m6306(this.f3931);
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private boolean m4414() {
        return this.f3940 > 1 && (!this.f3947 || this.f3948) && !this.f3951;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m4415(boolean z) {
        StaticLayout staticLayout;
        float f = this.f3957;
        m4426(this.f3968, z);
        CharSequence charSequence = this.f3932;
        if (charSequence != null && (staticLayout = this.f3935) != null) {
            this.f3939 = TextUtils.ellipsize(charSequence, this.f3959, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f3939;
        float fMeasureText = charSequence2 != null ? this.f3959.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iM6577 = C2480.m6577(this.f3964, this.f3947 ? 1 : 0);
        int i = iM6577 & 112;
        if (i == 48) {
            this.f3976 = this.f3958.top;
        } else if (i != 80) {
            this.f3976 = this.f3958.centerY() - ((this.f3959.descent() - this.f3959.ascent()) / 2.0f);
        } else {
            this.f3976 = this.f3958.bottom + this.f3959.ascent();
        }
        int i2 = iM6577 & 8388615;
        if (i2 == 1) {
            this.f3980 = this.f3958.centerX() - (fMeasureText / 2.0f);
        } else if (i2 != 5) {
            this.f3980 = this.f3958.left;
        } else {
            this.f3980 = this.f3958.right - fMeasureText;
        }
        m4426(this.f3966, z);
        float height = this.f3935 != null ? r13.getHeight() : 0.0f;
        CharSequence charSequence3 = this.f3932;
        float fMeasureText2 = charSequence3 != null ? this.f3959.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout2 = this.f3935;
        if (staticLayout2 != null && this.f3940 > 1) {
            fMeasureText2 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f3935;
        this.f3938 = staticLayout3 != null ? this.f3940 > 1 ? staticLayout3.getLineStart(0) : staticLayout3.getLineLeft(0) : 0.0f;
        int iM65772 = C2480.m6577(this.f3962, this.f3947 ? 1 : 0);
        int i3 = iM65772 & 112;
        if (i3 == 48) {
            this.f3974 = this.f3956.top;
        } else if (i3 != 80) {
            this.f3974 = this.f3956.centerY() - (height / 2.0f);
        } else {
            this.f3974 = (this.f3956.bottom - height) + this.f3959.descent();
        }
        int i4 = iM65772 & 8388615;
        if (i4 == 1) {
            this.f3978 = this.f3956.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 != 5) {
            this.f3978 = this.f3956.left;
        } else {
            this.f3978 = this.f3956.right - fMeasureText2;
        }
        m4427();
        m4413(f);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean m4416() {
        return C2377.m6297(this.f3931) == 1;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m4417() {
        m4424(this.f3946);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private static float m4418(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C2806.m7513(f, f2, f3);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float m4419(float f) {
        float f2 = this.f3952;
        return f <= f2 ? C2806.m7514(1.0f, 0.0f, this.f3950, f2, f) : C2806.m7514(0.0f, 1.0f, f2, 1.0f, f);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private boolean m4420(CharSequence charSequence, boolean z) {
        return (z ? C1848.f5912 : C1848.f5911).mo5560(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float m4421() {
        float f = this.f3950;
        return f + ((1.0f - f) * 0.5f);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean m4422(CharSequence charSequence) {
        boolean zM4416 = m4416();
        return this.f3945 ? m4420(charSequence, zM4416) : zM4416;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private static boolean m4423(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m4424(float f) {
        float f2;
        m4433(f);
        if (!this.f3948) {
            this.f3982 = m4418(this.f3978, this.f3980, f, this.f3963);
            this.f3984 = m4418(this.f3974, this.f3976, f, this.f3963);
            m4413(m4418(this.f3966, this.f3968, f, this.f3967));
            f2 = f;
        } else if (f < this.f3952) {
            this.f3982 = this.f3978;
            this.f3984 = this.f3974;
            m4413(this.f3966);
            f2 = 0.0f;
        } else {
            this.f3982 = this.f3980;
            this.f3984 = this.f3976 - Math.max(0, this.f3954);
            m4413(this.f3968);
            f2 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C2806.f8727;
        m4428(1.0f - m4418(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        m4439(m4418(1.0f, 0.0f, f, timeInterpolator));
        if (this.f3972 != this.f3970) {
            this.f3959.setColor(m4410(m4438(), m4464(), f2));
        } else {
            this.f3959.setColor(m4464());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = this.f3933;
            float f4 = this.f3934;
            if (f3 != f4) {
                this.f3959.setLetterSpacing(m4418(f4, f3, f, timeInterpolator));
            } else {
                this.f3959.setLetterSpacing(f3);
            }
        }
        this.f3959.setShadowLayer(m4418(this.f3985, this.f3981, f, null), m4418(this.f3987, this.f3969, f, null), m4418(this.f3973, this.f3979, f, null), m4410(m4437(this.f3989), m4437(this.f3983), f));
        if (this.f3948) {
            this.f3959.setAlpha((int) (m4419(f) * 255.0f));
        }
        C2377.m6306(this.f3931);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m4425(float f) {
        m4426(f, false);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m4426(float f, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        if (this.f3977 == null) {
            return;
        }
        float fWidth = this.f3958.width();
        float fWidth2 = this.f3956.width();
        if (m4411(f, this.f3968)) {
            f2 = this.f3968;
            this.f3953 = 1.0f;
            Typeface typeface = this.f3990;
            Typeface typeface2 = this.f3986;
            if (typeface != typeface2) {
                this.f3990 = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f3 = this.f3966;
            Typeface typeface3 = this.f3990;
            Typeface typeface4 = this.f3988;
            if (typeface3 != typeface4) {
                this.f3990 = typeface4;
                z2 = true;
            } else {
                z2 = false;
            }
            if (m4411(f, f3)) {
                this.f3953 = 1.0f;
            } else {
                this.f3953 = f / this.f3966;
            }
            float f4 = this.f3968 / this.f3966;
            fWidth = (!z && fWidth2 * f4 > fWidth) ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
            z3 = z2;
        }
        if (fWidth > 0.0f) {
            z3 = this.f3957 != f2 || this.f3961 || z3;
            this.f3957 = f2;
            this.f3961 = false;
        }
        if (this.f3932 == null || z3) {
            this.f3959.setTextSize(this.f3957);
            this.f3959.setTypeface(this.f3990);
            this.f3959.setLinearText(this.f3953 != 1.0f);
            this.f3947 = m4422(this.f3977);
            StaticLayout staticLayoutM4429 = m4429(m4414() ? this.f3940 : 1, fWidth, this.f3947);
            this.f3935 = staticLayoutM4429;
            this.f3932 = staticLayoutM4429.getText();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m4427() {
        Bitmap bitmap = this.f3949;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3949 = null;
        }
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private void m4428(float f) {
        this.f3936 = f;
        C2377.m6306(this.f3931);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private StaticLayout m4429(int i, float f, boolean z) {
        StaticLayout staticLayoutM4534;
        try {
            staticLayoutM4534 = C1164.m4533(this.f3977, this.f3959, (int) f).m4536(TextUtils.TruncateAt.END).m4539(z).m4535(Layout.Alignment.ALIGN_NORMAL).m4538(false).m4541(i).m4540(this.f3941, this.f3942).m4537(this.f3943).m4534();
        } catch (C1164.C1165 e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayoutM4534 = null;
        }
        return (StaticLayout) C2825.m7553(staticLayoutM4534);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m4430(Canvas canvas, float f, float f2) {
        int alpha = this.f3959.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.f3959.setAlpha((int) (this.f3937 * f3));
        this.f3935.draw(canvas);
        this.f3959.setAlpha((int) (this.f3936 * f3));
        int lineBaseline = this.f3935.getLineBaseline(0);
        CharSequence charSequence = this.f3939;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.f3959);
        if (this.f3948) {
            return;
        }
        String strTrim = this.f3939.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f3959.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f3935.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.f3959);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m4431() {
        if (this.f3949 != null || this.f3956.isEmpty() || TextUtils.isEmpty(this.f3932)) {
            return;
        }
        m4424(0.0f);
        int width = this.f3935.getWidth();
        int height = this.f3935.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f3949 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f3935.draw(new Canvas(this.f3949));
        if (this.f3971 == null) {
            this.f3971 = new Paint(3);
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m4432(TextPaint textPaint) {
        textPaint.setTextSize(this.f3966);
        textPaint.setTypeface(this.f3988);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f3934);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m4433(float f) {
        if (this.f3948) {
            this.f3960.set(f < this.f3952 ? this.f3956 : this.f3958);
            return;
        }
        this.f3960.left = m4418(this.f3956.left, this.f3958.left, f, this.f3963);
        this.f3960.top = m4418(this.f3974, this.f3976, f, this.f3963);
        this.f3960.right = m4418(this.f3956.right, this.f3958.right, f, this.f3963);
        this.f3960.bottom = m4418(this.f3956.bottom, this.f3958.bottom, f, this.f3963);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private float m4434(int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) - (m4449() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f3947 ? this.f3958.left : this.f3958.right - m4449() : this.f3947 ? this.f3958.right - m4449() : this.f3958.left;
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private boolean m4435(Typeface typeface) {
        C2849 c2849 = this.f3975;
        if (c2849 != null) {
            c2849.m7588();
        }
        if (this.f3986 == typeface) {
            return false;
        }
        this.f3986 = typeface;
        return true;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private float m4436(RectF rectF, int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) + (m4449() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f3947 ? rectF.left + m4449() : this.f3958.right : this.f3947 ? this.f3958.right : rectF.left + m4449();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int m4437(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f3955;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private int m4438() {
        return m4437(this.f3970);
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private void m4439(float f) {
        this.f3937 = f;
        C2377.m6306(this.f3931);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m4440(TextPaint textPaint) {
        textPaint.setTextSize(this.f3968);
        textPaint.setTypeface(this.f3986);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f3933);
        }
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public void m4441(float f) {
        if (this.f3966 != f) {
            this.f3966 = f;
            m4450();
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    public void m4442(float f) {
        float fM10043 = C4491.m10043(f, 0.0f, 1.0f);
        if (fM10043 != this.f3946) {
            this.f3946 = fM10043;
            m4417();
        }
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    public void m4443(TimeInterpolator timeInterpolator) {
        this.f3963 = timeInterpolator;
        m4450();
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    public final boolean m4444(int[] iArr) {
        this.f3955 = iArr;
        if (!m4448()) {
            return false;
        }
        m4450();
        return true;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public void m4445(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f3977, charSequence)) {
            this.f3977 = charSequence;
            this.f3932 = null;
            m4427();
            m4450();
        }
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    public void m4446(TimeInterpolator timeInterpolator) {
        this.f3967 = timeInterpolator;
        m4450();
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public void m4447(Typeface typeface) {
        boolean zM4435 = m4435(typeface);
        boolean zM4412 = m4412(typeface);
        if (zM4435 || zM4412) {
            m4450();
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public final boolean m4448() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3972;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3970) != null && colorStateList.isStateful());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public float m4449() {
        if (this.f3977 == null) {
            return 0.0f;
        }
        m4440(this.f3965);
        TextPaint textPaint = this.f3965;
        CharSequence charSequence = this.f3977;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m4450() {
        m4451(false);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m4451(boolean z) {
        if ((this.f3931.getHeight() <= 0 || this.f3931.getWidth() <= 0) && !z) {
            return;
        }
        m4415(z);
        m4417();
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m4452(Rect rect) {
        m4453(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m4453(int i, int i2, int i3, int i4) {
        if (m4423(this.f3958, i, i2, i3, i4)) {
            return;
        }
        this.f3958.set(i, i2, i3, i4);
        this.f3961 = true;
        m4458();
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public void m4454(int i) {
        C2853 c2853 = new C2853(this.f3931.getContext(), i);
        ColorStateList colorStateList = c2853.f8782;
        if (colorStateList != null) {
            this.f3972 = colorStateList;
        }
        float f = c2853.f8795;
        if (f != 0.0f) {
            this.f3968 = f;
        }
        ColorStateList colorStateList2 = c2853.f8785;
        if (colorStateList2 != null) {
            this.f3983 = colorStateList2;
        }
        this.f3969 = c2853.f8790;
        this.f3979 = c2853.f8791;
        this.f3981 = c2853.f8792;
        this.f3933 = c2853.f8794;
        C2849 c2849 = this.f3975;
        if (c2849 != null) {
            c2849.m7588();
        }
        this.f3975 = new C2849(new C1134(), c2853.m7606());
        c2853.m7609(this.f3931.getContext(), this.f3975);
        m4450();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m4455(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f3932 == null || !this.f3944) {
            return;
        }
        float lineStart = (this.f3982 + (this.f3940 > 1 ? this.f3935.getLineStart(0) : this.f3935.getLineLeft(0))) - (this.f3938 * 2.0f);
        this.f3959.setTextSize(this.f3957);
        float f = this.f3982;
        float f2 = this.f3984;
        boolean z = this.f3951 && this.f3949 != null;
        float f3 = this.f3953;
        if (f3 != 1.0f && !this.f3948) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.f3949, f, f2, this.f3971);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m4414() || (this.f3948 && this.f3946 <= this.f3952)) {
            canvas.translate(f, f2);
            this.f3935.draw(canvas);
        } else {
            m4430(canvas, lineStart, f2);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public void m4456(ColorStateList colorStateList) {
        if (this.f3972 != colorStateList) {
            this.f3972 = colorStateList;
            m4450();
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public void m4457(Typeface typeface) {
        if (m4435(typeface)) {
            m4450();
        }
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m4458() {
        this.f3944 = this.f3958.width() > 0 && this.f3958.height() > 0 && this.f3956.width() > 0 && this.f3956.height() > 0;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m4459(RectF rectF, int i, int i2) {
        this.f3947 = m4422(this.f3977);
        rectF.left = m4434(i, i2);
        rectF.top = this.f3958.top;
        rectF.right = m4436(rectF, i, i2);
        rectF.bottom = this.f3958.top + m4462();
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m4460(ColorStateList colorStateList) {
        if (this.f3970 != colorStateList) {
            this.f3970 = colorStateList;
            m4450();
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public ColorStateList m4461() {
        return this.f3972;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public float m4462() {
        m4440(this.f3965);
        return -this.f3965.ascent();
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public void m4463(int i) {
        if (this.f3964 != i) {
            this.f3964 = i;
            m4450();
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int m4464() {
        return m4437(this.f3972);
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public void m4465(int i, int i2, int i3, int i4) {
        if (m4423(this.f3956, i, i2, i3, i4)) {
            return;
        }
        this.f3956.set(i, i2, i3, i4);
        this.f3961 = true;
        m4458();
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public void m4466(Rect rect) {
        m4465(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public float m4467() {
        m4432(this.f3965);
        return -this.f3965.ascent();
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public void m4468(int i) {
        if (this.f3962 != i) {
            this.f3962 = i;
            m4450();
        }
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public float m4469() {
        return this.f3946;
    }
}
