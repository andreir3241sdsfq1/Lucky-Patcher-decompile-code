package p038;

import com.android.apksig.apk.ApkUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.util.InternalZipConstants;
import p031.C2521;
import p031.C2522;
import p031.C2528;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: ʼˏ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2691 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public File f7262;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public File f7263;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public File[] f7258 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public File f7259 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public File[] f7260 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public File[] f7261 = null;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f7264 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f7265 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f7266 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f7267 = false;

    public C2691(File file, File file2) {
        this.f7262 = file;
        this.f7263 = file2;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m7379(String str, File file) {
        File file2 = new File(file.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + str);
        if (file2.isFile()) {
            file2.delete();
        }
        if (file2.exists()) {
            return;
        }
        file2.mkdirs();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7380(File file, File file2) throws Throwable {
        if (!this.f7266) {
            C2604.m6986(this.f7262, file2);
            return;
        }
        C3069.m8102("Try repack apk file:" + this.f7262.getAbsolutePath());
        C3069.m8102("dest file:" + file2.getAbsolutePath());
        try {
            C2522 c2522 = new C2522(this.f7262);
            C2528 c2528 = new C2528(file2);
            Enumeration<C2521> enumerationM6714 = c2522.m6714();
            while (enumerationM6714.hasMoreElements()) {
                c2528.m6736(enumerationM6714.nextElement(), c2522);
            }
            c2528.close();
        } catch (Throwable th) {
            th.printStackTrace();
            if (file2.exists()) {
                file2.delete();
            }
            this.f7267 = true;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m7381(File file, boolean z, boolean z2, boolean z3, boolean z4) {
        Iterator<FileHeader> it;
        C3069.m8102("alternative unpack for:" + file.getAbsolutePath());
        this.f7266 = true;
        if (z2 || z || z3 || z4) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            try {
                ZipFile zipFile = new ZipFile(file);
                Iterator<FileHeader> it2 = zipFile.getFileHeaders().iterator();
                while (it2.hasNext()) {
                    FileHeader next = it2.next();
                    String fileName = next.getFileName();
                    if (z3) {
                        if (next.isDirectory()) {
                            m7379(fileName, this.f7263);
                        } else if ((fileName.endsWith(".xml") && !fileName.toLowerCase().equals("androidmanifest.xml")) || fileName.toLowerCase().endsWith("resources.arsc")) {
                            String[] strArrSplit = fileName.split("\\/+");
                            it = it2;
                            String str = "";
                            for (int i = 0; i < strArrSplit.length - 1; i++) {
                                if (!strArrSplit[i].equals("")) {
                                    str = str + InternalZipConstants.ZIP_FILE_SEPARATOR + strArrSplit[i];
                                }
                            }
                            m7379(str, this.f7263);
                            zipFile.extractFile(next, this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR);
                            arrayList2.add(new File(this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName));
                            StringBuilder sb = new StringBuilder();
                            sb.append("unpack ");
                            sb.append(fileName);
                            C3069.m8102(sb.toString());
                        }
                        it = it2;
                    } else {
                        it = it2;
                    }
                    if (z4) {
                        if (next.isDirectory()) {
                            m7379(fileName, this.f7263);
                        } else if (fileName.endsWith(".so")) {
                            String[] strArrSplit2 = fileName.split("\\/+");
                            String str2 = "";
                            for (int i2 = 0; i2 < strArrSplit2.length - 1; i2++) {
                                if (!strArrSplit2[i2].equals("")) {
                                    str2 = str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + strArrSplit2[i2];
                                }
                            }
                            m7379(str2, this.f7263);
                            zipFile.extractFile(next, this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR);
                            arrayList3.add(new File(this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName));
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("unpack ");
                            sb2.append(fileName);
                            C3069.m8102(sb2.toString());
                        }
                    }
                    if (z && fileName.toLowerCase().startsWith("classes") && fileName.endsWith(".dex") && !fileName.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                        zipFile.extractFile(next, this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        arrayList.add(new File(this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName));
                        this.f7265 = true;
                        C3069.m8102("unpack " + fileName);
                        if (C3069.f9309.booleanValue()) {
                            if (C3069.f9268) {
                                C2604.m7233("chmod", "777", this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                            }
                        } else if (C3069.f9268) {
                            C2604.m7242("chmod 777 " + this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                        }
                    }
                    if (z2 && fileName.equals(ApkUtils.ANDROID_MANIFEST_ZIP_ENTRY_NAME)) {
                        zipFile.extractFile(next, this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        if (C3069.f9309.booleanValue()) {
                            if (C3069.f9268) {
                                C2604.m7233("chmod", "777", this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                            }
                        } else if (C3069.f9268) {
                            C2604.m7242("chmod 777 " + this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                        }
                        this.f7259 = new File(this.f7263.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + fileName);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("unpack ");
                        sb3.append(fileName);
                        C3069.m8102(sb3.toString());
                    }
                    it2 = it;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                if (th.toString().contains("No space left on device") || th.toString().contains("ENOSPC")) {
                    this.f7264 = true;
                }
            }
            if (arrayList3.size() > 0) {
                this.f7261 = (File[]) arrayList3.toArray(new File[arrayList3.size()]);
            }
            if (arrayList2.size() > 0) {
                this.f7260 = (File[]) arrayList2.toArray(new File[arrayList2.size()]);
            }
            if (arrayList.size() > 0) {
                this.f7258 = (File[]) arrayList.toArray(new File[arrayList.size()]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04c4  */
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7382(p038.C2692 r22, boolean r23, boolean r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 1371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.C2691.m7382(ʼˏ.ʼ, boolean, boolean, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public String m7383(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f7262);
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    fileInputStream.close();
                    break;
                }
                if (nextEntry.isDirectory()) {
                    m7379(nextEntry.getName(), this.f7263);
                } else {
                    if (str.startsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                        str = str.replaceFirst(InternalZipConstants.ZIP_FILE_SEPARATOR, "");
                    }
                    if (nextEntry.getName().equals(str)) {
                        String[] strArrSplit = nextEntry.getName().split("\\/+");
                        String str2 = "";
                        for (int i = 0; i < strArrSplit.length - 1; i++) {
                            if (!strArrSplit[i].equals("")) {
                                str2 = str2 + InternalZipConstants.ZIP_FILE_SEPARATOR + strArrSplit[i];
                            }
                        }
                        m7379(str2, this.f7263);
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR + nextEntry.getName());
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = zipInputStream.read(bArr);
                            if (i2 == -1) {
                                C3069.m8102("unpack " + nextEntry.getName());
                                zipInputStream.closeEntry();
                                fileOutputStream.close();
                                zipInputStream.close();
                                fileInputStream.close();
                                return this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR + nextEntry.getName();
                            }
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C2604.m7252("Decompressunzip " + th);
            try {
                ZipFile zipFile = new ZipFile(this.f7262);
                List<FileHeader> fileHeaders = zipFile.getFileHeaders();
                for (int i3 = 0; i3 < fileHeaders.size(); i3++) {
                    FileHeader fileHeader = fileHeaders.get(i3);
                    if (fileHeader.getFileName().equals(str)) {
                        C2604.m7252(fileHeader.getFileName());
                        zipFile.extractFile(fileHeader.getFileName(), this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR);
                        return this.f7263 + InternalZipConstants.ZIP_FILE_SEPARATOR + fileHeader.getFileName();
                    }
                }
            } catch (ZipException e) {
                e.printStackTrace();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return "";
    }
}
