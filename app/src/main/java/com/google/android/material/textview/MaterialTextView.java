package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0194;
import p053.C2796;
import p053.C2805;
import p068.C2851;
import p068.C2852;
import p073.C2903;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends C0194 {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m4803(Resources.Theme theme, int i) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i, C2805.f8504);
        int iM4806 = m4806(getContext(), typedArrayObtainStyledAttributes, C2805.f8506, C2805.f8507);
        typedArrayObtainStyledAttributes.recycle();
        if (iM4806 >= 0) {
            setLineHeight(iM4806);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean m4804(Context context) {
        return C2851.m7590(context, C2796.f8146, true);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static int m4805(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2805.f8508, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C2805.f8509, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int m4806(Context context, TypedArray typedArray, int... iArr) {
        int iM7595 = -1;
        for (int i = 0; i < iArr.length && iM7595 < 0; i++) {
            iM7595 = C2852.m7595(context, typedArray, iArr[i], -1);
        }
        return iM7595;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m4807(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2805.f8508, i, i2);
        int iM4806 = m4806(context, typedArrayObtainStyledAttributes, C2805.f8510, C2805.f8511);
        typedArrayObtainStyledAttributes.recycle();
        return iM4806 != -1;
    }

    @Override // androidx.appcompat.widget.C0194, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (m4804(context)) {
            m4803(context.getTheme(), i);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        int iM4805;
        super(C2903.m7826(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        if (m4804(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (m4807(context2, theme, attributeSet, i, i2) || (iM4805 = m4805(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            m4803(theme, iM4805);
        }
    }
}
