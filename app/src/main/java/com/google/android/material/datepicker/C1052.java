package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p053.C2796;
import p053.C2805;
import p068.C2851;
import p068.C2852;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1052 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C1051 f3705;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C1051 f3706;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C1051 f3707;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final C1051 f3708;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final C1051 f3709;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final C1051 f3710;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final C1051 f3711;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final Paint f3712;

    C1052(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2851.m7591(context, C2796.f8167, C1059.class.getCanonicalName()), C2805.f8471);
        this.f3705 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8475, 0));
        this.f3711 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8472, 0));
        this.f3706 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8473, 0));
        this.f3707 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8476, 0));
        ColorStateList colorStateListM7593 = C2852.m7593(context, typedArrayObtainStyledAttributes, C2805.f8477);
        this.f3708 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8479, 0));
        this.f3709 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8478, 0));
        this.f3710 = C1051.m4141(context, typedArrayObtainStyledAttributes.getResourceId(C2805.f8480, 0));
        Paint paint = new Paint();
        this.f3712 = paint;
        paint.setColor(colorStateListM7593.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
