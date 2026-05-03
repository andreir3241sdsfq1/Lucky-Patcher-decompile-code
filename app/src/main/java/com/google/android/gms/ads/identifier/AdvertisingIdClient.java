package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p043.C2738;
import p043.C2739;
import p043.C2740;
import p043.ServiceConnectionC2737;
import p045.C2759;
import p046.C2763;
import p050.AbstractBinderC2778;
import p050.InterfaceC2779;

/* JADX INFO: loaded from: classes.dex */
public class AdvertisingIdClient {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    ServiceConnectionC2737 f3295;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    InterfaceC2779 f3296;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean f3297;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final Object f3298;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C0969 f3299;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final Context f3300;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final long f3301;

    public static final class Info {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f3302;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f3303;

        @Deprecated
        public Info(String str, boolean z) {
            this.f3302 = str;
            this.f3303 = z;
        }

        @RecentlyNullable
        public String getId() {
            return this.f3302;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.f3303;
        }

        @RecentlyNonNull
        public String toString() {
            String str = this.f3302;
            boolean z = this.f3303;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    public AdvertisingIdClient(@RecentlyNonNull Context context) {
        this(context, 30000L, false, false);
    }

    @RecentlyNonNull
    public static Info getAdvertisingIdInfo(@RecentlyNonNull Context context) throws IllegalStateException, C2740, C2739, IOException {
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.m3594(false);
            Info infoM3592 = advertisingIdClient.m3592(-1);
            advertisingIdClient.m3595(infoM3592, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            return infoM3592;
        } finally {
        }
    }

    public static boolean getIsAdIdFakeForDebugLogging(@RecentlyNonNull Context context) throws C2740, C2739, IOException {
        boolean zMo7507;
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, false, false);
        try {
            advertisingIdClient.m3594(false);
            C2759.m7476("Calling this from your main thread can lead to deadlock");
            synchronized (advertisingIdClient) {
                try {
                    if (!advertisingIdClient.f3297) {
                        synchronized (advertisingIdClient.f3298) {
                            C0969 c0969 = advertisingIdClient.f3299;
                            if (c0969 == null || !c0969.f3308) {
                                throw new IOException("AdvertisingIdClient is not connected.");
                            }
                        }
                        try {
                            advertisingIdClient.m3594(false);
                            if (!advertisingIdClient.f3297) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                        }
                    }
                    C2759.m7477(advertisingIdClient.f3295);
                    C2759.m7477(advertisingIdClient.f3296);
                    try {
                        zMo7507 = advertisingIdClient.f3296.mo7507();
                    } catch (RemoteException e2) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            advertisingIdClient.m3593();
            return zMo7507;
        } finally {
            advertisingIdClient.zza();
        }
    }

    public static void setShouldSkipGmsCoreVersionCheck(boolean z) {
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Info m3592(int i) throws IOException {
        Info info;
        C2759.m7476("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f3297) {
                    synchronized (this.f3298) {
                        C0969 c0969 = this.f3299;
                        if (c0969 == null || !c0969.f3308) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m3594(false);
                        if (!this.f3297) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                C2759.m7477(this.f3295);
                C2759.m7477(this.f3296);
                try {
                    info = new Info(this.f3296.mo7506(), this.f3296.mo7508(true));
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m3593();
        return info;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final void m3593() {
        synchronized (this.f3298) {
            C0969 c0969 = this.f3299;
            if (c0969 != null) {
                c0969.f3307.countDown();
                try {
                    this.f3299.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.f3301;
            if (j > 0) {
                this.f3299 = new C0969(this, j);
            }
        }
    }

    protected final void finalize() throws Throwable {
        zza();
        super.finalize();
    }

    @RecentlyNonNull
    public Info getInfo() throws IOException {
        return m3592(-1);
    }

    public void start() throws IllegalStateException, C2740, C2739, IOException {
        m3594(true);
    }

    public final void zza() {
        C2759.m7476("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f3300 == null || this.f3295 == null) {
                    return;
                }
                try {
                    if (this.f3297) {
                        C2763.m7481().m7483(this.f3300, this.f3295);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f3297 = false;
                this.f3296 = null;
                this.f3295 = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final void m3594(boolean z) throws IllegalStateException, C2740, C2739, IOException {
        C2759.m7476("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f3297) {
                    zza();
                }
                Context context = this.f3300;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iM7455 = C2738.m7454().m7455(context, 12451000);
                    if (iM7455 != 0 && iM7455 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC2737 serviceConnectionC2737 = new ServiceConnectionC2737();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C2763.m7481().m7482(context, intent, serviceConnectionC2737, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f3295 = serviceConnectionC2737;
                        try {
                            this.f3296 = AbstractBinderC2778.m7509(serviceConnectionC2737.m7453(10000L, TimeUnit.MILLISECONDS));
                            this.f3297 = true;
                            if (z) {
                                m3593();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C2739(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final boolean m3595(Info info, boolean z, float f, long j, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (info != null) {
            map.put("limit_ad_tracking", true != info.isLimitAdTrackingEnabled() ? "0" : "1");
            String id = info.getId();
            if (id != null) {
                map.put("ad_id_size", Integer.toString(id.length()));
            }
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j));
        new C0968(this, map).start();
        return true;
    }

    public AdvertisingIdClient(@RecentlyNonNull Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        this.f3298 = new Object();
        C2759.m7477(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f3300 = context;
        this.f3297 = false;
        this.f3301 = j;
    }
}
