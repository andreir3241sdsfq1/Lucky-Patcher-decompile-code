package p130;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: renamed from: ᵎᵎ.ʻי, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4274 implements InterfaceC4275 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final WindowId f11734;

    C4274(View view) {
        this.f11734 = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C4274) && ((C4274) obj).f11734.equals(this.f11734);
    }

    public int hashCode() {
        return this.f11734.hashCode();
    }
}
