package p071;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ʽᵎ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2865 implements InterfaceC2866 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC2866 f8833;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final float f8834;

    public C2865(float f, InterfaceC2866 interfaceC2866) {
        while (interfaceC2866 instanceof C2865) {
            interfaceC2866 = ((C2865) interfaceC2866).f8833;
            f += ((C2865) interfaceC2866).f8834;
        }
        this.f8833 = interfaceC2866;
        this.f8834 = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2865)) {
            return false;
        }
        C2865 c2865 = (C2865) obj;
        return this.f8833.equals(c2865.f8833) && this.f8834 == c2865.f8834;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8833, Float.valueOf(this.f8834)});
    }

    @Override // p071.InterfaceC2866
    /* JADX INFO: renamed from: ʻ */
    public float mo7622(RectF rectF) {
        return Math.max(0.0f, this.f8833.mo7622(rectF) + this.f8834);
    }
}
