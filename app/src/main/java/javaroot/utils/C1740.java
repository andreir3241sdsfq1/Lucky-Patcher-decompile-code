package javaroot.utils;

import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ˑˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1740 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f5856 = "/data/app/app.apk";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f5857 = "/system/app/app.apk";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f5858 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f5859 = false;

    /* JADX INFO: renamed from: javaroot.utils.ˑˑ$ʻ, reason: contains not printable characters */
    class C1741 {
        C1741() {
        }
    }

    public static void main(String[] strArr) {
        try {
            C2604.m7291(new C1741());
            f5856 = strArr[0];
            f5857 = strArr[1];
            try {
                if (strArr[2].equals("true")) {
                    f5859 = true;
                }
                if (strArr[2].equals("false")) {
                    f5859 = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (f5859) {
                f5858 = C2604.m7098();
            } else {
                C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
            }
            if (C3069.f9284 >= 28) {
                C2604.m7029(new File(f5856), new File(f5857), f5858);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C2604.m7016();
    }
}
