package p028;

import android.graphics.Rect;
import android.os.Build;
import android.view.Gravity;

/* JADX INFO: renamed from: ʼʼ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2480 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m6576(int i, int i2, int i3, Rect rect, Rect rect2, int i4) {
        if (Build.VERSION.SDK_INT >= 17) {
            Gravity.apply(i, i2, i3, rect, rect2, i4);
        } else {
            Gravity.apply(i, i2, i3, rect, rect2);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m6577(int i, int i2) {
        return Build.VERSION.SDK_INT >= 17 ? Gravity.getAbsoluteGravity(i, i2) : i & (-8388609);
    }
}
