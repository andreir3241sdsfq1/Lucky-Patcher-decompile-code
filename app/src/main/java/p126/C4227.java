package p126;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ᐧᐧ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C4227 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f11548;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Method f11549;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Method f11550;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Method f11551;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Method f11552;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 18 || i >= 29) {
            return;
        }
        try {
            f11548 = C4224.m9502().getField("TRACE_TAG_APP").getLong(null);
            Class clsM9502 = C4224.m9502();
            Class<?> cls = Long.TYPE;
            f11549 = clsM9502.getMethod("isTagEnabled", cls);
            Class clsM95022 = C4224.m9502();
            Class<?> cls2 = Integer.TYPE;
            f11550 = clsM95022.getMethod("asyncTraceBegin", cls, String.class, cls2);
            f11551 = C4224.m9502().getMethod("asyncTraceEnd", cls, String.class, cls2);
            f11552 = C4224.m9502().getMethod("traceCounter", cls, String.class, cls2);
        } catch (Exception e) {
            Log.i("TraceCompat", "Unable to initialize via reflection.", e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m9505(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m9506() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
