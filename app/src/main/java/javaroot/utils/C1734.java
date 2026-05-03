package javaroot.utils;

import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p042.C2735;
import p042.C2736;
import p085.C3069;

/* JADX INFO: renamed from: javaroot.utils.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1734 {

    /* JADX INFO: renamed from: javaroot.utils.ˏ$ʻ, reason: contains not printable characters */
    class C1735 {
        C1735() {
        }
    }

    public static void main(String[] strArr) {
        C2604.m7291(new C1735());
        String[] strArrM7131 = C2604.m7131();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : strArrM7131) {
            try {
                C2604.m7250(new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344), new String(C2735.m7444(strArr[0])));
                new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344).setLastModified(jCurrentTimeMillis);
            } catch (C2736 e) {
                e.printStackTrace();
            }
            C2604.m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
        }
    }
}
