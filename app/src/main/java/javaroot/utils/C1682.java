package javaroot.utils;

/* JADX INFO: renamed from: javaroot.utils.ʼˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1682 {

    /* JADX INFO: renamed from: javaroot.utils.ʼˆ$ʻ, reason: contains not printable characters */
    class C1683 {
        C1683() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r7) {
        /*
            javaroot.utils.ʼˆ$ʻ r7 = new javaroot.utils.ʼˆ$ʻ
            r7.<init>()
            p037.C2604.m7291(r7)
            java.lang.String r7 = "/data/app/"
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L69
            r1.<init>(r7)     // Catch: java.lang.Exception -> L69
            boolean r7 = r1.exists()     // Catch: java.lang.Exception -> L69
            if (r7 == 0) goto L84
            java.io.File[] r7 = r1.listFiles()     // Catch: java.lang.Exception -> L69
            int r1 = r7.length     // Catch: java.lang.Exception -> L69
            r2 = 0
        L1c:
            if (r0 >= r1) goto L67
            r3 = r7[r0]     // Catch: java.lang.Exception -> L61
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L61
            java.lang.String r5 = "apk"
            java.lang.String r4 = p037.C2604.m7335(r4, r5)     // Catch: java.lang.Exception -> L61
            java.io.File r5 = new java.io.File     // Catch: java.lang.Exception -> L61
            r5.<init>(r4)     // Catch: java.lang.Exception -> L61
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L61
            java.lang.String r4 = r4.toLowerCase()     // Catch: java.lang.Exception -> L61
            java.lang.String r6 = ".odex"
            boolean r4 = r4.endsWith(r6)     // Catch: java.lang.Exception -> L61
            if (r4 == 0) goto L64
            boolean r4 = r5.exists()     // Catch: java.lang.Exception -> L61
            if (r4 != 0) goto L64
            r3.delete()     // Catch: java.lang.Exception -> L61
            java.io.PrintStream r4 = java.lang.System.out     // Catch: java.lang.Exception -> L61
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L61
            r5.<init>()     // Catch: java.lang.Exception -> L61
            r5.append(r3)     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = "|"
            r5.append(r3)     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Exception -> L61
            r4.println(r3)     // Catch: java.lang.Exception -> L61
            int r2 = r2 + 1
            goto L64
        L61:
            r7 = move-exception
            r0 = r2
            goto L6a
        L64:
            int r0 = r0 + 1
            goto L1c
        L67:
            r0 = r2
            goto L84
        L69:
            r7 = move-exception
        L6a:
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Exception e"
            r2.append(r3)
            java.lang.String r7 = r7.toString()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r1.println(r7)
        L84:
            if (r0 <= 0) goto L8d
            java.io.PrintStream r7 = java.lang.System.out
            java.lang.String r0 = "Unused ODEX in /data/app/ removed!"
            r7.println(r0)
        L8d:
            p037.C2604.m7016()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: javaroot.utils.C1682.main(java.lang.String[]):void");
    }
}
