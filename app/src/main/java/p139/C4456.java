package p139;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.C0345;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ﹶ.ʾʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4456 extends C4452 {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Method f12344;

    C4456(Drawable drawable) {
        super(drawable);
        m9998();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m9998() {
        if (f12344 == null) {
            try {
                f12344 = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f12343.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f12343.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f12343;
        if (drawable == null || (method = f12344) == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (Exception e) {
            Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.f12343.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.f12343.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p139.C4452, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // p139.C4452, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTint(int i) {
        if (mo9995()) {
            super.setTint(i);
        } else {
            this.f12343.setTint(i);
        }
    }

    @Override // p139.C4452, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintList(ColorStateList colorStateList) {
        if (mo9995()) {
            super.setTintList(colorStateList);
        } else {
            this.f12343.setTintList(colorStateList);
        }
    }

    @Override // p139.C4452, android.graphics.drawable.Drawable, p139.InterfaceC4450
    public void setTintMode(PorterDuff.Mode mode) {
        if (mo9995()) {
            super.setTintMode(mode);
        } else {
            this.f12343.setTintMode(mode);
        }
    }

    @Override // p139.C4452
    /* JADX INFO: renamed from: ʽ */
    protected boolean mo9995() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f12343;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || C0345.m1143(drawable);
    }

    C4456(C4469 c4469, Resources resources) {
        super(c4469, resources);
        m9998();
    }
}
