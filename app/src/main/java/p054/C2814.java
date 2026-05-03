package p054;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: ʽʼ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2814 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private long f8741;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f8742;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private TimeInterpolator f8743;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f8744;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f8745;

    public C2814(long j, long j2) {
        this.f8743 = null;
        this.f8744 = 0;
        this.f8745 = 1;
        this.f8741 = j;
        this.f8742 = j2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C2814 m7533(ValueAnimator valueAnimator) {
        C2814 c2814 = new C2814(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m7534(valueAnimator));
        c2814.f8744 = valueAnimator.getRepeatCount();
        c2814.f8745 = valueAnimator.getRepeatMode();
        return c2814;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static TimeInterpolator m7534(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C2806.f8727 : interpolator instanceof AccelerateInterpolator ? C2806.f8728 : interpolator instanceof DecelerateInterpolator ? C2806.f8729 : interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2814)) {
            return false;
        }
        C2814 c2814 = (C2814) obj;
        if (m7536() == c2814.m7536() && m7537() == c2814.m7537() && m7539() == c2814.m7539() && m7540() == c2814.m7540()) {
            return m7538().getClass().equals(c2814.m7538().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m7536() ^ (m7536() >>> 32))) * 31) + ((int) (m7537() ^ (m7537() >>> 32)))) * 31) + m7538().getClass().hashCode()) * 31) + m7539()) * 31) + m7540();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m7536() + " duration: " + m7537() + " interpolator: " + m7538().getClass() + " repeatCount: " + m7539() + " repeatMode: " + m7540() + "}\n";
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7535(Animator animator) {
        animator.setStartDelay(m7536());
        animator.setDuration(m7537());
        animator.setInterpolator(m7538());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m7539());
            valueAnimator.setRepeatMode(m7540());
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public long m7536() {
        return this.f8741;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long m7537() {
        return this.f8742;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public TimeInterpolator m7538() {
        TimeInterpolator timeInterpolator = this.f8743;
        return timeInterpolator != null ? timeInterpolator : C2806.f8727;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int m7539() {
        return this.f8744;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public int m7540() {
        return this.f8745;
    }

    public C2814(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f8744 = 0;
        this.f8745 = 1;
        this.f8741 = j;
        this.f8742 = j2;
        this.f8743 = timeInterpolator;
    }
}
