package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0298;
import p053.C2796;
import p053.C2805;

/* JADX INFO: renamed from: com.google.android.material.internal.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1170 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final int[] f4074 = {C2796.f8157};

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f4075 = {C2796.f8158};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m4552(Context context) {
        m4556(context, f4074, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m4553(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8691, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(C2805.f8693, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C2796.f8163, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m4554(context);
            }
        }
        m4552(context);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m4554(Context context) {
        m4556(context, f4075, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m4555(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        boolean zM4557;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2805.f8691, i, i2);
        if (!typedArrayObtainStyledAttributes.getBoolean(C2805.f8694, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM4557 = typedArrayObtainStyledAttributes.getResourceId(C2805.f8692, -1) != -1;
        } else {
            zM4557 = m4557(context, attributeSet, iArr, i, i2, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM4557) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static void m4556(Context context, int[] iArr, String str) {
        if (m4558(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static boolean m4557(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        for (int i3 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i3, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean m4558(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static TypedArray m4559(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m4553(context, attributeSet, i, i2);
        m4555(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static C0298 m4560(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m4553(context, attributeSet, i, i2);
        m4555(context, attributeSet, iArr, i, i2, iArr2);
        return C0298.m1016(context, attributeSet, iArr, i, i2);
    }
}
