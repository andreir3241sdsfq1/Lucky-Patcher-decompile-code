package p139;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ﹶ.ʼʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4452 extends Drawable implements Drawable.Callback, InterfaceC4454, InterfaceC4450 {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static final PorterDuff.Mode f12337 = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f12338;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private PorterDuff.Mode f12339;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f12340;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C4469 f12341;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f12342;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Drawable f12343;

    C4452(C4469 c4469, Resources resources) {
        this.f12341 = c4469;
        m9991(resources);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C4469 m9990() {
        return new C4469(this.f12341);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m9991(Resources resources) {
        Drawable.ConstantState constantState;
        C4469 c4469 = this.f12341;
        if (c4469 == null || (constantState = c4469.f12346) == null) {
            return;
        }
        mo9994(constantState.newDrawable(resources));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m9992(int[] iArr) {
        if (!mo9995()) {
            return false;
        }
        C4469 c4469 = this.f12341;
        ColorStateList colorStateList = c4469.f12347;
        PorterDuff.Mode mode = c4469.f12348;
        if (colorStateList == null || mode == null) {
            this.f12340 = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f12340 || colorForState != this.f12338 || mode != this.f12339) {
                setColorFilter(colorForState, mode);
                this.f12338 = colorForState;
                this.f12339 = mode;
                this.f12340 = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f12343.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C4469 c4469 = this.f12341;
        return changingConfigurations | (c4469 != null ? c4469.getChangingConfigurations() : 0) | this.f12343.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        C4469 c4469 = this.f12341;
        if (c4469 == null || !c4469.m10011()) {
            return null;
        }
        this.f12341.f12345 = getChangingConfigurations();
        return this.f12341;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f12343.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12343.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12343.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return C4470.m10017(this.f12343);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f12343.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f12343.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f12343.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f12343.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f12343.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f12343.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return C4470.m10019(this.f12343);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C4469 c4469;
        ColorStateList colorStateList = (!mo9995() || (c4469 = this.f12341) == null) ? null : c4469.f12347;
        return (colorStateList != null && colorStateList.isStateful()) || this.f12343.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f12343.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f12342 && super.mutate() == this) {
            this.f12341 = m9990();
            Drawable drawable = this.f12343;
            if (drawable != null) {
                drawable.mutate();
            }
            C4469 c4469 = this.f12341;
            if (c4469 != null) {
                Drawable drawable2 = this.f12343;
                c4469.f12346 = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f12342 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12343;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return C4470.m10024(this.f12343, i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.f12343.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f12343.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        C4470.m10021(this.f12343, z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f12343.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12343.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f12343.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f12343.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m9992(iArr) || this.f12343.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        this.f12341.f12347 = colorStateList;
        m9992(getState());
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        this.f12341.f12348 = mode;
        m9992(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f12343.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // p139.InterfaceC4454
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final Drawable mo9993() {
        return this.f12343;
    }

    @Override // p139.InterfaceC4454
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final void mo9994(Drawable drawable) {
        Drawable drawable2 = this.f12343;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f12343 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C4469 c4469 = this.f12341;
            if (c4469 != null) {
                c4469.f12346 = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected boolean mo9995() {
        return true;
    }

    C4452(Drawable drawable) {
        this.f12341 = m9990();
        mo9994(drawable);
    }
}
