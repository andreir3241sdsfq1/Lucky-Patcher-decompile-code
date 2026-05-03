package p077;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ʽﾞ.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2954 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final AbstractC2963 f9013 = AbstractC2963.m7938();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f9014;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private long f9015;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private long f9016;

    /* JADX INFO: renamed from: ʽﾞ.ᵔ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C2955 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f9017;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f9017 = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9017[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9017[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9017[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9017[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9017[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9017[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    C2954() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m7918(TimeUnit timeUnit) {
        switch (C2955.f9017[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static TimeUnit m7919(long j) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C2954 m7920() {
        return new C2954();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private long m7921() {
        return this.f9014 ? (this.f9013.mo4905() - this.f9016) + this.f9015 : this.f9015;
    }

    public String toString() {
        long jM7921 = m7921();
        TimeUnit timeUnitM7919 = m7919(jM7921);
        double d = jM7921;
        double dConvert = TimeUnit.NANOSECONDS.convert(1L, timeUnitM7919);
        Double.isNaN(d);
        Double.isNaN(dConvert);
        return C2935.m7881(d / dConvert) + " " + m7918(timeUnitM7919);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long m7922(TimeUnit timeUnit) {
        return timeUnit.convert(m7921(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C2954 m7923() {
        C2938.m7901(!this.f9014, "This stopwatch is already running.");
        this.f9014 = true;
        this.f9016 = this.f9013.mo4905();
        return this;
    }
}
