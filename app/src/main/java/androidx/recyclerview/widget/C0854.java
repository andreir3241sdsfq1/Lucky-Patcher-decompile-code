package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0854 extends RecyclerView.AbstractC0815 {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected PointF f3075;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final DisplayMetrics f3076;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private float f3078;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final LinearInterpolator f3073 = new LinearInterpolator();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected final DecelerateInterpolator f3074 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f3077 = false;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected int f3079 = 0;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected int f3080 = 0;

    public C0854(Context context) {
        this.f3076 = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private float m3288() {
        if (!this.f3077) {
            this.f3078 = mo3295(this.f3076);
            this.f3077 = true;
        }
        return this.f3078;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private int m3289(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    protected void m3290(RecyclerView.AbstractC0815.C0816 c0816) {
        PointF pointFM3054 = m3054(m3059());
        if (pointFM3054 == null || (pointFM3054.x == 0.0f && pointFM3054.y == 0.0f)) {
            c0816.m3074(m3059());
            m3071();
            return;
        }
        m3062(pointFM3054);
        this.f3075 = pointFM3054;
        this.f3079 = (int) (pointFM3054.x * 10000.0f);
        this.f3080 = (int) (pointFM3054.y * 10000.0f);
        c0816.m3076((int) (this.f3079 * 1.2f), (int) (this.f3080 * 1.2f), (int) (mo3297(10000) * 1.2f), this.f3073);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815
    /* JADX INFO: renamed from: ˏ */
    protected void mo3065(int i, int i2, RecyclerView.C0803 c0803, RecyclerView.AbstractC0815.C0816 c0816) {
        if (m3056() == 0) {
            m3071();
            return;
        }
        this.f3079 = m3289(this.f3079, i);
        int iM3289 = m3289(this.f3080, i2);
        this.f3080 = iM3289;
        if (this.f3079 == 0 && iM3289 == 0) {
            m3290(c0816);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815
    /* JADX INFO: renamed from: ˑ */
    protected void mo3066() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815
    /* JADX INFO: renamed from: י */
    protected void mo3067() {
        this.f3080 = 0;
        this.f3079 = 0;
        this.f3075 = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0815
    /* JADX INFO: renamed from: ـ */
    protected void mo3068(View view, RecyclerView.C0803 c0803, RecyclerView.AbstractC0815.C0816 c0816) {
        int iM3293 = m3293(view, m3298());
        int iM3294 = m3294(view, m3291());
        int iM3296 = m3296((int) Math.sqrt((iM3293 * iM3293) + (iM3294 * iM3294)));
        if (iM3296 > 0) {
            c0816.m3076(-iM3293, -iM3294, iM3296, this.f3074);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected int m3291() {
        PointF pointF = this.f3075;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public int m3292(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public int m3293(View view, int i) {
        RecyclerView.AbstractC0796 abstractC0796M3058 = m3058();
        if (abstractC0796M3058 == null || !abstractC0796M3058.mo2600()) {
            return 0;
        }
        RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
        return m3292(abstractC0796M3058.m2966(view) - ((ViewGroup.MarginLayoutParams) c0801).leftMargin, abstractC0796M3058.m2967(view) + ((ViewGroup.MarginLayoutParams) c0801).rightMargin, abstractC0796M3058.m2887(), abstractC0796M3058.m2895() - abstractC0796M3058.m2888(), i);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int m3294(View view, int i) {
        RecyclerView.AbstractC0796 abstractC0796M3058 = m3058();
        if (abstractC0796M3058 == null || !abstractC0796M3058.mo2601()) {
            return 0;
        }
        RecyclerView.C0801 c0801 = (RecyclerView.C0801) view.getLayoutParams();
        return m3292(abstractC0796M3058.m2968(view) - ((ViewGroup.MarginLayoutParams) c0801).topMargin, abstractC0796M3058.m2958(view) + ((ViewGroup.MarginLayoutParams) c0801).bottomMargin, abstractC0796M3058.m2889(), abstractC0796M3058.m2962() - abstractC0796M3058.m2886(), i);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    protected float mo3295(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    protected int m3296(int i) {
        double dMo3297 = mo3297(i);
        Double.isNaN(dMo3297);
        return (int) Math.ceil(dMo3297 / 0.3356d);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    protected int mo3297(int i) {
        return (int) Math.ceil(Math.abs(i) * m3288());
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    protected int m3298() {
        PointF pointF = this.f3075;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
