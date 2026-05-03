package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1666 {

    /* JADX INFO: renamed from: javaroot.utils.ʻﹶ$ʻ, reason: contains not printable characters */
    class C1667 {
        C1667() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1667());
        try {
            C2604.m7294(new File(strArr[0]), new File(strArr[1]));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7016();
    }
}
