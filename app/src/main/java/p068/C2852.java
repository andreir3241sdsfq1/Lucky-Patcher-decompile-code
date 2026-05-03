package p068;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0298;
import p078.C2966;

/* JADX INFO: renamed from: ʽٴ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2852 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ColorStateList m7593(Context context, TypedArray typedArray, int i) {
        int color;
        int resourceId;
        ColorStateList colorStateListM7942;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM7942 = C2966.m7942(context, resourceId)) == null) ? (Build.VERSION.SDK_INT > 15 || (color = typedArray.getColor(i, -1)) == -1) ? typedArray.getColorStateList(i) : ColorStateList.valueOf(color) : colorStateListM7942;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static ColorStateList m7594(Context context, C0298 c0298, int i) {
        int iM1018;
        int iM1030;
        ColorStateList colorStateListM7942;
        return (!c0298.m1035(i) || (iM1030 = c0298.m1030(i, 0)) == 0 || (colorStateListM7942 = C2966.m7942(context, iM1030)) == null) ? (Build.VERSION.SDK_INT > 15 || (iM1018 = c0298.m1018(i, -1)) == -1) ? c0298.m1019(i) : ColorStateList.valueOf(iM1018) : colorStateListM7942;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m7595(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Drawable m7596(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableM7943;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableM7943 = C2966.m7943(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableM7943;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static int m7597(TypedArray typedArray, int i, int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C2853 m7598(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new C2853(context, resourceId);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static boolean m7599(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static boolean m7600(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
