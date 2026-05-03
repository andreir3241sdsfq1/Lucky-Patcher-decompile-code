package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ʻˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1637 {

    /* JADX INFO: renamed from: javaroot.utils.ʻˊ$ʻ, reason: contains not printable characters */
    class C1638 {
        C1638() {
        }
    }

    public static void main(String[] strArr) {
        boolean zEquals;
        int iM7009;
        C2604.m7291(new C1638());
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        try {
            zEquals = strArr[3].equals("splitted");
        } catch (Throwable th) {
            th.printStackTrace();
            zEquals = false;
        }
        String str4 = C3069.f9235 + "/tmp";
        if (C2604.m7126(new File(str))) {
            iM7009 = C2604.m7009(str, str4, C2604.m7092(str, str2), str2, Boolean.valueOf(str3.equals("ART")), zEquals);
        } else {
            System.out.println("chelpus_return_10");
            iM7009 = 255;
        }
        if (iM7009 == 0) {
            System.out.println("chelpus_return_0");
        }
        if (iM7009 == 1) {
            System.out.println("chelpus_return_1");
        }
        if (iM7009 == 4) {
            System.out.println("chelpus_return_4");
        }
        C2604.m7016();
    }
}
