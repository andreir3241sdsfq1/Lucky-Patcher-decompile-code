package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ˏˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1736 {

    /* JADX INFO: renamed from: javaroot.utils.ˏˏ$ʻ, reason: contains not printable characters */
    class C1737 {
        C1737() {
        }
    }

    public static void main(String[] strArr) {
        String str;
        String[] strArrM7197;
        String str2;
        C2604.m7291(new C1737());
        try {
            String str3 = strArr[0];
            String[] strArrM6982 = null;
            String str4 = "";
            boolean zBooleanValue = false;
            for (int i = 0; i < strArr.length; i++) {
                if (i == 0) {
                    str2 = strArr[i];
                    if (str2 != null) {
                        str3 = str2;
                    }
                } else if (i == 1) {
                    String str5 = strArr[i];
                    if (str5 != null) {
                        zBooleanValue = Boolean.valueOf(str5).booleanValue();
                    }
                } else if (i == 2) {
                    String str6 = strArr[i];
                    if (str6 != null) {
                        str4 = str6;
                    }
                } else if (i == 3) {
                    String str7 = strArr[i];
                    if (str7 != null) {
                        strArrM6982 = C2604.m6982(str7.trim());
                    }
                } else if (i == 4 && (str2 = strArr[i]) != null) {
                    str3 = str2;
                }
            }
            File fileM7071 = C2604.m7071(str3);
            String strM7091 = fileM7071.getAbsolutePath().contains("/arm/") ? "arm" : "";
            if (fileM7071.getAbsolutePath().contains("/arm64/")) {
                strM7091 = "arm64";
            }
            if (fileM7071.getAbsolutePath().contains("/x86/")) {
                strM7091 = "x86";
            }
            if (fileM7071.getAbsolutePath().contains("/x86_64/")) {
                strM7091 = "x86_64";
            }
            if (C3069.f9284 >= 28) {
                if (strM7091.equals("")) {
                    strM7091 = C2604.m7091(fileM7071, "--instruction-set");
                }
                String strM70912 = C2604.m7091(fileM7071, "classpath");
                StringBuilder sb = new StringBuilder();
                str = "1000.";
                sb.append("classpath parametr:");
                sb.append(strM70912);
                C3069.m8102(sb.toString());
                String strM7090 = C2604.m7090(fileM7071, "--class-loader-context");
                C3069.m8102("class-loader_contex:" + strM7090);
                strArrM7197 = new String[]{"dex2oat", "--dex-file=" + str3, "--oat-file=" + fileM7071.getAbsolutePath(), strM7090.equals("") ? zBooleanValue ? "--class-loader-context=PCL[]" : "--class-loader-context=PCL[/system/framework/org.apache.http.legacy.boot.jar]" : "--class-loader-context=" + strM7090, "--instruction-set=" + strM7091};
                if (strArrM6982 != null && strArrM6982.length > 0) {
                    strArrM7197 = C2604.m7197(strArrM7197, strArrM6982);
                }
            } else {
                str = "1000.";
                strArrM7197 = new String[]{"dex2oat", "--dex-file=" + str3, "--oat-file=" + fileM7071.getAbsolutePath(), "--instruction-set=" + strM7091};
            }
            if (fileM7071.exists()) {
                fileM7071.delete();
            }
            File file = new File(C2604.m7335(fileM7071.getAbsolutePath(), "art"));
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(C2604.m7335(fileM7071.getAbsolutePath(), "vdex"));
            if (file2.exists()) {
                file2.delete();
            }
            C3069.m8102("try create oat with dex2oat:");
            C2604.m7233(strArrM7197);
            if (fileM7071.exists()) {
                System.out.println("odex file created");
                C2604.m7243("chmod", "644", fileM7071.getAbsolutePath());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("1000:");
                String str8 = str4;
                sb2.append(str8);
                C2604.m7243("chown", sb2.toString(), fileM7071.getAbsolutePath());
                StringBuilder sb3 = new StringBuilder();
                String str9 = str;
                sb3.append(str9);
                sb3.append(str8);
                C2604.m7243("chown", sb3.toString(), fileM7071.getAbsolutePath());
                C2604.m7243("chmod", "644", C2604.m7335(fileM7071.getAbsolutePath(), "vdex"));
                C2604.m7243("chown", "1000:" + str8, fileM7071.getAbsolutePath());
                C2604.m7243("chown", str9 + str8, fileM7071.getAbsolutePath());
            }
            C3069.m8102("end");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
