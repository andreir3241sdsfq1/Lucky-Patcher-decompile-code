package javaroot.utils;

import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1766 {

    /* JADX INFO: renamed from: javaroot.utils.ᵢ$ʻ, reason: contains not printable characters */
    class C1767 {
        C1767() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        C2604.m7291(new C1767());
        File file = new File(C2604.m7108(strArr[0], true));
        File file2 = new File(strArr[1] + InternalZipConstants.ZIP_FILE_SEPARATOR + strArr[2]);
        try {
            if (file.length() == 0) {
                file.delete();
            }
            if (file.exists() && file.length() != 0) {
                System.out.println("ODEX FILE FOUND!");
            } else if (file2.exists()) {
                try {
                    C2604.m6986(file2, file);
                } catch (Exception e) {
                    e.printStackTrace();
                    file.delete();
                }
                if (file2.length() != file.length()) {
                    file.delete();
                }
                if (file.length() == 0) {
                    file.delete();
                }
                if (file.exists() && file.length() != 0) {
                    System.out.println("ODEX FILE FOUND!");
                }
            } else {
                System.out.println("ODEX FILE NOT FOUND!");
            }
        } catch (Exception e2) {
            System.out.println("Exception e" + e2.toString());
        }
        C2604.m7016();
    }
}
