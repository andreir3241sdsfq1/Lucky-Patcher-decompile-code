package p069;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: ʽᐧ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2861 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final boolean f8808;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f8809;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final int[] f8810;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final int[] f8811;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final int[] f8812;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final int[] f8813;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final int[] f8814;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final int[] f8815;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final int[] f8816;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final int[] f8817;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final int[] f8818;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static final String f8819;

    static {
        f8808 = Build.VERSION.SDK_INT >= 21;
        f8809 = new int[]{R.attr.state_pressed};
        f8810 = new int[]{R.attr.state_hovered, R.attr.state_focused};
        f8811 = new int[]{R.attr.state_focused};
        f8812 = new int[]{R.attr.state_hovered};
        f8813 = new int[]{R.attr.state_selected, R.attr.state_pressed};
        f8814 = new int[]{R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};
        f8815 = new int[]{R.attr.state_selected, R.attr.state_focused};
        f8816 = new int[]{R.attr.state_selected, R.attr.state_hovered};
        f8817 = new int[]{R.attr.state_selected};
        f8818 = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        f8819 = C2861.class.getSimpleName();
    }

    private C2861() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ColorStateList m7616(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f8818, 0)) != 0) {
            Log.w(f8819, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m7617(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}
