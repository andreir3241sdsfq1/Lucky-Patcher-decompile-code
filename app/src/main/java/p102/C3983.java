package p102;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: renamed from: ʿʿ.ʻˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3983 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m8815(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollX(i);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m8816(AccessibilityRecord accessibilityRecord, int i) {
        if (Build.VERSION.SDK_INT >= 15) {
            accessibilityRecord.setMaxScrollY(i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m8817(AccessibilityRecord accessibilityRecord, View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            accessibilityRecord.setSource(view, i);
        }
    }
}
