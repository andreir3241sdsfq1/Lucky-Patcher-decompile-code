package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1686 {

    /* JADX INFO: renamed from: javaroot.utils.ʽʽ$ʻ, reason: contains not printable characters */
    class C1687 {
        C1687() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        C2604.m7291(new C1687());
        File file = new File(strArr[0]);
        File file2 = new File(strArr[1]);
        new C2604("").m7358(file);
        if (file.equals(file2)) {
            PrintStream printStream = System.out;
            printStream.println(file2.length());
            printStream.println("File copied!");
            C2604.m7016();
            return;
        }
        PrintStream printStream2 = System.out;
        printStream2.println(file);
        printStream2.println(file2);
        if (file.exists()) {
            try {
                C2604.m6986(file, file2);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (file.length() == file2.length() || file.length() == 0) {
                new C2604("").m7359(file2);
                new C2604("").m7358(file2);
                PrintStream printStream3 = System.out;
                printStream3.println(file2.length());
                printStream3.println("File copied!");
            } else {
                file2.delete();
                System.out.println("Length of Files not equals. Destination deleted!");
            }
        } else {
            printStream2.println("Source File not Found!");
        }
        C2604.m7016();
    }
}
