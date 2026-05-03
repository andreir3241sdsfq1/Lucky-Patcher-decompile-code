package p071;

/* JADX INFO: renamed from: ʽᵎ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2868 extends C2867 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    float f8835 = -1.0f;

    @Override // p071.C2867
    /* JADX INFO: renamed from: ʻ */
    public void mo7623(C2892 c2892, float f, float f2, float f3) {
        c2892.m7792(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double dSin = Math.sin(Math.toRadians(f));
        double d = f3;
        Double.isNaN(d);
        double d2 = f2;
        Double.isNaN(d2);
        double dSin2 = Math.sin(Math.toRadians(90.0f - f));
        Double.isNaN(d);
        Double.isNaN(d2);
        c2892.m7790((float) (dSin * d * d2), (float) (dSin2 * d * d2));
    }
}
