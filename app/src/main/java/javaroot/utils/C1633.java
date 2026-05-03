package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1633 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String f4942 = "/cache/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static String f4943 = "/data/dalvik-cache/data@app@zamenitetodelo-1.apk@classes.dex";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f4944 = "/data/app/";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f4945 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static boolean f4946 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String f4947 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String f4948 = "";

    /* JADX INFO: renamed from: javaroot.utils.ʻˈ$ʻ, reason: contains not printable characters */
    class C1634 {
        C1634() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        C2604.m7291(new C1634());
        f4944 = strArr[1];
        if (strArr[2].equals("not_system")) {
            f4945 = false;
        }
        if (strArr[2].equals("system")) {
            f4945 = true;
        }
        String str = strArr[3];
        if (str != null) {
            f4947 = str;
        }
        String str2 = strArr[4];
        if (str2 != null) {
            f4948 = str2;
        }
        C2604.m7198(strArr[0]);
        C2604.m7226(f4944, "RW");
        File file = new File(f4944);
        File file2 = new File(C2604.m7092(f4944, f4948));
        if (f4945 && file.exists() && file2.exists() && !C2604.m7126(file)) {
            f4946 = true;
            System.out.println("\nOdex Application.\nOnly ODEX patch is enabled.\n");
        }
        if (!f4946) {
            String strReplace = f4943.replace("zamenitetodelo", strArr[0]);
            try {
                File file3 = new File(strReplace);
                if (!file3.exists()) {
                    file3 = new File(strReplace.replace("-1", "-2"));
                }
                File file4 = new File(strReplace.replace("-1", ""));
                if (!file3.exists()) {
                    file3 = file4;
                }
                String strReplace2 = strReplace.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
                File file5 = new File(strReplace2);
                if (file5.exists()) {
                    file3 = file5;
                }
                File file6 = new File(strReplace2.replace("-1", "-2"));
                if (file6.exists()) {
                    file3 = file6;
                }
                File file7 = new File(strReplace2.replace("-1", ""));
                if (file7.exists()) {
                    file3 = file7;
                }
                String strReplace3 = f4942.replace("zamenitetodelo", strArr[0]);
                File file8 = new File(strReplace3);
                if (!file8.exists()) {
                    file8 = new File(strReplace3.replace("-1", "-2"));
                }
                if (!file8.exists()) {
                    file8 = new File(strReplace3.replace("-1", ""));
                }
                if (file8.exists()) {
                    file3 = file8;
                }
                String strReplace4 = strReplace3.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
                File file9 = new File(strReplace4);
                if (file9.exists()) {
                    file3 = file9;
                }
                File file10 = new File(strReplace4.replace("-1", "-2"));
                if (file10.exists()) {
                    file3 = file10;
                }
                File file11 = new File(strReplace4.replace("-1", ""));
                if (file11.exists()) {
                    file3 = file11;
                }
                String strReplace5 = f4943.replace("zamenitetodelo", strArr[0]).replace("/data/", "/sd-ext/data/");
                File file12 = new File(strReplace5);
                if (!file12.exists()) {
                    file12 = new File(strReplace5.replace("-1", "-2"));
                }
                if (!file12.exists()) {
                    file12 = new File(strReplace5.replace("-1", ""));
                }
                if (file12.exists()) {
                    file3 = file12;
                }
                String strReplace6 = strReplace5.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
                File file13 = new File(strReplace6);
                if (file13.exists()) {
                    file3 = file13;
                }
                File file14 = new File(strReplace6.replace("-1", "-2"));
                if (file14.exists()) {
                    file3 = file14;
                }
                File file15 = new File(strReplace6.replace("-1", ""));
                if (file15.exists()) {
                    file3 = file15;
                }
                String strReplace7 = f4942.replace("zamenitetodelo", strArr[0]).replace("/cache/", "/sd-ext/data/cache/");
                File file16 = new File(strReplace7);
                if (!file16.exists()) {
                    file16 = new File(strReplace7.replace("-1", "-2"));
                }
                if (!file16.exists()) {
                    file16 = new File(strReplace7.replace("-1", ""));
                }
                if (file16.exists()) {
                    file3 = file16;
                }
                String strReplace8 = strReplace7.replace("data@app", "mnt@asec").replace(".apk@classes.dex", "@pkg.apk@classes.dex");
                File file17 = new File(strReplace8);
                if (file17.exists()) {
                    file3 = file17;
                }
                File file18 = new File(strReplace8.replace("-1", "-2"));
                if (file18.exists()) {
                    file3 = file18;
                }
                File file19 = new File(strReplace8.replace("-1", ""));
                if (file19.exists()) {
                    file3 = file19;
                }
                if (f4945) {
                    String strReplace9 = f4943.replace("zamenitetodelo-1.apk", new File(f4944).getName()).replace("data@app", "system@app");
                    File file20 = new File(strReplace9);
                    if (file20.exists()) {
                        file3 = file20;
                    }
                    File file21 = new File(strReplace9.replace("/data/dalvik-cache/", "/sd-ext/data/dalvik-cache/"));
                    if (file21.exists()) {
                        file3 = file21;
                    }
                    File file22 = new File(strReplace9.replace("/data/dalvik-cache/", "/sd-ext/data/cache/dalvik-cache/"));
                    if (file22.exists()) {
                        file3 = file22;
                    }
                    File file23 = new File(strReplace9.replace("/data/dalvik-cache/", "/cache/dalvik-cache/"));
                    if (file23.exists()) {
                        file3 = file23;
                    }
                    File file24 = new File(strReplace9.replace("/data/dalvik-cache/", "/data/dalvik-cache/arm/"));
                    if (file24.exists()) {
                        file3 = file24;
                    }
                }
                if (!file3.exists()) {
                    throw new FileNotFoundException();
                }
                String strM7092 = C2604.m7092(strArr[1], f4948);
                File file25 = new File(strM7092);
                if (file25.exists()) {
                    file25.delete();
                }
                File file26 = new File(strM7092.replace("-2", "-1"));
                if (file26.exists()) {
                    file26.delete();
                }
                File file27 = new File(strM7092.replace("-1", "-2"));
                if (file27.exists()) {
                    file27.delete();
                }
                File file28 = new File(strM7092.replace("-2", ""));
                if (file28.exists()) {
                    file28.delete();
                }
                File file29 = new File(strM7092.replace("-1", ""));
                if (file29.exists()) {
                    file29.delete();
                }
                File file30 = new File(strM7092);
                C2604.m6986(file3, file30);
                if (file30.exists()) {
                    System.out.println("Changes Fix to: " + file30);
                    if (f4945) {
                        C2604.m7243("chmod", "644" + file30.getAbsolutePath());
                        C2604.m7243("chown", "0.0", file30.getAbsolutePath());
                        C2604.m7243("chown", "0:0", file30.getAbsolutePath());
                    } else {
                        C2604.m7243("chmod", "644" + file30.getAbsolutePath());
                        C2604.m7243("chown", "1000." + f4948, file30.getAbsolutePath());
                        C2604.m7243("chown", "1000:" + f4948, file30.getAbsolutePath());
                    }
                }
                System.out.println("Dalvik-cache fixing!");
            } catch (FileNotFoundException unused) {
                System.out.println("Error: Program files are not found!\n\nCheck the location dalvik-cache to solve problems!\n\nDefault: /data/dalvik-cache/*");
            } catch (Exception e) {
                System.out.println("Error: Exception e" + e.toString());
            }
        }
        C2604.m7016();
    }
}
