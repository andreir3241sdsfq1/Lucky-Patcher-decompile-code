package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1623 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String f4929 = "/data/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    /* JADX INFO: renamed from: javaroot.utils.ʻʼ$ʻ, reason: contains not printable characters */
    class C1624 {
        C1624() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file;
        C2604.m7291(new C1624());
        String strReplace = f4929.replace("zamenitetodelo", strArr[0]);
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
        } catch (FileNotFoundException unused) {
            System.out.println("Error: Backup files are not found!");
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        File file6 = new File(file.getAbsolutePath().replace("classes", "backup"));
        if (!file6.exists()) {
            throw new FileNotFoundException();
        }
        C2604.m6986(file6, file);
        System.out.println("Restore - done!");
        C2604.m7016();
    }
}
