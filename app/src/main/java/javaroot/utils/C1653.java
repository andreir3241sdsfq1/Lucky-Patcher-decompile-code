package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1653 {

    /* JADX INFO: renamed from: javaroot.utils.ʻᐧ$ʻ, reason: contains not printable characters */
    class C1654 {
        C1654() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1654());
        File file = new File(strArr[0]);
        String str = strArr[1];
        if (str == null) {
            str = "";
        }
        try {
            File[] fileArrListFiles = file.getAbsoluteFile().listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    if (str.equals("rename") && file2.getName().toLowerCase().endsWith(".apk")) {
                        file2.renameTo(new File(file2.getAbsolutePath() + ".for_delete_after"));
                    }
                    if (str.equals("delete") && file2.getName().endsWith(".for_delete_after")) {
                        file2.delete();
                    }
                    if (str.equals("restore") && file2.getName().endsWith(".for_delete_after")) {
                        file2.renameTo(new File(file2.getAbsolutePath().replace(".for_delete_after", "")));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
