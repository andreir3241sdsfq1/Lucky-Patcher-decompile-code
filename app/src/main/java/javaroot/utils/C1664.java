package javaroot.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1664 {

    /* JADX INFO: renamed from: javaroot.utils.ʻﹳ$ʻ, reason: contains not printable characters */
    class C1665 {
        C1665() {
        }
    }

    public static void main(String[] strArr) {
        FileInputStream fileInputStream;
        ZipInputStream zipInputStream;
        C2604.m7291(new C1665());
        File file = new File(strArr[0]);
        String str = strArr[1];
        PrintStream printStream = System.out;
        printStream.println(file);
        printStream.println(str);
        try {
            fileInputStream = new FileInputStream(file);
            zipInputStream = new ZipInputStream(fileInputStream);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                break;
            }
            new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + nextEntry.getName()).setLastModified(nextEntry.getTime());
            C2604.m7016();
        }
        zipInputStream.close();
        fileInputStream.close();
        C2604.m7016();
    }
}
