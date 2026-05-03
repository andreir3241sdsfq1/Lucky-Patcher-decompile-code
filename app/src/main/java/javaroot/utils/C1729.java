package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ˋˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1729 {

    /* JADX INFO: renamed from: javaroot.utils.ˋˋ$ʻ, reason: contains not printable characters */
    class C1730 {
        C1730() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1730());
        File file = new File(strArr[0]);
        try {
            new C2604().m7345(file);
            C3069.m8102("delete dir:" + file.getAbsolutePath());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
