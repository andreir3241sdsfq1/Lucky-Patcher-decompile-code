package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import p028.C2377;

/* JADX INFO: renamed from: androidx.core.widget.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0521 implements View.OnTouchListener {

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private static final int f1998 = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final View f2001;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Runnable f2002;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f2005;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f2006;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f2010;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    boolean f2011;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean f2012;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean f2013;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f2014;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f2015;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final C0522 f1999 = new C0522();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Interpolator f2000 = new AccelerateInterpolator();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private float[] f2003 = {0.0f, 0.0f};

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float[] f2004 = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private float[] f2007 = {0.0f, 0.0f};

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private float[] f2008 = {0.0f, 0.0f};

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private float[] f2009 = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.ʻ$ʻ, reason: contains not printable characters */
    private static class C0522 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private int f2016;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f2017;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private float f2018;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private float f2019;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private float f2025;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private int f2026;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private long f2020 = Long.MIN_VALUE;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private long f2024 = -1;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private long f2021 = 0;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private int f2022 = 0;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private int f2023 = 0;

        C0522() {
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private float m1635(long j) {
            if (j < this.f2020) {
                return 0.0f;
            }
            long j2 = this.f2024;
            if (j2 < 0 || j < j2) {
                return AbstractViewOnTouchListenerC0521.m1614((j - r0) / this.f2016, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f2025;
            return (1.0f - f) + (f * AbstractViewOnTouchListenerC0521.m1614((j - j2) / this.f2026, 0.0f, 1.0f));
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private float m1636(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m1637() {
            if (this.f2021 == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM1636 = m1636(m1635(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.f2021;
            this.f2021 = jCurrentAnimationTimeMillis;
            float f = j * fM1636;
            this.f2022 = (int) (this.f2018 * f);
            this.f2023 = (int) (f * this.f2019);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int m1638() {
            return this.f2022;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int m1639() {
            return this.f2023;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int m1640() {
            float f = this.f2018;
            return (int) (f / Math.abs(f));
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int m1641() {
            float f = this.f2019;
            return (int) (f / Math.abs(f));
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean m1642() {
            return this.f2024 > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2024 + ((long) this.f2026);
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void m1643() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2026 = AbstractViewOnTouchListenerC0521.m1615((int) (jCurrentAnimationTimeMillis - this.f2020), 0, this.f2017);
            this.f2025 = m1635(jCurrentAnimationTimeMillis);
            this.f2024 = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public void m1644(int i) {
            this.f2017 = i;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void m1645(int i) {
            this.f2016 = i;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public void m1646(float f, float f2) {
            this.f2018 = f;
            this.f2019 = f2;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public void m1647() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2020 = jCurrentAnimationTimeMillis;
            this.f2024 = -1L;
            this.f2021 = jCurrentAnimationTimeMillis;
            this.f2025 = 0.5f;
            this.f2022 = 0;
            this.f2023 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.ʻ$ʼ, reason: contains not printable characters */
    private class RunnableC0523 implements Runnable {
        RunnableC0523() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0521 abstractViewOnTouchListenerC0521 = AbstractViewOnTouchListenerC0521.this;
            if (abstractViewOnTouchListenerC0521.f2013) {
                if (abstractViewOnTouchListenerC0521.f2011) {
                    abstractViewOnTouchListenerC0521.f2011 = false;
                    abstractViewOnTouchListenerC0521.f1999.m1647();
                }
                C0522 c0522 = AbstractViewOnTouchListenerC0521.this.f1999;
                if (c0522.m1642() || !AbstractViewOnTouchListenerC0521.this.m1634()) {
                    AbstractViewOnTouchListenerC0521.this.f2013 = false;
                    return;
                }
                AbstractViewOnTouchListenerC0521 abstractViewOnTouchListenerC05212 = AbstractViewOnTouchListenerC0521.this;
                if (abstractViewOnTouchListenerC05212.f2012) {
                    abstractViewOnTouchListenerC05212.f2012 = false;
                    abstractViewOnTouchListenerC05212.m1622();
                }
                c0522.m1637();
                AbstractViewOnTouchListenerC0521.this.mo1623(c0522.m1638(), c0522.m1639());
                C2377.m6307(AbstractViewOnTouchListenerC0521.this.f2001, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC0521(View view) {
        this.f2001 = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        m1628(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        m1629(f3, f3);
        m1625(1);
        m1627(Float.MAX_VALUE, Float.MAX_VALUE);
        m1632(0.2f, 0.2f);
        m1633(1.0f, 1.0f);
        m1624(f1998);
        m1631(500);
        m1630(500);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private float m1613(int i, float f, float f2, float f3) {
        float fM1617 = m1617(this.f2003[i], f2, this.f2004[i], f);
        if (fM1617 == 0.0f) {
            return 0.0f;
        }
        float f4 = this.f2007[i];
        float f5 = this.f2008[i];
        float f6 = this.f2009[i];
        float f7 = f4 * f3;
        return fM1617 > 0.0f ? m1614(fM1617 * f7, f5, f6) : -m1614((-fM1617) * f7, f5, f6);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static float m1614(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static int m1615(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private float m1616(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f2005;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.f2013 && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float m1617(float f, float f2, float f3, float f4) {
        float interpolation;
        float fM1614 = m1614(f * f2, 0.0f, f3);
        float fM1616 = m1616(f2 - f4, fM1614) - m1616(f4, fM1614);
        if (fM1616 < 0.0f) {
            interpolation = -this.f2000.getInterpolation(-fM1616);
        } else {
            if (fM1616 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f2000.getInterpolation(fM1616);
        }
        return m1614(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m1618() {
        if (this.f2011) {
            this.f2013 = false;
        } else {
            this.f1999.m1643();
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private void m1619() {
        int i;
        if (this.f2002 == null) {
            this.f2002 = new RunnableC0523();
        }
        this.f2013 = true;
        this.f2011 = true;
        if (this.f2010 || (i = this.f2006) <= 0) {
            this.f2002.run();
        } else {
            C2377.m6308(this.f2001, this.f2002, i);
        }
        this.f2010 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f2014
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m1618()
            goto L58
        L1a:
            r5.f2012 = r2
            r5.f2010 = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f2001
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m1613(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f2001
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m1613(r2, r7, r6, r3)
            androidx.core.widget.ʻ$ʻ r7 = r5.f1999
            r7.m1646(r0, r6)
            boolean r6 = r5.f2013
            if (r6 != 0) goto L58
            boolean r6 = r5.m1634()
            if (r6 == 0) goto L58
            r5.m1619()
        L58:
            boolean r6 = r5.f2015
            if (r6 == 0) goto L61
            boolean r6 = r5.f2013
            if (r6 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AbstractViewOnTouchListenerC0521.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public abstract boolean mo1620(int i);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public abstract boolean mo1621(int i);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m1622() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2001.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract void mo1623(int i, int i2);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1624(int i) {
        this.f2006 = i;
        return this;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1625(int i) {
        this.f2005 = i;
        return this;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1626(boolean z) {
        if (this.f2014 && !z) {
            m1618();
        }
        this.f2014 = z;
        return this;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1627(float f, float f2) {
        float[] fArr = this.f2004;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1628(float f, float f2) {
        float[] fArr = this.f2009;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1629(float f, float f2) {
        float[] fArr = this.f2008;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1630(int i) {
        this.f1999.m1644(i);
        return this;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1631(int i) {
        this.f1999.m1645(i);
        return this;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1632(float f, float f2) {
        float[] fArr = this.f2003;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public AbstractViewOnTouchListenerC0521 m1633(float f, float f2) {
        float[] fArr = this.f2007;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean m1634() {
        C0522 c0522 = this.f1999;
        int iM1641 = c0522.m1641();
        int iM1640 = c0522.m1640();
        return (iM1641 != 0 && mo1621(iM1641)) || (iM1640 != 0 && mo1620(iM1640));
    }
}
