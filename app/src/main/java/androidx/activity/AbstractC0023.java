package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.activity.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0023 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f62;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private CopyOnWriteArrayList<InterfaceC0020> f63 = new CopyOnWriteArrayList<>();

    public AbstractC0023(boolean z) {
        this.f62 = z;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m41(InterfaceC0020 interfaceC0020) {
        this.f63.add(interfaceC0020);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract void mo42();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final boolean m43() {
        return this.f62;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final void m44() {
        Iterator<InterfaceC0020> it = this.f63.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m45(InterfaceC0020 interfaceC0020) {
        this.f63.remove(interfaceC0020);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final void m46(boolean z) {
        this.f62 = z;
    }
}
