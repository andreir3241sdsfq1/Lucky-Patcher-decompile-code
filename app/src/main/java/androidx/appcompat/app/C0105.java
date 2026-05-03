package androidx.appcompat.app;

/* JADX INFO: renamed from: androidx.appcompat.app.ᴵᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0105 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C0105 f369;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public long f370;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public long f371;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int f372;

    C0105() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C0105 m309() {
        if (f369 == null) {
            f369 = new C0105();
        }
        return f369;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m310(long j, double d, double d2) {
        float f = (j - 946728000000L) / 8.64E7f;
        double d3 = (0.01720197f * f) + 6.24006f;
        double dSin = Math.sin(d3) * 0.03341960161924362d;
        Double.isNaN(d3);
        double dSin2 = dSin + d3 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        Double.isNaN(f - 9.0E-4f);
        double dRound = Math.round(r11 - r7) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = dRound + ((-d2) / 360.0d) + (Math.sin(d3) * 0.0053d) + (Math.sin(2.0d * dSin2) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin2) * Math.sin(0.4092797040939331d));
        double d4 = 0.01745329238474369d * d;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(d4) * Math.sin(dAsin))) / (Math.cos(d4) * Math.cos(dAsin));
        if (dSin4 >= 1.0d) {
            this.f372 = 1;
            this.f370 = -1L;
            this.f371 = -1L;
            return;
        }
        if (dSin4 <= -1.0d) {
            this.f372 = 0;
            this.f370 = -1L;
            this.f371 = -1L;
            return;
        }
        double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
        Double.isNaN(dAcos);
        this.f370 = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
        Double.isNaN(dAcos);
        long jRound = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
        this.f371 = jRound;
        if (jRound >= j || this.f370 <= j) {
            this.f372 = 1;
        } else {
            this.f372 = 0;
        }
    }
}
