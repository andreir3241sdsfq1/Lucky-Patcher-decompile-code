package p102;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: ʿʿ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C3995 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m8821(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 19) {
            return accessibilityEvent.getContentChangeTypes();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m8822(AccessibilityEvent accessibilityEvent, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityEvent.setContentChangeTypes(i);
        }
    }
}
