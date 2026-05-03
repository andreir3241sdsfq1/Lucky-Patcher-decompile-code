package p068;

import android.graphics.Typeface;

/* JADX INFO: renamed from: ʽٴ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2849 extends AbstractC2857 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Typeface f8779;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final InterfaceC2850 f8780;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f8781;

    /* JADX INFO: renamed from: ʽٴ.ʻ$ʻ, reason: contains not printable characters */
    public interface InterfaceC2850 {
        /* JADX INFO: renamed from: ʻ */
        void mo4470(Typeface typeface);
    }

    public C2849(InterfaceC2850 interfaceC2850, Typeface typeface) {
        this.f8779 = typeface;
        this.f8780 = interfaceC2850;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m7587(Typeface typeface) {
        if (this.f8781) {
            return;
        }
        this.f8780.mo4470(typeface);
    }

    @Override // p068.AbstractC2857
    /* JADX INFO: renamed from: ʻ */
    public void mo3951(int i) {
        m7587(this.f8779);
    }

    @Override // p068.AbstractC2857
    /* JADX INFO: renamed from: ʼ */
    public void mo3952(Typeface typeface, boolean z) {
        m7587(typeface);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m7588() {
        this.f8781 = true;
    }
}
