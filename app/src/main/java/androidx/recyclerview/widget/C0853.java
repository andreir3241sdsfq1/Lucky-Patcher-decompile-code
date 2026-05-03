package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0853 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f3065;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f3066;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    int f3067;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int f3068;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean f3071;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean f3072;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    boolean f3064 = true;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f3069 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f3070 = 0;

    C0853() {
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3065 + ", mCurrentPosition=" + this.f3066 + ", mItemDirection=" + this.f3067 + ", mLayoutDirection=" + this.f3068 + ", mStartLine=" + this.f3069 + ", mEndLine=" + this.f3070 + '}';
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    boolean m3286(RecyclerView.C0803 c0803) {
        int i = this.f3066;
        return i >= 0 && i < c0803.m2987();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    View m3287(RecyclerView.C0810 c0810) {
        View viewM3038 = c0810.m3038(this.f3066);
        this.f3066 += this.f3067;
        return viewM3038;
    }
}
