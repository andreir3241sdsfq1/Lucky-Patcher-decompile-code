package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1625 {

    /* JADX INFO: renamed from: javaroot.utils.ʻʽ$ʻ, reason: contains not printable characters */
    class C1626 {
        C1626() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file;
        C2604.m7291(new C1626());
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
            System.out.println("Error: Backup files are not found!");
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        File file3 = new File(file.getAbsolutePath() + ".backup");
        if (!file3.exists()) {
            throw new FileNotFoundException();
        }
        C2604.m6986(file3, file);
        System.out.println("Restore - done!");
        C2604.m7016();
    }
}
