package com.google.common.cache;

import p077.C2928;
import p077.C2932;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.cache.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1298 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final long f4440;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final long f4441;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final long f4442;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final long f4443;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final long f4444;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final long f4445;

    public C1298(long j, long j2, long j3, long j4, long j5, long j6) {
        C2938.m7887(j >= 0);
        C2938.m7887(j2 >= 0);
        C2938.m7887(j3 >= 0);
        C2938.m7887(j4 >= 0);
        C2938.m7887(j5 >= 0);
        C2938.m7887(j6 >= 0);
        this.f4440 = j;
        this.f4441 = j2;
        this.f4442 = j3;
        this.f4443 = j4;
        this.f4444 = j5;
        this.f4445 = j6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1298)) {
            return false;
        }
        C1298 c1298 = (C1298) obj;
        return this.f4440 == c1298.f4440 && this.f4441 == c1298.f4441 && this.f4442 == c1298.f4442 && this.f4443 == c1298.f4443 && this.f4444 == c1298.f4444 && this.f4445 == c1298.f4445;
    }

    public int hashCode() {
        return C2932.m7878(Long.valueOf(this.f4440), Long.valueOf(this.f4441), Long.valueOf(this.f4442), Long.valueOf(this.f4443), Long.valueOf(this.f4444), Long.valueOf(this.f4445));
    }

    public String toString() {
        return C2928.m7869(this).m7874("hitCount", this.f4440).m7874("missCount", this.f4441).m7874("loadSuccessCount", this.f4442).m7874("loadExceptionCount", this.f4443).m7874("totalLoadTime", this.f4444).m7874("evictionCount", this.f4445).toString();
    }
}
