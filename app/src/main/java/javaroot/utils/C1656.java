package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.io.ZipInputStream;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.unzip.UnzipUtil;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1656 {

    /* JADX INFO: renamed from: javaroot.utils.ʻᵎ$ʻ, reason: contains not printable characters */
    class C1657 {
        C1657() {
        }
    }

    public static void main(String[] strArr) throws Throwable {
        C2604.m7291(new C1657());
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        String str4 = strArr[3];
        String str5 = strArr[4];
        try {
            File file = new File(str3 + "/data.lpbkp");
            PrintStream printStream = System.out;
            printStream.println(file.getAbsolutePath());
            if (file.exists()) {
                File file2 = new File(str2);
                try {
                    ZipFile zipFile = new ZipFile(file);
                    printStream.println(file2.getAbsolutePath());
                    m5470(zipFile, file2.getAbsolutePath(), str4);
                } catch (ZipException e) {
                    e.printStackTrace();
                    System.out.println("error");
                }
            }
            if (new File("/dbdata/databases/" + str).exists()) {
                File file3 = new File(str3 + "/dbdata.lpbkp");
                if (file3.exists()) {
                    try {
                        m5470(new ZipFile(file3), "/dbdata/databases/" + str, str4);
                    } catch (ZipException e2) {
                        e2.printStackTrace();
                        System.out.println("error");
                    }
                } else {
                    if (new File(str2 + "/shared_prefs").exists()) {
                        m5472(new File(str2 + "/shared_prefs"), new File("/dbdata/databases/" + str + "/shared_prefs"), str4);
                    }
                }
            } else {
                File file4 = new File(str3 + "/dbdata.lpbkp");
                if (file4.exists()) {
                    try {
                        m5470(new ZipFile(file4), str2, str4);
                    } catch (ZipException e3) {
                        e3.printStackTrace();
                        System.out.println("error");
                    }
                }
            }
            new File(str5 + InternalZipConstants.ZIP_FILE_SEPARATOR).mkdirs();
            File file5 = new File(str3 + "/sddata.lpbkp");
            PrintStream printStream2 = System.out;
            printStream2.println(file5.getAbsolutePath());
            if (file5.exists()) {
                File file6 = new File(str5);
                try {
                    ZipFile zipFile2 = new ZipFile(file5);
                    printStream2.println(file6.getAbsolutePath());
                    m5470(zipFile2, file6.getAbsolutePath(), str4);
                } catch (ZipException e4) {
                    e4.printStackTrace();
                    System.out.println("error");
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        } catch (Exception e6) {
            e6.printStackTrace();
            PrintStream printStream3 = System.out;
            printStream3.println("Exception e" + e6.toString());
            printStream3.println("error");
        }
        C2604.m7016();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.PrintStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.OutputStream] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5470(ZipFile zipFile, String str, String str2) throws Throwable {
        ?? r2;
        ?? r1;
        Object obj;
        Throwable th;
        Object obj2;
        Exception exc;
        Object obj3;
        ZipException zipException;
        Object obj4;
        IOException iOException;
        Object obj5;
        FileNotFoundException fileNotFoundException;
        ?? r9;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4;
        ?? r22;
        ?? r23;
        ?? r24;
        ?? r25;
        ?? r26;
        Iterator<FileHeader> it;
        FileOutputStream fileOutputStream5;
        Object obj6;
        FileOutputStream fileOutputStream6;
        FileOutputStream fileOutputStream7;
        Object obj7;
        FileOutputStream fileOutputStream8;
        Object obj8;
        FileOutputStream fileOutputStream9;
        Object obj9;
        FileOutputStream fileOutputStream10;
        Object obj10;
        FileOutputStream fileOutputStream11;
        Object obj11;
        FileHeader next;
        Object obj12;
        Iterator<FileHeader> it2;
        FileOutputStream fileOutputStream12;
        ZipInputStream zipInputStream;
        FileOutputStream fileOutputStream13;
        ?? r27 = str;
        Object obj13 = "error";
        ZipInputStream inputStream = null;
        try {
            try {
                try {
                    if (zipFile.isEncrypted()) {
                        try {
                            zipFile.setPassword("password");
                        } catch (FileNotFoundException e) {
                            fileNotFoundException = e;
                            obj5 = "error";
                            fileOutputStream4 = null;
                            r26 = obj5;
                            fileNotFoundException.printStackTrace();
                            System.out.println(r26);
                            m5471(inputStream, fileOutputStream4);
                            r27 = r26;
                            obj13 = fileOutputStream4;
                            return;
                        } catch (IOException e2) {
                            iOException = e2;
                            obj4 = "error";
                            fileOutputStream3 = null;
                            r25 = obj4;
                            iOException.printStackTrace();
                            System.out.println(r25);
                            m5471(inputStream, fileOutputStream3);
                            r27 = r25;
                            obj13 = fileOutputStream3;
                            return;
                        } catch (ZipException e3) {
                            zipException = e3;
                            obj3 = "error";
                            fileOutputStream2 = null;
                            r24 = obj3;
                            zipException.printStackTrace();
                            System.out.println(r24);
                            m5471(inputStream, fileOutputStream2);
                            r27 = r24;
                            obj13 = fileOutputStream2;
                            return;
                        } catch (Exception e4) {
                            exc = e4;
                            obj2 = "error";
                            fileOutputStream = null;
                            r23 = obj2;
                            exc.printStackTrace();
                            System.out.println(r23);
                            m5471(inputStream, fileOutputStream);
                            r27 = r23;
                            obj13 = fileOutputStream;
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = "error";
                            r9 = 0;
                            r22 = obj;
                            try {
                                m5471(inputStream, r9);
                                throw th;
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                System.out.println(r22);
                                throw th;
                            }
                        }
                    }
                    it = zipFile.getFileHeaders().iterator();
                    fileOutputStream5 = null;
                } catch (FileNotFoundException e6) {
                    obj5 = "error";
                    fileNotFoundException = e6;
                } catch (IOException e7) {
                    obj4 = "error";
                    iOException = e7;
                } catch (ZipException e8) {
                    obj3 = "error";
                    zipException = e8;
                } catch (Exception e9) {
                    obj2 = "error";
                    exc = e9;
                } catch (Throwable th3) {
                    obj = "error";
                    th = th3;
                }
                while (it.hasNext()) {
                    try {
                        try {
                            next = it.next();
                        } catch (FileNotFoundException e10) {
                            e = e10;
                            obj6 = obj13;
                        } catch (IOException e11) {
                            e = e11;
                            obj6 = obj13;
                        } catch (ZipException e12) {
                            e = e12;
                            obj6 = obj13;
                        } catch (Exception e13) {
                            e = e13;
                            obj6 = obj13;
                        } catch (Throwable th4) {
                            th = th4;
                            obj6 = obj13;
                        }
                    } catch (FileNotFoundException e14) {
                        r26 = obj13;
                        fileOutputStream4 = fileOutputStream5;
                        fileNotFoundException = e14;
                    } catch (IOException e15) {
                        r25 = obj13;
                        fileOutputStream3 = fileOutputStream5;
                        iOException = e15;
                    } catch (ZipException e16) {
                        r24 = obj13;
                        fileOutputStream2 = fileOutputStream5;
                        zipException = e16;
                    } catch (Exception e17) {
                        r23 = obj13;
                        fileOutputStream = fileOutputStream5;
                        exc = e17;
                    } catch (Throwable th5) {
                        th = th5;
                        r27 = obj13;
                        obj13 = fileOutputStream5;
                        th = th;
                        r22 = r27;
                        r9 = obj13;
                        m5471(inputStream, r9);
                        throw th;
                    }
                    if (next != null) {
                        File file = new File(r27 + System.getProperty("file.separator") + next.getFileName());
                        if (next.isDirectory()) {
                            try {
                                file.mkdirs();
                                ArrayList<File> arrayList = new ArrayList<>();
                                new C2604("").m7348(file.getAbsoluteFile(), ".dex", arrayList);
                                if (arrayList.size() == 0) {
                                    try {
                                        C2604.m7233("chmod", "771", file.getAbsolutePath());
                                        try {
                                            C2604.m7233("chown", str2 + ":" + str2, file.getAbsolutePath());
                                            try {
                                                C2604.m7233("chown", str2 + "." + str2, file.getAbsolutePath());
                                            } catch (FileNotFoundException e18) {
                                                e = e18;
                                                fileNotFoundException = e;
                                                r26 = obj13;
                                                fileOutputStream4 = fileOutputStream5;
                                                fileNotFoundException.printStackTrace();
                                                System.out.println(r26);
                                                m5471(inputStream, fileOutputStream4);
                                                r27 = r26;
                                                obj13 = fileOutputStream4;
                                                return;
                                            } catch (IOException e19) {
                                                e = e19;
                                                iOException = e;
                                                r25 = obj13;
                                                fileOutputStream3 = fileOutputStream5;
                                                iOException.printStackTrace();
                                                System.out.println(r25);
                                                m5471(inputStream, fileOutputStream3);
                                                r27 = r25;
                                                obj13 = fileOutputStream3;
                                                return;
                                            } catch (ZipException e20) {
                                                e = e20;
                                                zipException = e;
                                                r24 = obj13;
                                                fileOutputStream2 = fileOutputStream5;
                                                zipException.printStackTrace();
                                                System.out.println(r24);
                                                m5471(inputStream, fileOutputStream2);
                                                r27 = r24;
                                                obj13 = fileOutputStream2;
                                                return;
                                            } catch (Exception e21) {
                                                e = e21;
                                                exc = e;
                                                r23 = obj13;
                                                fileOutputStream = fileOutputStream5;
                                                exc.printStackTrace();
                                                System.out.println(r23);
                                                m5471(inputStream, fileOutputStream);
                                                r27 = r23;
                                                obj13 = fileOutputStream;
                                                return;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th = th;
                                                r22 = obj13;
                                                r9 = fileOutputStream5;
                                                m5471(inputStream, r9);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e22) {
                                            e = e22;
                                        } catch (IOException e23) {
                                            e = e23;
                                        } catch (ZipException e24) {
                                            e = e24;
                                        } catch (Exception e25) {
                                            e = e25;
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } catch (FileNotFoundException e26) {
                                        e = e26;
                                    } catch (IOException e27) {
                                        e = e27;
                                    } catch (ZipException e28) {
                                        e = e28;
                                    } catch (Exception e29) {
                                        e = e29;
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                } else {
                                    arrayList.clear();
                                }
                            } catch (FileNotFoundException e30) {
                                e = e30;
                            } catch (IOException e31) {
                                e = e31;
                            } catch (ZipException e32) {
                                e = e32;
                            } catch (Exception e33) {
                                e = e33;
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } else {
                            File parentFile = file.getParentFile();
                            if (parentFile.exists()) {
                                obj6 = obj13;
                                it2 = it;
                                fileOutputStream6 = fileOutputStream5;
                            } else {
                                parentFile.mkdirs();
                                obj6 = obj13;
                                it2 = it;
                                try {
                                } catch (FileNotFoundException e34) {
                                    e = e34;
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                } catch (IOException e35) {
                                    e = e35;
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                } catch (ZipException e36) {
                                    e = e36;
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                } catch (Exception e37) {
                                    e = e37;
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                } catch (Throwable th10) {
                                    th = th10;
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                }
                                try {
                                    C2604.m7233("chmod", "771", parentFile.getAbsolutePath());
                                    zipInputStream = inputStream;
                                    fileOutputStream13 = fileOutputStream5;
                                    try {
                                        try {
                                            C2604.m7233("chown", str2 + ":" + str2, parentFile.getAbsolutePath());
                                        } catch (FileNotFoundException e38) {
                                            e = e38;
                                        } catch (IOException e39) {
                                            e = e39;
                                        } catch (ZipException e40) {
                                            e = e40;
                                        } catch (Exception e41) {
                                            e = e41;
                                        } catch (Throwable th11) {
                                            th = th11;
                                        }
                                        try {
                                            C2604.m7233("chown", str2 + "." + str2, parentFile.getAbsolutePath());
                                            obj6 = obj6;
                                            fileOutputStream6 = fileOutputStream13;
                                        } catch (FileNotFoundException e42) {
                                            e = e42;
                                            fileNotFoundException = e;
                                            inputStream = zipInputStream;
                                            obj11 = obj6;
                                            fileOutputStream11 = fileOutputStream13;
                                            r26 = obj11;
                                            fileOutputStream4 = fileOutputStream11;
                                            fileNotFoundException.printStackTrace();
                                            System.out.println(r26);
                                            m5471(inputStream, fileOutputStream4);
                                            r27 = r26;
                                            obj13 = fileOutputStream4;
                                            return;
                                        } catch (IOException e43) {
                                            e = e43;
                                            iOException = e;
                                            inputStream = zipInputStream;
                                            obj10 = obj6;
                                            fileOutputStream10 = fileOutputStream13;
                                            r25 = obj10;
                                            fileOutputStream3 = fileOutputStream10;
                                            iOException.printStackTrace();
                                            System.out.println(r25);
                                            m5471(inputStream, fileOutputStream3);
                                            r27 = r25;
                                            obj13 = fileOutputStream3;
                                            return;
                                        } catch (ZipException e44) {
                                            e = e44;
                                            zipException = e;
                                            inputStream = zipInputStream;
                                            obj9 = obj6;
                                            fileOutputStream9 = fileOutputStream13;
                                            r24 = obj9;
                                            fileOutputStream2 = fileOutputStream9;
                                            zipException.printStackTrace();
                                            System.out.println(r24);
                                            m5471(inputStream, fileOutputStream2);
                                            r27 = r24;
                                            obj13 = fileOutputStream2;
                                            return;
                                        } catch (Exception e45) {
                                            e = e45;
                                            exc = e;
                                            inputStream = zipInputStream;
                                            obj8 = obj6;
                                            fileOutputStream8 = fileOutputStream13;
                                            r23 = obj8;
                                            fileOutputStream = fileOutputStream8;
                                            exc.printStackTrace();
                                            System.out.println(r23);
                                            m5471(inputStream, fileOutputStream);
                                            r27 = r23;
                                            obj13 = fileOutputStream;
                                            return;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            th = th;
                                            inputStream = zipInputStream;
                                            obj7 = obj6;
                                            fileOutputStream7 = fileOutputStream13;
                                            r22 = obj7;
                                            r9 = fileOutputStream7;
                                            m5471(inputStream, r9);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e46) {
                                        e = e46;
                                    } catch (IOException e47) {
                                        e = e47;
                                    } catch (ZipException e48) {
                                        e = e48;
                                    } catch (Exception e49) {
                                        e = e49;
                                    } catch (Throwable th13) {
                                        th = th13;
                                    }
                                } catch (FileNotFoundException e50) {
                                    e = e50;
                                    fileOutputStream6 = fileOutputStream5;
                                    fileNotFoundException = e;
                                    obj11 = obj6;
                                    fileOutputStream11 = fileOutputStream6;
                                    r26 = obj11;
                                    fileOutputStream4 = fileOutputStream11;
                                    fileNotFoundException.printStackTrace();
                                    System.out.println(r26);
                                    m5471(inputStream, fileOutputStream4);
                                    r27 = r26;
                                    obj13 = fileOutputStream4;
                                    return;
                                } catch (IOException e51) {
                                    e = e51;
                                    fileOutputStream6 = fileOutputStream5;
                                    iOException = e;
                                    obj10 = obj6;
                                    fileOutputStream10 = fileOutputStream6;
                                    r25 = obj10;
                                    fileOutputStream3 = fileOutputStream10;
                                    iOException.printStackTrace();
                                    System.out.println(r25);
                                    m5471(inputStream, fileOutputStream3);
                                    r27 = r25;
                                    obj13 = fileOutputStream3;
                                    return;
                                } catch (ZipException e52) {
                                    e = e52;
                                    fileOutputStream6 = fileOutputStream5;
                                    zipException = e;
                                    obj9 = obj6;
                                    fileOutputStream9 = fileOutputStream6;
                                    r24 = obj9;
                                    fileOutputStream2 = fileOutputStream9;
                                    zipException.printStackTrace();
                                    System.out.println(r24);
                                    m5471(inputStream, fileOutputStream2);
                                    r27 = r24;
                                    obj13 = fileOutputStream2;
                                    return;
                                } catch (Exception e53) {
                                    e = e53;
                                    fileOutputStream6 = fileOutputStream5;
                                    exc = e;
                                    obj8 = obj6;
                                    fileOutputStream8 = fileOutputStream6;
                                    r23 = obj8;
                                    fileOutputStream = fileOutputStream8;
                                    exc.printStackTrace();
                                    System.out.println(r23);
                                    m5471(inputStream, fileOutputStream);
                                    r27 = r23;
                                    obj13 = fileOutputStream;
                                    return;
                                } catch (Throwable th14) {
                                    th = th14;
                                    fileOutputStream6 = fileOutputStream5;
                                    th = th;
                                    obj7 = obj6;
                                    fileOutputStream7 = fileOutputStream6;
                                    r22 = obj7;
                                    r9 = fileOutputStream7;
                                    m5471(inputStream, r9);
                                    throw th;
                                }
                            }
                            inputStream = zipFile.getInputStream(next);
                            try {
                                FileOutputStream fileOutputStream14 = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i = inputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            fileOutputStream14.write(bArr, 0, i);
                                        }
                                    }
                                    m5471(inputStream, fileOutputStream14);
                                    UnzipUtil.applyFileAttributes(next, file);
                                    if (file.getAbsolutePath().endsWith(".dex")) {
                                        try {
                                            C2604.m7233("chmod", "700", file.getAbsolutePath());
                                            try {
                                                C2604.m7233("chown", str2 + ":" + str2, file.getAbsolutePath());
                                                try {
                                                    C2604.m7233("chown", str2 + "." + str2, file.getAbsolutePath());
                                                    new C2604("");
                                                    C2604.m7260(r27, file.getAbsolutePath(), "700", false);
                                                    new C2604("1");
                                                    C2604.m7259(r27, file.getAbsolutePath(), str2 + ":" + str2, false);
                                                    System.out.println("Done extracting: " + next.getFileName());
                                                    fileOutputStream12 = fileOutputStream14;
                                                    obj12 = obj6;
                                                } catch (FileNotFoundException e54) {
                                                    e = e54;
                                                    fileNotFoundException = e;
                                                    r26 = obj6;
                                                    fileOutputStream4 = fileOutputStream14;
                                                    fileNotFoundException.printStackTrace();
                                                    System.out.println(r26);
                                                    m5471(inputStream, fileOutputStream4);
                                                    r27 = r26;
                                                    obj13 = fileOutputStream4;
                                                    return;
                                                } catch (IOException e55) {
                                                    e = e55;
                                                    iOException = e;
                                                    r25 = obj6;
                                                    fileOutputStream3 = fileOutputStream14;
                                                    iOException.printStackTrace();
                                                    System.out.println(r25);
                                                    m5471(inputStream, fileOutputStream3);
                                                    r27 = r25;
                                                    obj13 = fileOutputStream3;
                                                    return;
                                                } catch (ZipException e56) {
                                                    e = e56;
                                                    zipException = e;
                                                    r24 = obj6;
                                                    fileOutputStream2 = fileOutputStream14;
                                                    zipException.printStackTrace();
                                                    System.out.println(r24);
                                                    m5471(inputStream, fileOutputStream2);
                                                    r27 = r24;
                                                    obj13 = fileOutputStream2;
                                                    return;
                                                } catch (Exception e57) {
                                                    e = e57;
                                                    exc = e;
                                                    r23 = obj6;
                                                    fileOutputStream = fileOutputStream14;
                                                    exc.printStackTrace();
                                                    System.out.println(r23);
                                                    m5471(inputStream, fileOutputStream);
                                                    r27 = r23;
                                                    obj13 = fileOutputStream;
                                                    return;
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    th = th;
                                                    r22 = obj6;
                                                    r9 = fileOutputStream14;
                                                    m5471(inputStream, r9);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException e58) {
                                                e = e58;
                                            } catch (IOException e59) {
                                                e = e59;
                                            } catch (ZipException e60) {
                                                e = e60;
                                            } catch (Exception e61) {
                                                e = e61;
                                            } catch (Throwable th16) {
                                                th = th16;
                                            }
                                        } catch (FileNotFoundException e62) {
                                            e = e62;
                                        } catch (IOException e63) {
                                            e = e63;
                                        } catch (ZipException e64) {
                                            e = e64;
                                        } catch (Exception e65) {
                                            e = e65;
                                        } catch (Throwable th17) {
                                            th = th17;
                                        }
                                    } else {
                                        try {
                                            C2604.m7233("chmod", "771", file.getAbsolutePath());
                                            try {
                                                C2604.m7233("chown", str2 + ":" + str2, file.getAbsolutePath());
                                            } catch (FileNotFoundException e66) {
                                                e = e66;
                                            } catch (IOException e67) {
                                                e = e67;
                                            } catch (ZipException e68) {
                                                e = e68;
                                            } catch (Exception e69) {
                                                e = e69;
                                            } catch (Throwable th18) {
                                                th = th18;
                                            }
                                            try {
                                                C2604.m7233("chown", str2 + "." + str2, file.getAbsolutePath());
                                                System.out.println("Done extracting: " + next.getFileName());
                                                fileOutputStream12 = fileOutputStream14;
                                                obj12 = obj6;
                                            } catch (FileNotFoundException e70) {
                                                e = e70;
                                                fileNotFoundException = e;
                                                r26 = obj6;
                                                fileOutputStream4 = fileOutputStream14;
                                                fileNotFoundException.printStackTrace();
                                                System.out.println(r26);
                                                m5471(inputStream, fileOutputStream4);
                                                r27 = r26;
                                                obj13 = fileOutputStream4;
                                                return;
                                            } catch (IOException e71) {
                                                e = e71;
                                                iOException = e;
                                                r25 = obj6;
                                                fileOutputStream3 = fileOutputStream14;
                                                iOException.printStackTrace();
                                                System.out.println(r25);
                                                m5471(inputStream, fileOutputStream3);
                                                r27 = r25;
                                                obj13 = fileOutputStream3;
                                                return;
                                            } catch (ZipException e72) {
                                                e = e72;
                                                zipException = e;
                                                r24 = obj6;
                                                fileOutputStream2 = fileOutputStream14;
                                                zipException.printStackTrace();
                                                System.out.println(r24);
                                                m5471(inputStream, fileOutputStream2);
                                                r27 = r24;
                                                obj13 = fileOutputStream2;
                                                return;
                                            } catch (Exception e73) {
                                                e = e73;
                                                exc = e;
                                                r23 = obj6;
                                                fileOutputStream = fileOutputStream14;
                                                exc.printStackTrace();
                                                System.out.println(r23);
                                                m5471(inputStream, fileOutputStream);
                                                r27 = r23;
                                                obj13 = fileOutputStream;
                                                return;
                                            } catch (Throwable th19) {
                                                th = th19;
                                                th = th;
                                                r22 = obj6;
                                                r9 = fileOutputStream14;
                                                m5471(inputStream, r9);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e74) {
                                            e = e74;
                                        } catch (IOException e75) {
                                            e = e75;
                                        } catch (ZipException e76) {
                                            e = e76;
                                        } catch (Exception e77) {
                                            e = e77;
                                        } catch (Throwable th20) {
                                            th = th20;
                                        }
                                    }
                                } catch (FileNotFoundException e78) {
                                    e = e78;
                                } catch (IOException e79) {
                                    e = e79;
                                } catch (ZipException e80) {
                                    e = e80;
                                } catch (Exception e81) {
                                    e = e81;
                                } catch (Throwable th21) {
                                    th = th21;
                                }
                            } catch (FileNotFoundException e82) {
                                e = e82;
                                fileNotFoundException = e;
                                obj11 = obj6;
                                fileOutputStream11 = fileOutputStream6;
                                r26 = obj11;
                                fileOutputStream4 = fileOutputStream11;
                                fileNotFoundException.printStackTrace();
                                System.out.println(r26);
                                m5471(inputStream, fileOutputStream4);
                                r27 = r26;
                                obj13 = fileOutputStream4;
                                return;
                            } catch (IOException e83) {
                                e = e83;
                                iOException = e;
                                obj10 = obj6;
                                fileOutputStream10 = fileOutputStream6;
                                r25 = obj10;
                                fileOutputStream3 = fileOutputStream10;
                                iOException.printStackTrace();
                                System.out.println(r25);
                                m5471(inputStream, fileOutputStream3);
                                r27 = r25;
                                obj13 = fileOutputStream3;
                                return;
                            } catch (ZipException e84) {
                                e = e84;
                                zipException = e;
                                obj9 = obj6;
                                fileOutputStream9 = fileOutputStream6;
                                r24 = obj9;
                                fileOutputStream2 = fileOutputStream9;
                                zipException.printStackTrace();
                                System.out.println(r24);
                                m5471(inputStream, fileOutputStream2);
                                r27 = r24;
                                obj13 = fileOutputStream2;
                                return;
                            } catch (Exception e85) {
                                e = e85;
                                exc = e;
                                obj8 = obj6;
                                fileOutputStream8 = fileOutputStream6;
                                r23 = obj8;
                                fileOutputStream = fileOutputStream8;
                                exc.printStackTrace();
                                System.out.println(r23);
                                m5471(inputStream, fileOutputStream);
                                r27 = r23;
                                obj13 = fileOutputStream;
                                return;
                            } catch (Throwable th22) {
                                th = th22;
                                th = th;
                                obj7 = obj6;
                                fileOutputStream7 = fileOutputStream6;
                                r22 = obj7;
                                r9 = fileOutputStream7;
                                m5471(inputStream, r9);
                                throw th;
                            }
                        }
                        return;
                    }
                    obj12 = obj13;
                    ZipInputStream zipInputStream2 = inputStream;
                    it2 = it;
                    FileOutputStream fileOutputStream15 = fileOutputStream5;
                    System.err.println("fileheader is null. Shouldn't be here");
                    inputStream = zipInputStream2;
                    fileOutputStream12 = fileOutputStream15;
                    fileOutputStream5 = fileOutputStream12;
                    it = it2;
                    obj13 = obj12;
                }
                Object obj14 = obj13;
                try {
                    m5471(inputStream, fileOutputStream5);
                } catch (IOException e86) {
                    e86.printStackTrace();
                    r2 = obj14;
                    r1 = System.out;
                    r1.println(r2);
                }
            } catch (Throwable th23) {
                th = th23;
            }
        } catch (IOException e87) {
            e87.printStackTrace();
            r1 = System.out;
            r2 = r27;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m5471(ZipInputStream zipInputStream, OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.close();
        }
        if (zipInputStream != null) {
            zipInputStream.close();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m5472(File file, File file2, String str) throws Exception {
        if (!file.isDirectory()) {
            C2604.m6986(file, file2);
            C2604.m7233("chmod", "771", file2.getAbsolutePath());
            C2604.m7233("chown", str + ":" + str, file2.getAbsolutePath());
            C2604.m7233("chown", str + "." + str, file2.getAbsolutePath());
            return;
        }
        if (!file2.exists()) {
            file2.mkdir();
            C2604.m7233("chmod", "771", file2.getAbsolutePath());
            C2604.m7233("chown", str + ":" + str, file2.getAbsolutePath());
            C2604.m7233("chown", str + "." + str, file2.getAbsolutePath());
            System.out.println("Directory copied from " + file + "  to " + file2);
        }
        String[] list = file.list();
        if (list.length > 0) {
            for (String str2 : list) {
                m5472(new File(file, str2), new File(file2, str2), str);
            }
        }
    }
}
