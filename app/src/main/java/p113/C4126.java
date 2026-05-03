package p113;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ˎ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4126 extends Drawable {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static final double f11108 = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    static InterfaceC4127 f11109;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f11110;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Paint f11111;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Paint f11112;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Paint f11113;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final RectF f11114;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float f11115;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Path f11116;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float f11117;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private float f11118;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private float f11119;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ColorStateList f11120;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f11121;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final int f11122;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private final int f11123;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f11124;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f11125;

    /* JADX INFO: renamed from: ˎ.ˊ$ʻ, reason: contains not printable characters */
    interface InterfaceC4127 {
        /* JADX INFO: renamed from: ʻ */
        void mo9048(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m9081(Rect rect) {
        float f = this.f11117;
        float f2 = 1.5f * f;
        this.f11114.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        m9082();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9082() {
        float f = this.f11115;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f11118;
        rectF2.inset(-f2, -f2);
        Path path = this.f11116;
        if (path == null) {
            this.f11116 = new Path();
        } else {
            path.reset();
        }
        this.f11116.setFillType(Path.FillType.EVEN_ODD);
        this.f11116.moveTo(-this.f11115, 0.0f);
        this.f11116.rLineTo(-this.f11118, 0.0f);
        this.f11116.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f11116.arcTo(rectF, 270.0f, -90.0f, false);
        this.f11116.close();
        float f3 = this.f11115;
        float f4 = f3 / (this.f11118 + f3);
        Paint paint = this.f11112;
        float f5 = this.f11115 + this.f11118;
        int i = this.f11122;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f11123}, new float[]{0.0f, f4, 1.0f}, tileMode));
        Paint paint2 = this.f11113;
        float f6 = this.f11115;
        float f7 = this.f11118;
        float f8 = (-f6) + f7;
        float f9 = (-f6) - f7;
        int i2 = this.f11122;
        paint2.setShader(new LinearGradient(0.0f, f8, 0.0f, f9, new int[]{i2, i2, this.f11123}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.f11113.setAntiAlias(false);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static float m9083(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        double d = f;
        double d2 = 1.0d - f11108;
        double d3 = f2;
        Double.isNaN(d3);
        Double.isNaN(d);
        return (float) (d + (d2 * d3));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static float m9084(float f, float f2, boolean z) {
        if (!z) {
            return f * 1.5f;
        }
        double d = f * 1.5f;
        double d2 = 1.0d - f11108;
        double d3 = f2;
        Double.isNaN(d3);
        Double.isNaN(d);
        return (float) (d + (d2 * d3));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m9085(Canvas canvas) {
        float f = this.f11115;
        float f2 = (-f) - this.f11118;
        float f3 = f + this.f11110 + (this.f11119 / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f11114.width() - f4 > 0.0f;
        boolean z2 = this.f11114.height() - f4 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.f11114;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.f11116, this.f11112);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f11114.width() - f4, -this.f11115, this.f11113);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        RectF rectF2 = this.f11114;
        canvas.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f11116, this.f11112);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f11114.width() - f4, (-this.f11115) + this.f11118, this.f11113);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF3 = this.f11114;
        canvas.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f11116, this.f11112);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f11114.height() - f4, -this.f11115, this.f11113);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF4 = this.f11114;
        canvas.translate(rectF4.right - f3, rectF4.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f11116, this.f11112);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f11114.height() - f4, -this.f11115, this.f11113);
        }
        canvas.restoreToCount(iSave4);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m9086(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f11120 = colorStateList;
        this.f11111.setColor(colorStateList.getColorForState(getState(), this.f11120.getDefaultColor()));
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private void m9087(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
        float fM9088 = m9088(f);
        float fM90882 = m9088(f2);
        if (fM9088 > fM90882) {
            if (!this.f11125) {
                this.f11125 = true;
            }
            fM9088 = fM90882;
        }
        if (this.f11119 == fM9088 && this.f11117 == fM90882) {
            return;
        }
        this.f11119 = fM9088;
        this.f11117 = fM90882;
        this.f11118 = (int) ((fM9088 * 1.5f) + this.f11110 + 0.5f);
        this.f11121 = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int m9088(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f11121) {
            m9081(getBounds());
            this.f11121 = false;
        }
        canvas.translate(0.0f, this.f11119 / 2.0f);
        m9085(canvas);
        canvas.translate(0.0f, (-this.f11119) / 2.0f);
        f11109.mo9048(canvas, this.f11114, this.f11115, this.f11111);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(m9084(this.f11117, this.f11115, this.f11124));
        int iCeil2 = (int) Math.ceil(m9083(this.f11117, this.f11115, this.f11124));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f11120;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11121 = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f11120;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f11111.getColor() == colorForState) {
            return false;
        }
        this.f11111.setColor(colorForState);
        this.f11121 = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11111.setAlpha(i);
        this.f11112.setAlpha(i);
        this.f11113.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11111.setColorFilter(colorFilter);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    ColorStateList m9089() {
        return this.f11120;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    float m9090() {
        return this.f11115;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m9091(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    float m9092() {
        return this.f11117;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    float m9093() {
        float f = this.f11117;
        return (Math.max(f, this.f11115 + this.f11110 + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.f11117 * 1.5f) + this.f11110) * 2.0f);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    float m9094() {
        float f = this.f11117;
        return (Math.max(f, this.f11115 + this.f11110 + (f / 2.0f)) * 2.0f) + ((this.f11117 + this.f11110) * 2.0f);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    float m9095() {
        return this.f11119;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void m9096(boolean z) {
        this.f11124 = z;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m9097(ColorStateList colorStateList) {
        m9086(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m9098(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (this.f11115 == f2) {
            return;
        }
        this.f11115 = f2;
        this.f11121 = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m9099(float f) {
        m9087(this.f11119, f);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m9100(float f) {
        m9087(f, this.f11117);
    }
}
