package p105;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import p052.C2785;
import p052.C2786;
import p052.C2788;
import p052.C2794;

/* JADX INFO: renamed from: ˈ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4046 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Context f10887;

    private C4046(Context context) {
        this.f10887 = context;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C4046 m8872(Context context) {
        return new C4046(context);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m8873() {
        return this.f10887.getApplicationInfo().targetSdkVersion < 14;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m8874() {
        return this.f10887.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m8875() {
        Configuration configuration = this.f10887.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int m8876() {
        return this.f10887.getResources().getDimensionPixelSize(C2788.f7750);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m8877() {
        TypedArray typedArrayObtainStyledAttributes = this.f10887.obtainStyledAttributes(null, C2794.f7888, C2785.f7702, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C2794.f8109, 0);
        Resources resources = this.f10887.getResources();
        if (!m8878()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C2788.f7749));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m8878() {
        return this.f10887.getResources().getBoolean(C2786.f7740);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m8879() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f10887).hasPermanentMenuKey();
    }
}
