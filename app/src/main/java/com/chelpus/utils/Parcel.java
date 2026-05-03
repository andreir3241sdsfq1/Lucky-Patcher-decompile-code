package com.chelpus.utils;

import android.os.Bundle;
import java.security.Signature;

/* JADX INFO: loaded from: res/u- */
public class Parcel {
    public static String a = "";
    public static boolean b = false;
    public static String pa = "%%%LICENSE_DATA%%%";

    public static void enforceInterface(android.os.Parcel p, String str) {
        if (str.equals("com.android.vending.licensing.ILicenseResultListener")) {
            try {
                p.getClass().getMethod("enforceInterface", String.class).invoke(p, str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            s(p);
            return;
        }
        if (str.equals("com.android.vending.licensing.ILicenseV2ResultListener")) {
            try {
                p.getClass().getMethod("enforceInterface", String.class).invoke(p, str);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            s2(p);
            return;
        }
        try {
            p.getClass().getMethod("enforceInterface", String.class).invoke(p, str);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static void s(android.os.Parcel p) {
        int i = p.readInt();
        String string = p.readString();
        String string2 = p.readString();
        int iDataPosition = p.dataPosition();
        if (i == 1) {
            p.setDataPosition(iDataPosition);
            p.writeInt(0);
            if (string != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String[] strArrSplit = string.split("\\|");
                strArrSplit[0] = "0";
                StringBuilder sb = new StringBuilder();
                long j = 31536000000L + jCurrentTimeMillis;
                sb.append(j);
                sb.append(":GR=10&VT=");
                sb.append(j + 1);
                sb.append("&GT=");
                sb.append(jCurrentTimeMillis + 63072000000L);
                strArrSplit[5] = sb.toString();
                String string3 = "";
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    if (i2 < strArrSplit.length - 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string3);
                        sb2.append(strArrSplit[i2]);
                        sb2.append("|");
                        string3 = sb2.toString();
                    } else {
                        string3 = string3 + strArrSplit[i2];
                    }
                }
                string = string3;
            }
            a = string;
            p.writeString(string);
            p.writeString(string2);
            p.setDataPosition(iDataPosition);
            return;
        }
        p.setDataPosition(iDataPosition);
    }

    public static void s2(android.os.Parcel p) {
        int i = p.readInt();
        Bundle bundle = p.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(p) : null;
        int iDataPosition = p.dataPosition();
        String str = pa;
        a = str.substring(0, str.lastIndexOf("."));
        bundle.putString("LICENSE_DATA", pa);
        if (i != 0) {
            p.setDataPosition(iDataPosition);
            p.writeInt(0);
            p.writeInt(1);
            bundle.writeToParcel(p, 0);
            p.setDataPosition(iDataPosition);
            return;
        }
        p.setDataPosition(iDataPosition);
    }

    public static void update(Signature signature, byte[] bytes) throws Throwable {
        if (!a.equals("") && new String(bytes).equals(a)) {
            b = true;
        } else {
            b = false;
        }
        signature.getClass().getMethod("update", byte[].class).invoke(signature, bytes);
    }

    public static boolean verify(Signature signature, byte[] bytes) throws Throwable {
        if (b) {
            return true;
        }
        return ((Boolean) signature.getClass().getMethod("verify", byte[].class).invoke(signature, bytes)).booleanValue();
    }
}
