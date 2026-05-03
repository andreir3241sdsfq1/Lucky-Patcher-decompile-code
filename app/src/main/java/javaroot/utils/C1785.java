package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1785 {

    /* JADX INFO: renamed from: javaroot.utils.ﾞﾞ$ʻ, reason: contains not printable characters */
    class C1786 {
        C1786() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1786());
        try {
            if (new File(strArr[0] + "/test.tmp").exists()) {
                System.out.println("LuckyPatcher: Found test.tmp");
                new File(strArr[0] + "/test.tmp").delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C2604.m7016();
    }
}
