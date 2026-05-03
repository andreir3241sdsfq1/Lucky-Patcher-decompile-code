package javaroot.utils;

import com.android.apksig.apk.ApkUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ⁱⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1773 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f5875 = "/sdcard/";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f5876 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean f5877 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f5878 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String f5879 = "/data/app/";

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static String f5880 = "/sdcard/";

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String f5881 = "";

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static PrintStream f5882;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String f5883;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static ArrayList<File> f5884 = new ArrayList<>();

    /* JADX INFO: renamed from: javaroot.utils.ⁱⁱ$ʻ, reason: contains not printable characters */
    class C1774 {
        C1774() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1773.main(java.lang.String[]):void");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5504() {
        try {
            File file = new File(f5875 + "/AndroidManifest.xml");
            if (file.exists()) {
                file.delete();
            }
            ArrayList<File> arrayList = f5884;
            if (arrayList != null && arrayList.size() > 0) {
                for (File file2 : f5884) {
                    if (file2.exists()) {
                        file2.delete();
                    }
                }
            }
            File file3 = new File(f5875 + "/classes.dex");
            if (file3.exists()) {
                file3.delete();
            }
            File file4 = new File(f5875 + "/classes.dex.apk");
            if (file4.exists()) {
                file4.delete();
            }
        } catch (Exception e) {
            C2604.m7252("" + e.toString());
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m5505() {
        try {
            File file = new File(f5880 + "/Modified/classes.dex.apk");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            C2604.m7252("" + e.toString());
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m5506(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                if (name.toLowerCase().startsWith("classes") && name.endsWith(".dex") && !name.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    FileOutputStream fileOutputStream = new FileOutputStream(f5880 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                    byte[] bArr = new byte[InternalZipConstants.UFT8_NAMES_FLAG];
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    zipInputStream.closeEntry();
                    fileOutputStream.close();
                    f5884.add(new File(f5880 + InternalZipConstants.ZIP_FILE_SEPARATOR + name));
                    C2604.m7233("chmod", "777", f5880 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                }
                if (name.equals(ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME)) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(f5880 + "/AndroidManifest.xml");
                    byte[] bArr2 = new byte[InternalZipConstants.UFT8_NAMES_FLAG];
                    while (true) {
                        int i2 = zipInputStream.read(bArr2);
                        if (i2 == -1) {
                            break;
                        } else {
                            fileOutputStream2.write(bArr2, 0, i2);
                        }
                    }
                    zipInputStream.closeEntry();
                    fileOutputStream2.close();
                    C2604.m7233("chmod", "777", f5880 + "/AndroidManifest.xml");
                }
            }
            zipInputStream.close();
            fileInputStream.close();
        } catch (Exception e) {
            try {
                ZipFile zipFile = new ZipFile(file);
                zipFile.extractFile("classes.dex", f5880);
                f5884.add(new File(f5880 + "/classes.dex"));
                C2604.m7233("chmod", "777", f5880 + "/classes.dex");
                zipFile.extractFile(ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME, f5880);
                C2604.m7233("chmod", "777", f5880 + "/AndroidManifest.xml");
            } catch (ZipException e2) {
                C2604.m7252("Error classes.dex decompress! " + e2);
                C2604.m7252("Exception e1" + e.toString());
            } catch (Exception e3) {
                C2604.m7252("Error classes.dex decompress! " + e3);
                C2604.m7252("Exception e1" + e.toString());
            }
            C2604.m7252("Exception e" + e.toString());
        }
    }
}
