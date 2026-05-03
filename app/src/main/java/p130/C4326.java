package p130;

import android.view.ViewGroup;

/* JADX INFO: renamed from: ᵎᵎ.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4326 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private ViewGroup f11819;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Runnable f11820;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C4326 m9645(ViewGroup viewGroup) {
        return (C4326) viewGroup.getTag(C4322.f11815);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m9646(ViewGroup viewGroup, C4326 c4326) {
        viewGroup.setTag(C4322.f11815, c4326);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9647() {
        Runnable runnable;
        if (m9645(this.f11819) != this || (runnable = this.f11820) == null) {
            return;
        }
        runnable.run();
    }
}
