package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;
import p028.C2377;
import p053.C2805;
import p055.C2825;
import p068.C2852;
import p071.C2872;
import p071.C2879;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1051 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Rect f3699;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ColorStateList f3700;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final ColorStateList f3701;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final ColorStateList f3702;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f3703;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final C2879 f3704;

    private C1051(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C2879 c2879, Rect rect) {
        C2825.m7551(rect.left);
        C2825.m7551(rect.top);
        C2825.m7551(rect.right);
        C2825.m7551(rect.bottom);
        this.f3699 = rect;
        this.f3700 = colorStateList2;
        this.f3701 = colorStateList;
        this.f3702 = colorStateList3;
        this.f3703 = i;
        this.f3704 = c2879;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C1051 m4141(Context context, int i) {
        C2825.m7549(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C2805.f8481);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2805.f8482, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2805.f8484, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2805.f8483, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C2805.f8485, 0));
        ColorStateList colorStateListM7593 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8486);
        ColorStateList colorStateListM75932 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8491);
        ColorStateList colorStateListM75933 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8489);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C2805.f8490, 0);
        C2879 c2879M7738 = C2879.m7697(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8487, 0), typedArrayObtainStyledAttributes.getResourceId(C2805.f8488, 0)).m7738();
        typedArrayObtainStyledAttributes.recycle();
        return new C1051(colorStateListM7593, colorStateListM75932, colorStateListM75933, dimensionPixelSize, c2879M7738, rect);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int m4142() {
        return this.f3699.bottom;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int m4143() {
        return this.f3699.top;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m4144(TextView textView) {
        C2872 c2872 = new C2872();
        C2872 c28722 = new C2872();
        c2872.setShapeAppearanceModel(this.f3704);
        c28722.setShapeAppearanceModel(this.f3704);
        c2872.m7673(this.f3701);
        c2872.m7659(this.f3703, this.f3702);
        textView.setTextColor(this.f3700);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f3700.withAlpha(30), c2872, c28722) : c2872;
        Rect rect = this.f3699;
        C2377.m6318(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
