package p043;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import p045.C2759;

/* JADX INFO: renamed from: ʼᐧ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2747 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static C2747 f7666;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f7667;

    private C2747(Context context) {
        this.f7667 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static C2747 m7466(Context context) {
        C2759.m7477(context);
        synchronized (C2747.class) {
            try {
                if (f7666 == null) {
                    C2750.m7469(context);
                    f7666 = new C2747(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7666;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static AbstractBinderC2751 m7467(PackageInfo packageInfo, AbstractBinderC2751... abstractBinderC2751Arr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        BinderC2752 binderC2752 = new BinderC2752(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < abstractBinderC2751Arr.length; i++) {
            if (abstractBinderC2751Arr[i].equals(binderC2752)) {
                return abstractBinderC2751Arr[i];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean m7468(PackageInfo packageInfo, boolean z) {
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? m7467(packageInfo, C2754.f7675) : m7467(packageInfo, C2754.f7675[0])) != null) {
                return true;
            }
        }
        return false;
    }
}
