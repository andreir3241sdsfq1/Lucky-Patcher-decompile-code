package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1619 {

    /* JADX INFO: renamed from: javaroot.utils.ʻ$ʻ, reason: contains not printable characters */
    class C1620 {
        C1620() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.io.RandomAccessFile] */
    public static void main(String[] strArr) throws Throwable {
        String str;
        ?? r7;
        String str2;
        String str3;
        String str4;
        Exception exc;
        String str5;
        ?? randomAccessFile;
        String str6;
        RandomAccessFile randomAccessFile2;
        boolean z;
        boolean z2;
        ?? r9;
        PrintStream printStream;
        ?? r92;
        String str7;
        C2604.m7291(new C1620());
        String str8 = "#Lucky Patcher block Ads start#";
        String str9 = strArr[0];
        String str10 = strArr[1];
        String str11 = strArr[2];
        try {
            try {
                C2604.m7226("/system", InternalZipConstants.WRITE_MODE);
                C2604.m7243("chmod", "777", "/system/etc/hosts");
                C2604.m7243("chattr", "-ai", "/system/etc/hosts");
                String strM7134 = C2604.m7134(str9);
                if (strM7134.equals("")) {
                    strM7134 = "/data/data/hosts";
                }
                if (new File(strM7134).exists() && new File(strM7134).length() == new File(str9).length()) {
                    str = "0644";
                    System.out.println("Hosts to Data");
                    C2604.m7243("chmod", "777", strM7134);
                    C2604.m7243("chattr", "-ai", strM7134);
                    r7 = 1;
                } else {
                    str = "0644";
                    r7 = 0;
                }
                try {
                    if (!new File(str9).exists()) {
                        try {
                            C2604.m7250(new File("/system/etc/hosts"), "127.0.0.1       localhost\n");
                        } catch (Exception e) {
                            exc = e;
                            str2 = str10;
                            str3 = "no_space_to_data";
                            str4 = "ro";
                        }
                    }
                    if (r7 == 0) {
                        str5 = "chattr";
                        randomAccessFile = new RandomAccessFile(str9, InternalZipConstants.READ_MODE);
                    } else {
                        str5 = "chattr";
                        randomAccessFile = new RandomAccessFile(strM7134, InternalZipConstants.READ_MODE);
                    }
                    str6 = strM7134;
                    str3 = "no_space_to_data";
                    try {
                        randomAccessFile.seek(0L);
                        randomAccessFile2 = new RandomAccessFile(str10, InternalZipConstants.WRITE_MODE);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = str10;
                        str4 = "ro";
                        exc = e;
                        exc.printStackTrace();
                        System.out.println(str3);
                        new File(str2).delete();
                        C2604.m7243("chmod", str, "/system/etc/hosts");
                        C2604.m7226("/system", str4);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str2 = str10;
                    str3 = "no_space_to_data";
                }
                try {
                    randomAccessFile2.setLength(0L);
                    randomAccessFile2.seek(0L);
                    z = true;
                    z2 = false;
                } catch (Exception e4) {
                    e = e4;
                    str4 = "ro";
                    str2 = str10;
                    exc = e;
                }
                while (true) {
                    String line = randomAccessFile.readLine();
                    if (line == null) {
                        break;
                    }
                    try {
                        if (line.contains(str8) || !z) {
                            str7 = str8;
                            z = false;
                            z2 = true;
                        } else {
                            boolean z3 = z;
                            StringBuilder sb = new StringBuilder();
                            sb.append(line);
                            str7 = str8;
                            sb.append("\n");
                            randomAccessFile2.writeBytes(sb.toString());
                            z = z3;
                        }
                        str8 = str7;
                        if (line.contains("#Lucky Patcher block Ads finish#")) {
                            z = true;
                            z2 = true;
                        }
                    } catch (Exception e5) {
                        exc = e5;
                        str4 = "ro";
                        str2 = str10;
                    }
                    exc.printStackTrace();
                    System.out.println(str3);
                    new File(str2).delete();
                    C2604.m7243("chmod", str, "/system/etc/hosts");
                    C2604.m7226("/system", str4);
                    return;
                }
                randomAccessFile.close();
                randomAccessFile2.close();
                if (z2) {
                    System.out.println("Changes remove from host");
                }
                try {
                    printStream = System.out;
                    printStream.println(C2604.m7226("/system", InternalZipConstants.WRITE_MODE));
                    C2604.m7243("chmod", "777", "/system/etc/hosts");
                    printStream.println(C2604.m7226("/system", InternalZipConstants.WRITE_MODE));
                    try {
                    } catch (Exception e6) {
                        e = e6;
                    }
                } catch (Exception e7) {
                    e = e7;
                    r7 = "127.0.0.1       localhost\n";
                    randomAccessFile = str10;
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                System.out.println("unknown error");
            }
        } catch (OutOfMemoryError e9) {
            e9.printStackTrace();
            System.out.println("out.of.memory");
        }
        if (r7 == 0) {
            randomAccessFile = str10;
            try {
                C2604.m6986(new File((String) randomAccessFile), new File("/system/etc/hosts"));
            } catch (Exception e10) {
                e = e10;
                r7 = "127.0.0.1       localhost\n";
                e.printStackTrace();
                C2604.m7250(new File("/system/etc/hosts"), r7);
                r9 = randomAccessFile;
            }
            if (new File((String) randomAccessFile).length() != new File("/system/etc/hosts").length()) {
                printStream.println(randomAccessFile.length());
                printStream.println(new File("/system/etc/hosts").length());
                new File(str9).delete();
                C2604.m6986(new File((String) randomAccessFile), new File(str6));
                if (new File((String) randomAccessFile).length() != new File(str6).length()) {
                    printStream.println(str3);
                    new File((String) randomAccessFile).delete();
                    new File(str6).delete();
                    C2604.m7250(new File("/system/etc/hosts"), "127.0.0.1       localhost\n");
                    C2604.m7243("chmod", str, "/system/etc/hosts");
                    C2604.m7226("/system", "ro");
                    return;
                }
                C2604.m7243("chmod", str, str6);
                C2604.m7243(str5, "-ai", str6);
                C2604.m7243("chown", "0.0", str6);
                C2604.m7243("chown", "0:0", str6);
                C2604.m7243("ln", "-s", str6, "/system/etc/hosts");
                new File((String) randomAccessFile).delete();
                C2604.m7243("chmod", str, "/system/etc/hosts");
                C2604.m7226("/system", "ro");
                r92 = randomAccessFile;
                new File((String) r9).delete();
                C2604.m7243("chmod", str, "/system/etc/hosts");
                C2604.m7016();
            }
            r92 = randomAccessFile;
        } else {
            String str12 = str10;
            new File(str9).delete();
            C2604.m6986(new File(str12), new File(str6));
            if (new File(str12).length() != new File(str6).length()) {
                printStream.println(str3);
                new File(str12).delete();
                new File(str6).delete();
                C2604.m7250(new File("/system/etc/hosts"), "127.0.0.1       localhost\n");
                C2604.m7243("chmod", str, "/system/etc/hosts");
                C2604.m7226("/system", "ro");
                return;
            }
            if (new File(str9).length() != new File(str6).length()) {
                C2604.m7243("chmod", "0777", "/system/etc/hosts");
                new File(str9).delete();
                C2604.m7243("chmod", "0777", str6);
                C2604.m7243(str5, "-ai", str6);
                C2604.m7243("chown", "0.0", str6);
                C2604.m7243("chown", "0:0", str6);
                C2604.m7243("ln", "-s", str6, "/system/etc/hosts");
                C2604.m7243("chmod", str, str6);
            } else {
                C2604.m7243("chmod", str, str6);
                C2604.m7243(str5, "-ai", str6);
                C2604.m7243("chown", "0.0", str6);
                C2604.m7243("chown", "0:0", str6);
            }
            new File(str12).delete();
            C2604.m7243("chmod", str, "/system/etc/hosts");
            C2604.m7226("/system", "ro");
            r92 = str12;
        }
        printStream.println("host updated!");
        r9 = r92;
        new File((String) r9).delete();
        C2604.m7243("chmod", str, "/system/etc/hosts");
        C2604.m7016();
    }
}
