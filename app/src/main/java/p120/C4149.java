package p120;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p126.C4224;

/* JADX INFO: renamed from: יי.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4149 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f11187;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Method f11188;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m9183(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            C4150.m9188(str);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m9184() {
        if (Build.VERSION.SDK_INT >= 18) {
            C4150.m9189();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m9185(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m9186() {
        try {
            if (f11188 == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return m9187();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static boolean m9187() {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                if (f11188 == null) {
                    f11187 = C4224.m9502().getField("TRACE_TAG_APP").getLong(null);
                    f11188 = C4224.m9502().getMethod("isTagEnabled", Long.TYPE);
                }
                return ((Boolean) f11188.invoke(null, Long.valueOf(f11187))).booleanValue();
            } catch (Exception e) {
                m9185("isTagEnabled", e);
            }
        }
        return false;
    }
}
