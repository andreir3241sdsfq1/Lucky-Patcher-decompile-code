package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0830 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final InterfaceC0832 f2957;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C0831 f2958 = new C0831();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final List<View> f2959 = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʼ$ʻ, reason: contains not printable characters */
    static class C0831 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        long f2960 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        C0831 f2961;

        C0831() {
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private void m3228() {
            if (this.f2961 == null) {
                this.f2961 = new C0831();
            }
        }

        public String toString() {
            if (this.f2961 == null) {
                return Long.toBinaryString(this.f2960);
            }
            return this.f2961.toString() + "xx" + Long.toBinaryString(this.f2960);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3229(int i) {
            if (i < 64) {
                this.f2960 &= (1 << i) ^ (-1);
                return;
            }
            C0831 c0831 = this.f2961;
            if (c0831 != null) {
                c0831.m3229(i - 64);
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int m3230(int i) {
            C0831 c0831 = this.f2961;
            return c0831 == null ? i >= 64 ? Long.bitCount(this.f2960) : Long.bitCount(this.f2960 & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f2960 & ((1 << i) - 1)) : c0831.m3230(i - 64) + Long.bitCount(this.f2960);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean m3231(int i) {
            if (i < 64) {
                return (this.f2960 & (1 << i)) != 0;
            }
            m3228();
            return this.f2961.m3231(i - 64);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3232(int i, boolean z) {
            if (i >= 64) {
                m3228();
                this.f2961.m3232(i - 64, z);
                return;
            }
            long j = this.f2960;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f2960 = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                m3235(i);
            } else {
                m3229(i);
            }
            if (z2 || this.f2961 != null) {
                m3228();
                this.f2961.m3232(0, z2);
            }
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean m3233(int i) {
            if (i >= 64) {
                m3228();
                return this.f2961.m3233(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f2960;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.f2960 = j3;
            long j4 = j - 1;
            this.f2960 = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            C0831 c0831 = this.f2961;
            if (c0831 != null) {
                if (c0831.m3231(0)) {
                    m3235(63);
                }
                this.f2961.m3233(0);
            }
            return z;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        void m3234() {
            this.f2960 = 0L;
            C0831 c0831 = this.f2961;
            if (c0831 != null) {
                c0831.m3234();
            }
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m3235(int i) {
            if (i < 64) {
                this.f2960 |= 1 << i;
            } else {
                m3228();
                this.f2961.m3235(i - 64);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ʼ$ʼ, reason: contains not printable characters */
    interface InterfaceC0832 {
        /* JADX INFO: renamed from: ʻ */
        View mo2796(int i);

        /* JADX INFO: renamed from: ʼ */
        void mo2797(View view);

        /* JADX INFO: renamed from: ʽ */
        void mo2798(int i);

        /* JADX INFO: renamed from: ʾ */
        void mo2799();

        /* JADX INFO: renamed from: ʿ */
        RecyclerView.AbstractC0781 mo2800(View view);

        /* JADX INFO: renamed from: ˆ */
        void mo2801(int i);

        /* JADX INFO: renamed from: ˈ */
        void mo2802(View view);

        /* JADX INFO: renamed from: ˉ */
        void mo2803(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* JADX INFO: renamed from: ˊ */
        void mo2804(View view, int i);

        /* JADX INFO: renamed from: ˋ */
        int mo2805(View view);

        /* JADX INFO: renamed from: ˎ */
        int mo2806();
    }

    C0830(InterfaceC0832 interfaceC0832) {
        this.f2957 = interfaceC0832;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int m3208(int i) {
        if (i < 0) {
            return -1;
        }
        int iMo2806 = this.f2957.mo2806();
        int i2 = i;
        while (i2 < iMo2806) {
            int iM3230 = i - (i2 - this.f2958.m3230(i2));
            if (iM3230 == 0) {
                while (this.f2958.m3231(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iM3230;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m3209(View view) {
        this.f2959.add(view);
        this.f2957.mo2797(view);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean m3210(View view) {
        if (!this.f2959.remove(view)) {
            return false;
        }
        this.f2957.mo2802(view);
        return true;
    }

    public String toString() {
        return this.f2958.toString() + ", hidden list:" + this.f2959.size();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m3211(View view, int i, boolean z) {
        int iMo2806 = i < 0 ? this.f2957.mo2806() : m3208(i);
        this.f2958.m3232(iMo2806, z);
        if (z) {
            m3209(view);
        }
        this.f2957.mo2804(view, iMo2806);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m3212(View view, boolean z) {
        m3211(view, -1, z);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m3213(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iMo2806 = i < 0 ? this.f2957.mo2806() : m3208(i);
        this.f2958.m3232(iMo2806, z);
        if (z) {
            m3209(view);
        }
        this.f2957.mo2803(view, iMo2806, layoutParams);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m3214(int i) {
        int iM3208 = m3208(i);
        this.f2958.m3233(iM3208);
        this.f2957.mo2801(iM3208);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    View m3215(int i) {
        int size = this.f2959.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f2959.get(i2);
            RecyclerView.AbstractC0781 abstractC0781Mo2800 = this.f2957.mo2800(view);
            if (abstractC0781Mo2800.m2775() == i && !abstractC0781Mo2800.m2785() && !abstractC0781Mo2800.m2787()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    View m3216(int i) {
        return this.f2957.mo2796(m3208(i));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int m3217() {
        return this.f2957.mo2806() - this.f2959.size();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    View m3218(int i) {
        return this.f2957.mo2796(i);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int m3219() {
        return this.f2957.mo2806();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m3220(View view) {
        int iMo2805 = this.f2957.mo2805(view);
        if (iMo2805 >= 0) {
            this.f2958.m3235(iMo2805);
            m3209(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int m3221(View view) {
        int iMo2805 = this.f2957.mo2805(view);
        if (iMo2805 == -1 || this.f2958.m3231(iMo2805)) {
            return -1;
        }
        return iMo2805 - this.f2958.m3230(iMo2805);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    boolean m3222(View view) {
        return this.f2959.contains(view);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    void m3223() {
        this.f2958.m3234();
        for (int size = this.f2959.size() - 1; size >= 0; size--) {
            this.f2957.mo2802(this.f2959.get(size));
            this.f2959.remove(size);
        }
        this.f2957.mo2799();
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    void m3224(View view) {
        int iMo2805 = this.f2957.mo2805(view);
        if (iMo2805 < 0) {
            return;
        }
        if (this.f2958.m3233(iMo2805)) {
            m3210(view);
        }
        this.f2957.mo2798(iMo2805);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m3225(int i) {
        int iM3208 = m3208(i);
        View viewMo2796 = this.f2957.mo2796(iM3208);
        if (viewMo2796 == null) {
            return;
        }
        if (this.f2958.m3233(iM3208)) {
            m3210(viewMo2796);
        }
        this.f2957.mo2798(iM3208);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    boolean m3226(View view) {
        int iMo2805 = this.f2957.mo2805(view);
        if (iMo2805 == -1) {
            m3210(view);
            return true;
        }
        if (!this.f2958.m3231(iMo2805)) {
            return false;
        }
        this.f2958.m3233(iMo2805);
        m3210(view);
        this.f2957.mo2798(iMo2805);
        return true;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m3227(View view) {
        int iMo2805 = this.f2957.mo2805(view);
        if (iMo2805 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f2958.m3231(iMo2805)) {
            this.f2958.m3229(iMo2805);
            m3210(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }
}
