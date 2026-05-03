package p069;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import p071.C2872;
import p071.C2879;
import p071.InterfaceC2900;
import p139.InterfaceC4450;

/* JADX INFO: renamed from: ʽᐧ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2858 extends Drawable implements InterfaceC2900, InterfaceC4450 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C2860 f8805;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C2860 c2860 = this.f8805;
        if (c2860.f8807) {
            c2860.f8806.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f8805;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f8805.f8806.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f8805.f8806.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f8805.f8806.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zM7617 = C2861.m7617(iArr);
        C2860 c2860 = this.f8805;
        if (c2860.f8807 == zM7617) {
            return zOnStateChange;
        }
        c2860.f8807 = zM7617;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8805.f8806.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8805.f8806.setColorFilter(colorFilter);
    }

    @Override // p071.InterfaceC2900
    public void setShapeAppearanceModel(C2879 c2879) {
        this.f8805.f8806.setShapeAppearanceModel(c2879);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        this.f8805.f8806.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        this.f8805.f8806.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        this.f8805.f8806.setTintMode(mode);
    }

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2858 mutate() {
        this.f8805 = new C2860(this.f8805);
        return this;
    }

    public C2858(C2879 c2879) {
        this(new C2860(new C2872(c2879)));
    }

    /* JADX INFO: renamed from: ʽᐧ.ʻ$ʼ, reason: contains not printable characters */
    static final class C2860 extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C2872 f8806;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean f8807;

        public C2860(C2872 c2872) {
            this.f8806 = c2872;
            this.f8807 = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2858 newDrawable() {
            return new C2858(new C2860(this));
        }

        public C2860(C2860 c2860) {
            this.f8806 = (C2872) c2860.f8806.getConstantState().newDrawable();
            this.f8807 = c2860.f8807;
        }
    }

    private C2858(C2860 c2860) {
        this.f8805 = c2860;
    }
}
