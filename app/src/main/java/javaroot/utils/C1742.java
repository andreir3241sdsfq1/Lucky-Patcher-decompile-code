package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1742 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String f5860 = "/cache/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static String f5861 = "/data/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    public static void main(String[] strArr) throws Throwable {
        File file;
        C2604.m7290();
        String strReplace = f5861.replace("zamenitetodelo", strArr[0]);
        try {
            file = new File(strReplace);
            if (!file.exists()) {
                file = new File(strReplace.replace("-1", "-2"));
            }
            File file2 = new File(strReplace.replace("-1", ""));
            if (!file.exists()) {
                file = file2;
            }
            String strReplace2 = strReplace.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
            File file3 = new File(strReplace2);
            if (file3.exists()) {
                file = file3;
            }
            File file4 = new File(strReplace2.replace("-1", "-2"));
            if (file4.exists()) {
                file = file4;
            }
            File file5 = new File(strReplace2.replace("-1", ""));
            if (file5.exists()) {
                file = file5;
            }
            String strReplace3 = f5860.replace("zamenitetodelo", strArr[0]);
            File file6 = new File(strReplace3);
            if (!file6.exists()) {
                file6 = new File(strReplace3.replace("-1", "-2"));
            }
            if (!file6.exists()) {
                file6 = new File(strReplace3.replace("-1", ""));
            }
            if (file6.exists()) {
                file = file6;
            }
            String strReplace4 = strReplace3.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
            File file7 = new File(strReplace4);
            if (file7.exists()) {
                file = file7;
            }
            File file8 = new File(strReplace4.replace("-1", "-2"));
            if (file8.exists()) {
                file = file8;
            }
            File file9 = new File(strReplace4.replace("-1", ""));
            if (file9.exists()) {
                file = file9;
            }
            String strReplace5 = f5861.replace("zamenitetodelo", strArr[0]).replace("/data/", "/sd-ext/data/");
            File file10 = new File(strReplace5);
            if (!file10.exists()) {
                file10 = new File(strReplace5.replace("-1", "-2"));
            }
            if (!file10.exists()) {
                file10 = new File(strReplace5.replace("-1", ""));
            }
            if (file10.exists()) {
                file = file10;
            }
            String strReplace6 = strReplace5.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
            File file11 = new File(strReplace6);
            if (file11.exists()) {
                file = file11;
            }
            File file12 = new File(strReplace6.replace("-1", "-2"));
            if (file12.exists()) {
                file = file12;
            }
            File file13 = new File(strReplace6.replace("-1", ""));
            if (file13.exists()) {
                file = file13;
            }
            String strReplace7 = f5860.replace("zamenitetodelo", strArr[0]).replace("/cache/", "/sd-ext/data/cache/");
            File file14 = new File(strReplace7);
            if (!file14.exists()) {
                file14 = new File(strReplace7.replace("-1", "-2"));
            }
            if (!file14.exists()) {
                file14 = new File(strReplace7.replace("-1", ""));
            }
            if (file14.exists()) {
                file = file14;
            }
            String strReplace8 = strReplace7.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
            File file15 = new File(strReplace8);
            if (file15.exists()) {
                file = file15;
            }
            File file16 = new File(strReplace8.replace("-1", "-2"));
            if (file16.exists()) {
                file = file16;
            }
            File file17 = new File(strReplace8.replace("-1", ""));
            if (file17.exists()) {
                file = file17;
            }
        } catch (FileNotFoundException unused) {
            System.out.println("Error: Backup failed!");
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        C2604.m6986(file, new File(file.getAbsolutePath().replace("classes", "backup")));
        System.out.println("Backup - done!");
        C2604.m7016();
    }
}
