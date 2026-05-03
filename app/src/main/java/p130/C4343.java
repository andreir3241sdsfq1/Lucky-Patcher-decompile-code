package p130;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: renamed from: ᵎᵎ.ᵔᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4343 implements InterfaceC4321 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ViewOverlay f11877;

    C4343(View view) {
        this.f11877 = view.getOverlay();
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʼ */
    public void mo9623(Drawable drawable) {
        this.f11877.add(drawable);
    }

    @Override // p130.InterfaceC4321
    /* JADX INFO: renamed from: ʾ */
    public void mo9624(Drawable drawable) {
        this.f11877.remove(drawable);
    }
}
