package p062;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ʽˋ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2843 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static PorterDuffColorFilter m7576(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
