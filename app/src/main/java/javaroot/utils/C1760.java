package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1760 {

    /* JADX INFO: renamed from: javaroot.utils.ᵎ$ʻ, reason: contains not printable characters */
    class C1761 {
        C1761() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1761());
        String strM7101 = C2604.m7101();
        String strM7100 = C2604.m7100();
        if (!strM7101.equals("") && new File(strM7101).exists()) {
            C3069.m8102("magisk module found");
        }
        if (!strM7100.equals("") && new File(strM7100).exists()) {
            C3069.m8102("magisk module found");
        }
        C2604.m7016();
    }
}
