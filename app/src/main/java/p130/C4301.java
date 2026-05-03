package p130;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: renamed from: ᵎᵎ.ˈˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4301 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static boolean f11780 = true;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static InterfaceC4297 m9615(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new C4323(viewGroup) : C4277.m9586(viewGroup);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m9616(ViewGroup viewGroup, boolean z) {
        if (f11780) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f11780 = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m9617(ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            m9616(viewGroup, z);
        } else {
            C4312.m9634(viewGroup, z);
        }
    }
}
