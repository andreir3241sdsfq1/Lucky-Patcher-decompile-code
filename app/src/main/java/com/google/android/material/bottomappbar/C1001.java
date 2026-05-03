package com.google.android.material.bottomappbar;

import p071.C2869;
import p071.C2892;

/* JADX INFO: renamed from: com.google.android.material.bottomappbar.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1001 extends C2869 implements Cloneable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private float f3442;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private float f3443;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f3444;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float f3445;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private float f3446;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float f3447;

    @Override // p071.C2869
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo3758(float f, float f2, float f3, C2892 c2892) {
        float f4;
        float f5;
        float f6 = this.f3444;
        if (f6 == 0.0f) {
            c2892.m7790(f, 0.0f);
            return;
        }
        float f7 = ((this.f3443 * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.f3442;
        float f9 = f2 + this.f3446;
        float f10 = (this.f3445 * f3) + ((1.0f - f3) * f7);
        if (f10 / f7 >= 1.0f) {
            c2892.m7790(f, 0.0f);
            return;
        }
        float f11 = this.f3447;
        float f12 = f11 * f3;
        boolean z = f11 == -1.0f || Math.abs((f11 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = f10;
            f5 = 0.0f;
        } else {
            f5 = 1.75f;
            f4 = 0.0f;
        }
        float f13 = f7 + f8;
        float f14 = f4 + f8;
        float fSqrt = (float) Math.sqrt((f13 * f13) - (f14 * f14));
        float f15 = f9 - fSqrt;
        float f16 = f9 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f14));
        float f17 = (90.0f - degrees) + f5;
        c2892.m7790(f15, 0.0f);
        float f18 = f8 * 2.0f;
        c2892.m7782(f15 - f8, 0.0f, f15 + f8, f18, 270.0f, degrees);
        if (z) {
            c2892.m7782(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f17, (f17 * 2.0f) - 180.0f);
        } else {
            float f19 = this.f3443;
            float f20 = f12 * 2.0f;
            float f21 = f9 - f7;
            c2892.m7782(f21, -(f12 + f19), f21 + f19 + f20, f19 + f12, 180.0f - f17, ((f17 * 2.0f) - 180.0f) / 2.0f);
            float f22 = f9 + f7;
            float f23 = this.f3443;
            c2892.m7790(f22 - ((f23 / 2.0f) + f12), f23 + f12);
            float f24 = this.f3443;
            c2892.m7782(f22 - (f20 + f24), -(f12 + f24), f22, f24 + f12, 90.0f, f17 - 90.0f);
        }
        c2892.m7782(f16 - f8, 0.0f, f16 + f8, f18, 270.0f - degrees, degrees);
        c2892.m7790(f, 0.0f);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    float m3759() {
        return this.f3445;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public float m3760() {
        return this.f3447;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    float m3761() {
        return this.f3443;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    float m3762() {
        return this.f3442;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public float m3763() {
        return this.f3444;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    void m3764(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f3445 = f;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m3765(float f) {
        this.f3447 = f;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void m3766(float f) {
        this.f3443 = f;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void m3767(float f) {
        this.f3442 = f;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m3768(float f) {
        this.f3444 = f;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void m3769(float f) {
        this.f3446 = f;
    }
}
