package javaroot.utils;

import java.io.File;
import java.io.PrintStream;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʿʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1692 {

    /* JADX INFO: renamed from: javaroot.utils.ʿʿ$ʻ, reason: contains not printable characters */
    class C1693 {
        C1693() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        C2604.m7291(new C1693());
        File file = new File(strArr[0]);
        File file2 = new File(strArr[1]);
        if (!file2.canWrite()) {
            C2604.m7226(file2.getAbsolutePath(), InternalZipConstants.WRITE_MODE);
        }
        if (file.equals(file2)) {
            System.out.println("File copied!");
            C2604.m7016();
            return;
        }
        File file3 = new File(strArr[1] + ".chelpus.tmp");
        PrintStream printStream = System.out;
        printStream.println(file);
        printStream.println(file2);
        if (file.exists()) {
            try {
                C2604.m6986(file, file3);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (file.length() == file3.length() || file.length() == 0) {
                try {
                    file2.delete();
                    if (file2.exists()) {
                        try {
                            C2604.m6986(file3, file2);
                        } catch (IllegalArgumentException e3) {
                            e3.printStackTrace();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        if (file3.length() == file2.length()) {
                            file3.delete();
                        }
                    } else {
                        file3.renameTo(file2);
                    }
                    if (!file3.exists() && file2.exists() && file.length() == file2.length()) {
                        File file4 = new File(C2604.m7108(file2.getAbsolutePath(), true));
                        if (file4.exists()) {
                            file4.delete();
                        }
                        File file5 = new File(C2604.m7335(file4.getAbsolutePath(), "vdex"));
                        if (file5.exists()) {
                            file5.delete();
                        }
                        File file6 = new File(C2604.m7335(file4.getAbsolutePath(), "art"));
                        if (file6.exists()) {
                            file6.delete();
                        }
                        PrintStream printStream2 = System.out;
                        printStream2.println(file2.length());
                        printStream2.println("File copied!");
                    } else {
                        System.out.println("Backup not replace original!");
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                file3.delete();
                System.out.println("Length of Files not equals. Destination deleted!");
            }
        } else {
            printStream.println("Source File not Found!");
        }
        C2604.m7016();
    }
}
