package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0869 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final InterfaceC0871 f3098;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C0870 f3099 = new C0870();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ٴ$ʻ, reason: contains not printable characters */
    static class C0870 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f3100 = 0;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f3101;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f3102;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f3103;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f3104;

        C0870() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m3371(int i) {
            this.f3100 = i | this.f3100;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean m3372() {
            int i = this.f3100;
            if ((i & 7) != 0 && (i & m3373(this.f3103, this.f3101)) == 0) {
                return false;
            }
            int i2 = this.f3100;
            if ((i2 & 112) != 0 && (i2 & (m3373(this.f3103, this.f3102) << 4)) == 0) {
                return false;
            }
            int i3 = this.f3100;
            if ((i3 & 1792) != 0 && (i3 & (m3373(this.f3104, this.f3101) << 8)) == 0) {
                return false;
            }
            int i4 = this.f3100;
            return (i4 & 28672) == 0 || (i4 & (m3373(this.f3104, this.f3102) << 12)) != 0;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int m3373(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m3374() {
            this.f3100 = 0;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m3375(int i, int i2, int i3, int i4) {
            this.f3101 = i;
            this.f3102 = i2;
            this.f3103 = i3;
            this.f3104 = i4;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ٴ$ʼ, reason: contains not printable characters */
    interface InterfaceC0871 {
        /* JADX INFO: renamed from: ʻ */
        View mo2974(int i);

        /* JADX INFO: renamed from: ʼ */
        int mo2975();

        /* JADX INFO: renamed from: ʽ */
        int mo2976();

        /* JADX INFO: renamed from: ʾ */
        int mo2977(View view);

        /* JADX INFO: renamed from: ʿ */
        int mo2978(View view);
    }

    C0869(InterfaceC0871 interfaceC0871) {
        this.f3098 = interfaceC0871;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    View m3369(int i, int i2, int i3, int i4) {
        int iMo2976 = this.f3098.mo2976();
        int iMo2975 = this.f3098.mo2975();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewMo2974 = this.f3098.mo2974(i);
            this.f3099.m3375(iMo2976, iMo2975, this.f3098.mo2978(viewMo2974), this.f3098.mo2977(viewMo2974));
            if (i3 != 0) {
                this.f3099.m3374();
                this.f3099.m3371(i3);
                if (this.f3099.m3372()) {
                    return viewMo2974;
                }
            }
            if (i4 != 0) {
                this.f3099.m3374();
                this.f3099.m3371(i4);
                if (this.f3099.m3372()) {
                    view = viewMo2974;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    boolean m3370(View view, int i) {
        this.f3099.m3375(this.f3098.mo2976(), this.f3098.mo2975(), this.f3098.mo2978(view), this.f3098.mo2977(view));
        if (i == 0) {
            return false;
        }
        this.f3099.m3374();
        this.f3099.m3371(i);
        return this.f3099.m3372();
    }
}
