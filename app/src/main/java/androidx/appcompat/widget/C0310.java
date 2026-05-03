package androidx.appcompat.widget;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p028.C2377;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʾʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0310 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method f1113;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                f1113 = declaredMethod;
                if (declaredMethod.isAccessible()) {
                    return;
                }
                f1113.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m1067(View view, Rect rect, Rect rect2) {
        Method method = f1113;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception e) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m1068(View view) {
        return C2377.m6297(view) == 1;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m1069(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(view, null);
            } catch (IllegalAccessException e) {
                Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
            } catch (NoSuchMethodException unused) {
                Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
            } catch (InvocationTargetException e2) {
                Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
            }
        }
    }
}
