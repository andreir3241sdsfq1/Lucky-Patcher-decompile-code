package p125;

import p123.C4176;
import p123.C4179;
import p123.InterfaceC4185;
import p125.AbstractC4216;
import p125.C4206;

/* JADX INFO: renamed from: ᐧ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4211 extends AbstractC4216 {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int[] f11515 = new int[2];

    /* JADX INFO: renamed from: ᐧ.ˋ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C4212 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f11516;

        static {
            int[] iArr = new int[AbstractC4216.EnumC4218.values().length];
            f11516 = iArr;
            try {
                iArr[AbstractC4216.EnumC4218.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11516[AbstractC4216.EnumC4218.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11516[AbstractC4216.EnumC4218.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4211(C4179 c4179) {
        super(c4179);
        this.f11535.f11497 = C4206.EnumC4207.LEFT;
        this.f11536.f11497 = C4206.EnumC4207.RIGHT;
        this.f11533 = 0;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private void m9478(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public String toString() {
        return "HorizontalRun " + this.f11529.m9379();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02e3  */
    @Override // p125.AbstractC4216, p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9453(p125.InterfaceC4204 r17) {
        /*
            Method dump skipped, instruction units count: 1096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p125.C4211.mo9453(ᐧ.ʾ):void");
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʾ */
    void mo9454() {
        C4179 c4179M9347;
        C4179 c4179M93472;
        C4179 c4179 = this.f11529;
        if (c4179.f11337) {
            this.f11532.mo9475(c4179.m9372());
        }
        if (this.f11532.f11502) {
            C4179.EnumC4181 enumC4181 = this.f11531;
            C4179.EnumC4181 enumC41812 = C4179.EnumC4181.MATCH_PARENT;
            if (enumC4181 == enumC41812 && (((c4179M9347 = this.f11529.m9347()) != null && c4179M9347.m9392() == C4179.EnumC4181.FIXED) || c4179M9347.m9392() == enumC41812)) {
                m9486(this.f11535, c4179M9347.f11368.f11535, this.f11529.f11395.m9307());
                m9486(this.f11536, c4179M9347.f11368.f11536, -this.f11529.f11365.m9307());
                return;
            }
        } else {
            C4179.EnumC4181 enumC4181M9392 = this.f11529.m9392();
            this.f11531 = enumC4181M9392;
            if (enumC4181M9392 != C4179.EnumC4181.MATCH_CONSTRAINT) {
                C4179.EnumC4181 enumC41813 = C4179.EnumC4181.MATCH_PARENT;
                if (enumC4181M9392 == enumC41813 && (((c4179M93472 = this.f11529.m9347()) != null && c4179M93472.m9392() == C4179.EnumC4181.FIXED) || c4179M93472.m9392() == enumC41813)) {
                    int iM9372 = (c4179M93472.m9372() - this.f11529.f11395.m9307()) - this.f11529.f11365.m9307();
                    m9486(this.f11535, c4179M93472.f11368.f11535, this.f11529.f11395.m9307());
                    m9486(this.f11536, c4179M93472.f11368.f11536, -this.f11529.f11365.m9307());
                    this.f11532.mo9475(iM9372);
                    return;
                }
                if (this.f11531 == C4179.EnumC4181.FIXED) {
                    this.f11532.mo9475(this.f11529.m9372());
                }
            }
        }
        C4208 c4208 = this.f11532;
        if (c4208.f11502) {
            C4179 c41792 = this.f11529;
            if (c41792.f11337) {
                C4176[] c4176Arr = c41792.f11375;
                C4176 c4176 = c4176Arr[0];
                C4176 c41762 = c4176.f11321;
                if (c41762 != null && c4176Arr[1].f11321 != null) {
                    if (c41792.m9389()) {
                        this.f11535.f11498 = this.f11529.f11375[0].m9307();
                        this.f11536.f11498 = -this.f11529.f11375[1].m9307();
                        return;
                    }
                    C4206 c4206M9489 = m9489(this.f11529.f11375[0]);
                    if (c4206M9489 != null) {
                        m9486(this.f11535, c4206M9489, this.f11529.f11375[0].m9307());
                    }
                    C4206 c4206M94892 = m9489(this.f11529.f11375[1]);
                    if (c4206M94892 != null) {
                        m9486(this.f11536, c4206M94892, -this.f11529.f11375[1].m9307());
                    }
                    this.f11535.f11494 = true;
                    this.f11536.f11494 = true;
                    return;
                }
                if (c41762 != null) {
                    C4206 c4206M94893 = m9489(c4176);
                    if (c4206M94893 != null) {
                        m9486(this.f11535, c4206M94893, this.f11529.f11375[0].m9307());
                        m9486(this.f11536, this.f11535, this.f11532.f11499);
                        return;
                    }
                    return;
                }
                C4176 c41763 = c4176Arr[1];
                if (c41763.f11321 != null) {
                    C4206 c4206M94894 = m9489(c41763);
                    if (c4206M94894 != null) {
                        m9486(this.f11536, c4206M94894, -this.f11529.f11375[1].m9307());
                        m9486(this.f11535, this.f11536, -this.f11532.f11499);
                        return;
                    }
                    return;
                }
                if ((c41792 instanceof InterfaceC4185) || c41792.m9347() == null || this.f11529.mo9369(C4176.EnumC4178.CENTER).f11321 != null) {
                    return;
                }
                m9486(this.f11535, this.f11529.m9347().f11368.f11535, this.f11529.m9370());
                m9486(this.f11536, this.f11535, this.f11532.f11499);
                return;
            }
        }
        if (this.f11531 == C4179.EnumC4181.MATCH_CONSTRAINT) {
            C4179 c41793 = this.f11529;
            int i = c41793.f11382;
            if (i == 2) {
                C4179 c4179M93473 = c41793.m9347();
                if (c4179M93473 != null) {
                    C4208 c42082 = c4179M93473.f11370.f11532;
                    this.f11532.f11504.add(c42082);
                    c42082.f11503.add(this.f11532);
                    C4208 c42083 = this.f11532;
                    c42083.f11494 = true;
                    c42083.f11503.add(this.f11535);
                    this.f11532.f11503.add(this.f11536);
                }
            } else if (i == 3) {
                if (c41793.f11384 == 3) {
                    this.f11535.f11493 = this;
                    this.f11536.f11493 = this;
                    C4214 c4214 = c41793.f11370;
                    c4214.f11535.f11493 = this;
                    c4214.f11536.f11493 = this;
                    c4208.f11493 = this;
                    if (c41793.m9393()) {
                        this.f11532.f11504.add(this.f11529.f11370.f11532);
                        this.f11529.f11370.f11532.f11503.add(this.f11532);
                        C4214 c42142 = this.f11529.f11370;
                        c42142.f11532.f11493 = this;
                        this.f11532.f11504.add(c42142.f11535);
                        this.f11532.f11504.add(this.f11529.f11370.f11536);
                        this.f11529.f11370.f11535.f11503.add(this.f11532);
                        this.f11529.f11370.f11536.f11503.add(this.f11532);
                    } else if (this.f11529.m9389()) {
                        this.f11529.f11370.f11532.f11504.add(this.f11532);
                        this.f11532.f11503.add(this.f11529.f11370.f11532);
                    } else {
                        this.f11529.f11370.f11532.f11504.add(this.f11532);
                    }
                } else {
                    C4208 c42084 = c41793.f11370.f11532;
                    c4208.f11504.add(c42084);
                    c42084.f11503.add(this.f11532);
                    this.f11529.f11370.f11535.f11503.add(this.f11532);
                    this.f11529.f11370.f11536.f11503.add(this.f11532);
                    C4208 c42085 = this.f11532;
                    c42085.f11494 = true;
                    c42085.f11503.add(this.f11535);
                    this.f11532.f11503.add(this.f11536);
                    this.f11535.f11504.add(this.f11532);
                    this.f11536.f11504.add(this.f11532);
                }
            }
        }
        C4179 c41794 = this.f11529;
        C4176[] c4176Arr2 = c41794.f11375;
        C4176 c41764 = c4176Arr2[0];
        C4176 c41765 = c41764.f11321;
        if (c41765 != null && c4176Arr2[1].f11321 != null) {
            if (c41794.m9389()) {
                this.f11535.f11498 = this.f11529.f11375[0].m9307();
                this.f11536.f11498 = -this.f11529.f11375[1].m9307();
                return;
            }
            C4206 c4206M94895 = m9489(this.f11529.f11375[0]);
            C4206 c4206M94896 = m9489(this.f11529.f11375[1]);
            c4206M94895.m9473(this);
            c4206M94896.m9473(this);
            this.f11537 = AbstractC4216.EnumC4218.CENTER;
            return;
        }
        if (c41765 != null) {
            C4206 c4206M94897 = m9489(c41764);
            if (c4206M94897 != null) {
                m9486(this.f11535, c4206M94897, this.f11529.f11375[0].m9307());
                m9487(this.f11536, this.f11535, 1, this.f11532);
                return;
            }
            return;
        }
        C4176 c41766 = c4176Arr2[1];
        if (c41766.f11321 != null) {
            C4206 c4206M94898 = m9489(c41766);
            if (c4206M94898 != null) {
                m9486(this.f11536, c4206M94898, -this.f11529.f11375[1].m9307());
                m9487(this.f11535, this.f11536, -1, this.f11532);
                return;
            }
            return;
        }
        if ((c41794 instanceof InterfaceC4185) || c41794.m9347() == null) {
            return;
        }
        m9486(this.f11535, this.f11529.m9347().f11368.f11535, this.f11529.m9370());
        m9487(this.f11536, this.f11535, 1, this.f11532);
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʿ */
    public void mo9455() {
        C4206 c4206 = this.f11535;
        if (c4206.f11502) {
            this.f11529.m9353(c4206.f11499);
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˆ */
    void mo9456() {
        this.f11530 = null;
        this.f11535.m9474();
        this.f11536.m9474();
        this.f11532.m9474();
        this.f11534 = false;
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˑ */
    boolean mo9458() {
        return this.f11531 != C4179.EnumC4181.MATCH_CONSTRAINT || this.f11529.f11382 == 0;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    void m9479() {
        this.f11534 = false;
        this.f11535.m9474();
        this.f11535.f11502 = false;
        this.f11536.m9474();
        this.f11536.f11502 = false;
        this.f11532.f11502 = false;
    }
}
