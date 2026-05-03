package javaroot.utils;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʻˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1631 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4931 = "/data/app/";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f4932 = "/data/data/";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static String f4933 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static String f4934 = "";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String f4935 = "";

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String f4936 = "";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String f4937 = "";

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static boolean f4938 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static ArrayList<File> f4939 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static ArrayList<File> f4940 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static boolean f4941 = false;

    /* JADX INFO: renamed from: javaroot.utils.ʻˆ$ʻ, reason: contains not printable characters */
    class C1632 {
        C1632() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0476 A[Catch: Exception -> 0x0114, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x048b A[Catch: Exception -> 0x0114, TRY_ENTER, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x061c A[Catch: Exception -> 0x0114, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0694 A[Catch: Exception -> 0x0114, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06e6 A[Catch: Exception -> 0x0114, TRY_LEAVE, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0336 A[Catch: Exception -> 0x0114, TryCatch #7 {Exception -> 0x0114, blocks: (B:10:0x002f, B:45:0x0108, B:47:0x010c, B:51:0x011e, B:53:0x012b, B:54:0x0135, B:74:0x01bf, B:76:0x01e5, B:77:0x01fc, B:80:0x0232, B:81:0x0236, B:83:0x023c, B:85:0x025c, B:86:0x0266, B:88:0x02ea, B:89:0x0317, B:90:0x0324, B:91:0x0330, B:93:0x0336, B:95:0x035d, B:96:0x0371, B:119:0x0458, B:109:0x03f3, B:111:0x0409, B:112:0x0415, B:114:0x041b, B:115:0x0425, B:116:0x0429, B:118:0x042f, B:120:0x0462, B:121:0x0472, B:123:0x0476, B:124:0x0479, B:125:0x047f, B:128:0x048b, B:130:0x0495, B:133:0x049d, B:135:0x04a5, B:139:0x04ce, B:142:0x053c, B:143:0x0580, B:145:0x0588, B:166:0x05d6, B:167:0x05da, B:169:0x05f0, B:170:0x05f3, B:172:0x060e, B:173:0x0616, B:175:0x061c, B:177:0x0628, B:179:0x062e, B:194:0x0671, B:195:0x0675, B:196:0x068a, B:198:0x0694, B:200:0x0698, B:201:0x06a7, B:203:0x06ad, B:210:0x06cb, B:212:0x06d1, B:214:0x06d7, B:216:0x06dd, B:209:0x06c8, B:217:0x06e6, B:73:0x01bc, B:50:0x0118, B:44:0x0105, B:36:0x00f4, B:28:0x00a9, B:20:0x005e, B:38:0x00f8, B:40:0x0100, B:180:0x0632, B:182:0x063c, B:184:0x0646, B:185:0x065c, B:192:0x066d, B:191:0x066a, B:21:0x0061, B:22:0x0082, B:24:0x0088, B:57:0x0173, B:59:0x017d, B:61:0x0181, B:63:0x0189, B:65:0x019b, B:67:0x01a9, B:11:0x0043, B:13:0x004b, B:16:0x0051, B:18:0x005b, B:29:0x00ac, B:30:0x00cd, B:32:0x00d3, B:97:0x037d, B:99:0x039c, B:102:0x03bd, B:104:0x03d1, B:105:0x03d4, B:107:0x03dd, B:108:0x03eb, B:205:0x06b7), top: B:236:0x002f, inners: #1, #2, #6, #8, #9, #10, #11, #13 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1631.main(java.lang.String[]):void");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5465(File file, ArrayList<File> arrayList, ArrayList<File> arrayList2) {
        if (file.exists()) {
            file.delete();
        }
        for (File file2 : arrayList2) {
            if (file2.exists()) {
                file2.delete();
            }
        }
        for (File file3 : arrayList) {
            if (file3.exists()) {
                file3.delete();
            }
        }
        if (C3069.f9284 > 21) {
            File fileM7063 = C2604.m7063(file);
            try {
                if (fileM7063.getAbsolutePath().endsWith("/priv_app") || fileM7063.getAbsolutePath().endsWith("/app")) {
                    return;
                }
                new C2604("").m7345(fileM7063);
                fileM7063.delete();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m5466(File file) {
        C2604.m7243("chmod", "0644", file.getAbsolutePath());
        C2604.m7243("chown", "0.0", file.getAbsolutePath());
        C2604.m7243("chown", "0:0", file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static ArrayList<String> m5467(File file, String str, int i) {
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
        } else if (i >= 21) {
            File fileM70632 = C2604.m7063(new File(str));
            if (fileM70632.exists()) {
                File[] fileArrListFiles2 = fileM70632.listFiles();
                int length = fileArrListFiles2.length;
                int i2 = 0;
                while (i2 < length) {
                    File file2 = fileArrListFiles2[i2];
                    System.out.println("LuckyPatcher: file found in data dir - " + file2);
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
                                        File[] fileArr = fileArrListFiles2;
                                        File file4 = fileM70632;
                                        f4936 = C2604.m7063(file3).getAbsolutePath().replace(fileM70632.getAbsolutePath(), "");
                                        f4935 = f4937 + "/system/priv-app/" + f4934 + f4936 + InternalZipConstants.ZIP_FILE_SEPARATOR;
                                        PrintStream printStream = System.out;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("libdir");
                                        sb.append(f4935);
                                        printStream.println(sb.toString());
                                        new File(f4935).mkdirs();
                                        printStream.println("LuckyPatcher: found lib - " + file3.getAbsolutePath());
                                        i4++;
                                        fileArrListFiles2 = fileArr;
                                        fileM70632 = file4;
                                    }
                                }
                                i3++;
                                fileArrListFiles2 = fileArrListFiles2;
                                fileM70632 = fileM70632;
                            }
                        }
                    }
                    i2++;
                    fileArrListFiles2 = fileArrListFiles2;
                    fileM70632 = fileM70632;
                }
            }
        } else if (file.exists()) {
            for (String str4 : file.list()) {
                System.out.println("LuckyPatcher: file found in data dir - " + file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4);
                if (new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).isDirectory()) {
                    if ((file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).equals(file + "/lib")) {
                        for (String str5 : new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).list()) {
                            if (new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5).isFile() && !C2604.m7178(str5)) {
                                arrayList.add(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5);
                                System.out.println("LuckyPatcher: found lib - " + file + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + InternalZipConstants.ZIP_FILE_SEPARATOR + str5);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m5468(File file, String str, int i) {
        if (i >= 21) {
            File fileM7063 = C2604.m7063(new File(str));
            if (C2604.m7063(new File(str)).exists()) {
                for (File file2 : fileM7063.listFiles()) {
                    System.out.println("LuckyPatcher: file found in data dir - " + fileM7063 + InternalZipConstants.ZIP_FILE_SEPARATOR + file2);
                    if (file2.isDirectory() && file2.getAbsolutePath().endsWith("/lib")) {
                        try {
                            new C2604("").m7345(file2);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (str.startsWith("/mnt/") || !file.exists()) {
            return;
        }
        for (String str2 : file.list()) {
            System.out.println("LuckyPatcher: file found in data dir - " + file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2);
            if (new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).isDirectory()) {
                if ((file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).equals(file + "/lib")) {
                    String[] list = new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).list();
                    if (list != null && list.length > 0) {
                        for (String str3 : list) {
                            if (new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3).isFile()) {
                                new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3).delete();
                                System.out.println("LuckyPatcher: remove lib - " + file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + str3);
                            }
                        }
                    }
                    new File(file + InternalZipConstants.ZIP_FILE_SEPARATOR + str2).delete();
                }
            }
        }
    }
}
