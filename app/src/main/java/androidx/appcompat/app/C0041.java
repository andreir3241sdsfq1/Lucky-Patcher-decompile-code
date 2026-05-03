package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;
import p131.C4366;

/* JADX INFO: renamed from: androidx.appcompat.app.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0041 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static C0041 f179;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f180;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final LocationManager f181;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C0042 f182 = new C0042();

    /* JADX INFO: renamed from: androidx.appcompat.app.ʻʻ$ʻ, reason: contains not printable characters */
    private static class C0042 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f183;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        long f184;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        long f185;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        long f186;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        long f187;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        long f188;

        C0042() {
        }
    }

    C0041(Context context, LocationManager locationManager) {
        this.f180 = context;
        this.f181 = locationManager;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C0041 m100(Context context) {
        if (f179 == null) {
            Context applicationContext = context.getApplicationContext();
            f179 = new C0041(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f179;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Location m101() {
        Location locationM102 = C4366.m9760(this.f180, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m102("network") : null;
        Location locationM1022 = C4366.m9760(this.f180, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m102("gps") : null;
        return (locationM1022 == null || locationM102 == null) ? locationM1022 != null ? locationM1022 : locationM102 : locationM1022.getTime() > locationM102.getTime() ? locationM1022 : locationM102;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Location m102(String str) {
        try {
            if (this.f181.isProviderEnabled(str)) {
                return this.f181.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean m103() {
        return this.f182.f188 > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m104(Location location) {
        long j;
        C0042 c0042 = this.f182;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0105 c0105M309 = C0105.m309();
        c0105M309.m310(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = c0105M309.f370;
        c0105M309.m310(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = c0105M309.f372 == 1;
        long j3 = c0105M309.f371;
        long j4 = c0105M309.f370;
        boolean z2 = z;
        c0105M309.m310(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = c0105M309.f371;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            j = (jCurrentTimeMillis > j4 ? j5 : jCurrentTimeMillis > j3 ? j4 : j3) + 60000;
        }
        c0042.f183 = z2;
        c0042.f184 = j2;
        c0042.f185 = j3;
        c0042.f186 = j4;
        c0042.f187 = j5;
        c0042.f188 = j;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean m105() {
        C0042 c0042 = this.f182;
        if (m103()) {
            return c0042.f183;
        }
        Location locationM101 = m101();
        if (locationM101 != null) {
            m104(locationM101);
            return c0042.f183;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
