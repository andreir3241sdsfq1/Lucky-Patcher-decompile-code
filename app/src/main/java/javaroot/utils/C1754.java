package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1754 {

    /* JADX INFO: renamed from: javaroot.utils.ᐧᐧ$ʻ, reason: contains not printable characters */
    class C1755 {
        C1755() {
        }
    }

    public static void main(String[] strArr) {
        File[] fileArrListFiles;
        File[] fileArr;
        File[] fileArrListFiles2;
        C2604.m7291(new C1755());
        C3069.f9235 = strArr[0];
        if (new File(C3069.f9235 + "/ClearDalvik.on").exists()) {
            new File(C3069.f9235 + "/ClearDalvik.on").delete();
            if (new File(C3069.f9235 + "/ClearDalvik.on").exists()) {
                System.out.println("LuckyPatcher: (error) try delete ClearDalvik.on - fault!");
            } else {
                try {
                    for (File file : new File("/mnt/asec").listFiles()) {
                        if (file.isDirectory()) {
                            for (File file2 : file.listFiles()) {
                                if (file2.getAbsoluteFile().toString().endsWith(".odex")) {
                                    C2604.m7226(file2.getAbsolutePath(), InternalZipConstants.WRITE_MODE);
                                    file2.delete();
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (C3069.f9284 >= 23) {
                    try {
                        if (new File("/data/app").exists()) {
                            File[] fileArrListFiles3 = new File("/data/app").listFiles();
                            int length = fileArrListFiles3.length;
                            int i = 0;
                            while (i < length) {
                                File file3 = fileArrListFiles3[i];
                                if (file3.isDirectory() && (fileArrListFiles = file3.listFiles()) != null && fileArrListFiles.length > 0) {
                                    int length2 = fileArrListFiles.length;
                                    int i2 = 0;
                                    while (i2 < length2) {
                                        File file4 = fileArrListFiles[i2];
                                        if (file4.isDirectory() && file4.getName().equals("oat")) {
                                            PrintStream printStream = System.out;
                                            StringBuilder sb = new StringBuilder();
                                            fileArr = fileArrListFiles3;
                                            sb.append("delete folder:");
                                            sb.append(file4.getAbsolutePath());
                                            printStream.println(sb.toString());
                                            new C2604("").m7345(file4);
                                        } else {
                                            fileArr = fileArrListFiles3;
                                        }
                                        i2++;
                                        fileArrListFiles3 = fileArr;
                                    }
                                }
                                i++;
                                fileArrListFiles3 = fileArrListFiles3;
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
                try {
                    if (new File("/data/dalvik-cache").exists()) {
                        for (File file5 : new File("/data/dalvik-cache").listFiles()) {
                            if (file5.isDirectory() && (fileArrListFiles2 = file5.listFiles()) != null && fileArrListFiles2.length > 0) {
                                for (File file6 : fileArrListFiles2) {
                                    if (file6.isFile()) {
                                        file6.delete();
                                    }
                                }
                            }
                            if (file5.isFile()) {
                                file5.delete();
                            }
                        }
                    }
                } catch (Exception unused3) {
                }
                try {
                    if (new File("/cache/dalvik-cache").exists()) {
                        for (String str : new File("/cache/dalvik-cache").list()) {
                            new File("/cache/dalvik-cache/" + str).delete();
                        }
                    }
                } catch (Exception unused4) {
                }
                try {
                    if (new File("/sd-ext/data/dalvik-cache").exists()) {
                        for (String str2 : new File("/sd-ext/data/dalvik-cache").list()) {
                            new File("/sd-ext/data/dalvik-cache/" + str2).delete();
                        }
                    }
                } catch (Exception unused5) {
                }
                try {
                    if (new File("/sd-ext/data/cache/dalvik-cache").exists()) {
                        for (String str3 : new File("/sd-ext/data/cache/dalvik-cache").list()) {
                            new File("/sd-ext/data/cache/dalvik-cache/" + str3).delete();
                        }
                    }
                } catch (Exception unused6) {
                }
                try {
                    if (new File("/data/app").exists()) {
                        for (String str4 : new File("/data/app").list()) {
                            if (str4.endsWith(".odex")) {
                                new File("/data/app/" + str4).delete();
                            }
                        }
                    }
                } catch (Exception unused7) {
                }
                System.out.println("LuckyPatcher: Dalvik-Cache deleted.");
                try {
                    C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                    for (File file7 : new File("/system/app").listFiles()) {
                        File file8 = new File(C2604.m7108(file7.getAbsolutePath(), true));
                        if (file8.exists() && file7.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file7)) {
                            file8.delete();
                        }
                    }
                    for (File file9 : new File("/system/priv-app").listFiles()) {
                        File file10 = new File(C2604.m7108(file9.getAbsolutePath(), true));
                        if (file10.exists() && file9.getAbsoluteFile().toString().endsWith(".apk") && C2604.m7126(file9)) {
                            file10.delete();
                        }
                    }
                    System.out.println("LuckyPatcher: System apps deodex all.");
                } catch (Exception unused8) {
                }
            }
        }
        C2604.m7016();
    }
}
