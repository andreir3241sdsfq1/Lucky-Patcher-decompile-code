package p028;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: renamed from: ʼʼ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2495 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m6598(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return Build.VERSION.SDK_INT >= 17 ? marginLayoutParams.getMarginEnd() : marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m6599(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return Build.VERSION.SDK_INT >= 17 ? marginLayoutParams.getMarginStart() : marginLayoutParams.leftMargin;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m6600(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            marginLayoutParams.setMarginEnd(i);
        } else {
            marginLayoutParams.rightMargin = i;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m6601(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            marginLayoutParams.setMarginStart(i);
        } else {
            marginLayoutParams.leftMargin = i;
        }
    }
}
