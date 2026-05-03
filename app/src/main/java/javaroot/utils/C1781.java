package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ﹶﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1781 {

    /* JADX INFO: renamed from: javaroot.utils.ﹶﹶ$ʻ, reason: contains not printable characters */
    class C1782 {
        C1782() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file;
        C2604.m7291(new C1782());
        String str = strArr[0];
        try {
            file = new File(str);
            File file2 = new File(str.replace("/data/data/", "/mnt/asec/"));
            if (!file.exists()) {
                file = file2;
            }
            if (!file.exists()) {
                file = new File(str + "-1");
            }
            if (!file.exists()) {
                file = new File(str.replace("-1", "-2"));
            }
        } catch (FileNotFoundException unused) {
            System.out.println("Error: Backup failed!\n\nMove Program to internal storage.");
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        C2604.m6986(file, new File(file.getAbsolutePath() + ".backup"));
        System.out.println("Backup - done!");
        C2604.m7016();
    }
}
