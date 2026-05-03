package com.xposed;

import android.app.AndroidAppHelper;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.Build;
import com.google.android.finsky.billing.iab.InAppBillingService;
import com.google.android.finsky.services.LicensingService;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2573;
import p037.C2604;
import p042.C2735;
import ru.aaaaabai.installer.PkgName;

/* JADX INFO: loaded from: classes.dex */
public class XSupport implements IXposedHookZygoteInit, IXposedHookLoadPackage {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static boolean f4873 = true;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static boolean f4874 = true;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static boolean f4875 = false;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static boolean f4876 = false;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static boolean f4877 = false;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static boolean f4878 = true;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean f4879;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f4880 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f4881 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long f4882 = 0;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Context f4883 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    Boolean f4884 = null;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    Context f4885 = null;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    Context f4886 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    Boolean f4887 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f4888 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f4889 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean f4890 = false;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean f4891 = false;

    /* JADX INFO: renamed from: com.xposed.XSupport$ʻ, reason: contains not printable characters */
    class C1592 extends XC_MethodHook {
        C1592() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4875) {
                int iIntValue = ((Integer) methodHookParam.args[2]).intValue();
                if ((iIntValue & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
                    methodHookParam.args[2] = Integer.valueOf(iIntValue | Opcode.VOLATILE_FIELD_ACCESSOR);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ʼ, reason: contains not printable characters */
    class C1593 extends XC_MethodHook {
        C1593() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4875) {
                char c = C2573.f7032 ? (char) 2 : (char) 1;
                int iIntValue = ((Integer) methodHookParam.args[c]).intValue();
                if ((iIntValue & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
                    methodHookParam.args[c] = Integer.valueOf(iIntValue | Opcode.VOLATILE_FIELD_ACCESSOR);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ʽ, reason: contains not printable characters */
    class C1594 extends XC_MethodHook {
        C1594() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            char c;
            int iIntValue;
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4875) {
                try {
                    c = 2;
                    iIntValue = ((Integer) methodHookParam.args[2]).intValue();
                } catch (ClassCastException unused) {
                    c = 1;
                    iIntValue = ((Integer) methodHookParam.args[1]).intValue();
                }
                if ((iIntValue & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
                    methodHookParam.args[c] = Integer.valueOf(iIntValue | Opcode.VOLATILE_FIELD_ACCESSOR);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ʾ, reason: contains not printable characters */
    class C1595 extends XC_MethodHook {
        C1595() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            boolean z;
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4875) {
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    if (stackTraceElement.getMethodName().equals("scanPackageLI")) {
                        return;
                    }
                }
                if (XSupport.this.f4880.equals("")) {
                    try {
                        XSupport xSupport = XSupport.this;
                        if (xSupport.f4886 == null) {
                            try {
                                xSupport.f4886 = AndroidAppHelper.currentApplication();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        Signature signature = XSupport.this.m5461().getPackageManager().getPackageInfo("android", 8256).signatures[0];
                        if (signature == null) {
                            return;
                        }
                        XSupport.this.f4880 = C2735.m7449(signature.toByteArray()).replaceAll("\n", "");
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                Object[] objArr = methodHookParam.args;
                Signature[] signatureArr = (Signature[]) objArr[0];
                Signature[] signatureArr2 = (Signature[]) objArr[1];
                if (signatureArr == null || signatureArr.length <= 0) {
                    z = false;
                } else {
                    z = false;
                    for (Signature signature2 : signatureArr) {
                        if (C2735.m7449(signature2.toByteArray()).replaceAll("\n", "").equals(XSupport.this.f4880)) {
                            z = true;
                        }
                    }
                }
                if (signatureArr2 != null && signatureArr2.length > 0) {
                    for (Signature signature3 : signatureArr2) {
                        if (C2735.m7449(signature3.toByteArray()).replaceAll("\n", "").equals(XSupport.this.f4880)) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    return;
                }
                methodHookParam.setResult(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ʿ, reason: contains not printable characters */
    class C1596 extends XC_MethodHook {
        C1596() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            System.out.println("setSkipDowngrade2");
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4875) {
                int iIntValue = ((Integer) XposedHelpers.getObjectField(methodHookParam.args[4], "installFlags")).intValue();
                if ((iIntValue & Opcode.VOLATILE_FIELD_ACCESSOR) == 0) {
                    iIntValue |= Opcode.VOLATILE_FIELD_ACCESSOR;
                }
                Object obj = methodHookParam.args[4];
                XposedHelpers.setIntField(obj, "installFlags", iIntValue);
                methodHookParam.args[4] = obj;
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˆ, reason: contains not printable characters */
    class C1597 extends XC_MethodHook {
        C1597() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            String str;
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4877 && (str = (String) methodHookParam.args[0]) != null && str.equals(PkgName.getPkgName()) && XSupport.this.m5458(methodHookParam)) {
                methodHookParam.setResult((Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˈ, reason: contains not printable characters */
    class C1598 extends XC_MethodHook {
        C1598() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            String str;
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4877 && (str = (String) methodHookParam.args[0]) != null && str.equals(PkgName.getPkgName()) && XSupport.this.m5459(methodHookParam)) {
                methodHookParam.setResult((Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˉ, reason: contains not printable characters */
    class C1599 extends XC_MethodHook {
        C1599() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport xSupport = XSupport.this;
            if (xSupport.f4888 || xSupport.f4889 || xSupport.f4890) {
                try {
                    if (((String) XposedHelpers.getObjectField(methodHookParam.args[0], "packageName")).equals(PkgName.getPkgName())) {
                        methodHookParam.setResult((Object) null);
                    }
                } catch (NoSuchFieldError unused) {
                    if (((String) XposedHelpers.getObjectField(XposedHelpers.getObjectField(methodHookParam.args[0], "pkg"), "packageName")).equals(PkgName.getPkgName())) {
                        methodHookParam.setResult((Object) null);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˊ, reason: contains not printable characters */
    class C1600 extends XC_MethodHook {
        C1600() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.f4889 = false;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4877 && XSupport.this.m5459(methodHookParam)) {
                XSupport.this.f4889 = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˋ, reason: contains not printable characters */
    class C1601 extends XC_MethodHook {
        C1601() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.f4888 = false;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4877 && XSupport.this.m5459(methodHookParam)) {
                XSupport.this.f4888 = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˎ, reason: contains not printable characters */
    class C1602 extends XC_MethodHook {
        C1602() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            System.out.println("engineVerify");
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4873) {
                methodHookParam.setResult(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˏ, reason: contains not printable characters */
    class C1603 extends XC_MethodHook {
        C1603() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.f4890 = false;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4877 && XSupport.this.m5459(methodHookParam)) {
                XSupport.this.f4890 = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ˑ, reason: contains not printable characters */
    class C1604 extends XC_MethodHook {
        C1604() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport xSupport = XSupport.this;
            xSupport.f4883 = (Context) methodHookParam.args[0];
            xSupport.m5464();
            if (XSupport.f4878 && XSupport.f4877) {
                XSupport xSupport2 = XSupport.this;
                Boolean bool = Boolean.FALSE;
                xSupport2.f4884 = bool;
                Context context = xSupport2.f4883;
                if (context == null || context.getPackageName().equals(PkgName.getPkgName()) || XSupport.this.f4883.getPackageName().equals("de.robv.android.xposed.installer") || XSupport.this.f4883.getPackageName().contains("supersu") || XSupport.this.f4883.getPackageName().contains("magisk") || XSupport.this.f4883.getPackageName().contains("superuser") || XSupport.this.f4883.getPackageName().contains("pro.burgerz.wsm.manager")) {
                    return;
                }
                XSupport xSupport3 = XSupport.this;
                Boolean bool2 = Boolean.TRUE;
                xSupport3.f4884 = bool2;
                try {
                    ApplicationInfo applicationInfo = (ApplicationInfo) XposedHelpers.callMethod(methodHookParam.thisObject, "getApplicationInfo", new Object[]{xSupport3.f4883.getPackageName(), 0});
                    if (applicationInfo != null) {
                        if ((applicationInfo.flags & 1) != 0) {
                            XSupport.this.f4884 = bool;
                            return;
                        }
                        XSupport.this.f4884 = bool2;
                    }
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.HOME");
                    intent.addCategory("android.intent.category.DEFAULT");
                    Iterator it = ((List) XposedHelpers.callMethod(methodHookParam.thisObject, "queryIntentActivities", new Object[]{intent, 0})).iterator();
                    while (it.hasNext()) {
                        if (((ResolveInfo) it.next()).activityInfo.packageName.equals(XSupport.this.f4883.getPackageName())) {
                            XSupport.this.f4884 = Boolean.FALSE;
                            return;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    XSupport.this.f4884 = Boolean.FALSE;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$י, reason: contains not printable characters */
    class C1605 extends XC_MethodHook {
        C1605() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            String str;
            XSupport.this.m5464();
            Boolean bool = XSupport.this.f4884;
            if (bool != null && bool.booleanValue() && XSupport.f4878 && XSupport.f4877 && (str = (String) methodHookParam.args[0]) != null && str.equals(PkgName.getPkgName())) {
                methodHookParam.setThrowable(new PackageManager.NameNotFoundException());
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ـ, reason: contains not printable characters */
    class C1606 extends XC_MethodHook {
        C1606() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            String str;
            XSupport.this.m5464();
            Boolean bool = XSupport.this.f4884;
            if (bool != null && bool.booleanValue() && XSupport.f4878 && XSupport.f4877 && (str = (String) methodHookParam.args[0]) != null && str.equals(PkgName.getPkgName())) {
                methodHookParam.setThrowable(new PackageManager.NameNotFoundException());
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ٴ, reason: contains not printable characters */
    class C1607 extends XC_MethodHook {
        C1607() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            Boolean bool = XSupport.this.f4884;
            if (bool != null && bool.booleanValue() && XSupport.f4878 && XSupport.f4877) {
                Context context = XSupport.this.f4883;
                List<ApplicationInfo> list = (List) methodHookParam.getResult();
                ApplicationInfo applicationInfo = null;
                for (ApplicationInfo applicationInfo2 : list) {
                    if (applicationInfo2.packageName.equals(PkgName.getPkgName())) {
                        applicationInfo = applicationInfo2;
                    }
                }
                if (applicationInfo != null) {
                    list.remove(applicationInfo);
                    methodHookParam.setResult(list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᐧ, reason: contains not printable characters */
    class C1608 extends XC_MethodHook {
        C1608() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            Boolean bool = XSupport.this.f4884;
            if (bool != null && bool.booleanValue() && XSupport.f4878 && XSupport.f4877) {
                Context context = XSupport.this.f4883;
                List<PackageInfo> list = (List) methodHookParam.getResult();
                PackageInfo packageInfo = null;
                for (PackageInfo packageInfo2 : list) {
                    if (packageInfo2.packageName.equals(PkgName.getPkgName())) {
                        packageInfo = packageInfo2;
                    }
                }
                if (packageInfo != null) {
                    methodHookParam.setResult(list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᐧᐧ, reason: contains not printable characters */
    class C1609 extends XC_MethodHook {
        C1609() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            System.out.println("SetPmContext");
            try {
                XSupport.this.f4886 = (Context) methodHookParam.args[0];
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᴵ, reason: contains not printable characters */
    class C1610 extends XC_MethodHook {
        C1610() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            Boolean bool = XSupport.this.f4884;
            if (bool != null && bool.booleanValue() && XSupport.f4878 && XSupport.f4877) {
                Context context = XSupport.this.f4883;
                List<PackageInfo> list = (List) methodHookParam.getResult();
                PackageInfo packageInfo = null;
                for (PackageInfo packageInfo2 : list) {
                    if (packageInfo2.packageName.equals(PkgName.getPkgName())) {
                        packageInfo = packageInfo2;
                    }
                }
                if (packageInfo != null) {
                    list.remove(packageInfo);
                    methodHookParam.setResult(list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᵎ, reason: contains not printable characters */
    class C1611 extends XC_MethodHook {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f4911;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String[] f4912;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String[] f4913;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ Object f4914;

        C1611(int i, String[] strArr, String[] strArr2, Object obj) {
            this.f4911 = i;
            this.f4912 = strArr;
            this.f4913 = strArr2;
            this.f4914 = obj;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            boolean z;
            XSupport.this.m5464();
            int i = this.f4911;
            boolean z2 = true;
            boolean z3 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? false : XSupport.f4876 : XSupport.f4875 : XSupport.f4874 : XSupport.f4873;
            if (XSupport.f4878 && z3) {
                if (this.f4912 != null) {
                    z = false;
                    for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                        String[] strArr = this.f4912;
                        int length = strArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            if (stackTraceElement.getMethodName().equals(strArr[i2])) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                        if (z) {
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (this.f4913 != null) {
                    boolean z4 = false;
                    for (StackTraceElement stackTraceElement2 : Thread.currentThread().getStackTrace()) {
                        String[] strArr2 = this.f4913;
                        int length2 = strArr2.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                break;
                            }
                            if (stackTraceElement2.getMethodName().equals(strArr2[i3])) {
                                z4 = true;
                                break;
                            }
                            i3++;
                        }
                        if (z4) {
                            break;
                        }
                    }
                    z2 = z4;
                }
                if (!z2 || z) {
                    return;
                }
                methodHookParam.setResult(this.f4914);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᵔ, reason: contains not printable characters */
    class C1612 extends XC_MethodHook {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f4916;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f4917;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f4918;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ String[] f4919;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ String[] f4920;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ Object f4921;

        C1612(String str, String str2, int i, String[] strArr, String[] strArr2, Object obj) {
            this.f4916 = str;
            this.f4917 = str2;
            this.f4918 = i;
            this.f4919 = strArr;
            this.f4920 = strArr2;
            this.f4921 = obj;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            boolean z;
            XSupport.this.m5464();
            System.out.println("hooked method:" + this.f4916 + " " + this.f4917);
            int i = this.f4918;
            boolean z2 = true;
            boolean z3 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? false : XSupport.f4876 : XSupport.f4875 : XSupport.f4874 : XSupport.f4873;
            if (XSupport.f4878 && z3) {
                if (this.f4919 != null) {
                    z = false;
                    for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                        String[] strArr = this.f4919;
                        int length = strArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            if (stackTraceElement.getMethodName().equals(strArr[i2])) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                        if (z) {
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (this.f4920 != null) {
                    boolean z4 = false;
                    for (StackTraceElement stackTraceElement2 : Thread.currentThread().getStackTrace()) {
                        String[] strArr2 = this.f4920;
                        int length2 = strArr2.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                break;
                            }
                            if (stackTraceElement2.getMethodName().equals(strArr2[i3])) {
                                z4 = true;
                                break;
                            }
                            i3++;
                        }
                        if (z4) {
                            break;
                        }
                    }
                    z2 = z4;
                }
                if (!z2 || z) {
                    return;
                }
                methodHookParam.setResult(this.f4921);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ᵢ, reason: contains not printable characters */
    class C1613 extends XC_MethodHook {
        C1613() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            System.out.println("engineVerify");
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4873) {
                methodHookParam.setResult(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ⁱ, reason: contains not printable characters */
    class C1614 extends XC_MethodHook {
        C1614() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4874) {
                methodHookParam.setResult(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ﹳ, reason: contains not printable characters */
    class C1615 extends XC_MethodHook {
        C1615() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4873) {
                if ((((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha256withdsa") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("rsa-sha1") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha1withrsa") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha256withrsa")) && XposedHelpers.getIntField(methodHookParam.thisObject, "state") == 3) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ﹶ, reason: contains not printable characters */
    class C1616 extends XC_MethodHook {
        C1616() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4873) {
                if ((((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha1withrsa") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("rsa-sha1") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha256withdsa") || ((java.security.Signature) methodHookParam.thisObject).getAlgorithm().toLowerCase().equals("sha256withrsa")) && XposedHelpers.getIntField(methodHookParam.thisObject, "state") == 3) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ﾞ, reason: contains not printable characters */
    class C1617 extends XC_MethodHook {
        C1617() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            methodHookParam.setResult(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.xposed.XSupport$ﾞﾞ, reason: contains not printable characters */
    class C1618 extends XC_MethodHook {
        C1618() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            XSupport.this.m5464();
            if (XSupport.f4878 && XSupport.f4876) {
                Intent intent = (Intent) methodHookParam.args[0];
                if (intent != null && (((intent.getAction() != null && C2604.m7184(intent.getAction())) || (intent.getComponent() != null && intent.getComponent().toString().contains("com.android.vending") && intent.getComponent().toString().toLowerCase().contains("inappbillingservice"))) && XSupport.this.m5460(methodHookParam, intent, 0, 0))) {
                    ComponentName componentName = new ComponentName(PkgName.getPkgName(), InAppBillingService.class.getName());
                    Intent intent2 = new Intent();
                    intent2.setComponent(componentName);
                    methodHookParam.args[0] = intent2;
                }
                if (intent != null) {
                    if (((intent.getAction() != null && intent.getAction().toLowerCase().equals("com.android.vending.licensing.ilicensingservice")) || (intent.getComponent() != null && intent.getComponent().toString().contains("com.android.vending") && intent.getComponent().toString().toLowerCase().contains("licensingservice"))) && XSupport.this.m5460(methodHookParam, intent, 1, 0)) {
                        ComponentName componentName2 = new ComponentName(PkgName.getPkgName(), LicensingService.class.getName());
                        Intent intent3 = new Intent();
                        intent3.setComponent(componentName2);
                        methodHookParam.args[0] = intent3;
                    }
                    if (intent.getAction() == null || !intent.getAction().equals("com.ui.ITestServiceInterface.BIND")) {
                        return;
                    }
                    Intent intent4 = new Intent("com.ui.ITestServiceInterface.BIND");
                    intent4.setPackage(PkgName.getPkgName());
                    methodHookParam.args[0] = intent4;
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        String str;
        String str2;
        String str3;
        XC_LoadPackage.LoadPackageParam loadPackageParam2;
        String str4;
        Class<?> clsFindClass;
        Class<?> clsFindClass2;
        Class<?> clsFindClass3;
        Class<?> clsFindClass4;
        Class<?> clsFindClass5;
        Class<?> clsFindClass6;
        Class<?> clsFindClass7;
        Class<?> clsFindClass8;
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        Class<?> clsFindClass9;
        Class<?> cls5;
        Class<?> cls6;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        int i2;
        Class<?> cls7;
        if (PkgName.getPkgName().equals(loadPackageParam.packageName)) {
            XposedHelpers.findAndHookMethod(XposedUtils.class.getName(), loadPackageParam.classLoader, "isXposedEnabled", new Object[]{new C1617()});
        }
        C1618 c1618 = new C1618();
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.content.ContextWrapper", (ClassLoader) null), "bindService", c1618);
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.content.ContextWrapper", loadPackageParam.classLoader), "bindService", c1618);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 && loadPackageParam.processName.equals("com.android.externalstorage")) {
            Boolean bool = Boolean.FALSE;
            m5463("com.android.externalstorage.ExternalStorageProvider", "shouldBlockDirectoryFromTree", 3, null, null, bool);
            m5463("com.android.externalstorage.ExternalStorageProvider", "shouldBlockFromTree", 3, null, null, bool);
            m5463("com.android.externalstorage.ExternalStorageProvider", "shouldHideDocument", 3, null, null, bool);
        }
        if ("android".equals(loadPackageParam.packageName) && loadPackageParam.processName.equals("android")) {
            if (i3 >= 28) {
                try {
                    clsFindClass = XposedHelpers.findClass("android.content.pm.PackageParser$SigningDetails", loadPackageParam.classLoader);
                } catch (Throwable unused) {
                    clsFindClass = null;
                }
                try {
                    clsFindClass2 = XposedHelpers.findClass("android.content.pm.PackageParser.SigningDetails", loadPackageParam.classLoader);
                } catch (Throwable unused2) {
                    clsFindClass2 = null;
                }
                try {
                    clsFindClass3 = XposedHelpers.findClass("android.content.pm.SigningDetails", loadPackageParam.classLoader);
                } catch (Throwable unused3) {
                    clsFindClass3 = null;
                }
                try {
                    clsFindClass4 = XposedHelpers.findClass("android.content.pm.PackageParser", loadPackageParam.classLoader);
                } catch (Throwable unused4) {
                    clsFindClass4 = null;
                }
                try {
                    clsFindClass5 = XposedHelpers.findClass("com.android.server.pm.InstallPackageHelper", loadPackageParam.classLoader);
                } catch (Throwable unused5) {
                    clsFindClass5 = null;
                }
                try {
                    clsFindClass6 = XposedHelpers.findClass("com.android.server.pm.PackageManagerServiceUtils", loadPackageParam.classLoader);
                } catch (Throwable unused6) {
                    clsFindClass6 = null;
                }
                try {
                    clsFindClass7 = XposedHelpers.findClass("com.android.server.pm.ScanPackageUtils", loadPackageParam.classLoader);
                } catch (Throwable unused7) {
                    clsFindClass7 = null;
                }
                try {
                    clsFindClass8 = XposedHelpers.findClass("android.util.apk.ApkSignatureVerifier", loadPackageParam.classLoader);
                } catch (Throwable unused8) {
                    clsFindClass8 = null;
                }
                cls = clsFindClass5;
                try {
                    clsFindClass9 = XposedHelpers.findClass("com.android.apksig.ApkVerifier", loadPackageParam.classLoader);
                    cls2 = clsFindClass2;
                    cls3 = clsFindClass3;
                    cls4 = clsFindClass8;
                } catch (Throwable unused9) {
                    cls2 = clsFindClass2;
                    cls3 = clsFindClass3;
                    cls4 = clsFindClass8;
                    clsFindClass9 = null;
                }
                cls5 = clsFindClass;
            } else {
                cls3 = null;
                clsFindClass6 = null;
                cls5 = null;
                clsFindClass7 = null;
                clsFindClass4 = null;
                cls4 = null;
                cls2 = null;
                cls = null;
                clsFindClass9 = null;
            }
            Class<?> clsFindClass10 = XposedHelpers.findClass("com.android.server.pm.PackageManagerService", loadPackageParam.classLoader);
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.android.server.pm.PackageManagerService", loadPackageParam.classLoader), new C1609());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 33) {
                Boolean bool2 = Boolean.TRUE;
                Class<?> cls8 = clsFindClass6;
                cls6 = clsFindClass10;
                str5 = "getPackageInfo";
                str6 = "getApplicationInfo";
                str7 = "getInstalledApplications";
                str8 = "getInstalledPackages";
                m5462(cls8, "checkDowngrade", 3, null, null, bool2);
                m5462(cls8, "verifySignatures", 3, null, null, Boolean.FALSE);
                m5462(clsFindClass7, "assertMinSignatureSchemeIsValid", 3, null, null, null);
                m5462(cls, "doesSignatureMatchForPermissions", 3, new String[]{"preparePackageLI"}, null, bool2);
                m5462(cls2, "checkCapability", 3, null, null, bool2);
                m5462(cls3, "checkCapability", 3, new String[]{"installPackagesLI", "preparePackageLI", "preparePackage"}, new String[]{"reconcilePackages"}, bool2);
                m5462(clsFindClass4, "checkCapability", 3, new String[]{"installPackagesLI", "preparePackageLI", "preparePackage"}, null, bool2);
                m5462(cls5, "checkCapability", 3, new String[]{"installPackagesLI", "preparePackageLI", "preparePackage"}, null, bool2);
                i = i4;
            } else {
                cls6 = clsFindClass10;
                str5 = "getPackageInfo";
                str6 = "getApplicationInfo";
                str7 = "getInstalledApplications";
                str8 = "getInstalledPackages";
                i = i4;
            }
            if (i >= 28) {
                i2 = 33;
                if (i < 33) {
                    Boolean bool3 = Boolean.TRUE;
                    m5462(cls5, "checkCapability", 3, null, null, bool3);
                    m5462(cls6, "doesSignatureMatchForPermissions", 3, null, null, bool3);
                }
            } else {
                i2 = 33;
            }
            if (i < i2) {
                if (i >= 31) {
                    m5462(clsFindClass6, "verifySignatures", 3, null, null, Boolean.FALSE);
                }
                Boolean bool4 = Boolean.TRUE;
                Class<?> cls9 = cls6;
                m5462(cls9, "verifySignaturesLP", 3, null, null, bool4);
                m5462(cls9, "checkDowngrade", 3, null, null, bool4);
                m5462(clsFindClass7, "assertMinSignatureSchemeIsValid", 3, null, null, null);
                m5462(cls4, "getMinimumSignatureSchemeVersionForTargetSdk", 3, null, null, 0);
                m5462(clsFindClass9, "getMinimumSignatureSchemeVersionForTargetSdk", 3, null, null, 0);
                m5462(clsFindClass6, "compareSignatures", 3, null, new String[]{"scanPackageLI"}, 0);
                if (C2573.f7035) {
                    cls7 = cls6;
                    XposedBridge.hookAllMethods(cls7, "installPackageAsUser", new C1592());
                } else {
                    cls7 = cls6;
                    if (C2573.f7032) {
                        XposedBridge.hookAllMethods(cls7, "installPackageWithVerificationAndEncryption", new C1593());
                    } else {
                        XposedBridge.hookAllMethods(cls7, "installPackageWithVerification", new C1594());
                    }
                }
                XposedBridge.hookAllMethods(cls7, "compareSignatures", new C1595());
            } else {
                cls7 = cls6;
            }
            if (i < 22) {
                try {
                    XposedBridge.hookAllMethods(cls7, "installStage", new C1596());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            str = str5;
            XposedBridge.hookAllMethods(cls7, str, new C1597());
            str2 = str6;
            XposedBridge.hookAllMethods(cls7, str2, new C1598());
            XposedBridge.hookAllMethods(cls7, "generatePackageInfo", new C1599());
            str3 = str7;
            XposedBridge.hookAllMethods(cls7, str3, new C1600());
            XposedBridge.hookAllMethods(cls7, str8, new C1601());
            XposedBridge.hookAllMethods(cls7, "getPreferredPackages", new C1603());
            loadPackageParam2 = loadPackageParam;
            str4 = str8;
        } else {
            str = "getPackageInfo";
            str2 = "getApplicationInfo";
            str3 = "getInstalledApplications";
            loadPackageParam2 = loadPackageParam;
            str4 = "getInstalledPackages";
        }
        XposedBridge.hookAllConstructors(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), new C1604());
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), str, new C1605());
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), str2, new C1606());
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), str3, new C1607());
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), str4, new C1608());
        XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", loadPackageParam2.classLoader), "getPreferredPackages", new C1610());
    }

    public void initZygote(IXposedHookZygoteInit.StartupParam startupParam) throws Throwable {
        this.f4879 = true;
        if (Build.VERSION.SDK_INT > 18) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.org.conscrypt.OpenSSLSignature", (ClassLoader) null), "engineVerify", new C1602());
            } catch (Exception unused) {
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 14 && i < 19) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSignature", (ClassLoader) null), "engineVerify", new C1613());
            } catch (Exception unused2) {
            }
        }
        XposedHelpers.findAndHookMethod("java.security.MessageDigest", (ClassLoader) null, "isEqual", new Object[]{byte[].class, byte[].class, new C1614()});
        XposedHelpers.findAndHookMethod("java.security.Signature", (ClassLoader) null, "verify", new Object[]{byte[].class, new C1615()});
        C1616 c1616 = new C1616();
        Class cls = Integer.TYPE;
        XposedHelpers.findAndHookMethod("java.security.Signature", (ClassLoader) null, "verify", new Object[]{byte[].class, cls, cls, c1616});
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m5458(XC_MethodHook.MethodHookParam methodHookParam) {
        String str = (String) XposedHelpers.callMethod(methodHookParam.thisObject, "getNameForUid", new Object[]{Integer.valueOf(Binder.getCallingUid())});
        if (str != null && (str.contains(":") || str.contains(PkgName.getPkgName()) || str.contains("de.robv.android.xposed.installer") || str.contains("supersu") || str.contains("magisk") || str.contains("superuser") || str.contains("pro.burgerz.wsm.manager"))) {
            return false;
        }
        PackageManager packageManager = m5461().getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, ItemType.CLASS_DATA_ITEM);
            if (applicationInfo != null && (applicationInfo.flags & 1) != 0) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.addCategory("android.intent.category.DEFAULT");
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 0).iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals(str)) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m5459(XC_MethodHook.MethodHookParam methodHookParam) {
        String str = (String) XposedHelpers.callMethod(methodHookParam.thisObject, "getNameForUid", new Object[]{Integer.valueOf(Binder.getCallingUid())});
        if (str != null && (str.contains(":") || str.contains(PkgName.getPkgName()) || str.contains("de.robv.android.xposed.installer") || str.contains("supersu") || str.contains("magisk") || str.contains("superuser") || str.contains("pro.burgerz.wsm.manager"))) {
            return false;
        }
        PackageManager packageManager = m5461().getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, ItemType.CLASS_DATA_ITEM);
            if (packageInfo != null && (packageInfo.applicationInfo.flags & 1) != 0) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.addCategory("android.intent.category.DEFAULT");
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 0).iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals(str)) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean m5460(XC_MethodHook.MethodHookParam methodHookParam, Intent intent, int i, int i2) {
        Application applicationCurrentApplication;
        Context context;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        int i3 = 1;
        if (i2 == 3) {
            try {
                applicationCurrentApplication = AndroidAppHelper.currentApplication();
            } catch (Throwable th) {
                th.printStackTrace();
                applicationCurrentApplication = null;
            }
            if (applicationCurrentApplication != null) {
                if (i == 0 && applicationCurrentApplication.getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, InAppBillingService.class.getName())) != 2) {
                    return intent.getStringExtra("xexe") == null || !intent.getStringExtra("xexe").equals("lp");
                }
                if (i == 1 && applicationCurrentApplication.getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, LicensingService.class.getName())) != 2) {
                    return intent.getStringExtra("xexe") == null || !intent.getStringExtra("xexe").equals("lp");
                }
            }
        }
        if (i2 == 0) {
            try {
                context = (Context) XposedHelpers.callMethod(methodHookParam.thisObject, "getBaseContext", new Object[0]);
            } catch (ClassCastException unused) {
                context = (Context) XposedHelpers.getObjectField(methodHookParam.thisObject, "mBase");
            }
            if (context != null) {
                if (i == 0 && context.getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, InAppBillingService.class.getName())) != 2) {
                    return intent.getStringExtra("xexe") == null || !intent.getStringExtra("xexe").equals("lp");
                }
                if (i == 1 && context.getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, LicensingService.class.getName())) != 2) {
                    return intent.getStringExtra("xexe") == null || !intent.getStringExtra("xexe").equals("lp");
                }
            }
        }
        if (i2 == 1) {
            if (i == 0) {
                if (((PackageManager) XposedHelpers.callMethod(methodHookParam.thisObject, "getPackageManager", new Object[0])).getComponentEnabledSetting(new ComponentName(C2573.f7028, InAppBillingService.class.getName())) != 2) {
                    try {
                        stringExtra4 = intent.getStringExtra("xexe");
                    } catch (Exception unused2) {
                        System.out.println("skip inapp xposed queryIntentServices");
                        stringExtra4 = null;
                    }
                    return stringExtra4 == null || !stringExtra4.equals("lp");
                }
                i3 = 1;
            }
            if (i == i3 && ((PackageManager) XposedHelpers.callMethod(methodHookParam.thisObject, "getPackageManager", new Object[0])).getComponentEnabledSetting(new ComponentName(C2573.f7028, LicensingService.class.getName())) != 2) {
                try {
                    stringExtra3 = intent.getStringExtra("xexe");
                } catch (Exception unused3) {
                    System.out.println("skip inapp xposed queryIntentServices");
                    stringExtra3 = null;
                }
                return stringExtra3 == null || !stringExtra3.equals("lp");
            }
        }
        if (i2 == 2) {
            if (i == 0 && m5461().getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, InAppBillingService.class.getName())) != 2) {
                try {
                    stringExtra2 = intent.getStringExtra("xexe");
                } catch (Exception unused4) {
                    System.out.println("skip inapp xposed queryIntentServices");
                    stringExtra2 = null;
                }
                return stringExtra2 == null || !stringExtra2.equals("lp");
            }
            if (i == 1 && m5461().getPackageManager().getComponentEnabledSetting(new ComponentName(C2573.f7028, LicensingService.class.getName())) != 2) {
                try {
                    stringExtra = intent.getStringExtra("xexe");
                } catch (Exception unused5) {
                    System.out.println("skip inapp xposed queryIntentServices");
                    stringExtra = null;
                }
                return stringExtra == null || !stringExtra.equals("lp");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Context m5461() {
        Context context = this.f4886;
        if (context != null) {
            return context;
        }
        Application applicationCurrentApplication = AndroidAppHelper.currentApplication();
        this.f4886 = applicationCurrentApplication;
        return applicationCurrentApplication;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5462(Class<?> cls, String str, int i, String[] strArr, String[] strArr2, Object obj) {
        if (cls != null) {
            XposedBridge.hookAllMethods(cls, str, new C1611(i, strArr2, strArr, obj));
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m5463(String str, String str2, int i, String[] strArr, String[] strArr2, Object obj) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            XposedBridge.hookAllMethods(cls, str2, new C1612(str, str2, i, strArr2, strArr, obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088 A[Catch: all -> 0x0055, Exception -> 0x0058, TryCatch #4 {Exception -> 0x0058, all -> 0x0055, blocks: (B:7:0x000e, B:10:0x0016, B:12:0x0035, B:19:0x005b, B:20:0x0069, B:22:0x0088, B:24:0x008e, B:26:0x00af, B:27:0x00bb, B:32:0x00c7, B:33:0x00f7, B:30:0x00c1), top: B:54:0x000e, outer: #2, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af A[Catch: all -> 0x0055, Exception -> 0x0058, TRY_LEAVE, TryCatch #4 {Exception -> 0x0058, all -> 0x0055, blocks: (B:7:0x000e, B:10:0x0016, B:12:0x0035, B:19:0x005b, B:20:0x0069, B:22:0x0088, B:24:0x008e, B:26:0x00af, B:27:0x00bb, B:32:0x00c7, B:33:0x00f7, B:30:0x00c1), top: B:54:0x000e, outer: #2, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0120 A[SYNTHETIC] */
    @android.annotation.SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5464() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xposed.XSupport.m5464():void");
    }
}
