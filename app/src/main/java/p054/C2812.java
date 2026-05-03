package p054;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: renamed from: ʽʼ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2812 implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final float[] f8736 = new float[9];

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final float[] f8737 = new float[9];

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Matrix f8738 = new Matrix();

    /* JADX INFO: renamed from: ʻ */
    public Matrix mo4387(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f8736);
        matrix2.getValues(this.f8737);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f8737;
            float f2 = fArr[i];
            float f3 = this.f8736[i];
            fArr[i] = f3 + ((f2 - f3) * f);
        }
        this.f8738.setValues(this.f8737);
        return this.f8738;
    }
}
