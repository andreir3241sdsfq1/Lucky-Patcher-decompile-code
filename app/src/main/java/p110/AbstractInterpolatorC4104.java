package p110;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: ˊˊ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractInterpolatorC4104 implements Interpolator {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final float[] f11050;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final float f11051;

    protected AbstractInterpolatorC4104(float[] fArr) {
        this.f11050 = fArr;
        this.f11051 = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f11050;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f11051;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.f11050;
        float f4 = fArr2[iMin];
        return f4 + (f3 * (fArr2[iMin + 1] - f4));
    }
}
