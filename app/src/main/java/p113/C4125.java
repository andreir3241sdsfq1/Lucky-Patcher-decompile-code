package p113;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ˎ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4125 extends Drawable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private float f11097;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Paint f11098;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final RectF f11099;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Rect f11100;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f11101;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f11102;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f11103;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ColorStateList f11104;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private PorterDuffColorFilter f11105;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ColorStateList f11106;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private PorterDuff.Mode f11107;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private PorterDuffColorFilter m9072(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m9073(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f11104 = colorStateList;
        this.f11098.setColor(colorStateList.getColorForState(getState(), this.f11104.getDefaultColor()));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m9074(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f11099.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f11100.set(rect);
        if (this.f11102) {
            this.f11100.inset((int) Math.ceil(C4126.m9083(this.f11101, this.f11097, this.f11103)), (int) Math.ceil(C4126.m9084(this.f11101, this.f11097, this.f11103)));
            this.f11099.set(this.f11100);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f11098;
        if (this.f11105 == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f11105);
            z = true;
        }
        RectF rectF = this.f11099;
        float f = this.f11097;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f11100, this.f11097);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f11106;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f11104) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m9074(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f11104;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f11098.getColor();
        if (z) {
            this.f11098.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f11106;
        if (colorStateList2 == null || (mode = this.f11107) == null) {
            return z;
        }
        this.f11105 = m9072(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11098.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11098.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f11106 = colorStateList;
        this.f11105 = m9072(colorStateList, this.f11107);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11107 = mode;
        this.f11105 = m9072(this.f11106, mode);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public ColorStateList m9075() {
        return this.f11104;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    float m9076() {
        return this.f11101;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public float m9077() {
        return this.f11097;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m9078(ColorStateList colorStateList) {
        m9073(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m9079(float f, boolean z, boolean z2) {
        if (f == this.f11101 && this.f11102 == z && this.f11103 == z2) {
            return;
        }
        this.f11101 = f;
        this.f11102 = z;
        this.f11103 = z2;
        m9074(null);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m9080(float f) {
        if (f == this.f11097) {
            return;
        }
        this.f11097 = f;
        m9074(null);
        invalidateSelf();
    }
}
