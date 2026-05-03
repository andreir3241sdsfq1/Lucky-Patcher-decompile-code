package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: androidx.lifecycle.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0761 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final HashMap<String, AbstractC0754> f2623 = new HashMap<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final void m2470() {
        Iterator<AbstractC0754> it = this.f2623.values().iterator();
        while (it.hasNext()) {
            it.next().m2463();
        }
        this.f2623.clear();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final AbstractC0754 m2471(String str) {
        return this.f2623.get(str);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Set<String> m2472() {
        return new HashSet(this.f2623.keySet());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final void m2473(String str, AbstractC0754 abstractC0754) {
        AbstractC0754 abstractC0754Put = this.f2623.put(str, abstractC0754);
        if (abstractC0754Put != null) {
            abstractC0754Put.mo2213();
        }
    }
}
