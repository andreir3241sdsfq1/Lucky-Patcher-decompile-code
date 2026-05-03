package p125;

import java.util.ArrayList;
import org.jf.dexlib2.Opcode;
import p121.C4155;
import p123.C4176;
import p123.C4179;
import p123.C4182;
import p123.C4183;
import p123.C4187;
import p123.C4188;
import p123.InterfaceC4185;

/* JADX INFO: renamed from: ᐧ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4200 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ArrayList<C4179> f11469 = new ArrayList<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4201 f11470 = new C4201();

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C4182 f11471;

    /* JADX INFO: renamed from: ᐧ.ʼ$ʻ, reason: contains not printable characters */
    public static class C4201 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C4179.EnumC4181 f11472;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C4179.EnumC4181 f11473;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f11474;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f11475;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public int f11476;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int f11477;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public int f11478;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public boolean f11479;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public boolean f11480;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public boolean f11481;
    }

    /* JADX INFO: renamed from: ᐧ.ʼ$ʼ, reason: contains not printable characters */
    public interface InterfaceC4202 {
        /* JADX INFO: renamed from: ʻ */
        void mo1206();

        /* JADX INFO: renamed from: ʼ */
        void mo1207(C4179 c4179, C4201 c4201);
    }

    public C4200(C4182 c4182) {
        this.f11471 = c4182;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m9445(InterfaceC4202 interfaceC4202, C4179 c4179, boolean z) {
        this.f11470.f11472 = c4179.m9392();
        this.f11470.f11473 = c4179.m9363();
        this.f11470.f11474 = c4179.m9372();
        this.f11470.f11475 = c4179.m9386();
        C4201 c4201 = this.f11470;
        c4201.f11480 = false;
        c4201.f11481 = z;
        C4179.EnumC4181 enumC4181 = c4201.f11472;
        C4179.EnumC4181 enumC41812 = C4179.EnumC4181.MATCH_CONSTRAINT;
        boolean z2 = enumC4181 == enumC41812;
        boolean z3 = c4201.f11473 == enumC41812;
        boolean z4 = z2 && c4179.f11399 > 0.0f;
        boolean z5 = z3 && c4179.f11399 > 0.0f;
        if (z4 && c4179.f11386[0] == 4) {
            c4201.f11472 = C4179.EnumC4181.FIXED;
        }
        if (z5 && c4179.f11386[1] == 4) {
            c4201.f11473 = C4179.EnumC4181.FIXED;
        }
        interfaceC4202.mo1207(c4179, c4201);
        c4179.m9352(this.f11470.f11476);
        c4179.m9328(this.f11470.f11477);
        c4179.m9327(this.f11470.f11479);
        c4179.m9322(this.f11470.f11478);
        C4201 c42012 = this.f11470;
        c42012.f11481 = false;
        return c42012.f11480;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m9446(C4182 c4182) {
        int size = c4182.f11463.size();
        InterfaceC4202 interfaceC4202M9407 = c4182.m9407();
        for (int i = 0; i < size; i++) {
            C4179 c4179 = c4182.f11463.get(i);
            if (!(c4179 instanceof C4183) && (!c4179.f11368.f11532.f11502 || !c4179.f11370.f11532.f11502)) {
                C4179.EnumC4181 enumC4181M9381 = c4179.m9381(0);
                C4179.EnumC4181 enumC4181M93812 = c4179.m9381(1);
                C4179.EnumC4181 enumC4181 = C4179.EnumC4181.MATCH_CONSTRAINT;
                if (enumC4181M9381 != enumC4181 || c4179.f11382 == 1 || enumC4181M93812 != enumC4181 || c4179.f11384 == 1) {
                    m9445(interfaceC4202M9407, c4179, false);
                }
            }
        }
        interfaceC4202M9407.mo1206();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m9447(C4182 c4182, String str, int i, int i2) {
        int iM9321 = c4182.m9321();
        int iM9384 = c4182.m9384();
        c4182.m9341(0);
        c4182.m9340(0);
        c4182.m9352(i);
        c4182.m9328(i2);
        c4182.m9341(iM9321);
        c4182.m9340(iM9384);
        this.f11471.mo9401();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public long m9448(C4182 c4182, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean zM9405;
        int i10;
        boolean z;
        boolean z2;
        int i11;
        int i12;
        InterfaceC4202 interfaceC4202;
        boolean z3;
        int i13;
        int i14;
        boolean z4;
        InterfaceC4202 interfaceC4202M9407 = c4182.m9407();
        int size = c4182.f11463.size();
        int iM9372 = c4182.m9372();
        int iM9386 = c4182.m9386();
        boolean zM9433 = C4187.m9433(i, Opcode.VOLATILE_FIELD_ACCESSOR);
        boolean z5 = true;
        boolean z6 = zM9433 || C4187.m9433(i, 64);
        if (z6) {
            for (int i15 = 0; i15 < size; i15++) {
                C4179 c4179 = c4182.f11463.get(i15);
                C4179.EnumC4181 enumC4181M9392 = c4179.m9392();
                C4179.EnumC4181 enumC4181 = C4179.EnumC4181.MATCH_CONSTRAINT;
                boolean z7 = (enumC4181M9392 == enumC4181) && (c4179.m9363() == enumC4181) && c4179.m9383() > 0.0f;
                if ((c4179.m9389() && z7) || ((c4179.m9393() && z7) || (c4179 instanceof C4188) || c4179.m9389() || c4179.m9393())) {
                    z6 = false;
                    break;
                }
            }
        }
        if (z6) {
            boolean z8 = C4155.f11212;
        }
        if (z6 && ((i4 == 1073741824 && i6 == 1073741824) || zM9433)) {
            int iMin = Math.min(c4182.m9382(), i5);
            int iMin2 = Math.min(c4182.m9397(), i7);
            if (i4 == 1073741824 && c4182.m9372() != iMin) {
                c4182.m9352(iMin);
                c4182.m9409();
            }
            if (i6 == 1073741824 && c4182.m9386() != iMin2) {
                c4182.m9328(iMin2);
                c4182.m9409();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zM9405 = c4182.m9404(zM9433);
                i10 = 2;
            } else {
                zM9405 = c4182.m9405(zM9433);
                if (i4 == 1073741824) {
                    zM9405 &= c4182.m9406(zM9433, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zM9405 &= c4182.m9406(zM9433, 1);
                    i10++;
                }
            }
            if (zM9405) {
                c4182.mo9356(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            zM9405 = false;
            i10 = 0;
        }
        if (zM9405 && i10 == 2) {
            return 0L;
        }
        if (size > 0) {
            m9446(c4182);
        }
        int iM9408 = c4182.m9408();
        int size2 = this.f11469.size();
        if (size > 0) {
            m9447(c4182, "First pass", iM9372, iM9386);
        }
        if (size2 > 0) {
            C4179.EnumC4181 enumC4181M93922 = c4182.m9392();
            C4179.EnumC4181 enumC41812 = C4179.EnumC4181.WRAP_CONTENT;
            boolean z9 = enumC4181M93922 == enumC41812;
            boolean z10 = c4182.m9363() == enumC41812;
            int iMax = Math.max(c4182.m9372(), this.f11471.m9321());
            int iMax2 = Math.max(c4182.m9386(), this.f11471.m9384());
            int i16 = 0;
            boolean zM9435 = false;
            while (i16 < size2) {
                C4179 c41792 = this.f11469.get(i16);
                if (c41792 instanceof C4188) {
                    int iM93722 = c41792.m9372();
                    i14 = iM9408;
                    int iM93862 = c41792.m9386();
                    boolean zM9445 = zM9435 | m9445(interfaceC4202M9407, c41792, z5);
                    int iM93723 = c41792.m9372();
                    int iM93863 = c41792.m9386();
                    if (iM93723 != iM93722) {
                        c41792.m9352(iM93723);
                        if (z9 && c41792.m9359() > iMax) {
                            iMax = Math.max(iMax, c41792.m9359() + c41792.mo9369(C4176.EnumC4178.RIGHT).m9307());
                        }
                        z4 = true;
                    } else {
                        z4 = zM9445;
                    }
                    if (iM93863 != iM93862) {
                        c41792.m9328(iM93863);
                        if (z10 && c41792.m9375() > iMax2) {
                            iMax2 = Math.max(iMax2, c41792.m9375() + c41792.mo9369(C4176.EnumC4178.BOTTOM).m9307());
                        }
                        z4 = true;
                    }
                    zM9435 = z4 | ((C4188) c41792).m9435();
                } else {
                    i14 = iM9408;
                }
                i16++;
                iM9408 = i14;
                z5 = true;
            }
            int i17 = iM9408;
            int i18 = 0;
            for (int i19 = 2; i18 < i19; i19 = 2) {
                int i20 = 0;
                while (i20 < size2) {
                    C4179 c41793 = this.f11469.get(i20);
                    if (((c41793 instanceof InterfaceC4185) && !(c41793 instanceof C4188)) || (c41793 instanceof C4183) || c41793.m9366() == 8 || ((c41793.f11368.f11532.f11502 && c41793.f11370.f11532.f11502) || (c41793 instanceof C4188))) {
                        i11 = size2;
                        interfaceC4202 = interfaceC4202M9407;
                        i12 = i18;
                    } else {
                        int iM93724 = c41793.m9372();
                        int iM93864 = c41793.m9386();
                        i11 = size2;
                        int iM9371 = c41793.m9371();
                        i12 = i18;
                        boolean zM94452 = zM9435 | m9445(interfaceC4202M9407, c41793, true);
                        int iM93725 = c41793.m9372();
                        interfaceC4202 = interfaceC4202M9407;
                        int iM93865 = c41793.m9386();
                        if (iM93725 != iM93724) {
                            c41793.m9352(iM93725);
                            if (z9 && c41793.m9359() > iMax) {
                                iMax = Math.max(iMax, c41793.m9359() + c41793.mo9369(C4176.EnumC4178.RIGHT).m9307());
                            }
                            z3 = true;
                        } else {
                            z3 = zM94452;
                        }
                        if (iM93865 != iM93864) {
                            c41793.m9328(iM93865);
                            if (z10 && c41793.m9375() > iMax2) {
                                iMax2 = Math.max(iMax2, c41793.m9375() + c41793.mo9369(C4176.EnumC4178.BOTTOM).m9307());
                            }
                            z3 = true;
                        }
                        if (!c41793.m9387() || iM9371 == c41793.m9371()) {
                            zM9435 = z3;
                        } else {
                            i13 = 1;
                            zM9435 = true;
                            i20 += i13;
                            size2 = i11;
                            interfaceC4202M9407 = interfaceC4202;
                            i18 = i12;
                        }
                    }
                    i13 = 1;
                    i20 += i13;
                    size2 = i11;
                    interfaceC4202M9407 = interfaceC4202;
                    i18 = i12;
                }
                int i21 = size2;
                InterfaceC4202 interfaceC42022 = interfaceC4202M9407;
                int i22 = i18;
                if (zM9435) {
                    m9447(c4182, "intermediate pass", iM9372, iM9386);
                    zM9435 = false;
                }
                i18 = i22 + 1;
                size2 = i21;
                interfaceC4202M9407 = interfaceC42022;
            }
            if (zM9435) {
                m9447(c4182, "2nd pass", iM9372, iM9386);
                if (c4182.m9372() < iMax) {
                    c4182.m9352(iMax);
                    z = true;
                } else {
                    z = false;
                }
                if (c4182.m9386() < iMax2) {
                    c4182.m9328(iMax2);
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    m9447(c4182, "3rd pass", iM9372, iM9386);
                }
            }
            iM9408 = i17;
        }
        c4182.m9417(iM9408);
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9449(p123.C4182 r7) {
        /*
            r6 = this;
            java.util.ArrayList<ٴ.ʿ> r0 = r6.f11469
            r0.clear()
            java.util.ArrayList<ٴ.ʿ> r0 = r7.f11463
            int r0 = r0.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L3a
            java.util.ArrayList<ٴ.ʿ> r2 = r7.f11463
            java.lang.Object r2 = r2.get(r1)
            ٴ.ʿ r2 = (p123.C4179) r2
            ٴ.ʿ$ʼ r3 = r2.m9392()
            ٴ.ʿ$ʼ r4 = p123.C4179.EnumC4181.MATCH_CONSTRAINT
            if (r3 == r4) goto L32
            ٴ.ʿ$ʼ r3 = r2.m9392()
            ٴ.ʿ$ʼ r5 = p123.C4179.EnumC4181.MATCH_PARENT
            if (r3 == r5) goto L32
            ٴ.ʿ$ʼ r3 = r2.m9363()
            if (r3 == r4) goto L32
            ٴ.ʿ$ʼ r3 = r2.m9363()
            if (r3 != r5) goto L37
        L32:
            java.util.ArrayList<ٴ.ʿ> r3 = r6.f11469
            r3.add(r2)
        L37:
            int r1 = r1 + 1
            goto Lc
        L3a:
            r7.m9409()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p125.C4200.m9449(ٴ.ˆ):void");
    }
}
