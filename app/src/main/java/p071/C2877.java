package p071;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ʽᵎ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2877 implements InterfaceC2866 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final float f8885;

    public C2877(float f) {
        this.f8885 = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2877) && this.f8885 == ((C2877) obj).f8885;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8885)});
    }

    @Override // p071.InterfaceC2866
    /* JADX INFO: renamed from: ʻ */
    public float mo7622(RectF rectF) {
        return this.f8885 * rectF.height();
    }
}
