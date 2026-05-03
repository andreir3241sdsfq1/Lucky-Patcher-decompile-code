package javaroot.utils;

import java.io.File;
import java.io.IOException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1649 {

    /* JADX INFO: renamed from: javaroot.utils.ʻـ$ʻ, reason: contains not printable characters */
    class C1650 {
        C1650() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1650());
        String strM7101 = C2604.m7101();
        if (!strM7101.equals("") && new File(strM7101).exists()) {
            try {
                new C2604().m7345(new File(strM7101));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        String strM7100 = C2604.m7100();
        if (!strM7100.equals("") && new File(strM7100).exists()) {
            try {
                new C2604().m7345(new File(strM7100));
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        C2604.m7016();
    }
}
