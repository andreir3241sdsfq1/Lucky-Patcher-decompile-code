package javaroot.utils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʼʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1672 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f4964 = "";

    /* JADX INFO: renamed from: javaroot.utils.ʼʻ$ʻ, reason: contains not printable characters */
    class C1673 {
        C1673() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1673());
        try {
            f4964 = strArr[0];
            ArrayList<File> arrayListM7139 = C2604.m7139();
            arrayListM7139.add(new File("/data/data/"));
            for (File file : arrayListM7139) {
                String[] strArr2 = {"/Android/data/", "/Android/media/", "/Android/obb/"};
                for (int i = 0; i < 3; i++) {
                    File file2 = file.getAbsolutePath().equals("/data/data") ? new File(file.getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + f4964) : new File(file.getAbsolutePath() + strArr2[i] + f4964);
                    File file3 = new File(file2.getAbsolutePath() + "_backup");
                    if (file3.exists()) {
                        if (file2.exists()) {
                            try {
                                C3069.m8102("delete dir:" + file2.getAbsolutePath());
                                new C2604().m7345(file2);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        C3069.m8102("restore data from path:" + file2.getAbsolutePath());
                        file3.renameTo(file2);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
