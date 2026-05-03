package p034;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: ʼˉ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2551 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m6821(File file, File file2) throws IOException {
        C2554 c2554;
        C2553 c2553 = null;
        try {
            C2553 c25532 = new C2553(file);
            try {
                c2554 = new C2554(file2);
                try {
                    c2554.m6883();
                    Iterator<C2552> it = c25532.m6868().iterator();
                    while (it.hasNext()) {
                        c2554.m6882(it.next(), c25532);
                    }
                    m6822(c25532);
                } catch (Throwable th) {
                    th = th;
                    c2553 = c25532;
                    try {
                        th.printStackTrace();
                        m6822(c2553);
                    } catch (Throwable th2) {
                        m6822(c2553);
                        m6822(c2554);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c2554 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            c2554 = null;
        }
        m6822(c2554);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m6822(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
