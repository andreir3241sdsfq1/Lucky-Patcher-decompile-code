package p139;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: ﹶ.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C4469 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int f12345;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Drawable.ConstantState f12346;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ColorStateList f12347;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    PorterDuff.Mode f12348;

    C4469(C4469 c4469) {
        this.f12347 = null;
        this.f12348 = C4452.f12337;
        if (c4469 != null) {
            this.f12345 = c4469.f12345;
            this.f12346 = c4469.f12346;
            this.f12347 = c4469.f12347;
            this.f12348 = c4469.f12348;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f12345;
        Drawable.ConstantState constantState = this.f12346;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    boolean m10011() {
        return this.f12346 != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new C4456(this, resources) : new C4452(this, resources);
    }
}
