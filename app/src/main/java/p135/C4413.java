package p135;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: ⁱ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4413 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m9849(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        return !m9858(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m9850(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m9858(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static ColorStateList m9851(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        if (!m9858(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        int i2 = typedValue.type;
        if (i2 != 2) {
            return (i2 < 28 || i2 > 31) ? C4394.m9792(typedArray.getResources(), typedArray.getResourceId(i, 0), theme) : m9852(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static ColorStateList m9852(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C4395 m9853(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i, int i2) {
        if (m9858(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return C4395.m9797(typedValue.data);
            }
            C4395 c4395M9800 = C4395.m9800(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (c4395M9800 != null) {
                return c4395M9800;
            }
        }
        return C4395.m9797(i2);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static float m9854(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return !m9858(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static int m9855(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m9858(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static int m9856(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !m9858(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String m9857(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (m9858(xmlPullParser, str)) {
            return typedArray.getString(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static boolean m9858(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static TypedArray m9859(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static TypedValue m9860(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (m9858(xmlPullParser, str)) {
            return typedArray.peekValue(i);
        }
        return null;
    }
}
