package p130;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: ᵎᵎ.ﹳﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4351 extends C4265 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static boolean f11886 = true;

    C4351() {
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ʽ */
    public float mo9558(View view) {
        if (f11886) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f11886 = false;
            }
        }
        return view.getAlpha();
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˆ */
    public void mo9559(View view, float f) {
        if (f11886) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f11886 = false;
            }
        }
        view.setAlpha(f);
    }

    @Override // p130.C4265
    /* JADX INFO: renamed from: ʻ */
    public void mo9561(View view) {
    }

    @Override // p130.C4265
    /* JADX INFO: renamed from: ʾ */
    public void mo9562(View view) {
    }
}
