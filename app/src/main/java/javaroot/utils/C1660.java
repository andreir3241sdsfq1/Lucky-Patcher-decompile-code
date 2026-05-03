package javaroot.utils;

import java.io.File;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1660 {

    /* JADX INFO: renamed from: javaroot.utils.ʻᵢ$ʻ, reason: contains not printable characters */
    class C1661 {
        C1661() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1661());
        C2604.m7250(new File("/system/etc/hosts"), "127.0.0.1       localhost\n");
        C2604.m7233("chmod", "0644", "/system/etc/hosts");
        C2604.m7016();
    }
}
