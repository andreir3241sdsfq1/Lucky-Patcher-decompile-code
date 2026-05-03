package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1738 {

    /* JADX INFO: renamed from: javaroot.utils.ˑ$ʻ, reason: contains not printable characters */
    class C1739 {
        C1739() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1739());
        try {
            File fileM7071 = C2604.m7071(strArr[0]);
            if (fileM7071.exists() && new File(C2604.m7335(fileM7071.getAbsolutePath(), "art")).exists()) {
                System.out.println("art file found");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
