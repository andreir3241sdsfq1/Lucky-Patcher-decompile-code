package javaroot.utils;

import java.io.File;
import java.io.IOException;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1749 {
    public static void main(String[] strArr) {
        float fM7362;
        C2604.m7291(null);
        try {
            fM7362 = new C2604("calculSize").m7362(new File(strArr[0]), true);
        } catch (IOException e) {
            e.printStackTrace();
            fM7362 = 0.0f;
        }
        System.out.println(String.format("%.3f", Float.valueOf(fM7362)));
        C2604.m7016();
    }
}
