package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1763 {

    /* JADX INFO: renamed from: javaroot.utils.ᵔ$ʻ, reason: contains not printable characters */
    class C1764 {
        C1764() {
        }
    }

    public static void main(String[] strArr) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        C2604.m7291(new C1764());
        File file = new File("/sbin/.magisk/modules/");
        File file2 = new File("/data/adb/modules/");
        if (!file.exists() || (fileArrListFiles2 = file.listFiles()) == null || fileArrListFiles2.length <= 0) {
            if (!file2.exists() || (fileArrListFiles = file2.listFiles()) == null || fileArrListFiles.length <= 0) {
                C3069.m8102("Magisk modules not found");
                C2604.m7016();
            }
        }
    }
}
