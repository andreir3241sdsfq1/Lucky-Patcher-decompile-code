package javaroot.utils;

import java.io.File;
import java.io.IOException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ᴵᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1758 {

    /* JADX INFO: renamed from: javaroot.utils.ᴵᴵ$ʻ, reason: contains not printable characters */
    class C1759 {
        C1759() {
        }
    }

    public static void main(String[] strArr) {
        File[] fileArrListFiles;
        C2604.m7291(new C1759());
        File file = new File("/data/app");
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    if (name.startsWith("vmdl") && name.endsWith(".tmp")) {
                        try {
                            new C2604("").m7345(file2);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        C2604.m7016();
    }
}
