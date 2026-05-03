package p045;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import org.jf.dexlib2.Opcode;
import p048.C2770;

/* JADX INFO: renamed from: ʼᵎ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2762 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Object f7676 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f7677;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static String f7678;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int f7679;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m7479(Context context) {
        m7480(context);
        return f7679;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m7480(Context context) {
        synchronized (f7676) {
            try {
                if (f7677) {
                    return;
                }
                f7677 = true;
                try {
                    Bundle bundle = C2770.m7498(context).m7497(context.getPackageName(), Opcode.VOLATILE_FIELD_ACCESSOR).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f7678 = bundle.getString("com.google.app.id");
                    f7679 = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
