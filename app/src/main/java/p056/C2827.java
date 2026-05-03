package p056;

import android.graphics.Canvas;
import android.os.Build;

/* JADX INFO: renamed from: ʽʾ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2827 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m7557(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f, f2, f3, f4, i) : canvas.saveLayerAlpha(f, f2, f3, f4, i, 31);
    }
}
