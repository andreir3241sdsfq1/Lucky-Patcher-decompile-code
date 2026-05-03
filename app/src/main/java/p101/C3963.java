package p101;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import p052.C2785;
import p052.C2793;
import p052.C2794;
import p139.C4470;

/* JADX INFO: renamed from: ʿ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3963 extends Drawable {

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private static final float f10791 = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Paint f10792;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private float f10793;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f10794;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f10795;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f10796;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f10797;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Path f10798;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f10799;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f10800;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private float f10801;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private float f10802;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f10803;

    public C3963(Context context) {
        Paint paint = new Paint();
        this.f10792 = paint;
        this.f10798 = new Path();
        this.f10800 = false;
        this.f10803 = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C2794.f7944, C2785.f7729, C2793.f7884);
        m8705(typedArrayObtainStyledAttributes.getColor(C2794.f7948, 0));
        m8704(typedArrayObtainStyledAttributes.getDimension(C2794.f7952, 0.0f));
        m8708(typedArrayObtainStyledAttributes.getBoolean(C2794.f7951, true));
        m8706(Math.round(typedArrayObtainStyledAttributes.getDimension(C2794.f7950, 0.0f)));
        this.f10799 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2794.f7949, 0);
        this.f10794 = Math.round(typedArrayObtainStyledAttributes.getDimension(C2794.f7947, 0.0f));
        this.f10793 = Math.round(typedArrayObtainStyledAttributes.getDimension(C2794.f7945, 0.0f));
        this.f10795 = typedArrayObtainStyledAttributes.getDimension(C2794.f7946, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static float m8703(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.f10803;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? C4470.m10017(this) == 0 : C4470.m10017(this) == 1))) {
            z = true;
        }
        float f = this.f10793;
        float fM8703 = m8703(this.f10794, (float) Math.sqrt(f * f * 2.0f), this.f10801);
        float fM87032 = m8703(this.f10794, this.f10795, this.f10801);
        float fRound = Math.round(m8703(0.0f, this.f10802, this.f10801));
        float fM87033 = m8703(0.0f, f10791, this.f10801);
        float fM87034 = m8703(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f10801);
        double d = fM8703;
        double d2 = fM87033;
        double dCos = Math.cos(d2);
        Double.isNaN(d);
        boolean z2 = z;
        float fRound2 = Math.round(dCos * d);
        double dSin = Math.sin(d2);
        Double.isNaN(d);
        float fRound3 = Math.round(d * dSin);
        this.f10798.rewind();
        float fM87035 = m8703(this.f10796 + this.f10792.getStrokeWidth(), -this.f10802, this.f10801);
        float f2 = (-fM87032) / 2.0f;
        this.f10798.moveTo(f2 + fRound, 0.0f);
        this.f10798.rLineTo(fM87032 - (fRound * 2.0f), 0.0f);
        this.f10798.moveTo(f2, fM87035);
        this.f10798.rLineTo(fRound2, fRound3);
        this.f10798.moveTo(f2, -fM87035);
        this.f10798.rLineTo(fRound2, -fRound3);
        this.f10798.close();
        canvas.save();
        float strokeWidth = this.f10792.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * r5))) / 4) * 2) + (strokeWidth * 1.5f) + this.f10796);
        if (this.f10797) {
            canvas.rotate(fM87034 * (this.f10800 ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f10798, this.f10792);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10799;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10799;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f10792.getAlpha()) {
            this.f10792.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10792.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8704(float f) {
        if (this.f10792.getStrokeWidth() != f) {
            this.f10792.setStrokeWidth(f);
            double d = f / 2.0f;
            double dCos = Math.cos(f10791);
            Double.isNaN(d);
            this.f10802 = (float) (d * dCos);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8705(int i) {
        if (i != this.f10792.getColor()) {
            this.f10792.setColor(i);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8706(float f) {
        if (f != this.f10796) {
            this.f10796 = f;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m8707(float f) {
        if (this.f10801 != f) {
            this.f10801 = f;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8708(boolean z) {
        if (this.f10797 != z) {
            this.f10797 = z;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8709(boolean z) {
        if (this.f10800 != z) {
            this.f10800 = z;
            invalidateSelf();
        }
    }
}
