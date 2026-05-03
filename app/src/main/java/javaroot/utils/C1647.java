package javaroot.utils;

import java.io.File;
import java.io.IOException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1647 {

    /* JADX INFO: renamed from: javaroot.utils.ʻי$ʻ, reason: contains not printable characters */
    class C1648 {
        C1648() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1648());
        String strM7097 = C2604.m7097();
        if (!strM7097.equals("") && new File(strM7097).exists()) {
            try {
                new C2604().m7345(new File(strM7097));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        C2604.m7016();
    }
}
