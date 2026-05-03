package javaroot.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʼʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1680 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4965 = "/data/app/";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4966 = "/data/data/";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean f4967 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f4968 = false;

    /* JADX INFO: renamed from: javaroot.utils.ʼʿ$ʻ, reason: contains not printable characters */
    class C1681 {
        C1681() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0232 A[Catch: Exception -> 0x0033, TryCatch #2 {Exception -> 0x0033, blocks: (B:3:0x0014, B:5:0x0030, B:8:0x0036, B:10:0x0068, B:11:0x007b, B:13:0x0093, B:15:0x00a9, B:16:0x00ad, B:18:0x00b3, B:20:0x00d5, B:22:0x00da, B:27:0x0122, B:44:0x01e1, B:46:0x01ed, B:48:0x0209, B:50:0x023d, B:53:0x024b, B:55:0x0277, B:57:0x0284, B:59:0x0292, B:61:0x02a0, B:63:0x02ae, B:65:0x02bc, B:66:0x02c4, B:68:0x02cd, B:69:0x031b, B:71:0x0339, B:73:0x0347, B:75:0x0355, B:77:0x0363, B:79:0x0371, B:80:0x0377, B:82:0x0389, B:49:0x0232, B:43:0x01c4, B:26:0x010b, B:23:0x00e8, B:28:0x0129, B:30:0x0131, B:32:0x015e, B:34:0x0173, B:37:0x0196, B:39:0x01b5, B:41:0x01c0, B:38:0x01b0), top: B:91:0x0014, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1680.main(java.lang.String[]):void");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static ArrayList<String> m5473(File file) throws Throwable {
        FileInputStream fileInputStream;
        ArrayList<String> arrayList = new ArrayList<>();
        ZipInputStream zipInputStream = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    ZipInputStream zipInputStream2 = new ZipInputStream(fileInputStream);
                    while (true) {
                        try {
                            ZipEntry nextEntry = zipInputStream2.getNextEntry();
                            if (nextEntry == null) {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            } else if (nextEntry.getName().startsWith("lib/")) {
                                String str = nextEntry.getName().split(InternalZipConstants.ZIP_FILE_SEPARATOR)[r3.length - 1];
                                if (!arrayList.contains(str) && !str.equals("") && !C2604.m7178(str)) {
                                    arrayList.add(str);
                                }
                            }
                        } catch (IOException unused2) {
                            zipInputStream = zipInputStream2;
                            try {
                                for (FileHeader fileHeader : new ZipFile(file).getFileHeaders()) {
                                    if (fileHeader.getFileName().endsWith(".so")) {
                                        System.out.println(fileHeader.getFileName());
                                        String str2 = fileHeader.getFileName().split(InternalZipConstants.ZIP_FILE_SEPARATOR)[r5.length - 1];
                                        if (!arrayList.contains(str2) && !str2.equals("") && !C2604.m7178(str2)) {
                                            arrayList.add(str2);
                                        }
                                    }
                                }
                            } catch (ZipException e) {
                                e.printStackTrace();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            if (zipInputStream != null) {
                                try {
                                    zipInputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (fileInputStream != null) {
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            zipInputStream = zipInputStream2;
                            if (zipInputStream != null) {
                                try {
                                    zipInputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused5) {
                                }
                            }
                            throw th;
                        }
                    }
                    zipInputStream2.close();
                } catch (IOException unused6) {
                }
            } catch (IOException unused7) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused8) {
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
