package javaroot.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ᵎᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1762 {
    public static void main(String[] strArr) {
        C2604.m7291(null);
        String str = strArr[0];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new File(C2604.m7098() + "/system/app"));
        arrayList2.add(new File(C2604.m7098() + "/system/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/system/system_ext/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/system_ext/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/system_ext/app"));
        arrayList2.add(new File(C2604.m7098() + "/system/product/app"));
        arrayList2.add(new File(C2604.m7098() + "/system/product/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/product/app"));
        arrayList2.add(new File(C2604.m7098() + "/product/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/system/vendor/app"));
        arrayList2.add(new File(C2604.m7098() + "/system/vendor/priv-app"));
        arrayList2.add(new File(C2604.m7098() + "/vendor/app"));
        arrayList2.add(new File(C2604.m7098() + "/vendor/priv-app"));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles = ((File) it.next()).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file : fileArrListFiles) {
                    if (file.getAbsolutePath().endsWith(".apk")) {
                        try {
                            if (str.equals("all") || str.equals(C2604.m7096(file))) {
                                arrayList.add(file);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        try {
                            File[] fileArrListFiles2 = file2.listFiles();
                            if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                for (File file3 : fileArrListFiles2) {
                                    if (file3.getAbsolutePath().endsWith(".apk")) {
                                        try {
                                            if (str.equals("all") || str.equals(C2604.m7096(file3))) {
                                                arrayList.add(file3);
                                            }
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        }
        System.out.println(C2604.m7333(arrayList));
        C2604.m7016();
    }
}
