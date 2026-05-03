package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: ʻ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1823 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Set<InterfaceC1824> f5887 = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private volatile Context f5888;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5511(InterfaceC1824 interfaceC1824) {
        if (this.f5888 != null) {
            interfaceC1824.mo3(this.f5888);
        }
        this.f5887.add(interfaceC1824);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m5512() {
        this.f5888 = null;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m5513(Context context) {
        this.f5888 = context;
        Iterator<InterfaceC1824> it = this.f5887.iterator();
        while (it.hasNext()) {
            it.next().mo3(context);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public Context m5514() {
        return this.f5888;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5515(InterfaceC1824 interfaceC1824) {
        this.f5887.remove(interfaceC1824);
    }
}
