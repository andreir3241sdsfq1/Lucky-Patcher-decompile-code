package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1621 {

    /* JADX INFO: renamed from: javaroot.utils.ʻʻ$ʻ, reason: contains not printable characters */
    class C1622 {
        C1622() {
        }
    }

    public static void main(String[] strArr) {
        String str;
        C2604.m7291(new C1622());
        C2604 c2604 = new C2604("clear data");
        try {
            str = strArr[1];
        } catch (Exception unused) {
            str = "not";
        }
        try {
            File file = new File(strArr[0]);
            if (file.exists()) {
                for (String str2 : file.list()) {
                    if (!str2.equals("lib") || str.contains("system")) {
                        c2604.m7345(new File(file, str2));
                    }
                }
            }
            System.out.println("ok");
            File file2 = new File(strArr[0].replace("/data/data/", "/dbdata/databases/"));
            if (file2.exists()) {
                for (String str3 : file2.list()) {
                    if (!str3.equals("lib") || str.contains("system")) {
                        c2604.m7345(new File(file2, str3));
                    }
                }
            }
            System.out.println("ok");
            File file3 = new File(strArr[0].replace("/data/data/", "/dbdata/data/"));
            if (file3.exists()) {
                for (String str4 : file3.list()) {
                    if (!str4.equals("lib") || str.contains("system")) {
                        c2604.m7345(new File(file3, str4));
                    }
                }
            }
            System.out.println("ok");
            if (str.contains("system")) {
                file3.delete();
            }
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        C2604.m7016();
    }
}
