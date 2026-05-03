package p006;

import p005.C1956;
import p005.C1974;
import p013.InterfaceC2096;
import p027.C2332;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1982 implements InterfaceC2096 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6232;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final EnumC4442 f6233;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6234;

    /* JADX INFO: renamed from: ʻˆ.ʼ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C1983 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f6235;

        static {
            int[] iArr = new int[EnumC4441.values().length];
            f6235 = iArr;
            try {
                iArr[EnumC4441.Format10t.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6235[EnumC4441.Format10x.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6235[EnumC4441.Format11n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6235[EnumC4441.Format11x.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6235[EnumC4441.Format12x.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6235[EnumC4441.Format20bc.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6235[EnumC4441.Format20t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6235[EnumC4441.Format21c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6235[EnumC4441.Format21ih.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6235[EnumC4441.Format21lh.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6235[EnumC4441.Format21s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6235[EnumC4441.Format21t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6235[EnumC4441.Format22b.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6235[EnumC4441.Format22c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6235[EnumC4441.Format22cs.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6235[EnumC4441.Format22s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6235[EnumC4441.Format22t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f6235[EnumC4441.Format22x.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f6235[EnumC4441.Format23x.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f6235[EnumC4441.Format30t.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f6235[EnumC4441.Format31c.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f6235[EnumC4441.Format31i.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f6235[EnumC4441.Format31t.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f6235[EnumC4441.Format32x.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f6235[EnumC4441.Format35c.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f6235[EnumC4441.Format35ms.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f6235[EnumC4441.Format35mi.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f6235[EnumC4441.Format3rc.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f6235[EnumC4441.Format3rmi.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f6235[EnumC4441.Format3rms.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f6235[EnumC4441.Format45cc.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f6235[EnumC4441.Format4rcc.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f6235[EnumC4441.Format51l.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f6235[EnumC4441.PackedSwitchPayload.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f6235[EnumC4441.SparseSwitchPayload.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f6235[EnumC4441.ArrayPayload.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
        }
    }

    public AbstractC1982(C1956 c1956, EnumC4442 enumC4442, int i) {
        this.f6232 = c1956;
        this.f6233 = enumC4442;
        this.f6234 = i;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static AbstractC1982 m5775(C1956 c1956, EnumC4442 enumC4442, int i) {
        if (enumC4442 == null) {
            return new C2003(c1956, i);
        }
        switch (C1983.f6235[enumC4442.f12324.ordinal()]) {
            case 1:
                return new C1985(c1956, enumC4442, i);
            case 2:
                return new C1987(c1956, enumC4442, i);
            case 3:
                return new C1989(c1956, enumC4442, i);
            case 4:
                return new C1991(c1956, enumC4442, i);
            case 5:
                return new C1993(c1956, enumC4442, i);
            case 6:
                return new C1997(c1956, enumC4442, i);
            case 7:
                return new C2001(c1956, enumC4442, i);
            case 8:
                return new C2002(c1956, enumC4442, i);
            case 9:
                return new C2004(c1956, enumC4442, i);
            case 10:
                return new C2005(c1956, enumC4442, i);
            case 11:
                return new C2006(c1956, enumC4442, i);
            case 12:
                return new C2007(c1956, enumC4442, i);
            case 13:
                return new C2008(c1956, enumC4442, i);
            case 14:
                return new C2010(c1956, enumC4442, i);
            case 15:
                return new C2011(c1956, enumC4442, i);
            case 16:
                return new C2013(c1956, enumC4442, i);
            case 17:
                return new C2015(c1956, enumC4442, i);
            case 18:
                return new C2016(c1956, enumC4442, i);
            case 19:
                return new C2017(c1956, enumC4442, i);
            case 20:
                return new C2018(c1956, enumC4442, i);
            case 21:
                return new C2019(c1956, enumC4442, i);
            case 22:
                return new C2020(c1956, enumC4442, i);
            case 23:
                return new C2021(c1956, enumC4442, i);
            case 24:
                return new C2022(c1956, enumC4442, i);
            case 25:
                return new C2012(c1956, enumC4442, i);
            case 26:
                return new C1981(c1956, enumC4442, i);
            case 27:
                return new C2014(c1956, enumC4442, i);
            case 28:
                return new C1986(c1956, enumC4442, i);
            case 29:
                return new C1984(c1956, enumC4442, i);
            case 30:
                return new C1990(c1956, enumC4442, i);
            case 31:
                return new C1988(c1956, enumC4442, i);
            case 32:
                return new C2009(c1956, enumC4442, i);
            case 33:
                return new C1992(c1956, enumC4442, i);
            case 34:
                return new C1998(c1956, i);
            case 35:
                return new C1994(c1956, i);
            case 36:
                return new C1975(c1956, i);
            default:
                throw new C2332("Unexpected opcode format: %s", enumC4442.f12324.toString());
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static InterfaceC2096 m5776(C1974 c1974) {
        int iM5692 = c1974.m5692();
        if (iM5692 == 0) {
            iM5692 = c1974.m5693();
        }
        AbstractC1982 abstractC1982M5775 = m5775((C1956) c1974.f6094, ((C1956) c1974.f6094).m5741().m9980(iM5692), c1974.m5690());
        c1974.m5691(abstractC1982M5775.getCodeUnits() * 2);
        return abstractC1982M5775;
    }

    @Override // p013.InterfaceC2096
    public int getCodeUnits() {
        return this.f6233.f12324.f12057 / 2;
    }

    @Override // p013.InterfaceC2096
    public EnumC4442 getOpcode() {
        return this.f6233;
    }
}
