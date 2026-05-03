package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1651 {

    /* JADX INFO: renamed from: javaroot.utils.ʻٴ$ʻ, reason: contains not printable characters */
    class C1652 {
        C1652() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1652());
        File file = new File(strArr[0]);
        File file2 = new File(strArr[1]);
        PrintStream printStream = System.out;
        printStream.println(file);
        printStream.println(file2);
        file.renameTo(file2);
        printStream.println("File rename from " + file + " to " + file2);
        C2604.m7016();
    }
}
