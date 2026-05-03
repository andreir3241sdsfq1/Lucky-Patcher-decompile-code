package p130;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: ᵎᵎ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4324 implements TypeEvaluator<Rect> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Rect f11818;

    C4324() {
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left + ((int) ((rect2.left - r0) * f));
        int i2 = rect.top + ((int) ((rect2.top - r1) * f));
        int i3 = rect.right + ((int) ((rect2.right - r2) * f));
        int i4 = rect.bottom + ((int) ((rect2.bottom - r6) * f));
        Rect rect3 = this.f11818;
        if (rect3 == null) {
            return new Rect(i, i2, i3, i4);
        }
        rect3.set(i, i2, i3, i4);
        return this.f11818;
    }
}
