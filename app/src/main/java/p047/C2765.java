package p047;

import android.annotation.TargetApi;
import android.content.Context;

/* JADX INFO: renamed from: ʼᵢ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2765 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Boolean f7686;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Boolean f7687;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Boolean f7688;

    @TargetApi(21)
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m7486(Context context) {
        if (f7687 == null) {
            f7687 = Boolean.valueOf(C2766.m7492() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f7687.booleanValue();
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m7487(Context context) {
        if (f7686 == null) {
            f7686 = Boolean.valueOf(C2766.m7491() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f7686.booleanValue();
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m7488(Context context) {
        if (!m7487(context)) {
            return false;
        }
        if (C2766.m7493()) {
            return m7486(context) && !C2766.m7494();
        }
        return true;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m7489(Context context) {
        if (f7688 == null) {
            f7688 = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f7688.booleanValue();
    }
}
