package p130;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: ᵎᵎ.ʻˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4264 extends C4263 {
    C4264() {
    }

    @Override // p130.C4351, p130.C4265
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public float mo9558(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p130.C4261, p130.C4265
    /* JADX INFO: renamed from: ʿ */
    public void mo9555(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p130.C4351, p130.C4265
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo9559(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p130.C4263, p130.C4265
    /* JADX INFO: renamed from: ˈ */
    public void mo9557(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p130.C4259, p130.C4265
    /* JADX INFO: renamed from: ˉ */
    public void mo9552(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p130.C4259, p130.C4265
    /* JADX INFO: renamed from: ˊ */
    public void mo9553(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
