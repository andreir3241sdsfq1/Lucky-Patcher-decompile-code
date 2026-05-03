package p048;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: ʼⁱ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2769 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f7689;

    public C2769(Context context) {
        this.f7689 = context;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public ApplicationInfo m7497(String str, int i) throws PackageManager.NameNotFoundException {
        return this.f7689.getPackageManager().getApplicationInfo(str, i);
    }
}
