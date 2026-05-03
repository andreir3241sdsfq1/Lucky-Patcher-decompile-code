package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0303 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m1049(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            ViewOnLongClickListenerC0304.m1054(view, charSequence);
        }
    }
}
