package p130;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: ᵎᵎ.ʻʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4259 extends C4351 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static boolean f11707 = true;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static boolean f11708 = true;

    C4259() {
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo9552(View view, Matrix matrix) {
        if (f11707) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f11707 = false;
            }
        }
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void mo9553(View view, Matrix matrix) {
        if (f11708) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f11708 = false;
            }
        }
    }
}
