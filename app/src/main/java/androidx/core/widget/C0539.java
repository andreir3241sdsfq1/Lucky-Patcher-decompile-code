package androidx.core.widget;

import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: androidx.core.widget.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0539 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m1665(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f, f2);
        } else {
            edgeEffect.onPull(f);
        }
    }
}
