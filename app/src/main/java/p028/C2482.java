package p028;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ʼʼ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2482 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean f6715 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Method f6716 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean f6717 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Field f6718;

    /* JADX INFO: renamed from: ʼʼ.ˋ$ʻ, reason: contains not printable characters */
    public interface InterfaceC2483 {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean m6579(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f6715) {
            try {
                f6716 = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f6715 = true;
        }
        Method method = f6716;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean m6580(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m6579(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C2377.m6348(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean m6581(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerM6584 = m6584(dialog);
        if (onKeyListenerM6584 != null && onKeyListenerM6584.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C2377.m6348(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m6582(View view, KeyEvent keyEvent) {
        return C2377.m6350(view, keyEvent);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static boolean m6583(InterfaceC2483 interfaceC2483, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (interfaceC2483 == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? interfaceC2483.superDispatchKeyEvent(keyEvent) : callback instanceof Activity ? m6580((Activity) callback, keyEvent) : callback instanceof Dialog ? m6581((Dialog) callback, keyEvent) : (view != null && C2377.m6348(view, keyEvent)) || interfaceC2483.superDispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static DialogInterface.OnKeyListener m6584(Dialog dialog) {
        if (!f6717) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f6718 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6717 = true;
        }
        Field field = f6718;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
