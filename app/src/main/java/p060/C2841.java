package p060;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p068.C2851;
import p137.C4416;

/* JADX INFO: renamed from: ʽˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2841 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m7569(Context context, int i, int i2) {
        TypedValue typedValueM7589 = C2851.m7589(context, i);
        return typedValueM7589 != null ? typedValueM7589.data : i2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m7570(Context context, int i, String str) {
        return C2851.m7591(context, i, str);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m7571(View view, int i) {
        return C2851.m7592(view, i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static int m7572(View view, int i, int i2) {
        return m7569(view.getContext(), i, i2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m7573(int i, int i2) {
        return C4416.m9881(i2, i);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static int m7574(int i, int i2, float f) {
        return m7573(i, C4416.m9883(i2, Math.round(Color.alpha(i2) * f)));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static int m7575(View view, int i, int i2, float f) {
        return m7574(m7571(view, i), m7571(view, i2), f);
    }
}
