package javaroot.utils;

import java.io.File;
import java.io.IOException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1756 {

    /* JADX INFO: renamed from: javaroot.utils.ᴵ$ʻ, reason: contains not printable characters */
    class C1757 {
        C1757() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1757());
        String str = strArr[0];
        if (C2604.m6976(str != null ? Long.valueOf(str).longValue() : 0L)) {
            String strM7097 = C2604.m7097();
            if (!strM7097.equals("") && new File(strM7097).exists()) {
                try {
                    new C2604().m7345(new File(strM7097));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        C2604.m7016();
    }
}
