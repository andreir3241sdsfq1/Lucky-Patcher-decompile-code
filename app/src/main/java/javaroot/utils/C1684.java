package javaroot.utils;

import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1684 {

    /* JADX INFO: renamed from: javaroot.utils.ʽ$ʻ, reason: contains not printable characters */
    class C1685 {
        C1685() {
        }
    }

    public static void main(String[] strArr) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File[] fileArrListFiles3;
        String str = strArr[0];
        C2604.m7291(new C1685());
        try {
            if (new File("/data/app").exists()) {
                for (File file : new File("/data/app").listFiles()) {
                    if (C3069.f9284 >= 21) {
                        if (file.isDirectory() && (fileArrListFiles3 = file.listFiles()) != null && fileArrListFiles3.length > 0) {
                            for (File file2 : fileArrListFiles3) {
                                if (file2.isFile() && file2.getAbsolutePath().endsWith(".apk")) {
                                    File file3 = new File(C2604.m7108(file2.getAbsolutePath(), true));
                                    if (file3.exists() && file2.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file2)) {
                                        file3.delete();
                                    }
                                }
                            }
                        }
                    } else if (file.getAbsolutePath().endsWith(".odex")) {
                        file.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
        System.out.println("LuckyPatcher: Dalvik-Cache deleted.");
        try {
            C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
            for (File file4 : new File("/system/app").listFiles()) {
                if (C3069.f9284 < 21) {
                    File file5 = new File(C2604.m7108(file4.getAbsolutePath(), true));
                    System.out.println(file5.getAbsolutePath());
                    if (file5.exists() && file4.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file4)) {
                        file5.delete();
                    }
                } else if (file4.isDirectory() && (fileArrListFiles2 = file4.listFiles()) != null && fileArrListFiles2.length > 0) {
                    for (File file6 : fileArrListFiles2) {
                        if (file6.isFile() && file6.getAbsolutePath().endsWith(".apk")) {
                            File file7 = new File(C2604.m7108(file6.getAbsolutePath(), true));
                            if (file7.exists() && file6.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file6)) {
                                file7.delete();
                            }
                        }
                    }
                }
            }
            for (File file8 : new File("/system/priv-app").listFiles()) {
                if (C3069.f9284 < 21) {
                    File file9 = new File(C2604.m7108(file8.getAbsolutePath(), true));
                    System.out.println(file9.getAbsolutePath());
                    if (file9.exists() && file8.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file8)) {
                        file9.delete();
                    }
                } else if (file8.isDirectory() && (fileArrListFiles = file8.listFiles()) != null && fileArrListFiles.length > 0) {
                    for (File file10 : fileArrListFiles) {
                        if (file10.isFile() && file10.getAbsolutePath().endsWith(".apk")) {
                            File file11 = new File(C2604.m7108(file10.getAbsolutePath(), true));
                            if (file11.exists() && file10.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file10)) {
                                file11.delete();
                            }
                        }
                    }
                }
            }
            System.out.println("LuckyPatcher: System apps deodex all.");
        } catch (Exception unused2) {
        }
        try {
            for (File file12 : new File("/mnt/asec").listFiles()) {
                if (file12.isDirectory()) {
                    for (File file13 : file12.listFiles()) {
                        if (file13.getAbsoluteFile().toString().endsWith(".odex")) {
                            C2604.m7226(file13.getAbsolutePath(), InternalZipConstants.WRITE_MODE);
                            file13.delete();
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        C2604.m7016();
    }
}
