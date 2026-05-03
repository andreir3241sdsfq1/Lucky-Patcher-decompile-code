package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: androidx.core.app.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0493 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m1498(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C0487.m1492(context.getSystemService(C0485.m1490())).noteProxyOpNoThrow(str, str2);
        }
        return 1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String m1499(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AppOpsManager.permissionToOp(str);
        }
        return null;
    }
}
