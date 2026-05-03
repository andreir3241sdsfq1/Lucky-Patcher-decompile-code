package p043;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p045.C2759;
import p045.C2762;
import p047.C2765;
import p047.C2766;
import p047.C2767;

/* JADX INFO: renamed from: ʼᐧ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2746 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    @Deprecated
    public static final int f7663 = 12451000;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static final AtomicBoolean f7664 = new AtomicBoolean();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final AtomicBoolean f7665 = new AtomicBoolean();

    @Deprecated
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m7461(Context context, int i) {
        try {
            context.getResources().getString(C2748.f7668);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f7665.get()) {
            int iM7479 = C2762.m7479(context);
            if (iM7479 == 0) {
                throw new IllegalStateException("A required meta-data tag in your app's AndroidManifest.xml does not exist.  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
            int i2 = f7663;
            if (iM7479 != i2) {
                StringBuilder sb = new StringBuilder(320);
                sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                sb.append(i2);
                sb.append(" but found ");
                sb.append(iM7479);
                sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                throw new IllegalStateException(sb.toString());
            }
        }
        return m7465(context, (C2765.m7488(context) || C2765.m7489(context)) ? false : true, i);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m7462(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i == 1) {
            return m7464(context, "com.google.android.gms");
        }
        return false;
    }

    @TargetApi(18)
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m7463(Context context) {
        Bundle applicationRestrictions;
        return C2766.m7490() && (applicationRestrictions = C2744.m7459(context.getSystemService("user")).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static boolean m7464(Context context, String str) {
        ApplicationInfo applicationInfo;
        boolean zEquals = str.equals("com.google.android.gms");
        if (C2766.m7492()) {
            try {
                Iterator it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                while (it.hasNext()) {
                    if (str.equals(C2742.m7457(it.next()).getAppPackageName())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, ItemType.CLASS_DATA_ITEM);
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return zEquals ? applicationInfo.enabled : applicationInfo.enabled && !m7463(context);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static int m7465(Context context, boolean z, int i) {
        PackageInfo packageInfo;
        C2759.m7475(i >= 0);
        PackageManager packageManager = context.getPackageManager();
        if (z) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play Store is missing.");
                return 9;
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            C2747.m7466(context);
            if (!C2747.m7468(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", "Google Play services signature invalid.");
                return 9;
            }
            if (z && (!C2747.m7468(packageInfo, true) || !packageInfo.signatures[0].equals(packageInfo2.signatures[0]))) {
                Log.w("GooglePlayServicesUtil", "Google Play Store signature invalid.");
                return 9;
            }
            if (C2767.m7495(packageInfo2.versionCode) >= C2767.m7495(i)) {
                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                if (applicationInfo == null) {
                    try {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.wtf("GooglePlayServicesUtil", "Google Play services missing when getting application info.", e);
                        return 1;
                    }
                }
                return !applicationInfo.enabled ? 3 : 0;
            }
            int i2 = packageInfo2.versionCode;
            StringBuilder sb = new StringBuilder(77);
            sb.append("Google Play services out of date.  Requires ");
            sb.append(i);
            sb.append(" but found ");
            sb.append(i2);
            Log.w("GooglePlayServicesUtil", sb.toString());
            return 2;
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 1;
        }
    }
}
