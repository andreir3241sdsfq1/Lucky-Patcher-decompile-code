package javaroot.utils;

import android.util.Log;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1783 {

    /* JADX INFO: renamed from: javaroot.utils.ﾞ$ʻ, reason: contains not printable characters */
    class C1784 {
        C1784() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1784());
        try {
            Log.d("", "");
            System.out.println("found wtchFrm");
            C2604.m7016();
        } catch (UnsatisfiedLinkError unused) {
            System.out.println("withoutFramework");
        }
    }
}
