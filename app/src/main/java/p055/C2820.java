package p055;

import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: ʽʽ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2820 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m7544(Object obj, Object obj2) {
        return Build.VERSION.SDK_INT >= 19 ? C2819.m7543(obj, obj2) : obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m7545(Object... objArr) {
        return Build.VERSION.SDK_INT >= 19 ? Arrays.hashCode(objArr) : Arrays.hashCode(objArr);
    }
}
