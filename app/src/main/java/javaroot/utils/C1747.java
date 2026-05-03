package javaroot.utils;

import java.io.File;
import java.io.IOException;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1747 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f5862 = "";

    /* JADX INFO: renamed from: javaroot.utils.ــ$ʻ, reason: contains not printable characters */
    class C1748 {
        C1748() {
        }
    }

    public static void main(String[] strArr) {
        String str = strArr[3];
        if (str != null) {
            f5862 = str;
        }
        C2604.m7291(new C1748());
        C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
        if (strArr[1].contains("odex")) {
            File file = new File("/system/framework/core.patched");
            new File("/system/framework/services.patched");
            File file2 = new File(strArr[0]);
            new File(strArr[2]);
            if (!strArr[0].contains("empty") && !C2604.m7015("/system/framework/not.space")) {
                if (file2.length() != file.length()) {
                    try {
                        new File("/system/framework/not.space").createNewFile();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    new File("/system/framework/core.patched").delete();
                    new File("/system/framework/patch1.done").delete();
                    new File("/system/framework/patch1.2.done").delete();
                    new File("/system/framework/patch2.done").delete();
                    new File("/system/framework/patch3.done").delete();
                    new File(C3069.f9235 + "/ClearDalvik.on").delete();
                    System.out.println("LuckyPatcher: Core odexed failed 2!");
                } else if (file.exists()) {
                    new File("/system/framework/not.space").delete();
                    try {
                        new File(C3069.f9235 + "/ClearDalvik.on").createNewFile();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    if (new File("/system/framework/core.odex").exists()) {
                        C2604.m7243("rm", "/system/framework/core.odex");
                        if (new File("/system/framework/core.odex").exists()) {
                            new File("/system/framework/core.odex").delete();
                        }
                    }
                    file.renameTo(new File("/system/framework/core.odex"));
                    C2604.m7243("chmod", "644", "/system/framework/core.odex");
                    C2604.m7243("chown", "0.0", "/system/framework/core.odex");
                    C2604.m7243("chown", "0:0", "/system/framework/core.odex");
                    C2604.m7243("rm", file2.getAbsolutePath());
                    if (file2.exists()) {
                        file2.delete();
                    }
                    System.out.println("LuckyPatcher: Core odexed!");
                } else {
                    System.out.println("LuckyPatcher: Core odexed failed!");
                }
            }
        }
        if (strArr[1].contains("delete")) {
            File file3 = new File("/system/framework/core.patched");
            if (file3.exists()) {
                file3.delete();
            }
        }
        C2604.m7016();
    }
}
