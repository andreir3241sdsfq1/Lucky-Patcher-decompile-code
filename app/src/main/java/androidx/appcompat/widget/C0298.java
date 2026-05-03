package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p078.C2966;
import p135.C4405;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0298 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f1066;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final TypedArray f1067;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TypedValue f1068;

    private C0298(Context context, TypedArray typedArray) {
        this.f1066 = context;
        this.f1067 = typedArray;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static C0298 m1014(Context context, int i, int[] iArr) {
        return new C0298(context, context.obtainStyledAttributes(i, iArr));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static C0298 m1015(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0298(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static C0298 m1016(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0298(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m1017(int i, boolean z) {
        return this.f1067.getBoolean(i, z);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m1018(int i, int i2) {
        return this.f1067.getColor(i, i2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public ColorStateList m1019(int i) {
        int resourceId;
        ColorStateList colorStateListM7942;
        return (!this.f1067.hasValue(i) || (resourceId = this.f1067.getResourceId(i, 0)) == 0 || (colorStateListM7942 = C2966.m7942(this.f1066, resourceId)) == null) ? this.f1067.getColorStateList(i) : colorStateListM7942;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public float m1020(int i, float f) {
        return this.f1067.getDimension(i, f);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m1021(int i, int i2) {
        return this.f1067.getDimensionPixelOffset(i, i2);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m1022(int i, int i2) {
        return this.f1067.getDimensionPixelSize(i, i2);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public Drawable m1023(int i) {
        int resourceId;
        return (!this.f1067.hasValue(i) || (resourceId = this.f1067.getResourceId(i, 0)) == 0) ? this.f1067.getDrawable(i) : C2966.m7943(this.f1066, resourceId);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public Drawable m1024(int i) {
        int resourceId;
        if (!this.f1067.hasValue(i) || (resourceId = this.f1067.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0336.m1121().m1126(this.f1066, resourceId, true);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public float m1025(int i, float f) {
        return this.f1067.getFloat(i, f);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public Typeface m1026(int i, int i2, C4405.AbstractC4406 abstractC4406) {
        int resourceId = this.f1067.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1068 == null) {
            this.f1068 = new TypedValue();
        }
        return C4405.m9838(this.f1066, resourceId, this.f1068, i2, abstractC4406);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m1027(int i, int i2) {
        return this.f1067.getInt(i, i2);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int m1028(int i, int i2) {
        return this.f1067.getInteger(i, i2);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int m1029(int i, int i2) {
        return this.f1067.getLayoutDimension(i, i2);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m1030(int i, int i2) {
        return this.f1067.getResourceId(i, i2);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public String m1031(int i) {
        return this.f1067.getString(i);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public CharSequence m1032(int i) {
        return this.f1067.getText(i);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public CharSequence[] m1033(int i) {
        return this.f1067.getTextArray(i);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public TypedArray m1034() {
        return this.f1067;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public boolean m1035(int i) {
        return this.f1067.hasValue(i);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m1036() {
        this.f1067.recycle();
    }
}
