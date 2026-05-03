package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import p031.C2521;
import p031.C2522;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʼʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1674 {

    /* JADX INFO: renamed from: javaroot.utils.ʼʼ$ʻ, reason: contains not printable characters */
    class C1675 {
        C1675() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1675());
        File file = new File(strArr[0]);
        String str = strArr[1];
        File file2 = new File(strArr[2]);
        new C2604("").m7358(file);
        PrintStream printStream = System.out;
        printStream.println(file.getAbsoluteFile() + " " + str);
        printStream.println(file2);
        if (file.exists()) {
            try {
                C2522 c2522 = new C2522(file);
                C2521 c2521M6715 = c2522.m6715(str);
                if (!C2604.m6987(c2522.m6716(c2521M6715), file2)) {
                    printStream.println("File not copied. Exception.");
                    C2604.m7016();
                }
                if (c2521M6715.getSize() != file2.length()) {
                    file2.delete();
                    printStream.println("Length of Files not equals. Destination deleted!");
                } else {
                    new C2604("").m7359(file2);
                    new C2604("").m7358(file2);
                    printStream.println(file2.length());
                    printStream.println("File copied!");
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            printStream.println("Source File not Found!");
        }
        C2604.m7016();
    }
}
