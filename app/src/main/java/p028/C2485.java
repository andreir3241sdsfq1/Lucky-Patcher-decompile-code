package p028;

import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: ʼʼ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2485 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Field f6719;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f6720;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static void m6586(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f6720) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                f6719 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            f6720 = true;
        }
        Field field = f6719;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m6587(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                m6586(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                m6586(layoutInflater, factory2);
            }
        }
    }
}
