package p001;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: renamed from: ʻʻ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1834 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method f5907;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Method f5908;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i < 24) {
                try {
                    f5908 = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                    return;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
            return;
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            f5907 = cls.getMethod("getScript", String.class);
            f5908 = cls.getMethod("addLikelySubtags", String.class);
        } catch (Exception e2) {
            f5907 = null;
            f5908 = null;
            Log.w("ICUCompat", e2);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m5546(Locale locale) {
        String string = locale.toString();
        try {
            Method method = f5908;
            if (method != null) {
                return (String) method.invoke(null, string);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return string;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static String m5547(String str) {
        try {
            Method method = f5907;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String m5548(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i < 21) {
            String strM5546 = m5546(locale);
            if (strM5546 != null) {
                return m5547(strM5546);
            }
            return null;
        }
        try {
            return ((Locale) f5908.invoke(null, locale)).getScript();
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
            return locale.getScript();
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
            return locale.getScript();
        }
    }
}
