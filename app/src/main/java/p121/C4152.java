package p121;

import java.util.ArrayList;
import p121.C4155;
import p121.C4164;

/* JADX INFO: renamed from: ـ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4152 implements C4155.InterfaceC4156 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public InterfaceC4153 f11205;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C4164 f11201 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    float f11202 = 0.0f;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean f11203 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    ArrayList<C4164> f11204 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f11206 = false;

    /* JADX INFO: renamed from: ـ.ʼ$ʻ, reason: contains not printable characters */
    public interface InterfaceC4153 {
        void clear();

        /* JADX INFO: renamed from: ʻ */
        float mo9190(int i);

        /* JADX INFO: renamed from: ʼ */
        float mo9191(C4152 c4152, boolean z);

        /* JADX INFO: renamed from: ʽ */
        void mo9192(C4164 c4164, float f, boolean z);

        /* JADX INFO: renamed from: ʾ */
        boolean mo9193(C4164 c4164);

        /* JADX INFO: renamed from: ʿ */
        C4164 mo9194(int i);

        /* JADX INFO: renamed from: ˆ */
        float mo9195(C4164 c4164, boolean z);

        /* JADX INFO: renamed from: ˈ */
        float mo9196(C4164 c4164);

        /* JADX INFO: renamed from: ˉ */
        void mo9197(float f);

        /* JADX INFO: renamed from: ˊ */
        void mo9198(C4164 c4164, float f);

        /* JADX INFO: renamed from: ˋ */
        void mo9199();

        /* JADX INFO: renamed from: ˎ */
        int mo9200();
    }

    public C4152() {
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean m9201(C4164 c4164, C4155 c4155) {
        return c4164.f11257 <= 1;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private C4164 m9202(boolean[] zArr, C4164 c4164) {
        C4164.EnumC4165 enumC4165;
        int iMo9200 = this.f11205.mo9200();
        C4164 c41642 = null;
        float f = 0.0f;
        for (int i = 0; i < iMo9200; i++) {
            float fMo9190 = this.f11205.mo9190(i);
            if (fMo9190 < 0.0f) {
                C4164 c4164Mo9194 = this.f11205.mo9194(i);
                if ((zArr == null || !zArr[c4164Mo9194.f11247]) && c4164Mo9194 != c4164 && (((enumC4165 = c4164Mo9194.f11254) == C4164.EnumC4165.SLACK || enumC4165 == C4164.EnumC4165.ERROR) && fMo9190 < f)) {
                    f = fMo9190;
                    c41642 = c4164Mo9194;
                }
            }
        }
        return c41642;
    }

    @Override // p121.C4155.InterfaceC4156
    public void clear() {
        this.f11205.clear();
        this.f11201 = null;
        this.f11202 = 0.0f;
    }

    @Override // p121.C4155.InterfaceC4156
    public C4164 getKey() {
        return this.f11201;
    }

    public String toString() {
        return m9222();
    }

    @Override // p121.C4155.InterfaceC4156
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo9203(C4164 c4164) {
        int i = c4164.f11249;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f11205.mo9198(c4164, f);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public void mo9204(C4152 c4152, boolean z) {
        this.f11202 += c4152.f11202 * this.f11205.mo9191(c4152, z);
        if (z) {
            c4152.f11201.m9275(this);
        }
    }

    @Override // p121.C4155.InterfaceC4156
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo9205(C4155.InterfaceC4156 interfaceC4156) {
        if (interfaceC4156 instanceof C4152) {
            C4152 c4152 = (C4152) interfaceC4156;
            this.f11201 = null;
            this.f11205.clear();
            for (int i = 0; i < c4152.f11205.mo9200(); i++) {
                this.f11205.mo9192(c4152.f11205.mo9194(i), c4152.f11205.mo9190(i), true);
            }
        }
    }

    @Override // p121.C4155.InterfaceC4156
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C4164 mo9206(C4155 c4155, boolean[] zArr) {
        return m9202(zArr, null);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m9207(C4155 c4155) {
        if (c4155.f11220.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iMo9200 = this.f11205.mo9200();
            for (int i = 0; i < iMo9200; i++) {
                C4164 c4164Mo9194 = this.f11205.mo9194(i);
                if (c4164Mo9194.f11248 != -1 || c4164Mo9194.f11251) {
                    this.f11204.add(c4164Mo9194);
                }
            }
            if (this.f11204.size() > 0) {
                for (C4164 c4164 : this.f11204) {
                    if (c4164.f11251) {
                        m9224(c4155, c4164, true);
                    } else {
                        mo9204(c4155.f11220[c4164.f11248], true);
                    }
                }
                this.f11204.clear();
            } else {
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C4152 m9208(C4155 c4155, int i) {
        this.f11205.mo9198(c4155.m9252(i, "ep"), 1.0f);
        this.f11205.mo9198(c4155.m9252(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C4152 m9209(C4164 c4164, int i) {
        this.f11205.mo9198(c4164, i);
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean m9210(C4155 c4155) {
        boolean z;
        C4164 c4164M9211 = m9211(c4155);
        if (c4164M9211 == null) {
            z = true;
        } else {
            m9229(c4164M9211);
            z = false;
        }
        if (this.f11205.mo9200() == 0) {
            this.f11206 = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    C4164 m9211(C4155 c4155) {
        int iMo9200 = this.f11205.mo9200();
        C4164 c4164 = null;
        C4164 c41642 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < iMo9200; i++) {
            float fMo9190 = this.f11205.mo9190(i);
            C4164 c4164Mo9194 = this.f11205.mo9194(i);
            if (c4164Mo9194.f11254 == C4164.EnumC4165.UNRESTRICTED) {
                if (c4164 == null || f > fMo9190) {
                    boolean zM9201 = m9201(c4164Mo9194, c4155);
                    z = zM9201;
                    f = fMo9190;
                    c4164 = c4164Mo9194;
                } else if (!z && m9201(c4164Mo9194, c4155)) {
                    f = fMo9190;
                    c4164 = c4164Mo9194;
                    z = true;
                }
            } else if (c4164 == null && fMo9190 < 0.0f) {
                if (c41642 == null || f2 > fMo9190) {
                    boolean zM92012 = m9201(c4164Mo9194, c4155);
                    z2 = zM92012;
                    f2 = fMo9190;
                    c41642 = c4164Mo9194;
                } else if (!z2 && m9201(c4164Mo9194, c4155)) {
                    f2 = fMo9190;
                    c41642 = c4164Mo9194;
                    z2 = true;
                }
            }
        }
        return c4164 != null ? c4164 : c41642;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    C4152 m9212(C4164 c4164, C4164 c41642, int i, float f, C4164 c41643, C4164 c41644, int i2) {
        if (c41642 == c41643) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41644, 1.0f);
            this.f11205.mo9198(c41642, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
            this.f11205.mo9198(c41643, -1.0f);
            this.f11205.mo9198(c41644, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f11202 = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f11205.mo9198(c4164, -1.0f);
            this.f11205.mo9198(c41642, 1.0f);
            this.f11202 = i;
        } else if (f >= 1.0f) {
            this.f11205.mo9198(c41644, -1.0f);
            this.f11205.mo9198(c41643, 1.0f);
            this.f11202 = -i2;
        } else {
            float f2 = 1.0f - f;
            this.f11205.mo9198(c4164, f2 * 1.0f);
            this.f11205.mo9198(c41642, f2 * (-1.0f));
            this.f11205.mo9198(c41643, (-1.0f) * f);
            this.f11205.mo9198(c41644, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f11202 = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C4152 m9213(C4164 c4164, int i) {
        this.f11201 = c4164;
        float f = i;
        c4164.f11250 = f;
        this.f11202 = f;
        this.f11206 = true;
        return this;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    C4152 m9214(C4164 c4164, C4164 c41642, float f) {
        this.f11205.mo9198(c4164, -1.0f);
        this.f11205.mo9198(c41642, f);
        return this;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C4152 m9215(C4164 c4164, C4164 c41642, C4164 c41643, C4164 c41644, float f) {
        this.f11205.mo9198(c4164, -1.0f);
        this.f11205.mo9198(c41642, 1.0f);
        this.f11205.mo9198(c41643, f);
        this.f11205.mo9198(c41644, -f);
        return this;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public C4152 m9216(float f, float f2, float f3, C4164 c4164, C4164 c41642, C4164 c41643, C4164 c41644) {
        this.f11202 = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
            this.f11205.mo9198(c41644, 1.0f);
            this.f11205.mo9198(c41643, -1.0f);
        } else if (f == 0.0f) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
        } else if (f3 == 0.0f) {
            this.f11205.mo9198(c41643, 1.0f);
            this.f11205.mo9198(c41644, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
            this.f11205.mo9198(c41644, f4);
            this.f11205.mo9198(c41643, -f4);
        }
        return this;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public C4152 m9217(C4164 c4164, int i) {
        if (i < 0) {
            this.f11202 = i * (-1);
            this.f11205.mo9198(c4164, 1.0f);
        } else {
            this.f11202 = i;
            this.f11205.mo9198(c4164, -1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C4152 m9218(C4164 c4164, C4164 c41642, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f11202 = i;
        }
        if (z) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
        } else {
            this.f11205.mo9198(c4164, -1.0f);
            this.f11205.mo9198(c41642, 1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C4152 m9219(C4164 c4164, C4164 c41642, C4164 c41643, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f11202 = i;
        }
        if (z) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
            this.f11205.mo9198(c41643, -1.0f);
        } else {
            this.f11205.mo9198(c4164, -1.0f);
            this.f11205.mo9198(c41642, 1.0f);
            this.f11205.mo9198(c41643, 1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C4152 m9220(C4164 c4164, C4164 c41642, C4164 c41643, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f11202 = i;
        }
        if (z) {
            this.f11205.mo9198(c4164, 1.0f);
            this.f11205.mo9198(c41642, -1.0f);
            this.f11205.mo9198(c41643, 1.0f);
        } else {
            this.f11205.mo9198(c4164, -1.0f);
            this.f11205.mo9198(c41642, 1.0f);
            this.f11205.mo9198(c41643, -1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C4152 m9221(C4164 c4164, C4164 c41642, C4164 c41643, C4164 c41644, float f) {
        this.f11205.mo9198(c41643, 0.5f);
        this.f11205.mo9198(c41644, 0.5f);
        this.f11205.mo9198(c4164, -0.5f);
        this.f11205.mo9198(c41642, -0.5f);
        this.f11202 = -f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String m9222() {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p121.C4152.m9222():java.lang.String");
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m9223() {
        float f = this.f11202;
        if (f < 0.0f) {
            this.f11202 = f * (-1.0f);
            this.f11205.mo9199();
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public void m9224(C4155 c4155, C4164 c4164, boolean z) {
        if (c4164.f11251) {
            this.f11202 += c4164.f11250 * this.f11205.mo9196(c4164);
            this.f11205.mo9195(c4164, z);
            if (z) {
                c4164.m9275(this);
            }
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    boolean m9225() {
        C4164 c4164 = this.f11201;
        return c4164 != null && (c4164.f11254 == C4164.EnumC4165.UNRESTRICTED || this.f11202 >= 0.0f);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    boolean m9226(C4164 c4164) {
        return this.f11205.mo9193(c4164);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public boolean m9227() {
        return this.f11201 == null && this.f11202 == 0.0f && this.f11205.mo9200() == 0;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public C4164 m9228(C4164 c4164) {
        return m9202(null, c4164);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    void m9229(C4164 c4164) {
        C4164 c41642 = this.f11201;
        if (c41642 != null) {
            this.f11205.mo9198(c41642, -1.0f);
            this.f11201 = null;
        }
        float fMo9195 = this.f11205.mo9195(c4164, true) * (-1.0f);
        this.f11201 = c4164;
        if (fMo9195 == 1.0f) {
            return;
        }
        this.f11202 /= fMo9195;
        this.f11205.mo9197(fMo9195);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m9230() {
        this.f11201 = null;
        this.f11205.clear();
        this.f11202 = 0.0f;
        this.f11206 = false;
    }

    public C4152(C4154 c4154) {
        this.f11205 = new C4151(this, c4154);
    }
}
