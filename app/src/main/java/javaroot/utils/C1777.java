package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ﹳﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1777 {

    /* JADX INFO: renamed from: javaroot.utils.ﹳﹳ$ʻ, reason: contains not printable characters */
    class C1778 {
        C1778() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1778());
        try {
            if ((strArr[0] != null ? new File(strArr[0]) : null).exists()) {
                System.out.println("file found!");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
