package p115;

import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: renamed from: ˏ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4135<K, V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final LinkedHashMap<K, V> f11148;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f11149;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f11150;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11151;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f11152;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f11153;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f11154;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f11155;

    public C4135(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f11150 = i;
        this.f11148 = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m9139(K k, V v) {
        int iM9144 = m9144(k, v);
        if (iM9144 >= 0) {
            return iM9144;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.f11154;
            i2 = this.f11155 + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f11150), Integer.valueOf(this.f11154), Integer.valueOf(this.f11155), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected V m9140(K k) {
        return null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final V m9142(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.f11148.get(k);
                if (v != null) {
                    this.f11154++;
                    return v;
                }
                this.f11155++;
                V vM9140 = m9140(k);
                if (vM9140 == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f11152++;
                        vPut = this.f11148.put(k, vM9140);
                        if (vPut != null) {
                            this.f11148.put(k, vPut);
                        } else {
                            this.f11149 += m9139(k, vM9140);
                        }
                    } finally {
                    }
                }
                if (vPut != null) {
                    m9141(false, k, vM9140, vPut);
                    return vPut;
                }
                m9145(this.f11150);
                return vM9140;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final V m9143(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f11151++;
                this.f11149 += m9139(k, v);
                vPut = this.f11148.put(k, v);
                if (vPut != null) {
                    this.f11149 -= m9139(k, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            m9141(false, k, vPut, v);
        }
        m9145(this.f11150);
        return vPut;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected int m9144(K k, V v) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9145(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f11149     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L55
            java.util.LinkedHashMap<K, V> r0 = r4.f11148     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r4.f11149     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L55
            goto L14
        L12:
            r5 = move-exception
            goto L74
        L14:
            int r0 = r4.f11149     // Catch: java.lang.Throwable -> L12
            if (r0 <= r5) goto L53
            java.util.LinkedHashMap<K, V> r0 = r4.f11148     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L53
        L21:
            java.util.LinkedHashMap<K, V> r0 = r4.f11148     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r4.f11148     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f11149     // Catch: java.lang.Throwable -> L12
            int r3 = r4.m9139(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r3
            r4.f11149 = r2     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f11153     // Catch: java.lang.Throwable -> L12
            r3 = 1
            int r2 = r2 + r3
            r4.f11153 = r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r4.m9141(r3, r1, r0, r2)
            goto L0
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            return
        L55:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r5     // Catch: java.lang.Throwable -> L12
        L74:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            goto L77
        L76:
            throw r5
        L77:
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: p115.C4135.m9145(int):void");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected void m9141(boolean z, K k, V v, V v2) {
    }
}
