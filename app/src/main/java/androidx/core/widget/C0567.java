package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p028.C2377;
import p028.C2480;

/* JADX INFO: renamed from: androidx.core.widget.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0567 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Method f2038;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f2039;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Field f2040;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean f2041;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m1717(PopupWindow popupWindow, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            popupWindow.setOverlapAnchor(z);
            return;
        }
        if (i >= 21) {
            if (!f2041) {
                try {
                    Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    f2040 = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e);
                }
                f2041 = true;
            }
            Field field = f2040;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z));
                } catch (IllegalAccessException e2) {
                    Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m1718(PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i);
            return;
        }
        if (!f2039) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f2038 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f2039 = true;
        }
        Method method = f2038;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m1719(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            popupWindow.showAsDropDown(view, i, i2, i3);
            return;
        }
        if ((C2480.m6577(i3, C2377.m6297(view)) & 7) == 5) {
            i -= popupWindow.getWidth() - view.getWidth();
        }
        popupWindow.showAsDropDown(view, i, i2);
    }
}
