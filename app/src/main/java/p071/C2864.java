package p071;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ʽᵎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2864 implements InterfaceC2866 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final float f8832;

    public C2864(float f) {
        this.f8832 = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2864) && this.f8832 == ((C2864) obj).f8832;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8832)});
    }

    @Override // p071.InterfaceC2866
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public float mo7622(RectF rectF) {
        return this.f8832;
    }
}
