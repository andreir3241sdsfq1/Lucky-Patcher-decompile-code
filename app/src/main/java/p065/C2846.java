package p065;

/* JADX INFO: renamed from: ʽˑ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2846 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static float m7582(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static float m7583(float f, float f2, float f3, float f4, float f5, float f6) {
        return m7585(m7582(f, f2, f3, f4), m7582(f, f2, f5, f4), m7582(f, f2, f5, f6), m7582(f, f2, f3, f6));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static float m7584(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static float m7585(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }
}
