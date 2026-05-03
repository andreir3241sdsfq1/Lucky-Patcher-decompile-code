package com.google.android.finsky.services;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.apksig.internal.apk.AndroidBinXmlParser;
import com.android.vending.licensing.ILicensingService;
import com.android.vending.licensing.InterfaceC0946;
import com.android.vending.licensing.InterfaceC0949;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.json.JSONObject;
import p037.C2604;
import p076.C2908;
import p076.C2909;
import p085.C3069;
import ru.aaaaabai.installer.PkgName;

/* JADX INFO: loaded from: classes.dex */
public class LicensingService extends Service {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static ServiceConnection f3281;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    ILicensingService f3283;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean f3284 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int f3285 = 255;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String f3286 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public String f3287 = "";

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public Bundle f3288 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ILicensingService.AbstractBinderC0943 f3282 = new BinderC0967();

    /* JADX INFO: renamed from: com.google.android.finsky.services.LicensingService$ʻ, reason: contains not printable characters */
    class ServiceConnectionC0964 implements ServiceConnection {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f3289;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ long f3290;

        /* JADX INFO: renamed from: com.google.android.finsky.services.LicensingService$ʻ$ʻ, reason: contains not printable characters */
        class BinderC0965 extends InterfaceC0946.AbstractBinderC0947 {
            BinderC0965() {
            }

            @Override // com.android.vending.licensing.InterfaceC0946
            /* JADX INFO: renamed from: ˑ */
            public void mo3566(int i, String str, String str2) throws RemoteException {
                LicensingService licensingService = LicensingService.this;
                licensingService.f3285 = i;
                licensingService.f3287 = str;
                licensingService.f3286 = str2;
                licensingService.f3284 = true;
            }
        }

        /* JADX INFO: renamed from: com.google.android.finsky.services.LicensingService$ʻ$ʼ, reason: contains not printable characters */
        class BinderC0966 extends InterfaceC0949.AbstractBinderC0950 {
            BinderC0966() {
            }

            @Override // com.android.vending.licensing.InterfaceC0949
            /* JADX INFO: renamed from: ˎ */
            public void mo3568(int i, Bundle bundle) throws RemoteException {
                LicensingService licensingService = LicensingService.this;
                licensingService.f3285 = i;
                if (i == 0) {
                    licensingService.f3288 = bundle;
                }
                licensingService.f3284 = true;
            }
        }

        ServiceConnectionC0964(String str, long j) {
            this.f3289 = str;
            this.f3290 = j;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3069.m8102("Licensing service try to connect.");
            LicensingService.this.f3283 = ILicensingService.AbstractBinderC0943.m3561(iBinder);
            try {
                C3069.m8102("Calling checkLicense on service for " + this.f3289);
                LicensingService.this.f3283.mo3559(this.f3290, this.f3289, new BinderC0965());
                LicensingService.this.f3283.mo3560(this.f3289, new BinderC0966(), new Bundle());
            } catch (RemoteException e) {
                e.printStackTrace();
                LicensingService.this.f3284 = true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3069.m8102("Licensing service disconnected.");
            LicensingService.this.f3283 = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.finsky.services.LicensingService$ʼ, reason: contains not printable characters */
    class BinderC0967 extends ILicensingService.AbstractBinderC0943 {
        BinderC0967() {
        }

        @Override // com.android.vending.licensing.ILicensingService
        /* JADX INFO: renamed from: ʼ */
        public void mo3559(long j, String str, InterfaceC0946 interfaceC0946) throws RemoteException {
            try {
                PackageInfo packageInfo = LicensingService.this.getPackageManager().getPackageInfo(str, ItemType.CLASS_DATA_ITEM);
                LicensingService.this.m3591(j, str);
                LicensingService licensingService = LicensingService.this;
                int i = licensingService.f3285;
                if (i == 255 || i != 0 || licensingService.f3287 == null || licensingService.f3286 == null) {
                    C3069.m8102("Package Name: " + str);
                    C3069.m8102("Version Code: " + packageInfo.versionCode);
                    String str2 = "0|" + j + "|" + str + "|" + packageInfo.versionCode + "|ANlOHQOShF3uJUwv3Ql+fbsgEG9FD35Hag==|" + (System.currentTimeMillis() + 31536000000L) + ":GR=10&VT=" + String.valueOf(System.currentTimeMillis() + Long.valueOf("31622400000").longValue()) + "&GT=" + String.valueOf(System.currentTimeMillis() + 63072000000L);
                    C3069.m8102(str2);
                    new C2604("w").m7365(4000L);
                    interfaceC0946.mo3566(0, str2, C2604.m7265(str2));
                } else {
                    C3069.m8102("Transfer license from Google Play: responceCode:" + LicensingService.this.f3285 + " signedData:" + LicensingService.this.f3287 + " signature:" + LicensingService.this.f3286);
                    LicensingService licensingService2 = LicensingService.this;
                    interfaceC0946.mo3566(licensingService2.f3285, licensingService2.f3287, licensingService2.f3286);
                }
            } catch (Exception unused) {
                try {
                    interfaceC0946.mo3566(AndroidBinXmlParser.Chunk.RES_XML_TYPE_START_ELEMENT, null, null);
                } catch (RemoteException unused2) {
                }
            }
        }

        @Override // com.android.vending.licensing.ILicensingService
        /* JADX INFO: renamed from: ˊ */
        public void mo3560(String str, InterfaceC0949 interfaceC0949, Bundle bundle) throws RemoteException {
            C3069.m8102("app:" + str + " use license verification V2");
            StringBuilder sb = new StringBuilder();
            sb.append("Package Name: ");
            sb.append(str);
            C3069.m8102(sb.toString());
            C2604.m7326(bundle);
            try {
                new C2604("w").m7365(4000L);
                Bundle bundle2 = new Bundle();
                String str2 = ("" + C2908.m7833(new JSONObject().put("alg", "RS256").put("typ", "JWT").toString().getBytes("UTF-8")) + ".") + C2908.m7833(new JSONObject().put("packageName", str).put("aud", C2604.m7114(8)).put("exp", C2604.m7111(1000000000L, 9999999999L)).put("iat", C2604.m7111(1000000000L, 9999999999L)).put("iss", "").put("jti", "").put("nbf", 0).put("sub", "" + C2604.m7111(1000000000L, 9999999999L)).put("type", "").toString().getBytes("UTF-8"));
                bundle2.putString("LICENSE_DATA", str2 + "." + C2604.m7266(str2));
                interfaceC0949.mo3568(0, bundle2);
            } catch (Exception unused) {
                try {
                    interfaceC0949.mo3568(1, null);
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m3590() {
        if (this.f3283 != null) {
            try {
                C3069.m8089().unbindService(f3281);
            } catch (IllegalArgumentException unused) {
            }
            this.f3283 = null;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3282;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m3591(long j, String str) {
        boolean zBindService;
        f3281 = new ServiceConnectionC0964(str, j);
        if (this.f3283 == null) {
            try {
                Intent intent = new Intent(new String(C2908.m7829("Y29tLmFuZHJvaWQudmVuZGluZy5saWNlbnNpbmcuSUxpY2Vuc2luZ1NlcnZpY2U=")));
                intent.setPackage("com.android.vending");
                intent.putExtra("xexe", "lp");
                intent.putExtra(PkgName.getPkgName(), "");
                int i = 0;
                if (C3069.m8092().queryIntentServices(intent, 0).isEmpty()) {
                    new C2604("w").m7365(5000L);
                }
                if (C3069.m8092().queryIntentServices(intent, 0).isEmpty()) {
                    zBindService = false;
                } else {
                    zBindService = false;
                    for (ResolveInfo resolveInfo : C3069.m8092().queryIntentServices(intent, 0)) {
                        String str2 = resolveInfo.serviceInfo.packageName;
                        if (str2 != null && str2.equals("com.android.vending")) {
                            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                            Intent intent2 = new Intent();
                            intent2.setComponent(componentName);
                            intent2.putExtra("xexe", "lp");
                            zBindService = C3069.m8089().bindService(intent2, f3281, 1);
                        }
                    }
                }
                if (!zBindService) {
                    m3590();
                    return;
                }
                while (!this.f3284) {
                    new C2604("w").m7365(2000L);
                    if (i > 10) {
                        break;
                    } else {
                        i++;
                    }
                }
                C3069.m8102("Stop licensing");
                m3590();
            } catch (SecurityException unused) {
                m3590();
            } catch (C2909 e) {
                e.printStackTrace();
                m3590();
            }
        }
    }
}
