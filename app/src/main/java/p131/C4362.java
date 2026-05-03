package p131;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.TypedValue;
import java.io.File;

/* JADX INFO: renamed from: ᵔ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4362 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final Object f11887 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static TypedValue f11888;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m9746(Context context, String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m9747(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i) : context.getResources().getColor(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static ColorStateList m9748(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColorStateList(i) : context.getResources().getColorStateList(i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static Drawable m9749(Context context, int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            return context.getDrawable(i);
        }
        if (i3 >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f11887) {
            try {
                if (f11888 == null) {
                    f11888 = new TypedValue();
                }
                context.getResources().getValue(i, f11888, true);
                i2 = f11888.resourceId;
            } catch (Throwable th) {
                throw th;
            }
        }
        return context.getResources().getDrawable(i2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static File[] m9750(Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static File[] m9751(Context context, String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static boolean m9752(Context context, Intent[] intentArr, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivities(intentArr, bundle);
            return true;
        }
        context.startActivities(intentArr);
        return true;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static void m9753(Context context, Intent intent, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivity(intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }
}
