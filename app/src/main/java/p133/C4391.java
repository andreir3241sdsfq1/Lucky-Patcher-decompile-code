package p133;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import java.util.Iterator;
import p131.C4362;

/* JADX INFO: renamed from: ᵢ.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4391 {

    /* JADX INFO: renamed from: ᵢ.ᵢ$ʻ, reason: contains not printable characters */
    class C4392 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ IntentSender f11931;

        C4392(IntentSender intentSender) {
            this.f11931 = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.f11931.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m9788(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C4388.m9785(context.getSystemService(C4387.m9784())).isRequestPinShortcutSupported();
        }
        if (C4362.m9746(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static boolean m9789(Context context, C4385 c4385, IntentSender intentSender) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C4388.m9785(context.getSystemService(C4387.m9784())).requestPinShortcut(c4385.m9778(), intentSender);
        }
        if (!m9788(context)) {
            return false;
        }
        Intent intentM9777 = c4385.m9777(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
        if (intentSender == null) {
            context.sendBroadcast(intentM9777);
            return true;
        }
        context.sendOrderedBroadcast(intentM9777, null, new C4392(intentSender), null, -1, null, null);
        return true;
    }
}
