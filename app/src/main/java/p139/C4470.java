package p139;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: ﹶ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4470 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method f12349;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f12350;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Method f12351;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean f12352;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m10012(Drawable drawable, Resources.Theme theme) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.applyTheme(theme);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m10013(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m10014(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            drawable.clearColorFilter();
            return;
        }
        if (i < 21) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            m10014(((InsetDrawable) drawable).getDrawable());
            return;
        }
        if (drawable instanceof InterfaceC4454) {
            m10014(((InterfaceC4454) drawable).mo9993());
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            Drawable child = drawableContainerState.getChild(i2);
            if (child != null) {
                m10014(child);
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m10015(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static ColorFilter m10016(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static int m10017(Drawable drawable) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            return drawable.getLayoutDirection();
        }
        if (i >= 17) {
            if (!f12352) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                    f12351 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e);
                }
                f12352 = true;
            }
            Method method = f12351;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(drawable, null)).intValue();
                } catch (Exception e2) {
                    Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e2);
                    f12351 = null;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m10018(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        } else {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static boolean m10019(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.isAutoMirrored();
        }
        return false;
    }

    @Deprecated
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m10020(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m10021(Drawable drawable, boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(z);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m10022(Drawable drawable, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f, f2);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m10023(Drawable drawable, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static boolean m10024(Drawable drawable, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return drawable.setLayoutDirection(i);
        }
        if (i2 >= 17) {
            if (!f12350) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                    f12349 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e);
                }
                f12350 = true;
            }
            Method method = f12349;
            if (method != null) {
                try {
                    method.invoke(drawable, Integer.valueOf(i));
                    return true;
                } catch (Exception e2) {
                    Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e2);
                    f12349 = null;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static void m10025(Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i);
        } else if (drawable instanceof InterfaceC4450) {
            ((InterfaceC4450) drawable).setTint(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static void m10026(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof InterfaceC4450) {
            ((InterfaceC4450) drawable).setTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static void m10027(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof InterfaceC4450) {
            ((InterfaceC4450) drawable).setTintMode(mode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static <T extends Drawable> T m10028(Drawable drawable) {
        return drawable instanceof InterfaceC4454 ? (T) ((InterfaceC4454) drawable).mo9993() : drawable;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static Drawable m10029(Drawable drawable) {
        int i = Build.VERSION.SDK_INT;
        return i >= 23 ? drawable : i >= 21 ? !(drawable instanceof InterfaceC4450) ? new C4456(drawable) : drawable : !(drawable instanceof InterfaceC4450) ? new C4452(drawable) : drawable;
    }
}
