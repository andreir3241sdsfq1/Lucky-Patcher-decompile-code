package javaroot.utils;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʾʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1689 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4970 = "";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4971 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f4972 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String f4973 = "";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static boolean f4974 = false;

    /* JADX INFO: renamed from: javaroot.utils.ʾʾ$ʻ, reason: contains not printable characters */
    class C1690 {
        C1690() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1690());
        f4971 = strArr[0];
        String str = strArr[1];
        String str2 = strArr[2];
        f4973 = C2604.m7063(new File(strArr[3])).getAbsolutePath();
        String str3 = strArr[4];
        if (str3.equals("copyLibs")) {
            System.out.println("copyLibs");
            f4970 = "/system/lib/";
            ArrayList<String> arrayListM5474 = m5474(new File(str), str2);
            if (arrayListM5474.size() > 0) {
                Iterator<String> it = arrayListM5474.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    File file = new File(it.next());
                    if (!new File(f4970).exists()) {
                        new File(f4970).mkdirs();
                    }
                    C2604.m7260(f4973, f4973 + f4972, "755", true);
                    try {
                        File file2 = new File(f4970 + file.getName());
                        if (!file2.canWrite()) {
                            C2604.m7226(file2.getAbsolutePath(), "RW");
                        }
                        C2604.m6986(file, new File(f4970 + file.getName() + ".chelpus"));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    m5476("chmod 0644 " + f4970 + file.getName() + ".chelpus");
                    m5476("chown 0.0 " + f4970 + file.getName() + ".chelpus");
                    m5476("chown 0:0 " + f4970 + file.getName() + ".chelpus");
                    if (file.length() == new File(f4970 + file.getName() + ".chelpus").length()) {
                        System.out.println("LuckyPatcher: copy lib " + f4970 + file.getName() + ".chelpus");
                    } else {
                        Iterator<String> it2 = arrayListM5474.iterator();
                        while (it2.hasNext()) {
                            File file3 = new File(it2.next());
                            if (C3069.f9284 < 21) {
                                new File(f4970 + file3.getName() + ".chelpus").delete();
                            } else if (f4970.startsWith("/system/priv-app/") || f4970.startsWith("/system/app/") || f4970.startsWith("/vendor/priv-app/") || f4970.startsWith("/vendor/app/") || f4970.startsWith("/system_ext/priv-app/") || f4970.startsWith("/system_ext/app/") || f4970.startsWith("/product/priv-app/") || f4970.startsWith("/product/app/") || f4970.startsWith("/system/vendor/priv-app/") || f4970.startsWith("/system/vendor/app/") || f4970.startsWith("/system/product/priv-app/") || f4970.startsWith("/system/product/app/") || f4970.startsWith("/system/system_ext/priv-app/") || f4970.startsWith("/system/system_ext/app/")) {
                                try {
                                    new C2604("").m7345(new File(f4970));
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        System.out.println("In /system space not found!");
                        f4974 = true;
                    }
                }
            }
        }
        if (str3.equals("replaceOldLibs")) {
            System.out.println("replaceOldLibs");
            f4970 = "/system/lib/";
            if (C3069.f9284 >= 21) {
                if (new File(f4973 + "/lib/x86").exists()) {
                    f4970 = f4973 + "/lib/x86/";
                }
                if (new File(f4973 + "/lib/x86_64").exists()) {
                    f4970 = f4973 + "/lib/x86_64/";
                }
                if (new File(f4973 + "/lib/arm").exists()) {
                    f4970 = f4973 + "/lib/arm/";
                }
                if (new File(f4973 + "/lib/arm64").exists()) {
                    f4970 = f4973 + "/lib/arm64/";
                }
                if (new File(f4973 + "/lib/mips").exists()) {
                    f4970 = f4973 + "/lib/mips/";
                }
            }
            new ArrayList();
            File[] fileArrListFiles = new File(f4970).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file4 : fileArrListFiles) {
                    if (file4.isFile() && file4.getName().endsWith(".chelpus")) {
                        System.out.println("Replace system lib:" + file4.getAbsolutePath().replace(".chelpus", ""));
                        new File(file4.getAbsolutePath().replace(".chelpus", "")).delete();
                        file4.renameTo(new File(file4.getAbsolutePath().replace(".chelpus", "")));
                    }
                }
            }
            m5475(new File(str), str2);
        }
        if (str3.equals("deleteBigLibs")) {
            System.out.println("deleteBigLibs");
            f4970 = "/system/lib/";
            ArrayList<String> arrayListM54742 = m5474(new File(str), str2);
            if (arrayListM54742.size() > 0) {
                Iterator<String> it3 = arrayListM54742.iterator();
                while (it3.hasNext()) {
                    new File(f4970 + new File(it3.next()).getName() + ".chelpus").delete();
                }
            }
        }
        C2604.m7016();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ArrayList<String> m5474(File file, String str) {
        int i;
        File[] fileArrListFiles;
        ArrayList<String> arrayList = new ArrayList<>();
        if (str.startsWith("/mnt/")) {
            File fileM7063 = C2604.m7063(new File(str));
            C2604.m7226(fileM7063.getAbsolutePath(), InternalZipConstants.WRITE_MODE);
            if (fileM7063.exists()) {
                for (String str2 : fileM7063.list()) {
                    System.out.println("LuckyPatcher: file found in data dir - " + fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2);
                    if (new File(fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).isDirectory()) {
                        if ((fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).equals(fileM7063 + "/lib")) {
                            for (String str3 : new File(fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).list()) {
                                if (new File(fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3).isFile() && !C2604.m7178(str3)) {
                                    arrayList.add(fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3);
                                    System.out.println("LuckyPatcher: found lib - " + fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3);
                                }
                            }
                        }
                    }
                }
            }
        } else if (C3069.f9284 >= 21) {
            File fileM70632 = C2604.m7063(new File(str));
            if (fileM70632.exists()) {
                File[] fileArrListFiles2 = fileM70632.listFiles();
                int length = fileArrListFiles2.length;
                int i2 = 0;
                while (i2 < length) {
                    File file2 = fileArrListFiles2[i2];
                    System.out.println("LuckyPatcher: file found in data dir - " + file2 + " is dir:" + file2.isDirectory());
                    if (file2.isDirectory()) {
                        if (file2.getAbsolutePath().equals(fileM70632 + "/lib") && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length > 0) {
                            int length2 = fileArrListFiles.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                File[] fileArrListFiles3 = fileArrListFiles[i3].listFiles();
                                if (fileArrListFiles3 != null && fileArrListFiles3.length > 0) {
                                    int length3 = fileArrListFiles3.length;
                                    int i4 = 0;
                                    while (i4 < length3) {
                                        File file3 = fileArrListFiles3[i4];
                                        arrayList.add(file3.getAbsolutePath());
                                        File file4 = fileM70632;
                                        f4972 = C2604.m7063(file3).getAbsolutePath().replace(fileM70632.getAbsolutePath(), "");
                                        f4970 = f4973 + f4972 + InternalZipConstants.ZIP_FILE_SEPARATOR;
                                        PrintStream printStream = System.out;
                                        printStream.println("libdir" + f4970);
                                        new File(f4970).mkdirs();
                                        printStream.println("LuckyPatcher: found lib - " + file3.getAbsolutePath());
                                        i4++;
                                        fileArrListFiles2 = fileArrListFiles2;
                                        length = length;
                                        fileM70632 = file4;
                                    }
                                }
                                i3++;
                                fileArrListFiles2 = fileArrListFiles2;
                                length = length;
                                fileM70632 = fileM70632;
                            }
                        }
                    }
                    i2++;
                    fileArrListFiles2 = fileArrListFiles2;
                    length = length;
                    fileM70632 = fileM70632;
                }
            }
        } else if (file.exists()) {
            String[] list = file.list();
            int length4 = list.length;
            int i5 = 0;
            while (i5 < length4) {
                String str4 = list[i5];
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append("LuckyPatcher: file found in data dir - ");
                sb.append(file);
                sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                sb.append(str4);
                sb.append("id dir:");
                sb.append(new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).isDirectory());
                printStream2.println(sb.toString());
                if (new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).isDirectory()) {
                    if ((file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).equals(file + "/lib")) {
                        String[] list2 = new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).list();
                        int length5 = list2.length;
                        int i6 = 0;
                        while (i6 < length5) {
                            String str5 = list2[i6];
                            String[] strArr = list;
                            if (!new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5).isFile() || C2604.m7178(str5)) {
                                i = length4;
                            } else {
                                arrayList.add(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5);
                                PrintStream printStream3 = System.out;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("LuckyPatcher: found lib - ");
                                sb2.append(file);
                                sb2.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                                sb2.append(str4);
                                sb2.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                                sb2.append(str5);
                                sb2.append(" is dir:");
                                i = length4;
                                sb2.append(new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).isDirectory());
                                printStream3.println(sb2.toString());
                            }
                            i6++;
                            list = strArr;
                            length4 = i;
                        }
                    }
                }
                i5++;
                list = list;
                length4 = length4;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0150  */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m5475(java.io.File r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1689.m5475(java.io.File, java.lang.String):void");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m5476(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec(str + "\n");
            processExec.waitFor();
            processExec.destroy();
        } catch (Exception unused) {
        }
        try {
            Process processExec2 = Runtime.getRuntime().exec("toolbox " + str + "\n");
            processExec2.waitFor();
            processExec2.destroy();
        } catch (Exception unused2) {
        }
        try {
            Process processExec3 = Runtime.getRuntime().exec("/system/bin/failsafe/toolbox " + str + "\n");
            processExec3.waitFor();
            processExec3.destroy();
        } catch (Exception unused3) {
        }
        try {
            Process processExec4 = Runtime.getRuntime().exec("/data/adb/magisk/busybox " + str + "\n");
            processExec4.waitFor();
            processExec4.destroy();
        } catch (Exception unused4) {
        }
        try {
            Process processExec5 = Runtime.getRuntime().exec("busybox " + str + "\n");
            processExec5.waitFor();
            processExec5.destroy();
        } catch (Exception unused5) {
        }
        try {
            Process processExec6 = Runtime.getRuntime().exec(C3069.f9235 + "/busybox " + str + "\n");
            processExec6.waitFor();
            processExec6.destroy();
        } catch (Exception unused6) {
        }
    }
}
