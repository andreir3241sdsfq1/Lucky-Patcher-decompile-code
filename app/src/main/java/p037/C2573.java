package p037;

import android.os.Build;
import ru.aaaaabai.installer.PkgName;

/* JADX INFO: renamed from: ʼˎ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2573 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final String f7028;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final String f7029;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final int f7030;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static final boolean f7031;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final boolean f7032;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final boolean f7033;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static final boolean f7034;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static final boolean f7035;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static final String f7036;

    static {
        String pkgName = PkgName.getPkgName();
        f7028 = pkgName;
        f7029 = pkgName + "_preferences";
        int i = Build.VERSION.SDK_INT;
        f7030 = i;
        f7031 = i >= 16;
        f7032 = i >= 17;
        f7033 = i >= 18;
        f7034 = i >= 19;
        boolean z = i >= 21;
        f7035 = z;
        f7036 = z ? "com.android.server.devicepolicy.DevicePolicyManagerService" : "com.android.server.DevicePolicyManagerService";
    }
}
