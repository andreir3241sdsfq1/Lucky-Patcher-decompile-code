package javaroot.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.יי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1743 {

    /* JADX INFO: renamed from: javaroot.utils.יי$ʻ, reason: contains not printable characters */
    class C1744 {
        C1744() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        File file = new File(strArr[0]);
        C2604.m7291(new C1744());
        String strTrim = "";
        boolean z = false;
        for (File file2 : new File("/proc").listFiles()) {
            if (file2.isDirectory()) {
                File file3 = new File(file2.getAbsolutePath() + "/status");
                if (file3.exists()) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file3.getAbsolutePath()));
                        boolean z2 = false;
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.toLowerCase().startsWith("name") && line.toLowerCase().substring(line.indexOf(":") + 1, line.length()).trim().equals("system_server")) {
                                System.out.println("found process system_server");
                                z2 = true;
                            }
                            if (!z2) {
                                break;
                            }
                            if (line.toLowerCase().startsWith("ppid")) {
                                strTrim = line.substring(line.indexOf(":") + 1, line.length()).trim();
                                System.out.println(" pid:" + strTrim);
                                z = true;
                            }
                        }
                    } catch (FileNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
            if (z) {
                break;
            }
        }
        if (!strTrim.equals("")) {
            PrintStream printStream = System.out;
            printStream.println("pid found");
            File file4 = new File("/proc/" + strTrim + "/maps");
            if (!file4.isFile()) {
                printStream.println("file " + file4 + " does not exist");
            }
            try {
                C2604.m7317(Files.readAllBytes(file4.toPath()), file);
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }
        C2604.m7016();
    }
}
