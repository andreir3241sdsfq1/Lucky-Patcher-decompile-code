package p123;

import java.util.ArrayList;
import p123.C4179;

/* JADX INFO: renamed from: ٴ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4175 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected C4179 f11296;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected C4179 f11297;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected C4179 f11298;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected C4179 f11299;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected C4179 f11300;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected C4179 f11301;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected C4179 f11302;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    protected ArrayList<C4179> f11303;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected int f11304;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected int f11305;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected float f11306 = 0.0f;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f11307;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int f11308;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f11309;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean f11310;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f11311;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f11312;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    protected boolean f11313;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    protected boolean f11314;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    protected boolean f11315;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    protected boolean f11316;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f11317;

    public C4175(C4179 c4179, int i, boolean z) {
        this.f11296 = c4179;
        this.f11311 = i;
        this.f11312 = z;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9303() {
        int i = this.f11311 * 2;
        C4179 c4179 = this.f11296;
        this.f11310 = true;
        C4179 c41792 = c4179;
        boolean z = false;
        while (!z) {
            this.f11304++;
            C4179[] c4179Arr = c4179.f11359;
            int i2 = this.f11311;
            C4179 c41793 = null;
            c4179Arr[i2] = null;
            c4179.f11358[i2] = null;
            if (c4179.m9366() != 8) {
                this.f11307++;
                C4179.EnumC4181 enumC4181M9381 = c4179.m9381(this.f11311);
                C4179.EnumC4181 enumC4181 = C4179.EnumC4181.MATCH_CONSTRAINT;
                if (enumC4181M9381 != enumC4181) {
                    this.f11308 += c4179.m9396(this.f11311);
                }
                int iM9307 = this.f11308 + c4179.f11375[i].m9307();
                this.f11308 = iM9307;
                int i3 = i + 1;
                this.f11308 = iM9307 + c4179.f11375[i3].m9307();
                int iM93072 = this.f11309 + c4179.f11375[i].m9307();
                this.f11309 = iM93072;
                this.f11309 = iM93072 + c4179.f11375[i3].m9307();
                if (this.f11297 == null) {
                    this.f11297 = c4179;
                }
                this.f11299 = c4179;
                C4179.EnumC4181[] enumC4181Arr = c4179.f11377;
                int i4 = this.f11311;
                if (enumC4181Arr[i4] == enumC4181) {
                    int i5 = c4179.f11386[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.f11305++;
                        float f = c4179.f11357[i4];
                        if (f > 0.0f) {
                            this.f11306 += f;
                        }
                        if (m9304(c4179, i4)) {
                            if (f < 0.0f) {
                                this.f11313 = true;
                            } else {
                                this.f11314 = true;
                            }
                            if (this.f11303 == null) {
                                this.f11303 = new ArrayList<>();
                            }
                            this.f11303.add(c4179);
                        }
                        if (this.f11301 == null) {
                            this.f11301 = c4179;
                        }
                        C4179 c41794 = this.f11302;
                        if (c41794 != null) {
                            c41794.f11358[this.f11311] = c4179;
                        }
                        this.f11302 = c4179;
                    }
                    if (this.f11311 == 0) {
                        if (c4179.f11382 != 0 || c4179.f11388 != 0 || c4179.f11390 != 0) {
                            this.f11310 = false;
                        }
                    } else if (c4179.f11384 != 0 || c4179.f11394 != 0 || c4179.f11396 != 0) {
                        this.f11310 = false;
                    }
                    if (c4179.f11399 != 0.0f) {
                        this.f11310 = false;
                        this.f11316 = true;
                    }
                }
            }
            if (c41792 != c4179) {
                c41792.f11359[this.f11311] = c4179;
            }
            C4176 c4176 = c4179.f11375[i + 1].f11321;
            if (c4176 != null) {
                C4179 c41795 = c4176.f11319;
                C4176 c41762 = c41795.f11375[i].f11321;
                if (c41762 != null && c41762.f11319 == c4179) {
                    c41793 = c41795;
                }
            }
            if (c41793 == null) {
                c41793 = c4179;
                z = true;
            }
            c41792 = c4179;
            c4179 = c41793;
        }
        C4179 c41796 = this.f11297;
        if (c41796 != null) {
            this.f11308 -= c41796.f11375[i].m9307();
        }
        C4179 c41797 = this.f11299;
        if (c41797 != null) {
            this.f11308 -= c41797.f11375[i + 1].m9307();
        }
        this.f11298 = c4179;
        if (this.f11311 == 0 && this.f11312) {
            this.f11300 = c4179;
        } else {
            this.f11300 = this.f11296;
        }
        this.f11315 = this.f11314 && this.f11313;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static boolean m9304(C4179 c4179, int i) {
        int i2;
        return c4179.m9366() != 8 && c4179.f11377[i] == C4179.EnumC4181.MATCH_CONSTRAINT && ((i2 = c4179.f11386[i]) == 0 || i2 == 3);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m9305() {
        if (!this.f11317) {
            m9303();
        }
        this.f11317 = true;
    }
}
