package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p052.C2794;
import p137.C4416;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0293 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final ThreadLocal<TypedValue> f1047 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static final int[] f1048 = {-16842910};

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final int[] f1049 = {R.attr.state_focused};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static final int[] f1050 = {R.attr.state_activated};

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static final int[] f1051 = {R.attr.state_pressed};

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static final int[] f1052 = {R.attr.state_checked};

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static final int[] f1053 = {R.attr.state_selected};

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static final int[] f1054 = {-16842919, -16842908};

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static final int[] f1055 = new int[0];

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final int[] f1056 = new int[1];

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m1005(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2794.f7919);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(C2794.f7924)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m1006(Context context, int i) {
        ColorStateList colorStateListM1009 = m1009(context, i);
        if (colorStateListM1009 != null && colorStateListM1009.isStateful()) {
            return colorStateListM1009.getColorForState(f1048, colorStateListM1009.getDefaultColor());
        }
        TypedValue typedValueM1010 = m1010();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM1010, true);
        return m1008(context, i, typedValueM1010.getFloat());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m1007(Context context, int i) {
        int[] iArr = f1056;
        iArr[0] = i;
        C0298 c0298M1015 = C0298.m1015(context, null, iArr);
        try {
            return c0298M1015.m1018(0, 0);
        } finally {
            c0298M1015.m1036();
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static int m1008(Context context, int i, float f) {
        return C4416.m9883(m1007(context, i), Math.round(Color.alpha(r0) * f));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static ColorStateList m1009(Context context, int i) {
        int[] iArr = f1056;
        iArr[0] = i;
        C0298 c0298M1015 = C0298.m1015(context, null, iArr);
        try {
            return c0298M1015.m1019(0);
        } finally {
            c0298M1015.m1036();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static TypedValue m1010() {
        ThreadLocal<TypedValue> threadLocal = f1047;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
