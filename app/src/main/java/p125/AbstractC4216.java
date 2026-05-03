package p125;

import p123.C4176;
import p123.C4179;

/* JADX INFO: renamed from: ᐧ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4216 implements InterfaceC4204 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f11528;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C4179 f11529;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    C4213 f11530;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected C4179.EnumC4181 f11531;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C4208 f11532 = new C4208(this);

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int f11533 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean f11534 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C4206 f11535 = new C4206(this);

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C4206 f11536 = new C4206(this);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected EnumC4218 f11537 = EnumC4218.NONE;

    /* JADX INFO: renamed from: ᐧ.ˑ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C4217 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f11538;

        static {
            int[] iArr = new int[C4176.EnumC4178.values().length];
            f11538 = iArr;
            try {
                iArr[C4176.EnumC4178.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11538[C4176.EnumC4178.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11538[C4176.EnumC4178.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11538[C4176.EnumC4178.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11538[C4176.EnumC4178.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: ᐧ.ˑ$ʼ, reason: contains not printable characters */
    enum EnumC4218 {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC4216(C4179 c4179) {
        this.f11529 = c4179;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m9485(int i, int i2) {
        int i3 = this.f11528;
        if (i3 == 0) {
            this.f11532.mo9475(m9488(i2, i));
            return;
        }
        if (i3 == 1) {
            this.f11532.mo9475(Math.min(m9488(this.f11532.f11514, i), i2));
            return;
        }
        if (i3 == 2) {
            C4179 c4179M9347 = this.f11529.m9347();
            if (c4179M9347 != null) {
                if ((i == 0 ? c4179M9347.f11368 : c4179M9347.f11370).f11532.f11502) {
                    C4179 c4179 = this.f11529;
                    this.f11532.mo9475(m9488((int) ((r9.f11499 * (i == 0 ? c4179.f11392 : c4179.f11398)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        C4179 c41792 = this.f11529;
        AbstractC4216 abstractC4216 = c41792.f11368;
        C4179.EnumC4181 enumC4181 = abstractC4216.f11531;
        C4179.EnumC4181 enumC41812 = C4179.EnumC4181.MATCH_CONSTRAINT;
        if (enumC4181 == enumC41812 && abstractC4216.f11528 == 3) {
            C4214 c4214 = c41792.f11370;
            if (c4214.f11531 == enumC41812 && c4214.f11528 == 3) {
                return;
            }
        }
        if (i == 0) {
            abstractC4216 = c41792.f11370;
        }
        if (abstractC4216.f11532.f11502) {
            float fM9383 = c41792.m9383();
            this.f11532.mo9475(i == 1 ? (int) ((abstractC4216.f11532.f11499 / fM9383) + 0.5f) : (int) ((fM9383 * abstractC4216.f11532.f11499) + 0.5f));
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final void m9486(C4206 c4206, C4206 c42062, int i) {
        c4206.f11504.add(c42062);
        c4206.f11498 = i;
        c42062.f11503.add(c4206);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final void m9487(C4206 c4206, C4206 c42062, int i, C4208 c4208) {
        c4206.f11504.add(c42062);
        c4206.f11504.add(this.f11532);
        c4206.f11500 = i;
        c4206.f11501 = c4208;
        c42062.f11503.add(c4206);
        c4208.f11503.add(c4206);
    }

    /* JADX INFO: renamed from: ʾ */
    abstract void mo9454();

    /* JADX INFO: renamed from: ʿ */
    abstract void mo9455();

    /* JADX INFO: renamed from: ˆ */
    abstract void mo9456();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected final int m9488(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            C4179 c4179 = this.f11529;
            int i3 = c4179.f11390;
            iMax = Math.max(c4179.f11388, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            C4179 c41792 = this.f11529;
            int i4 = c41792.f11396;
            iMax = Math.max(c41792.f11394, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected final C4206 m9489(C4176 c4176) {
        C4176 c41762 = c4176.f11321;
        if (c41762 == null) {
            return null;
        }
        C4179 c4179 = c41762.f11319;
        int i = C4217.f11538[c41762.f11320.ordinal()];
        if (i == 1) {
            return c4179.f11368.f11535;
        }
        if (i == 2) {
            return c4179.f11368.f11536;
        }
        if (i == 3) {
            return c4179.f11370.f11535;
        }
        if (i == 4) {
            return c4179.f11370.f11525;
        }
        if (i != 5) {
            return null;
        }
        return c4179.f11370.f11536;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final C4206 m9490(C4176 c4176, int i) {
        C4176 c41762 = c4176.f11321;
        if (c41762 == null) {
            return null;
        }
        C4179 c4179 = c41762.f11319;
        AbstractC4216 abstractC4216 = i == 0 ? c4179.f11368 : c4179.f11370;
        int i2 = C4217.f11538[c41762.f11320.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return abstractC4216.f11536;
        }
        return abstractC4216.f11535;
    }

    /* JADX INFO: renamed from: ˋ */
    public long mo9457() {
        if (this.f11532.f11502) {
            return r0.f11499;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m9491() {
        return this.f11534;
    }

    /* JADX INFO: renamed from: ˑ */
    abstract boolean mo9458();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected void m9492(InterfaceC4204 interfaceC4204, C4176 c4176, C4176 c41762, int i) {
        C4206 c4206M9489 = m9489(c4176);
        C4206 c4206M94892 = m9489(c41762);
        if (c4206M9489.f11502 && c4206M94892.f11502) {
            int iM9307 = c4206M9489.f11499 + c4176.m9307();
            int iM93072 = c4206M94892.f11499 - c41762.m9307();
            int i2 = iM93072 - iM9307;
            if (!this.f11532.f11502 && this.f11531 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                m9485(i, i2);
            }
            C4208 c4208 = this.f11532;
            if (c4208.f11502) {
                if (c4208.f11499 == i2) {
                    this.f11535.mo9475(iM9307);
                    this.f11536.mo9475(iM93072);
                    return;
                }
                C4179 c4179 = this.f11529;
                float fM9388 = i == 0 ? c4179.m9388() : c4179.m9362();
                if (c4206M9489 == c4206M94892) {
                    iM9307 = c4206M9489.f11499;
                    iM93072 = c4206M94892.f11499;
                    fM9388 = 0.5f;
                }
                this.f11535.mo9475((int) (iM9307 + 0.5f + (((iM93072 - iM9307) - this.f11532.f11499) * fM9388)));
                this.f11536.mo9475(this.f11535.f11499 + this.f11532.f11499);
            }
        }
    }

    @Override // p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    public void mo9453(InterfaceC4204 interfaceC4204) {
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected void m9493(InterfaceC4204 interfaceC4204) {
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    protected void m9494(InterfaceC4204 interfaceC4204) {
    }
}
