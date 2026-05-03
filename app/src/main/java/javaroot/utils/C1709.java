package javaroot.utils;

import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p038.C2692;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ˈˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1709 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static String f5345 = "";

    /* JADX INFO: renamed from: javaroot.utils.ˈˈ$ʻ, reason: contains not printable characters */
    class C1710 {
        C1710() {
        }
    }

    public static void main(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("SU Java-Code Running! ");
        new C1710();
        sb.append(C1710.class.getEnclosingClass().getName());
        m5490(sb.toString());
        C2604.m7291(null);
        try {
            C2692 c2692 = new C2692();
            c2692.f7339 = strArr[0];
            c2692.f7278 = new File(strArr[1]);
            c2692.f7345 = new File(strArr[2]);
            c2692.f7322 = strArr[3];
            c2692.f7318 = strArr[4];
            c2692.f7280 = strArr[7];
            c2692.f7346 = Integer.valueOf(strArr[12]).intValue();
            String str = strArr[13];
            if (str != null) {
                c2692.f7331 = C2604.m6980(str);
            }
            c2692.m7392();
            if (c2692.m7398() && C3069.f9284 >= 23) {
                c2692.m7390("/data/data/" + c2692.f7339 + InternalZipConstants.ZIP_FILE_SEPARATOR);
            }
            c2692.m7405();
            c2692.m7394();
            C2604.m7253(c2692.f7312);
            C3069.f9309 = Boolean.FALSE;
            C2604.m7016();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C3069.f9309 = Boolean.FALSE;
        C2604.m7016();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m5490(String str) {
        f5345 += str + "\n";
    }
}
