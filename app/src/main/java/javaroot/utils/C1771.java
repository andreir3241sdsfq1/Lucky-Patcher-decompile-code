package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1771 {

    /* JADX INFO: renamed from: javaroot.utils.ⁱ$ʻ, reason: contains not printable characters */
    class C1772 {
        C1772() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1772());
        File file = new File(C2604.m7108(strArr[0], true));
        try {
            if (file.length() == 0) {
                file.delete();
            }
            if (!file.exists() || file.length() == 0) {
                System.out.println("ODEX FILE NOT FOUND!");
            } else {
                System.out.println("ODEX FILE FOUND!");
            }
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        C2604.m7016();
    }
}
