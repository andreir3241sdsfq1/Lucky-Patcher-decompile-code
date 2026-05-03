package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;
import p131.C4362;

/* JADX INFO: renamed from: androidx.core.app.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0471 extends C4362 {

    /* JADX INFO: renamed from: androidx.core.app.ˋ$ʻ, reason: contains not printable characters */
    class RunnableC0472 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String[] f1872;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Activity f1873;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f1874;

        RunnableC0472(String[] strArr, Activity activity, int i) {
            this.f1872 = strArr;
            this.f1873 = activity;
            this.f1874 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f1872.length];
            PackageManager packageManager = this.f1873.getPackageManager();
            String packageName = this.f1873.getPackageName();
            int length = this.f1872.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f1872[i], packageName);
            }
            ((InterfaceC0474) this.f1873).onRequestPermissionsResult(this.f1874, this.f1872, iArr);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ˋ$ʼ, reason: contains not printable characters */
    class RunnableC0473 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ Activity f1875;

        RunnableC0473(Activity activity) {
            this.f1875 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1875.isFinishing() || C0479.m1488(this.f1875)) {
                return;
            }
            this.f1875.recreate();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.ˋ$ʽ, reason: contains not printable characters */
    public interface InterfaceC0474 {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* JADX INFO: renamed from: androidx.core.app.ˋ$ʾ, reason: contains not printable characters */
    public interface InterfaceC0475 {
        void validateRequestPermissionsRequestCode(int i);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m1468(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m1469(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.finishAfterTransition();
        } else {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1470(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.postponeEnterTransition();
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m1471(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            activity.recreate();
        } else if (i <= 23) {
            new Handler(activity.getMainLooper()).post(new RunnableC0473(activity));
        } else {
            if (C0479.m1488(activity)) {
                return;
            }
            activity.recreate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static void m1472(Activity activity, String[] strArr, int i) {
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof InterfaceC0475) {
                ((InterfaceC0475) activity).validateRequestPermissionsRequestCode(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof InterfaceC0474) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0472(strArr, activity, i));
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static void m1473(Activity activity, AbstractC0454 abstractC0454) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setEnterSharedElementCallback(null);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static void m1474(Activity activity, AbstractC0454 abstractC0454) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setExitSharedElementCallback(null);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static void m1475(Activity activity, Intent intent, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static void m1476(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static void m1477(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.startPostponedEnterTransition();
        }
    }
}
