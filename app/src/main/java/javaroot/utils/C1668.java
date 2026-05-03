package javaroot.utils;

import java.io.File;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1668 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4963 = "";

    /* JADX INFO: renamed from: javaroot.utils.ʻﾞ$ʻ, reason: contains not printable characters */
    class C1669 {
        C1669() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1669());
        f4963 = strArr[0];
        ArrayList<File> arrayListM7139 = C2604.m7139();
        arrayListM7139.add(new File("/data/data/"));
        for (File file : arrayListM7139) {
            String[] strArr2 = {"/Android/data/", "/Android/media/", "/Android/obb/"};
            for (int i = 0; i < 3; i++) {
                File file2 = file.getAbsolutePath().equals("/data/data") ? new File(file.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + f4963) : new File(file.getAbsolutePath() + strArr2[i] + f4963);
                File file3 = new File(file2.getAbsolutePath() + "_backup");
                if (file2.exists()) {
                    file2.renameTo(file3);
                }
            }
        }
        C2604.m7016();
    }
}
