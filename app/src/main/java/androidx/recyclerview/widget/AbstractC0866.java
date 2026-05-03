package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0866 extends RecyclerView.AbstractC0790 {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean f3092 = true;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ʻ */
    public boolean mo2841(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932) {
        int i;
        int i2;
        return (c0793 == null || ((i = c0793.f2808) == (i2 = c07932.f2808) && c0793.f2809 == c07932.f2809)) ? mo3245(abstractC0781) : mo3248(abstractC0781, i, c0793.f2809, i2, c07932.f2809);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public final void m3347(RecyclerView.AbstractC0781 abstractC0781, boolean z) {
        m3353(abstractC0781, z);
        m2847(abstractC0781);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ʼ */
    public boolean mo2842(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0781 abstractC07812, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932) {
        int i;
        int i2;
        int i3 = c0793.f2808;
        int i4 = c0793.f2809;
        if (abstractC07812.m2769()) {
            int i5 = c0793.f2808;
            i2 = c0793.f2809;
            i = i5;
        } else {
            i = c07932.f2808;
            i2 = c07932.f2809;
        }
        return mo3247(abstractC0781, abstractC07812, i3, i4, i, i2);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public final void m3348(RecyclerView.AbstractC0781 abstractC0781) {
        m3355(abstractC0781);
        m2847(abstractC0781);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ʽ */
    public boolean mo2843(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932) {
        int i = c0793.f2808;
        int i2 = c0793.f2809;
        View view = abstractC0781.f2779;
        int left = c07932 == null ? view.getLeft() : c07932.f2808;
        int top = c07932 == null ? view.getTop() : c07932.f2809;
        if (abstractC0781.m2787() || (i == left && i2 == top)) {
            return mo3249(abstractC0781);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo3248(abstractC0781, i, i2, left, top);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public final void m3349(RecyclerView.AbstractC0781 abstractC0781, boolean z) {
        m3356(abstractC0781, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ʾ */
    public boolean mo2844(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0790.C0793 c0793, RecyclerView.AbstractC0790.C0793 c07932) {
        int i = c0793.f2808;
        int i2 = c07932.f2808;
        if (i != i2 || c0793.f2809 != c07932.f2809) {
            return mo3248(abstractC0781, i, c0793.f2809, i2, c07932.f2809);
        }
        m3348(abstractC0781);
        return false;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public final void m3350(RecyclerView.AbstractC0781 abstractC0781) {
        m3357(abstractC0781);
        m2847(abstractC0781);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public final void m3351(RecyclerView.AbstractC0781 abstractC0781) {
        m3358(abstractC0781);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0790
    /* JADX INFO: renamed from: ˆ */
    public boolean mo2845(RecyclerView.AbstractC0781 abstractC0781) {
        return !this.f3092 || abstractC0781.m2785();
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public void m3352(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public void m3353(RecyclerView.AbstractC0781 abstractC0781, boolean z) {
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public void m3354(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void m3355(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public void m3356(RecyclerView.AbstractC0781 abstractC0781, boolean z) {
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public void m3357(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public void m3358(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public void m3359(RecyclerView.AbstractC0781 abstractC0781) {
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public final void m3360(RecyclerView.AbstractC0781 abstractC0781) {
        m3359(abstractC0781);
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public final void m3361(RecyclerView.AbstractC0781 abstractC0781) {
        m3352(abstractC0781);
        m2847(abstractC0781);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public final void m3362(RecyclerView.AbstractC0781 abstractC0781) {
        m3354(abstractC0781);
    }

    /* JADX INFO: renamed from: ﹳ */
    public abstract boolean mo3245(RecyclerView.AbstractC0781 abstractC0781);

    /* JADX INFO: renamed from: ﹶ */
    public abstract boolean mo3247(RecyclerView.AbstractC0781 abstractC0781, RecyclerView.AbstractC0781 abstractC07812, int i, int i2, int i3, int i4);

    /* JADX INFO: renamed from: ﾞ */
    public abstract boolean mo3248(RecyclerView.AbstractC0781 abstractC0781, int i, int i2, int i3, int i4);

    /* JADX INFO: renamed from: ﾞﾞ */
    public abstract boolean mo3249(RecyclerView.AbstractC0781 abstractC0781);
}
