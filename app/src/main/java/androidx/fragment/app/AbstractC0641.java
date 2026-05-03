package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.C0471;
import p055.C2825;
import p131.C4362;

/* JADX INFO: renamed from: androidx.fragment.app.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0641<E> extends AbstractC0631 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Activity f2293;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Context f2294;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final Handler f2295;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f2296;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final AbstractC0649 f2297;

    AbstractC0641(ActivityC0618 activityC0618) {
        this(activityC0618, activityC0618, new Handler(), 0);
    }

    @Override // androidx.fragment.app.AbstractC0631
    /* JADX INFO: renamed from: ʽ */
    public View mo1932(int i) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0631
    /* JADX INFO: renamed from: ʾ */
    public boolean mo1933() {
        return true;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Activity m2048() {
        return this.f2293;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Context m2049() {
        return this.f2294;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Handler m2050() {
        return this.f2295;
    }

    /* JADX INFO: renamed from: ˉ */
    public abstract E mo2001();

    /* JADX INFO: renamed from: ˊ */
    public LayoutInflater mo2002() {
        return LayoutInflater.from(this.f2294);
    }

    @Deprecated
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m2051(Fragment fragment, String[] strArr, int i) {
    }

    /* JADX INFO: renamed from: ˎ */
    public boolean mo2003(Fragment fragment) {
        return true;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m2052(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        C4362.m9753(this.f2294, intent, bundle);
    }

    @Deprecated
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m2053(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        C0471.m1476(this.f2293, intentSender, i, intent, i2, i3, i4, bundle);
    }

    /* JADX INFO: renamed from: י */
    public void mo2004() {
    }

    AbstractC0641(Activity activity, Context context, Handler handler, int i) {
        this.f2297 = new C0668();
        this.f2293 = activity;
        this.f2294 = (Context) C2825.m7554(context, "context == null");
        this.f2295 = (Handler) C2825.m7554(handler, "handler == null");
        this.f2296 = i;
    }
}
