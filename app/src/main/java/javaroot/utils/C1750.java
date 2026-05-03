package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ٴٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1750 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String f5863 = "/data/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    /* JADX INFO: renamed from: javaroot.utils.ٴٴ$ʻ, reason: contains not printable characters */
    class C1751 {
        C1751() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file;
        C2604.m7291(new C1751());
        String strReplace = f5863.replace("zamenitetodelo", strArr[0]);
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
