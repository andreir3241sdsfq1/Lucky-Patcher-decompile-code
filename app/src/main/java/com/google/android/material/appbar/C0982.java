package com.google.android.material.appbar;

import android.view.View;
import p028.C2377;

/* JADX INFO: renamed from: com.google.android.material.appbar.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0982 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final View f3373;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f3374;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f3375;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f3376;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f3377;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3378 = true;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f3379 = true;

    public C0982(View view) {
        this.f3373 = view;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m3685() {
        View view = this.f3373;
        C2377.m6300(view, this.f3376 - (view.getTop() - this.f3374));
        View view2 = this.f3373;
        C2377.m6299(view2, this.f3377 - (view2.getLeft() - this.f3375));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m3686() {
        return this.f3376;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m3687() {
        this.f3374 = this.f3373.getTop();
        this.f3375 = this.f3373.getLeft();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m3688(int i) {
        if (!this.f3379 || this.f3377 == i) {
            return false;
        }
        this.f3377 = i;
        m3685();
        return true;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m3689(int i) {
        if (!this.f3378 || this.f3376 == i) {
            return false;
        }
        this.f3376 = i;
        m3685();
        return true;
    }
}
