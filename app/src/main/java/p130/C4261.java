package p130;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: ᵎᵎ.ʻʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4261 extends C4259 {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static boolean f11709 = true;

    C4261() {
    }

    @Override // p130.C4265
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void mo9555(View view, int i, int i2, int i3, int i4) {
        if (f11709) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f11709 = false;
            }
        }
    }
}
