package p063;

import android.content.Context;
import android.graphics.Color;
import p053.C2796;
import p060.C2841;
import p068.C2851;
import p137.C4416;

/* JADX INFO: renamed from: ʽˎ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2844 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final boolean f8771;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f8772;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f8773;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final float f8774;

    public C2844(Context context) {
        this.f8771 = C2851.m7590(context, C2796.f8162, false);
        this.f8772 = C2841.m7569(context, C2796.f8161, 0);
        this.f8773 = C2841.m7569(context, C2796.f8159, 0);
        this.f8774 = context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean m7577(int i) {
        return C4416.m9883(i, 255) == this.f8773;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public float m7578(float f) {
        if (this.f8774 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m7579(int i, float f) {
        float fM7578 = m7578(f);
        return C4416.m9883(C2841.m7574(C4416.m9883(i, 255), this.f8772, fM7578), Color.alpha(i));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m7580(int i, float f) {
        return (this.f8771 && m7577(i)) ? m7579(i, f) : i;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m7581() {
        return this.f8771;
    }
}
