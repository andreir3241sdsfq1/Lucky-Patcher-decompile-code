package com.google.android.finsky.billing.iab;

import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p036.InterfaceC2566;
import p037.C2604;
import p041.C2731;
import p041.C2733;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class InAppBillingService extends Service {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static ServiceConnection f3272;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Context f3273;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    InterfaceC2566 f3277;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean f3274 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean f3275 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f3276 = false;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    IBinder f3278 = null;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final InterfaceC2566.AbstractBinderC2567 f3279 = new BinderC0963();

    /* JADX INFO: renamed from: com.google.android.finsky.billing.iab.InAppBillingService$ʻ, reason: contains not printable characters */
    class BinderC0963 extends InterfaceC2566.AbstractBinderC2567 {
        BinderC0963() {
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public Bundle mo3575(int i, String str, String str2, String str3, String str4) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 3 getBuyIntent");
            Bundle bundle = new Bundle();
            bundle.putInt("RESPONSE_CODE", 0);
            Intent intent = new Intent();
            intent.setClass(InAppBillingService.this.getApplicationContext(), BuyActivity.class);
            intent.setAction("com.google.android.finsky.billing.iab.BUY");
            intent.addFlags(3);
            intent.putExtra("packageName", str);
            intent.putExtra("product", str2);
            intent.putExtra("payload", str4);
            intent.putExtra("Type", str3);
            ArrayList<C2733> arrayListM7431 = new C2731(InAppBillingService.this.f3273, str).m7431();
            if (arrayListM7431.size() != 0) {
                for (C2733 c2733 : arrayListM7431) {
                    if (c2733.f7646 == 1 && c2733.f7642.equals(str2)) {
                        intent.putExtra("autorepeat", c2733.f7644);
                    }
                }
            }
            bundle.putParcelable("BUY_INTENT", PendingIntent.getActivity(InAppBillingService.this.getApplicationContext(), 0, intent, 167772160));
            return bundle;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Bundle mo3576(int i, String str, String str2, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " acknowledgePurchaseExtraParams");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putInt("RESPONSE_CODE", 0);
                bundle2.putString("DEBUG_MESSAGE", "Purchase is verifed.");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return bundle2;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public Bundle mo3577(int i, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 6 getBuyIntentExtraParams");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putInt("RESPONSE_CODE", 0);
                Intent intent = new Intent();
                intent.setClass(InAppBillingService.this.getApplicationContext(), BuyActivity.class);
                intent.setAction("com.google.android.finsky.billing.iab.BUY");
                intent.addFlags(3);
                intent.putExtra("packageName", str);
                intent.putExtra("product", str2);
                intent.putExtra("payload", str4);
                intent.putExtra("Type", str3);
                ArrayList<C2733> arrayListM7431 = new C2731(InAppBillingService.this.f3273, str).m7431();
                if (arrayListM7431.size() != 0) {
                    for (C2733 c2733 : arrayListM7431) {
                        if (c2733.f7646 == 1 && c2733.f7642.equals(str2)) {
                            intent.putExtra("autorepeat", c2733.f7644);
                        }
                    }
                }
                bundle2.putParcelable("BUY_INTENT", PendingIntent.getActivity(InAppBillingService.this.getApplicationContext(), 0, intent, 167772160));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return bundle2;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int mo3578(int i, String str, String str2, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " isBillingSupportedExtraParams");
            C2604.m7326(bundle);
            InAppBillingService.this.m3574();
            return i > 17 ? 3 : 0;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public int mo3579(int i, String str, String str2) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " isBillingSupported");
            InAppBillingService.this.m3574();
            return i > 17 ? 3 : 0;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public Bundle mo3580(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " getPurchasesExtraParams");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                return mo3589(i, str, str2, str3);
            } catch (Throwable th) {
                th.printStackTrace();
                return bundle2;
            }
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public Bundle mo3581(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 6 getPurchaseHistory");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                return mo3589(i, str, str2, str3);
            } catch (Throwable th) {
                th.printStackTrace();
                return bundle2;
            }
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public Bundle mo3582(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " getSubscriptionManagementIntent");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putInt("RESPONSE_CODE", 0);
                Intent intent = new Intent();
                intent.setClass(InAppBillingService.this.getApplicationContext(), BuyActivity.class);
                intent.setAction("com.google.android.finsky.billing.iab.BUY");
                intent.addFlags(3);
                intent.putExtra("packageName", str);
                intent.putExtra("product", str2);
                intent.putExtra("Type", str3);
                ArrayList<C2733> arrayListM7431 = new C2731(InAppBillingService.this.f3273, str).m7431();
                if (arrayListM7431.size() != 0) {
                    for (C2733 c2733 : arrayListM7431) {
                        if (c2733.f7646 == 1 && c2733.f7642.equals(str2)) {
                            intent.putExtra("autorepeat", c2733.f7644);
                        }
                    }
                }
                bundle2.putParcelable("SUBS_MANAGEMENT_INTENT", PendingIntent.getActivity(InAppBillingService.this.getApplicationContext(), 0, intent, 167772160));
                bundle2.putInt("RESPONSE_CODE", 0);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return bundle2;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public int mo3583(int i, String str, String str2) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 3 consumePurchase");
            try {
                C2731 c2731 = new C2731(InAppBillingService.this.f3273, str);
                for (C2733 c2733 : c2731.m7431()) {
                    if (c2733.f7645 == 1) {
                        if (c2733.f7646 != 1) {
                            try {
                                if (new JSONObject(c2733.f7643).get("purchaseToken").equals(str2)) {
                                    c2731.m7430(c2733);
                                    return 0;
                                }
                                continue;
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        } else {
                            c2733.f7645 = 3;
                            c2731.m7434(c2733);
                        }
                    }
                }
                return 0;
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        public int mo3584(int i, String str, String str2) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 6 stub");
            return 0;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(25:121|(4:243|122|123|(5:237|124|125|249|126))|(3:(24:241|128|(0)|138|(1:146)|147|(1:157)|158|159|247|160|161|259|162|163|253|164|165|233|166|184|185|231|186)|231|186)|137|138|(1:140)|146|147|(1:149)|157|158|159|247|160|161|259|162|163|253|164|165|233|166|184|185) */
        /* JADX WARN: Can't wrap try/catch for region: R(32:121|243|122|123|237|124|125|249|126|(3:(24:241|128|(0)|138|(1:146)|147|(1:157)|158|159|247|160|161|259|162|163|253|164|165|233|166|184|185|231|186)|231|186)|137|138|(1:140)|146|147|(1:149)|157|158|159|247|160|161|259|162|163|253|164|165|233|166|184|185) */
        /* JADX WARN: Code restructure failed: missing block: B:168:0x0546, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:170:0x0549, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:171:0x054a, code lost:
        
            r2 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:172:0x054d, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x054e, code lost:
        
            r2 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:175:0x0552, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:176:0x0553, code lost:
        
            r2 = r8;
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0191 A[Catch: all -> 0x01cd, TryCatch #6 {all -> 0x01cd, blocks: (B:69:0x017e, B:70:0x018b, B:72:0x0191, B:75:0x019e, B:83:0x01b1, B:93:0x01d9, B:98:0x01ea, B:101:0x0233, B:102:0x0238, B:104:0x023e, B:106:0x0252, B:109:0x0258, B:121:0x027f, B:122:0x0284, B:124:0x0355, B:126:0x0366, B:128:0x0387, B:130:0x038f, B:132:0x0397, B:138:0x03ac, B:140:0x03b8, B:142:0x03c0, B:144:0x03c8, B:147:0x03d2, B:149:0x03de, B:151:0x03e6, B:153:0x03ee, B:155:0x03f6, B:158:0x0400, B:160:0x0429, B:162:0x046b, B:164:0x0523, B:166:0x0542, B:184:0x0571, B:183:0x056e, B:191:0x05bc, B:192:0x05c2, B:194:0x05c8, B:196:0x05dc, B:199:0x05e2, B:210:0x0607, B:211:0x060c, B:213:0x06d8, B:220:0x0751, B:219:0x074e, B:97:0x01e5), top: B:239:0x017e }] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01e5 A[Catch: all -> 0x01cd, TryCatch #6 {all -> 0x01cd, blocks: (B:69:0x017e, B:70:0x018b, B:72:0x0191, B:75:0x019e, B:83:0x01b1, B:93:0x01d9, B:98:0x01ea, B:101:0x0233, B:102:0x0238, B:104:0x023e, B:106:0x0252, B:109:0x0258, B:121:0x027f, B:122:0x0284, B:124:0x0355, B:126:0x0366, B:128:0x0387, B:130:0x038f, B:132:0x0397, B:138:0x03ac, B:140:0x03b8, B:142:0x03c0, B:144:0x03c8, B:147:0x03d2, B:149:0x03de, B:151:0x03e6, B:153:0x03ee, B:155:0x03f6, B:158:0x0400, B:160:0x0429, B:162:0x046b, B:164:0x0523, B:166:0x0542, B:184:0x0571, B:183:0x056e, B:191:0x05bc, B:192:0x05c2, B:194:0x05c8, B:196:0x05dc, B:199:0x05e2, B:210:0x0607, B:211:0x060c, B:213:0x06d8, B:220:0x0751, B:219:0x074e, B:97:0x01e5), top: B:239:0x017e }] */
        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.os.Bundle mo3585(int r33, java.lang.String r34, java.lang.String r35, android.os.Bundle r36) throws android.os.RemoteException {
            /*
                Method dump skipped, instruction units count: 1955
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.finsky.billing.iab.InAppBillingService.BinderC0963.mo3585(int, java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        public Bundle mo3586(int i, String str, List<String> list, String str2, String str3, String str4) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 5 getBuyIntentToReplaceSkus");
            Bundle bundle = new Bundle();
            bundle.putInt("RESPONSE_CODE", 0);
            Intent intent = new Intent();
            intent.setClass(InAppBillingService.this.getApplicationContext(), BuyActivity.class);
            intent.setAction("com.google.android.finsky.billing.iab.BUY");
            intent.addFlags(3);
            intent.putExtra("packageName", str);
            intent.putExtra("product", str2);
            intent.putExtra("payload", str4);
            intent.putExtra("Type", str3);
            ArrayList<C2733> arrayListM7431 = new C2731(InAppBillingService.this.f3273, str).m7431();
            if (arrayListM7431.size() != 0) {
                for (C2733 c2733 : arrayListM7431) {
                    if (c2733.f7646 == 1 && c2733.f7642.equals(str2)) {
                        intent.putExtra("autorepeat", c2733.f7644);
                    }
                }
            }
            bundle.putParcelable("BUY_INTENT", PendingIntent.getActivity(InAppBillingService.this.getApplicationContext(), 0, intent, 167772160));
            return bundle;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        public Bundle mo3587(int i, String str, String str2, Bundle bundle) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " consumePurchaseExtraParams");
            C2604.m7326(bundle);
            Bundle bundle2 = new Bundle();
            try {
                try {
                    C2731 c2731 = new C2731(InAppBillingService.this.f3273, str);
                    for (C2733 c2733 : c2731.m7431()) {
                        if (c2733.f7645 == 1) {
                            if (c2733.f7646 != 1) {
                                try {
                                    if (new JSONObject(c2733.f7643).get("purchaseToken").equals(str2)) {
                                        c2731.m7430(c2733);
                                        break;
                                    }
                                    continue;
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            } else {
                                c2733.f7645 = 3;
                                c2731.m7434(c2733);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                bundle2.putInt("RESPONSE_CODE", 0);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            return bundle2;
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        public Bundle mo3588(int i, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
            C3069.m8102("LuckyPatcher: check api " + i + " getSkuDetailsExtraParams");
            C2604.m7326(bundle2);
            return mo3585(i, str, str2, bundle);
        }

        @Override // p036.InterfaceC2566
        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        public Bundle mo3589(int i, String str, String str2, String str3) throws RemoteException {
            C3069.m8102("LuckyPatcher: use api 3 getPurchases");
            Bundle bundle = new Bundle();
            try {
                C2731 c2731 = new C2731(InAppBillingService.this.f3273, str);
                ArrayList<C2733> arrayListM7431 = c2731.m7431();
                ArrayList<String> arrayList = new ArrayList<>();
                ArrayList<String> arrayList2 = new ArrayList<>();
                ArrayList<String> arrayList3 = new ArrayList<>();
                if (arrayListM7431.size() != 0) {
                    for (C2733 c2733 : arrayListM7431) {
                        int i2 = c2733.f7645;
                        if (i2 == 1 || i2 == 2) {
                            arrayList.add(c2733.f7642);
                            C3069.m8102(c2733.f7642);
                            C3069.m8102(c2733.f7643);
                            C3069.m8102(c2733.f7644);
                            arrayList2.add(c2733.f7643);
                            arrayList3.add(c2733.f7644);
                            if (c2733.f7645 == 1) {
                                if (c2733.f7646 == 1) {
                                    c2733.f7645 = 3;
                                    c2731.m7434(c2733);
                                } else {
                                    c2731.m7430(c2733);
                                }
                            }
                        }
                    }
                }
                bundle.putInt("RESPONSE_CODE", 0);
                bundle.putStringArrayList("INAPP_PURCHASE_ITEM_LIST", arrayList);
                bundle.putStringArrayList("INAPP_PURCHASE_DATA_LIST", arrayList2);
                bundle.putStringArrayList("INAPP_DATA_SIGNATURE_LIST", arrayList3);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return bundle;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent != null) {
            if (intent.getStringExtra("xexe") != null && intent.getStringExtra("xexe").equals("lp") && intent.getPackage() == null) {
                C3069.m8102("Connect from proxy.");
                this.f3274 = false;
                this.f3275 = true;
            } else {
                C3069.m8102("Connect from patch.");
            }
        }
        return this.f3279;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C3069.m8102("create bill+skip:" + this.f3275);
        this.f3273 = this;
        if (C3069.f9268) {
            m3574();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        C3069.m8102("destroy billing");
        if (f3272 != null) {
            try {
                C3069.m8089().unbindService(f3272);
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            if (intent.getStringExtra("xexe") == null || !intent.getStringExtra("xexe").equals("lp")) {
                C3069.m8102("Connect from app.");
            } else {
                this.f3275 = true;
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        C3069.m8102("on Task Removed billing");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        C3069.m8102("unbind billing");
        return super.onUnbind(intent);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m3574() {
        PackageInfo packageInfo;
        ServiceInfo[] serviceInfoArr;
        C3069.m8098(this);
        if (!C3069.f9268) {
            return;
        }
        try {
            packageInfo = C3069.m8092().getPackageInfo("com.android.vending", 8708);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo == null || (serviceInfoArr = packageInfo.services) == null || serviceInfoArr.length == 0) {
            return;
        }
        int i = 0;
        while (true) {
            ServiceInfo[] serviceInfoArr2 = packageInfo.services;
            if (i >= serviceInfoArr2.length) {
                return;
            }
            try {
                if (serviceInfoArr2[i].name.endsWith("InAppBillingService") || packageInfo.services[i].name.endsWith("MarketBillingService")) {
                    if (C3069.m8092().getComponentEnabledSetting(new ComponentName("com.android.vending", packageInfo.services[i].name)) != 1) {
                        this.f3276 = true;
                        C2604.m7201(true);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            i++;
        }
    }
}
