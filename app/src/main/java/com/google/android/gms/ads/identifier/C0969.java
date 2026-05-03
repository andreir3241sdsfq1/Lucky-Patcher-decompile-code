package com.google.android.gms.ads.identifier;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.ads.identifier.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0969 extends Thread {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final WeakReference<AdvertisingIdClient> f3305;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final long f3306;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final CountDownLatch f3307 = new CountDownLatch(1);

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean f3308 = false;

    public C0969(AdvertisingIdClient advertisingIdClient, long j) {
        this.f3305 = new WeakReference<>(advertisingIdClient);
        this.f3306 = j;
        start();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final void m3596() {
        AdvertisingIdClient advertisingIdClient = this.f3305.get();
        if (advertisingIdClient != null) {
            advertisingIdClient.zza();
            this.f3308 = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f3307.await(this.f3306, TimeUnit.MILLISECONDS)) {
                return;
            }
            m3596();
        } catch (InterruptedException unused) {
            m3596();
        }
    }
}
