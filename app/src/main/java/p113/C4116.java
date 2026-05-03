package p113;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: ˎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4116 extends FrameLayout {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final int[] f11087 = {R.attr.colorBackground};

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final InterfaceC4123 f11088;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f11089;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f11090;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f11091;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f11092;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final Rect f11093;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f11088 = new C4119();
        } else if (i >= 17) {
            f11088 = new C4117();
        } else {
            f11088 = new C4120();
        }
        f11088.mo9047();
    }

    public ColorStateList getCardBackgroundColor() {
        return f11088.mo9052(null);
    }

    public float getCardElevation() {
        return f11088.mo9054(null);
    }

    public int getContentPaddingBottom() {
        return this.f11093.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f11093.left;
    }

    public int getContentPaddingRight() {
        return this.f11093.right;
    }

    public int getContentPaddingTop() {
        return this.f11093.top;
    }

    public float getMaxCardElevation() {
        return f11088.mo9059(null);
    }

    public boolean getPreventCornerOverlap() {
        return this.f11090;
    }

    public float getRadius() {
        return f11088.mo9061(null);
    }

    public boolean getUseCompatPadding() {
        return this.f11089;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (f11088 instanceof C4119) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo9056(null)), View.MeasureSpec.getSize(i)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo9057(null)), View.MeasureSpec.getSize(i2)), mode2);
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f11088.mo9051(null, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        f11088.mo9055(null, f);
    }

    public void setMaxCardElevation(float f) {
        f11088.mo9050(null, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f11092 = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f11091 = i;
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f11090) {
            this.f11090 = z;
            f11088.mo9053(null);
        }
    }

    public void setRadius(float f) {
        f11088.mo9060(null, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f11089 != z) {
            this.f11089 = z;
            f11088.mo9058(null);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f11088.mo9051(null, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}
