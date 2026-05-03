package p028;

import android.os.Build;
import android.view.ViewGroup;
import p129.C4255;

/* JADX INFO: renamed from: ʼʼ.ʽʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2406 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m6437(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(C4255.f11657);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && C2377.m6349(viewGroup) == null) ? false : true;
    }
}
