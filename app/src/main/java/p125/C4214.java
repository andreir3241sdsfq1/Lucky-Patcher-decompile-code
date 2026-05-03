package p125;

import p123.C4176;
import p123.C4179;
import p123.InterfaceC4185;
import p125.AbstractC4216;
import p125.C4206;

/* JADX INFO: renamed from: ᐧ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4214 extends AbstractC4216 {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C4206 f11525;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C4208 f11526;

    /* JADX INFO: renamed from: ᐧ.ˏ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C4215 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f11527;

        static {
            int[] iArr = new int[AbstractC4216.EnumC4218.values().length];
            f11527 = iArr;
            try {
                iArr[AbstractC4216.EnumC4218.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11527[AbstractC4216.EnumC4218.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11527[AbstractC4216.EnumC4218.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4214(C4179 c4179) {
        super(c4179);
        C4206 c4206 = new C4206(this);
        this.f11525 = c4206;
        this.f11526 = null;
        this.f11535.f11497 = C4206.EnumC4207.TOP;
        this.f11536.f11497 = C4206.EnumC4207.BOTTOM;
        c4206.f11497 = C4206.EnumC4207.BASELINE;
        this.f11533 = 1;
    }

    public String toString() {
        return "VerticalRun " + this.f11529.m9379();
    }

    @Override // p125.AbstractC4216, p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    public void mo9453(InterfaceC4204 interfaceC4204) {
        float f;
        float fM9383;
        float fM93832;
        int i;
        int i2 = C4215.f11527[this.f11537.ordinal()];
        if (i2 == 1) {
            m9494(interfaceC4204);
        } else if (i2 == 2) {
            m9493(interfaceC4204);
        } else if (i2 == 3) {
            C4179 c4179 = this.f11529;
            m9492(interfaceC4204, c4179.f11338, c4179.f11363, 1);
            return;
        }
        C4208 c4208 = this.f11532;
        if (c4208.f11495 && !c4208.f11502 && this.f11531 == C4179.EnumC4181.MATCH_CONSTRAINT) {
            C4179 c41792 = this.f11529;
            int i3 = c41792.f11384;
            if (i3 == 2) {
                C4179 c4179M9347 = c41792.m9347();
                if (c4179M9347 != null) {
                    if (c4179M9347.f11370.f11532.f11502) {
                        this.f11532.mo9475((int) ((r7.f11499 * this.f11529.f11398) + 0.5f));
                    }
                }
            } else if (i3 == 3 && c41792.f11368.f11532.f11502) {
                int iM9385 = c41792.m9385();
                if (iM9385 == -1) {
                    C4179 c41793 = this.f11529;
                    f = c41793.f11368.f11532.f11499;
                    fM9383 = c41793.m9383();
                } else if (iM9385 == 0) {
                    fM93832 = r7.f11368.f11532.f11499 * this.f11529.m9383();
                    i = (int) (fM93832 + 0.5f);
                    this.f11532.mo9475(i);
                } else if (iM9385 != 1) {
                    i = 0;
                    this.f11532.mo9475(i);
                } else {
                    C4179 c41794 = this.f11529;
                    f = c41794.f11368.f11532.f11499;
                    fM9383 = c41794.m9383();
                }
                fM93832 = f / fM9383;
                i = (int) (fM93832 + 0.5f);
                this.f11532.mo9475(i);
            }
        }
        C4206 c4206 = this.f11535;
        if (c4206.f11495) {
            C4206 c42062 = this.f11536;
            if (c42062.f11495) {
                if (c4206.f11502 && c42062.f11502 && this.f11532.f11502) {
                    return;
                }
                if (!this.f11532.f11502 && this.f11531 == C4179.EnumC4181.MATCH_CONSTRAINT) {
                    C4179 c41795 = this.f11529;
                    if (c41795.f11382 == 0 && !c41795.m9393()) {
                        C4206 c42063 = this.f11535.f11504.get(0);
                        C4206 c42064 = this.f11536.f11504.get(0);
                        int i4 = c42063.f11499;
                        C4206 c42065 = this.f11535;
                        int i5 = i4 + c42065.f11498;
                        int i6 = c42064.f11499 + this.f11536.f11498;
                        c42065.mo9475(i5);
                        this.f11536.mo9475(i6);
                        this.f11532.mo9475(i6 - i5);
                        return;
                    }
                }
                if (!this.f11532.f11502 && this.f11531 == C4179.EnumC4181.MATCH_CONSTRAINT && this.f11528 == 1 && this.f11535.f11504.size() > 0 && this.f11536.f11504.size() > 0) {
                    C4206 c42066 = this.f11535.f11504.get(0);
                    int i7 = (this.f11536.f11504.get(0).f11499 + this.f11536.f11498) - (c42066.f11499 + this.f11535.f11498);
                    C4208 c42082 = this.f11532;
                    int i8 = c42082.f11514;
                    if (i7 < i8) {
                        c42082.mo9475(i7);
                    } else {
                        c42082.mo9475(i8);
                    }
                }
                if (this.f11532.f11502 && this.f11535.f11504.size() > 0 && this.f11536.f11504.size() > 0) {
                    C4206 c42067 = this.f11535.f11504.get(0);
                    C4206 c42068 = this.f11536.f11504.get(0);
                    int i9 = c42067.f11499 + this.f11535.f11498;
                    int i10 = c42068.f11499 + this.f11536.f11498;
                    float fM9362 = this.f11529.m9362();
                    if (c42067 == c42068) {
                        i9 = c42067.f11499;
                        i10 = c42068.f11499;
                        fM9362 = 0.5f;
                    }
                    this.f11535.mo9475((int) (i9 + 0.5f + (((i10 - i9) - this.f11532.f11499) * fM9362)));
                    this.f11536.mo9475(this.f11535.f11499 + this.f11532.f11499);
                }
            }
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʾ */
    void mo9454() {
        C4179 c4179M9347;
        C4179 c4179M93472;
        C4179 c4179 = this.f11529;
        if (c4179.f11337) {
            this.f11532.mo9475(c4179.m9386());
        }
        if (!this.f11532.f11502) {
            this.f11531 = this.f11529.m9363();
            if (this.f11529.m9387()) {
                this.f11526 = new C4199(this);
            }
            C4179.EnumC4181 enumC4181 = this.f11531;
            if (enumC4181 != C4179.EnumC4181.MATCH_CONSTRAINT) {
                if (enumC4181 == C4179.EnumC4181.MATCH_PARENT && (c4179M93472 = this.f11529.m9347()) != null && c4179M93472.m9363() == C4179.EnumC4181.FIXED) {
                    int iM9386 = (c4179M93472.m9386() - this.f11529.f11338.m9307()) - this.f11529.f11363.m9307();
                    m9486(this.f11535, c4179M93472.f11370.f11535, this.f11529.f11338.m9307());
                    m9486(this.f11536, c4179M93472.f11370.f11536, -this.f11529.f11363.m9307());
                    this.f11532.mo9475(iM9386);
                    return;
                }
                if (this.f11531 == C4179.EnumC4181.FIXED) {
                    this.f11532.mo9475(this.f11529.m9386());
                }
            }
        } else if (this.f11531 == C4179.EnumC4181.MATCH_PARENT && (c4179M9347 = this.f11529.m9347()) != null && c4179M9347.m9363() == C4179.EnumC4181.FIXED) {
            m9486(this.f11535, c4179M9347.f11370.f11535, this.f11529.f11338.m9307());
            m9486(this.f11536, c4179M9347.f11370.f11536, -this.f11529.f11363.m9307());
            return;
        }
        C4208 c4208 = this.f11532;
        boolean z = c4208.f11502;
        if (z) {
            C4179 c41792 = this.f11529;
            if (c41792.f11337) {
                C4176[] c4176Arr = c41792.f11375;
                C4176 c4176 = c4176Arr[2];
                C4176 c41762 = c4176.f11321;
                if (c41762 != null && c4176Arr[3].f11321 != null) {
                    if (c41792.m9393()) {
                        this.f11535.f11498 = this.f11529.f11375[2].m9307();
                        this.f11536.f11498 = -this.f11529.f11375[3].m9307();
                    } else {
                        C4206 c4206M9489 = m9489(this.f11529.f11375[2]);
                        if (c4206M9489 != null) {
                            m9486(this.f11535, c4206M9489, this.f11529.f11375[2].m9307());
                        }
                        C4206 c4206M94892 = m9489(this.f11529.f11375[3]);
                        if (c4206M94892 != null) {
                            m9486(this.f11536, c4206M94892, -this.f11529.f11375[3].m9307());
                        }
                        this.f11535.f11494 = true;
                        this.f11536.f11494 = true;
                    }
                    if (this.f11529.m9387()) {
                        m9486(this.f11525, this.f11535, this.f11529.m9371());
                        return;
                    }
                    return;
                }
                if (c41762 != null) {
                    C4206 c4206M94893 = m9489(c4176);
                    if (c4206M94893 != null) {
                        m9486(this.f11535, c4206M94893, this.f11529.f11375[2].m9307());
                        m9486(this.f11536, this.f11535, this.f11532.f11499);
                        if (this.f11529.m9387()) {
                            m9486(this.f11525, this.f11535, this.f11529.m9371());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C4176 c41763 = c4176Arr[3];
                if (c41763.f11321 != null) {
                    C4206 c4206M94894 = m9489(c41763);
                    if (c4206M94894 != null) {
                        m9486(this.f11536, c4206M94894, -this.f11529.f11375[3].m9307());
                        m9486(this.f11535, this.f11536, -this.f11532.f11499);
                    }
                    if (this.f11529.m9387()) {
                        m9486(this.f11525, this.f11535, this.f11529.m9371());
                        return;
                    }
                    return;
                }
                C4176 c41764 = c4176Arr[4];
                if (c41764.f11321 != null) {
                    C4206 c4206M94895 = m9489(c41764);
                    if (c4206M94895 != null) {
                        m9486(this.f11525, c4206M94895, 0);
                        m9486(this.f11535, this.f11525, -this.f11529.m9371());
                        m9486(this.f11536, this.f11535, this.f11532.f11499);
                        return;
                    }
                    return;
                }
                if ((c41792 instanceof InterfaceC4185) || c41792.m9347() == null || this.f11529.mo9369(C4176.EnumC4178.CENTER).f11321 != null) {
                    return;
                }
                m9486(this.f11535, this.f11529.m9347().f11370.f11535, this.f11529.m9374());
                m9486(this.f11536, this.f11535, this.f11532.f11499);
                if (this.f11529.m9387()) {
                    m9486(this.f11525, this.f11535, this.f11529.m9371());
                    return;
                }
                return;
            }
        }
        if (z || this.f11531 != C4179.EnumC4181.MATCH_CONSTRAINT) {
            c4208.m9473(this);
        } else {
            C4179 c41793 = this.f11529;
            int i = c41793.f11384;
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
            } else if (i == 3 && !c41793.m9393()) {
                C4179 c41794 = this.f11529;
                if (c41794.f11382 != 3) {
                    C4208 c42084 = c41794.f11368.f11532;
                    this.f11532.f11504.add(c42084);
                    c42084.f11503.add(this.f11532);
                    C4208 c42085 = this.f11532;
                    c42085.f11494 = true;
                    c42085.f11503.add(this.f11535);
                    this.f11532.f11503.add(this.f11536);
                }
            }
        }
        C4179 c41795 = this.f11529;
        C4176[] c4176Arr2 = c41795.f11375;
        C4176 c41765 = c4176Arr2[2];
        C4176 c41766 = c41765.f11321;
        if (c41766 != null && c4176Arr2[3].f11321 != null) {
            if (c41795.m9393()) {
                this.f11535.f11498 = this.f11529.f11375[2].m9307();
                this.f11536.f11498 = -this.f11529.f11375[3].m9307();
            } else {
                C4206 c4206M94896 = m9489(this.f11529.f11375[2]);
                C4206 c4206M94897 = m9489(this.f11529.f11375[3]);
                c4206M94896.m9473(this);
                c4206M94897.m9473(this);
                this.f11537 = AbstractC4216.EnumC4218.CENTER;
            }
            if (this.f11529.m9387()) {
                m9487(this.f11525, this.f11535, 1, this.f11526);
            }
        } else if (c41766 != null) {
            C4206 c4206M94898 = m9489(c41765);
            if (c4206M94898 != null) {
                m9486(this.f11535, c4206M94898, this.f11529.f11375[2].m9307());
                m9487(this.f11536, this.f11535, 1, this.f11532);
                if (this.f11529.m9387()) {
                    m9487(this.f11525, this.f11535, 1, this.f11526);
                }
                C4179.EnumC4181 enumC41812 = this.f11531;
                C4179.EnumC4181 enumC41813 = C4179.EnumC4181.MATCH_CONSTRAINT;
                if (enumC41812 == enumC41813 && this.f11529.m9383() > 0.0f) {
                    C4211 c4211 = this.f11529.f11368;
                    if (c4211.f11531 == enumC41813) {
                        c4211.f11532.f11503.add(this.f11532);
                        this.f11532.f11504.add(this.f11529.f11368.f11532);
                        this.f11532.f11493 = this;
                    }
                }
            }
        } else {
            C4176 c41767 = c4176Arr2[3];
            if (c41767.f11321 != null) {
                C4206 c4206M94899 = m9489(c41767);
                if (c4206M94899 != null) {
                    m9486(this.f11536, c4206M94899, -this.f11529.f11375[3].m9307());
                    m9487(this.f11535, this.f11536, -1, this.f11532);
                    if (this.f11529.m9387()) {
                        m9487(this.f11525, this.f11535, 1, this.f11526);
                    }
                }
            } else {
                C4176 c41768 = c4176Arr2[4];
                if (c41768.f11321 != null) {
                    C4206 c4206M948910 = m9489(c41768);
                    if (c4206M948910 != null) {
                        m9486(this.f11525, c4206M948910, 0);
                        m9487(this.f11535, this.f11525, -1, this.f11526);
                        m9487(this.f11536, this.f11535, 1, this.f11532);
                    }
                } else if (!(c41795 instanceof InterfaceC4185) && c41795.m9347() != null) {
                    m9486(this.f11535, this.f11529.m9347().f11370.f11535, this.f11529.m9374());
                    m9487(this.f11536, this.f11535, 1, this.f11532);
                    if (this.f11529.m9387()) {
                        m9487(this.f11525, this.f11535, 1, this.f11526);
                    }
                    C4179.EnumC4181 enumC41814 = this.f11531;
                    C4179.EnumC4181 enumC41815 = C4179.EnumC4181.MATCH_CONSTRAINT;
                    if (enumC41814 == enumC41815 && this.f11529.m9383() > 0.0f) {
                        C4211 c42112 = this.f11529.f11368;
                        if (c42112.f11531 == enumC41815) {
                            c42112.f11532.f11503.add(this.f11532);
                            this.f11532.f11504.add(this.f11529.f11368.f11532);
                            this.f11532.f11493 = this;
                        }
                    }
                }
            }
        }
        if (this.f11532.f11504.size() == 0) {
            this.f11532.f11495 = true;
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ʿ */
    public void mo9455() {
        C4206 c4206 = this.f11535;
        if (c4206.f11502) {
            this.f11529.m9354(c4206.f11499);
        }
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˆ */
    void mo9456() {
        this.f11530 = null;
        this.f11535.m9474();
        this.f11536.m9474();
        this.f11525.m9474();
        this.f11532.m9474();
        this.f11534 = false;
    }

    @Override // p125.AbstractC4216
    /* JADX INFO: renamed from: ˑ */
    boolean mo9458() {
        return this.f11531 != C4179.EnumC4181.MATCH_CONSTRAINT || this.f11529.f11384 == 0;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    void m9484() {
        this.f11534 = false;
        this.f11535.m9474();
        this.f11535.f11502 = false;
        this.f11536.m9474();
        this.f11536.f11502 = false;
        this.f11525.m9474();
        this.f11525.f11502 = false;
        this.f11532.f11502 = false;
    }
}
