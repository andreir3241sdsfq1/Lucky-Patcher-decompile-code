package p130;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: renamed from: ᵎᵎ.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4323 implements InterfaceC4297 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ViewGroupOverlay f11817;

    C4323(ViewGroup viewGroup) {
        this.f11817 = viewGroup.getOverlay();
    }

    @Override // p130.InterfaceC4297
    /* JADX INFO: renamed from: ʻ */
    public void mo9587(View view) {
        this.f11817.add(view);
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʼ */
    public void mo9623(Drawable drawable) {
        this.f11817.add(drawable);
    }

    @Override // p130.InterfaceC4297
    /* JADX INFO: renamed from: ʽ */
    public void mo9588(View view) {
        this.f11817.remove(view);
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʾ */
    public void mo9624(Drawable drawable) {
        this.f11817.remove(drawable);
    }
}
