package p130;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: ᵎᵎ.ʻˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4263 extends C4261 {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean f11710 = true;

    C4263() {
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void mo9557(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo9557(view, i);
        } else if (f11710) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f11710 = false;
            }
        }
    }
}
