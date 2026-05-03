package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʼʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1678 {

    /* JADX INFO: renamed from: javaroot.utils.ʼʾ$ʻ, reason: contains not printable characters */
    class C1679 {
        C1679() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1679());
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        String strReplace = strArr[3].replace(str2 + "/app_lptest", "");
        PrintStream printStream = System.out;
        printStream.println("dt:" + strReplace);
        try {
            C2604.m7199(str);
            new C2604("").m7359(new File(strReplace + str));
            new C2604("").m7359(new File(strReplace + str2));
            C2604.m6989(new File(strReplace + str), new File(strReplace + str2), new String[]{"app_sdcard", "dexopt-wrapper", "reboot", "p.apk", "dalvikvm"});
            if (new File(strReplace + str2 + "/files/busybox").exists()) {
                printStream.println("busybox found");
            } else {
                printStream.println("busybox not found");
            }
            new C2604("tr").m7352(new File(strReplace + str2), "775");
            new C2604("r1").m7351(new File(strReplace + str2), str3 + ":" + str3);
            new C2604("r2").m7351(new File(strReplace + str2), str3 + "." + str3);
            C2604.m7243("chmod", "777", strReplace + str2 + "/files/busybox");
            C2604.m7243("chown", "0:0", strReplace + str2 + "/files/busybox");
            C2604.m7243("chown", "0.0", strReplace + str2 + "/files/busybox");
            C2604.m7243("chcon", "u:object_r:magisk_file:s0", strReplace + str2 + "/files/busybox");
            C2604.m7243("chmod", "777", strReplace + str2 + "/files/reboot");
            C2604.m7243("chown", "0:0", strReplace + str2 + "/files/reboot");
            C2604.m7243("chown", "0.0", strReplace + str2 + "/files/reboot");
            C2604.m7243("chmod", "777", strReplace + str2 + "/files/zipalign");
            C2604.m7243("chown", "0:0", strReplace + str2 + "/files/zipalign");
            C2604.m7243("chown", "0.0", strReplace + str2 + "/files/zipalign");
            C2604.m7243("chmod", "777", strReplace + str2 + "/files/p.apk");
            C2604.m7243("chown", "0:0", strReplace + str2 + "/files/p.apk");
            C2604.m7243("chown", "0.0", strReplace + str2 + "/files/p.apk");
            new File(strReplace + str2 + "/files/p.apk").delete();
            C2604.m7243("chmod", "777", strReplace + str2 + "/files/dalvikvm");
            C2604.m7243("chown", "0:0", strReplace + str2 + "/files/dalvikvm");
            C2604.m7243("chown", "0.0", strReplace + str2 + "/files/dalvikvm");
            printStream.println("all data copied to new settings");
        } catch (Exception e) {
            e.printStackTrace();
        }
        C2604.m7016();
    }
}
