package p131;

import android.content.Context;
import android.os.Process;
import androidx.core.app.C0493;

/* JADX INFO: renamed from: ᵔ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C4366 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m9759(Context context, String str, int i, int i2, String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String strM1499 = C0493.m1499(str);
        if (strM1499 == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return C0493.m1498(context, strM1499, str2) != 0 ? -2 : 0;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m9760(Context context, String str) {
        return m9759(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
