package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0256 extends Drawable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final ActionBarContainer f959;

    public C0256(ActionBarContainer actionBarContainer) {
        this.f959 = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f959;
        if (actionBarContainer.f600) {
            Drawable drawable = actionBarContainer.f599;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f597;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f959;
        Drawable drawable3 = actionBarContainer2.f598;
        if (drawable3 == null || !actionBarContainer2.f601) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f959;
        if (actionBarContainer.f600) {
            Drawable drawable = actionBarContainer.f599;
            if (drawable != null) {
                drawable.getOutline(outline);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f597;
        if (drawable2 != null) {
            drawable2.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
