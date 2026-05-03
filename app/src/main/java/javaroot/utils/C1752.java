package javaroot.utils;

import java.io.File;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1752 {

    /* JADX INFO: renamed from: javaroot.utils.ᐧ$ʻ, reason: contains not printable characters */
    class C1753 {
        C1753() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1753());
        String strM7097 = C2604.m7097();
        if (!strM7097.equals("") && new File(strM7097).exists()) {
            C3069.m8102("magisk module found");
        }
        C2604.m7016();
    }
}
