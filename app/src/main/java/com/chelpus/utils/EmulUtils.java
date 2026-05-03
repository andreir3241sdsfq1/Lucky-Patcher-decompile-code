package com.chelpus.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Base64;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: res/9W */
public class EmulUtils {
    public static boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        if (intent != null) {
            try {
                if (intent.getAction() != null) {
                    if (intent.getAction().equals("com.android.vending.licensing.ILicensingService")) {
                        intent = new Intent("### pkgName ###.service");
                        intent.setPackage("### pkgName ###");
                    }
                    if (intent.getAction().equals("com.android.vending.billing.InAppBillingService.BIND")) {
                        intent = new Intent("### pkgName ###");
                        intent.setPackage("### pkgName ###");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return true;
            }
        }
        if (intent != null && intent.getAction() == null) {
            if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.services.LicensingService")) {
                intent = new Intent("### pkgName ###.service");
                intent.setPackage("### pkgName ###");
            }
            if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.billing.iab.InAppBillingService")) {
                intent = new Intent("### pkgName ###");
                intent.setPackage("### pkgName ###");
            }
        }
        return ((Boolean) context.getClass().getMethod("bindService", Intent.class, ServiceConnection.class, Integer.TYPE).invoke(context, intent, serviceConnection, Integer.valueOf(i))).booleanValue();
    }

    public static boolean bindService(ContextWrapper contextWrapper, Intent intent, ServiceConnection serviceConnection, int i) {
        if (intent != null) {
            try {
                if (intent.getAction() != null) {
                    if (intent.getAction().equals("com.android.vending.licensing.ILicensingService")) {
                        intent = new Intent("### pkgName ###.service");
                        intent.setPackage("### pkgName ###");
                    }
                    if (intent.getAction().equals("com.android.vending.billing.InAppBillingService.BIND")) {
                        intent = new Intent("### pkgName ###");
                        intent.setPackage("### pkgName ###");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return true;
            }
        }
        if (intent != null && intent.getAction() == null) {
            if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.services.LicensingService")) {
                intent = new Intent("### pkgName ###.service");
                intent.setPackage("### pkgName ###");
            }
            if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.billing.iab.InAppBillingService")) {
                intent = new Intent("### pkgName ###");
                intent.setPackage("### pkgName ###");
            }
        }
        return ((Boolean) contextWrapper.getClass().getMethod("bindService", Intent.class, ServiceConnection.class, Integer.TYPE).invoke(contextWrapper, intent, serviceConnection, Integer.valueOf(i))).booleanValue();
    }

    public static PublicKey generatePublic(KeyFactory keyFactory, KeySpec keySpec) {
        try {
            if (keyFactory.getAlgorithm().equals("RSA")) {
                try {
                    X509EncodedKeySpec x509EncodedKeySpec = (X509EncodedKeySpec) keySpec;
                    String strEncodeToString = Base64.encodeToString(x509EncodedKeySpec.getEncoded(), 2);
                    if (strEncodeToString != null && strEncodeToString.endsWith("IDAQAB")) {
                        x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decode("### public key ###", 0));
                    }
                    return keyFactory.generatePublic(x509EncodedKeySpec);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return keyFactory.generatePublic(keySpec);
        } catch (Throwable th2) {
            th2.printStackTrace();
            try {
                return keyFactory.generatePublic(keySpec);
            } catch (Throwable th3) {
                th3.printStackTrace();
                return null;
            }
        }
    }

    public static void initVerify(Signature signature, PublicKey publicKey) {
        try {
            if (signature.getAlgorithm().toLowerCase().equals("sha1withrsa") || signature.getAlgorithm().toLowerCase().equals("sha256withrsa")) {
                String strEncodeToString = "";
                try {
                    strEncodeToString = Base64.encodeToString(publicKey.getEncoded(), 2);
                } catch (Throwable th) {
                }
                if (strEncodeToString != null && strEncodeToString.endsWith("IDAQAB")) {
                    publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("### public key ###", 0)));
                }
            }
            signature.getClass().getMethod("initVerify", PublicKey.class).invoke(signature, publicKey);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static Object invoke(Method method, Object obj, Object[] objArr) {
        try {
            if (!method.getName().equals("bindService") || objArr == null || objArr.length != 3 || !objArr[0].getClass().getName().equals(Intent.class.getName())) {
                if (method.getName().equals("initVerify") && objArr != null) {
                    try {
                        if (objArr.length == 1 && objArr[0].getClass().getName().equals(PublicKey.class.getName())) {
                            Signature signature = (Signature) obj;
                            Object objGeneratePublic = (PublicKey) objArr[0];
                            if (signature.getAlgorithm().toLowerCase().equals("sha1withrsa") || signature.getAlgorithm().toLowerCase().equals("sha256withrsa")) {
                                objGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("### public key ###", 0)));
                            }
                            return method.invoke(signature, objGeneratePublic);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return method.invoke(obj, objArr);
            }
            Intent intent = (Intent) objArr[0];
            if (intent != null && intent.getAction() != null) {
                if (intent.getAction().equals("com.android.vending.licensing.ILicensingService")) {
                    intent = new Intent("### pkgName ###.service");
                    intent.setPackage("### pkgName ###");
                }
                if (intent.getAction().equals("com.android.vending.billing.InAppBillingService.BIND")) {
                    intent = new Intent("### pkgName ###");
                    intent.setPackage("### pkgName ###");
                }
            }
            if (intent != null && intent.getAction() == null) {
                if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.services.LicensingService")) {
                    intent = new Intent("### pkgName ###.service");
                    intent.setPackage("### pkgName ###");
                }
                if (intent.getComponent() != null && intent.getComponent().getClassName().equals("com.google.android.finsky.billing.iab.InAppBillingService")) {
                    intent = new Intent("### pkgName ###");
                    intent.setPackage("### pkgName ###");
                }
            }
            return Boolean.valueOf(((Boolean) method.invoke(obj, intent, objArr[1], objArr[2])).booleanValue());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
