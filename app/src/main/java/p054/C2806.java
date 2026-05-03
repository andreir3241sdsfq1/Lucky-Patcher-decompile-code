package p054;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p110.C4101;
import p110.C4102;
import p110.C4103;

/* JADX INFO: renamed from: ʽʼ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2806 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final TimeInterpolator f8726 = new LinearInterpolator();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final TimeInterpolator f8727 = new C4102();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final TimeInterpolator f8728 = new C4101();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static final TimeInterpolator f8729 = new C4103();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final TimeInterpolator f8730 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static float m7513(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static float m7514(float f, float f2, float f3, float f4, float f5) {
        return f5 < f3 ? f : f5 > f4 ? f2 : m7513(f, f2, (f5 - f3) / (f4 - f3));
    }
}
