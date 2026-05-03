package javaroot.utils;

import com.android.apksig.apk.ApkUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1643 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4949 = "";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static ArrayList<File> f4950 = new ArrayList<>();

    /* JADX INFO: renamed from: javaroot.utils.ʻˏ$ʻ, reason: contains not printable characters */
    class C1644 {
        C1644() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file;
        File file2;
        C2604.m7291(new C1644());
        String str = strArr[0];
        f4949 = strArr[1];
        String str2 = strArr[2];
        String str3 = strArr[3];
        File file3 = null;
        if (str3 == null || !str3.contains("recovery")) {
            m5469(new File(f4949 + "/p_gp.apk"));
            String strM7092 = C2604.m7092(str, str2);
            File fileM7069 = C2604.m7069(str);
            File file4 = fileM7069 != null ? new File(C2604.m7335(fileM7069.getAbsolutePath(), "vdex")) : null;
            File file5 = strM7092 != null ? new File(C2604.m7335(strM7092, "vdex")) : null;
            if (fileM7069 != null) {
                file = new File(fileM7069.getAbsolutePath() + "_lpbackup");
            } else {
                file = null;
            }
            if (file4 != null) {
                file3 = new File(file4.getAbsolutePath() + "_lpbackup");
            }
            if (file != null && file.exists()) {
                file.delete();
            }
            if (file3 != null && file3.exists()) {
                file3.delete();
            }
            File file6 = new File(strM7092 + "_lpbackup");
            if (file6.exists()) {
                file6.delete();
            }
            File file7 = new File(file5.getAbsolutePath() + "_lpbackup");
            if (file7.exists()) {
                file7.delete();
            }
            if (fileM7069 != null && fileM7069.exists()) {
                fileM7069.renameTo(new File(file.getAbsolutePath()));
                C2604.m7006(f4949, file.getAbsolutePath(), fileM7069.getAbsolutePath(), false, false);
                if (file4 != null && file4.exists()) {
                    file4.renameTo(new File(file4.getAbsolutePath() + "_lpbackup"));
                    C2604.m7006(f4949, file3.getAbsolutePath(), file4.getAbsolutePath(), false, false);
                }
                C2604.m7243("chmod", "777", fileM7069.getAbsolutePath());
                C2604.m7243("chown", "0:0", fileM7069.getAbsolutePath());
                C2604.m7243("chown", "0.0", fileM7069.getAbsolutePath());
                C2604.m7243("chmod", "777", file4.getAbsolutePath());
                C2604.m7243("chown", "0:0", file4.getAbsolutePath());
                C2604.m7243("chown", "0.0", file4.getAbsolutePath());
            }
            C2604.m7226(strM7092, InternalZipConstants.WRITE_MODE);
            if (new File(strM7092).exists()) {
                new File(strM7092).renameTo(new File(strM7092 + "_lpbackup"));
            }
            if (file5.exists()) {
                file5.renameTo(new File(file5.getAbsolutePath() + "_lpbackup"));
            }
            C2604.m7005(f4949, f4950, str, str2, strM7092, false, new File(strM7092 + "_lpbackup"));
        } else {
            try {
                String strM70922 = C2604.m7092(str, str2);
                C2604.m7226(strM70922, InternalZipConstants.WRITE_MODE);
                File fileM70692 = C2604.m7069(str);
                File file8 = fileM70692 != null ? new File(C2604.m7335(fileM70692.getAbsolutePath(), "vdex")) : null;
                File file9 = strM70922 != null ? new File(C2604.m7335(strM70922, "vdex")) : null;
                if (fileM70692 != null) {
                    file2 = new File(fileM70692.getAbsolutePath() + "_lpbackup");
                } else {
                    file2 = null;
                }
                if (file2 != null) {
                    file3 = new File(file8.getAbsolutePath() + "_lpbackup");
                }
                if (file2 != null && file2.exists()) {
                    if (C2604.m7218(0, ItemType.CLASS_DATA_ITEM, file2).contains("/data/tmp/11111")) {
                        file2.delete();
                        file3.delete();
                    } else if (file8 == null && !file8.exists() && file2.length() < 1048576) {
                        file2.delete();
                    }
                }
                if (file2 == null || !file2.exists()) {
                    try {
                        C2604.m7004(f4949, str, str2, C2604.m7092(str, str2), false);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    new File(strM70922).delete();
                    file2.renameTo(fileM70692);
                    if (file3 != null && file3.exists()) {
                        file3.renameTo(file8);
                    }
                }
                if (new File(strM70922 + "_lpbackup").exists()) {
                    if (C2604.m7218(0, ItemType.CLASS_DATA_ITEM, new File(strM70922 + "_lpbackup")).contains("/data/tmp/11111")) {
                        new File(strM70922 + "_lpbackup").delete();
                        new File(file9.getAbsolutePath() + "_lpbackup").delete();
                    } else {
                        new File(strM70922 + "_lpbackup").renameTo(new File(strM70922));
                        if (file9 != null) {
                            if (new File(file9.getAbsolutePath() + "_lpbackup").exists()) {
                                new File(file9.getAbsolutePath() + "_lpbackup").renameTo(file9);
                            }
                        }
                    }
                }
                if (file2 != null && file2.exists()) {
                    file2.delete();
                }
                if (file3 != null && file3.exists()) {
                    file3.delete();
                }
                File file10 = new File(strM70922 + "_lpbackup");
                if (file10.exists()) {
                    file10.delete();
                }
                File file11 = new File(file9.getAbsolutePath() + "_lpbackup");
                if (file11.exists()) {
                    file11.delete();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        C2604.m7016();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5469(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                if (name.startsWith("classes") && name.endsWith(".dex") && !name.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    FileOutputStream fileOutputStream = new FileOutputStream(f4949 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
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
                    f4950.add(new File(f4949 + InternalZipConstants.ZIP_FILE_SEPARATOR + name));
                    C2604.m7233("chmod", "777", f4949 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
                }
                if (name.equals(ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME)) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(f4949 + "/AndroidManifest.xml");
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
                    C2604.m7233("chmod", "777", f4949 + "/AndroidManifest.xml");
                }
            }
            zipInputStream.close();
            fileInputStream.close();
        } catch (Exception e) {
            try {
                ZipFile zipFile = new ZipFile(file);
                zipFile.extractFile("classes.dex", f4949);
                f4950.add(new File(f4949 + "/classes.dex"));
                C2604.m7233("chmod", "777", f4949 + "/classes.dex");
                zipFile.extractFile(ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME, f4949);
                C2604.m7233("chmod", "777", f4949 + "/AndroidManifest.xml");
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
