package com.google.android.gms.ads.identifier;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.ads.identifier.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C0968 extends Thread {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final /* synthetic */ Map f3304;

    C0968(AdvertisingIdClient advertisingIdClient, Map map) {
        this.f3304 = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.f3304;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        zzc.zza(builderBuildUpon.build().toString());
    }
}
