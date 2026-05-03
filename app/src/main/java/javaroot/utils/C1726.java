package javaroot.utils;

import java.io.File;
import java.io.FileNotFoundException;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ˊˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1726 {

    /* JADX INFO: renamed from: javaroot.utils.ˊˊ$ʻ, reason: contains not printable characters */
    class C1727 {
        C1727() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1727());
        C2604.m7198(strArr[0]);
        C2604.m7226(strArr[1], InternalZipConstants.WRITE_MODE);
        try {
        } catch (FileNotFoundException unused) {
            System.out.println("Error: Program files are not found!\n\nCheck the location dalvik-cache to solve problems!\n\nDefault: /data/dalvik-cache/*");
            if (C2604.m7126(new File(strArr[1]))) {
                String strM7108 = C2604.m7108(strArr[1], true);
                File file = new File(strM7108);
                if (file.exists()) {
                    file.delete();
                }
                File file2 = new File(strM7108.replace("-2", "-1"));
                if (file2.exists()) {
                    file2.delete();
                }
                File file3 = new File(strM7108.replace("-1", "-2"));
                if (file3.exists()) {
                    file3.delete();
                }
                File file4 = new File(strM7108.replace("-2", ""));
                if (file4.exists()) {
                    file4.delete();
                }
                File file5 = new File(strM7108.replace("-1", ""));
                if (file5.exists()) {
                    file5.delete();
                }
            }
        } catch (Exception e) {
            System.out.println("Exception e" + e.toString());
        }
        if (C2604.m7069(strArr[1]) == null) {
            throw new FileNotFoundException();
        }
        String strM71082 = C2604.m7108(strArr[1], true);
        File file6 = new File(strM71082);
        if (file6.exists()) {
            file6.delete();
        }
        File file7 = new File(strM71082.replace("-2", "-1"));
        if (file7.exists()) {
            file7.delete();
        }
        File file8 = new File(strM71082.replace("-1", "-2"));
        if (file8.exists()) {
            file8.delete();
        }
        File file9 = new File(strM71082.replace("-2", ""));
        if (file9.exists()) {
            file9.delete();
        }
        File file10 = new File(strM71082.replace("-1", ""));
        if (file10.exists()) {
            file10.delete();
        }
        C2604.m7016();
    }
}
