package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f15;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Field f16;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Field f17;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static Field f18;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Activity f19;

    ImmLeaksCleaner(Activity activity) {
        this.f19 = activity;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static void m4() {
        try {
            f15 = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f17 = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f18 = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f16 = declaredField3;
            declaredField3.setAccessible(true);
            f15 = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        if (enumC0731 != AbstractC0729.EnumC0731.ON_DESTROY) {
            return;
        }
        if (f15 == 0) {
            m4();
        }
        if (f15 == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f19.getSystemService("input_method");
            try {
                Object obj = f16.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f17.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f18.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
