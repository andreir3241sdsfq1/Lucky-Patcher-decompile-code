package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0754 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Map<String, Object> f2616 = new HashMap();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private volatile boolean f2617 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m2462(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final void m2463() {
        this.f2617 = true;
        Map<String, Object> map = this.f2616;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator<Object> it = this.f2616.values().iterator();
                    while (it.hasNext()) {
                        m2462(it.next());
                    }
                } finally {
                }
            }
        }
        mo2213();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    <T> T m2464(String str) {
        T t;
        Map<String, Object> map = this.f2616;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.f2616.get(str);
        }
        return t;
    }

    /* JADX INFO: renamed from: ʾ */
    protected void mo2213() {
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    <T> T m2465(String str, T t) {
        Object obj;
        synchronized (this.f2616) {
            try {
                obj = this.f2616.get(str);
                if (obj == null) {
                    this.f2616.put(str, t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            t = (T) obj;
        }
        if (this.f2617) {
            m2462(t);
        }
        return t;
    }
}
