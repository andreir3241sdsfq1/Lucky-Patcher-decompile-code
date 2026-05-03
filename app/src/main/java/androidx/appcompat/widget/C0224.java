package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import p101.C3962;
import p139.InterfaceC4454;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʼˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class C0224 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f865 = {R.attr.state_checked};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f866 = new int[0];

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final Rect f867 = new Rect();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Class<?> f868;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f868 = Class.forName("android.graphics.Insets");
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m815(Drawable drawable) {
        int i = Build.VERSION.SDK_INT;
        if (i < 15 && (drawable instanceof InsetDrawable)) {
            return false;
        }
        if (i < 15 && (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (i < 17 && (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof InterfaceC4454) {
                return m815(((InterfaceC4454) drawable).mo9993());
            }
            if (drawable instanceof C3962) {
                return m815(((C3962) drawable).m8701());
            }
            if (drawable instanceof ScaleDrawable) {
                return m815(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!m815(drawable2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static void m816(Drawable drawable) {
        if (Build.VERSION.SDK_INT == 21 && "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            m817(drawable);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m817(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f865);
        } else {
            drawable.setState(f866);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static PorterDuff.Mode m818(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
