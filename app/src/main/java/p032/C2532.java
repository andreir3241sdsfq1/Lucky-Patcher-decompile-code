package p032;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import ru.aaaaabai.installer.R;
import sun.security.util.DerValue;

/* JADX INFO: renamed from: ʼˆ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2532 {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public static final Charset f6826;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public static final Charset f6827;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static final Charset f6828;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public static final Charset f6829;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public static final Charset f6830;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private static final Charset[] f6831;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public static final Charset f6832;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static final int[][] f6833;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private static final int[][] f6834;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private static final int[][] f6835;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static final int[][] f6836;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int f6837 = 7;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    int f6838 = 1;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int f6839 = 1;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    long f6840 = 0;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    long f6841 = 1;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f6842 = 1;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    int f6843 = 1;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    long f6844 = 0;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    long f6845 = 1;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int f6846 = 1;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f6847 = 1;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    long f6848 = 0;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    long f6849 = 1;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f6850 = 1;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int f6851 = 1;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    long f6852 = 0;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    long f6853 = 1;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    int f6854 = 0;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    int f6855 = 0;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    int f6856 = 0;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    boolean f6857 = false;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    int f6858 = 70;

    static {
        Charset charsetForName;
        Class cls = Integer.TYPE;
        f6833 = (int[][]) Array.newInstance((Class<?>) cls, 94, 94);
        f6834 = (int[][]) Array.newInstance((Class<?>) cls, R.styleable.AppCompatTheme_windowNoTitle, 191);
        f6835 = (int[][]) Array.newInstance((Class<?>) cls, 94, 158);
        f6836 = (int[][]) Array.newInstance((Class<?>) cls, 94, 94);
        f6832 = Charset.forName("UTF-8");
        f6826 = Charset.forName("GB2312");
        f6828 = Charset.forName("GBK");
        f6827 = Charset.forName("Unicode");
        f6830 = Charset.forName("Big5");
        try {
            charsetForName = Charset.forName("EUC-TW");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = f6832;
        }
        f6829 = charsetForName;
        f6831 = new Charset[]{charset, f6826, charset, f6827, charset, f6830, charsetForName, charset};
        Charset charset = f6832;
        Charset charset2 = f6828;
        m6764();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int m6759(byte[] bArr, int i, int i2) {
        while (i < i2) {
            byte b = bArr[i];
            int i3 = this.f6858;
            if (i3 <= 0) {
                return 0;
            }
            if (b < 0) {
                this.f6858 = i3 - 5;
            } else if (b == 27) {
                this.f6858 = i3 - 5;
            }
            i++;
        }
        return this.f6858;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int m6760(byte[] bArr, int i, int i2) {
        byte b;
        int i3 = (i2 + i) - 1;
        while (i < i3) {
            byte b2 = bArr[i];
            if (b2 < 0) {
                this.f6846++;
                if (-95 <= b2 && b2 <= -7 && ((64 <= (b = bArr[i + 1]) && b <= 126) || (-95 <= b && b <= -2))) {
                    this.f6847++;
                    this.f6849 += 500;
                    int i4 = b2 + 95;
                    int i5 = f6835[i4][(64 > b || b > 126) ? b + 159 : b + DerValue.TAG_PRIVATE];
                    if (i5 != 0) {
                        this.f6848 += (long) i5;
                    } else if (3 <= i4 && i4 <= 37) {
                        this.f6848 += 200;
                    }
                }
                i++;
            }
            i++;
        }
        return (int) (((this.f6847 / this.f6846) * 50.0f) + ((this.f6848 / this.f6849) * 50.0f));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int m6761(byte[] bArr, int i, int i2) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        int i3 = i2 + i;
        int i4 = i3 - 1;
        while (i < i4) {
            byte b5 = bArr[i];
            if (b5 < 0) {
                this.f6850++;
                int i5 = i + 3;
                if (i5 < i3 && -114 == b5 && -95 <= (b2 = bArr[i + 1]) && b2 <= -80 && -95 <= (b3 = bArr[i + 2]) && b3 <= -2 && -95 <= (b4 = bArr[i5]) && b4 <= -2) {
                    this.f6851++;
                } else if (-95 <= b5 && b5 <= -2 && -95 <= (b = bArr[(i5 = i + 1)]) && b <= -2) {
                    this.f6851++;
                    this.f6853 += 500;
                    int i6 = b5 + 95;
                    int i7 = f6836[i6][b + 95];
                    if (i7 != 0) {
                        this.f6852 += (long) i7;
                    } else if (35 <= i6 && i6 <= 92) {
                        this.f6852 += 150;
                    }
                }
                i = i5;
            }
            i++;
        }
        return (int) (((this.f6851 / this.f6850) * 50.0f) + ((this.f6852 / this.f6853) * 50.0f));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int m6762(byte[] bArr, int i, int i2) {
        byte b;
        int i3 = (i2 + i) - 1;
        while (i < i3) {
            byte b2 = bArr[i];
            if (b2 < 0) {
                this.f6838++;
                if (-95 <= b2 && b2 <= -9 && -95 <= (b = bArr[i + 1]) && b <= -2) {
                    this.f6839++;
                    this.f6841 += 500;
                    int i4 = b2 + 95;
                    int i5 = f6833[i4][b + 95];
                    if (i5 != 0) {
                        this.f6840 += (long) i5;
                    } else if (15 <= i4 && i4 < 55) {
                        this.f6840 += 200;
                    }
                }
                i++;
            }
            i++;
        }
        return (int) (((this.f6839 / this.f6838) * 50.0f) + ((this.f6840 / this.f6841) * 50.0f));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int m6763(byte[] bArr, int i, int i2) {
        byte b;
        byte b2;
        int i3 = (i2 + i) - 1;
        while (i < i3) {
            byte b3 = bArr[i];
            if (b3 < 0) {
                this.f6842++;
                if (-95 <= b3 && b3 <= -9 && -95 <= (b2 = bArr[i + 1]) && b2 <= -2) {
                    this.f6843++;
                    this.f6845 += 500;
                    int i4 = b3 + 95;
                    int i5 = f6833[i4][b2 + 95];
                    if (i5 != 0) {
                        this.f6844 += (long) i5;
                    } else if (15 <= i4 && i4 < 55) {
                        this.f6844 += 200;
                    }
                } else if (-127 <= b3 && b3 <= -2 && ((-128 <= (b = bArr[i + 1]) && b <= -2) || (64 <= b && b <= 126))) {
                    this.f6843++;
                    this.f6845 += 500;
                    int i6 = f6834[b3 + 127][(64 > b || b > 126) ? b + DerValue.TAG_CONTEXT : b + DerValue.TAG_PRIVATE];
                    if (i6 != 0) {
                        this.f6844 += (long) i6;
                    }
                }
                i++;
            }
            i++;
        }
        return ((int) (((this.f6843 / this.f6842) * 50.0f) + ((this.f6844 / this.f6845) * 50.0f))) - 1;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static void m6764() {
        for (int i = 0; i < 93; i++) {
            for (int i2 = 0; i2 < 93; i2++) {
                f6833[i][i2] = 0;
            }
        }
        for (int i3 = 0; i3 < 126; i3++) {
            for (int i4 = 0; i4 < 191; i4++) {
                f6834[i3][i4] = 0;
            }
        }
        for (int i5 = 0; i5 < 93; i5++) {
            for (int i6 = 0; i6 < 157; i6++) {
                f6835[i5][i6] = 0;
            }
        }
        for (int i7 = 0; i7 < 93; i7++) {
            for (int i8 = 0; i8 < 93; i8++) {
                f6836[i7][i8] = 0;
            }
        }
        int[][] iArr = f6833;
        int[] iArr2 = iArr[20];
        iArr2[35] = 599;
        int[] iArr3 = iArr[49];
        iArr3[26] = 598;
        int[] iArr4 = iArr[41];
        iArr4[38] = 597;
        int[] iArr5 = iArr[17];
        iArr5[26] = 596;
        int[] iArr6 = iArr[32];
        iArr6[42] = 595;
        int[] iArr7 = iArr[39];
        iArr7[42] = 594;
        int[] iArr8 = iArr[45];
        iArr8[49] = 593;
        int[] iArr9 = iArr[51];
        iArr9[57] = 592;
        int[] iArr10 = iArr[50];
        iArr10[47] = 591;
        int[] iArr11 = iArr[42];
        iArr11[90] = 590;
        int[] iArr12 = iArr[52];
        iArr12[65] = 589;
        int[] iArr13 = iArr[53];
        iArr13[47] = 588;
        int[] iArr14 = iArr[19];
        iArr14[82] = 587;
        int[] iArr15 = iArr[31];
        iArr15[19] = 586;
        int[] iArr16 = iArr[40];
        iArr16[46] = 585;
        int[] iArr17 = iArr[24];
        iArr17[89] = 584;
        int[] iArr18 = iArr[23];
        iArr18[85] = 583;
        iArr2[28] = 582;
        iArr11[20] = 581;
        int[] iArr19 = iArr[34];
        iArr19[38] = 580;
        iArr8[9] = 579;
        int[] iArr20 = iArr[54];
        iArr20[50] = 578;
        int[] iArr21 = iArr[25];
        iArr21[44] = 577;
        int[] iArr22 = iArr[35];
        iArr22[66] = 576;
        iArr2[55] = 575;
        int[] iArr23 = iArr[18];
        iArr23[85] = 574;
        iArr2[31] = 573;
        iArr3[17] = 572;
        iArr4[16] = 571;
        iArr22[73] = 570;
        iArr2[34] = 569;
        int[] iArr24 = iArr[29];
        iArr24[44] = 568;
        iArr22[38] = 567;
        iArr3[9] = 566;
        int[] iArr25 = iArr[46];
        iArr25[33] = 565;
        iArr3[51] = 564;
        iArr16[89] = 563;
        int[] iArr26 = iArr[26];
        iArr26[64] = 562;
        iArr20[51] = 561;
        iArr20[36] = 560;
        iArr7[4] = 559;
        iArr13[13] = 558;
        iArr17[92] = 557;
        int[] iArr27 = iArr[27];
        iArr27[49] = 556;
        int[] iArr28 = iArr[48];
        iArr28[6] = 555;
        int[] iArr29 = iArr[21];
        iArr29[51] = 554;
        int[] iArr30 = iArr[30];
        iArr30[40] = 553;
        iArr11[92] = 552;
        iArr15[78] = 551;
        iArr21[82] = 550;
        int[] iArr31 = iArr[47];
        iArr31[0] = 549;
        iArr19[19] = 548;
        iArr31[35] = 547;
        iArr29[63] = 546;
        int[] iArr32 = iArr[43];
        iArr32[75] = 545;
        iArr29[87] = 544;
        iArr22[59] = 543;
        iArr21[34] = 542;
        iArr29[27] = 541;
        iArr7[26] = 540;
        iArr19[26] = 539;
        iArr7[52] = 538;
        iArr10[57] = 537;
        int[] iArr33 = iArr[37];
        iArr33[79] = 536;
        iArr26[24] = 535;
        int[] iArr34 = iArr[22];
        iArr34[1] = 534;
        iArr23[40] = 533;
        iArr4[33] = 532;
        iArr13[26] = 531;
        iArr20[86] = 530;
        iArr2[16] = 529;
        iArr25[74] = 528;
        iArr30[19] = 527;
        iArr8[35] = 526;
        iArr8[61] = 525;
        iArr30[9] = 524;
        iArr4[53] = 523;
        iArr4[13] = 522;
        iArr10[34] = 521;
        iArr13[86] = 520;
        iArr31[47] = 519;
        iArr34[28] = 518;
        iArr10[53] = 517;
        iArr7[70] = 516;
        int[] iArr35 = iArr[38];
        iArr35[15] = 515;
        iArr11[88] = 514;
        int[] iArr36 = iArr[16];
        iArr36[29] = 513;
        iArr27[90] = 512;
        iArr24[12] = 511;
        int[] iArr37 = iArr[44];
        iArr37[22] = 510;
        iArr19[69] = 509;
        iArr17[10] = 508;
        iArr37[11] = 507;
        iArr7[92] = 506;
        iArr3[48] = 505;
        iArr15[46] = 504;
        iArr14[50] = 503;
        iArr29[14] = 502;
        iArr6[28] = 501;
        iArr23[3] = 500;
        iArr13[9] = 499;
        iArr19[80] = 498;
        iArr28[88] = 497;
        iArr25[53] = 496;
        iArr34[53] = 495;
        int[] iArr38 = iArr[28];
        iArr38[10] = 494;
        iArr37[65] = 493;
        iArr2[10] = 492;
        iArr16[76] = 491;
        iArr31[8] = 490;
        iArr10[74] = 489;
        iArr18[62] = 488;
        iArr3[65] = 487;
        iArr38[87] = 486;
        int[] iArr39 = iArr[15];
        iArr39[48] = 485;
        iArr34[7] = 484;
        iArr14[42] = 483;
        iArr4[20] = 482;
        iArr26[55] = 481;
        iArr29[93] = 480;
        iArr15[76] = 479;
        iArr19[31] = 478;
        iArr2[66] = 477;
        iArr9[33] = 476;
        iArr19[86] = 475;
        iArr33[67] = 474;
        iArr13[53] = 473;
        iArr16[88] = 472;
        iArr7[10] = 471;
        iArr17[3] = 470;
        iArr27[25] = 469;
        iArr26[15] = 468;
        iArr29[88] = 467;
        iArr12[62] = 466;
        iArr25[81] = 465;
        iArr35[72] = 464;
        iArr5[30] = 463;
        iArr12[92] = 462;
        iArr19[90] = 461;
        iArr29[7] = 460;
        int[] iArr40 = iArr[36];
        iArr40[13] = 459;
        iArr8[41] = 458;
        iArr6[5] = 457;
        iArr26[89] = 456;
        iArr18[87] = 455;
        iArr2[39] = 454;
        iArr27[23] = 453;
        iArr21[59] = 452;
        iArr3[20] = 451;
        iArr20[77] = 450;
        iArr27[67] = 449;
        iArr31[33] = 448;
        iArr4[17] = 447;
        iArr14[81] = 446;
        iArr36[66] = 445;
        iArr8[26] = 444;
        iArr3[81] = 443;
        iArr13[55] = 442;
        iArr36[26] = 441;
        iArr20[62] = 440;
        iArr2[70] = 439;
        iArr11[35] = 438;
        iArr2[57] = 437;
        iArr19[36] = 436;
        iArr25[63] = 435;
        iArr14[45] = 434;
        iArr29[10] = 433;
        iArr12[93] = 432;
        iArr21[2] = 431;
        iArr30[57] = 430;
        iArr4[24] = 429;
        iArr38[43] = 428;
        iArr8[86] = 427;
        iArr9[56] = 426;
        iArr33[28] = 425;
        iArr12[69] = 424;
        iArr32[92] = 423;
        iArr4[31] = 422;
        iArr33[87] = 421;
        iArr31[36] = 420;
        iArr36[16] = 419;
        iArr16[56] = 418;
        iArr17[55] = 417;
        iArr5[1] = 416;
        iArr22[57] = 415;
        iArr27[50] = 414;
        iArr26[14] = 413;
        iArr10[40] = 412;
        iArr7[19] = 411;
        iArr14[89] = 410;
        iArr24[91] = 409;
        iArr5[89] = 408;
        iArr7[74] = 407;
        iArr25[39] = 406;
        iArr16[28] = 405;
        iArr8[68] = 404;
        iArr32[10] = 403;
        iArr11[13] = 402;
        iArr37[81] = 401;
        iArr4[47] = 400;
        iArr28[58] = 399;
        iArr32[68] = 398;
        iArr36[79] = 397;
        iArr14[5] = 396;
        iArr20[59] = 395;
        iArr5[36] = 394;
        iArr23[0] = 393;
        iArr4[5] = 392;
        iArr4[72] = 391;
        iArr36[39] = 390;
        iArr20[0] = 389;
        iArr9[16] = 388;
        iArr24[36] = 387;
        iArr31[5] = 386;
        iArr31[51] = 385;
        iArr37[7] = 384;
        iArr22[30] = 383;
        iArr26[9] = 382;
        iArr36[7] = 381;
        iArr6[1] = 380;
        int[] iArr41 = iArr[33];
        iArr41[76] = 379;
        iArr19[91] = 378;
        iArr12[36] = 377;
        iArr26[77] = 376;
        iArr22[48] = 375;
        iArr16[80] = 374;
        iArr4[92] = 373;
        iArr27[93] = 372;
        iArr39[17] = 371;
        iArr36[76] = 370;
        iArr9[12] = 369;
        iArr23[20] = 368;
        iArr39[54] = 367;
        iArr10[5] = 366;
        iArr41[22] = 365;
        iArr33[57] = 364;
        iArr38[47] = 363;
        iArr11[31] = 362;
        iArr23[2] = 361;
        iArr32[64] = 360;
        iArr18[47] = 359;
        iArr38[79] = 358;
        iArr21[45] = 357;
        iArr18[91] = 356;
        iArr34[19] = 355;
        iArr21[46] = 354;
        iArr34[36] = 353;
        iArr20[85] = 352;
        iArr25[20] = 351;
        iArr27[37] = 350;
        iArr26[81] = 349;
        iArr11[29] = 348;
        iArr15[90] = 347;
        iArr4[59] = 346;
        iArr17[65] = 345;
        iArr37[84] = 344;
        iArr17[90] = 343;
        iArr35[54] = 342;
        iArr38[70] = 341;
        iArr27[15] = 340;
        iArr38[80] = 339;
        iArr24[8] = 338;
        iArr8[80] = 337;
        iArr13[37] = 336;
        iArr38[65] = 335;
        iArr18[86] = 334;
        iArr7[45] = 333;
        iArr13[32] = 332;
        iArr35[68] = 331;
        iArr8[78] = 330;
        iArr32[7] = 329;
        iArr25[82] = 328;
        iArr27[38] = 327;
        iArr36[62] = 326;
        iArr17[17] = 325;
        iArr34[70] = 324;
        iArr12[28] = 323;
        iArr18[40] = 322;
        iArr38[50] = 321;
        iArr11[91] = 320;
        iArr31[76] = 319;
        iArr39[42] = 318;
        iArr32[55] = 317;
        iArr24[84] = 316;
        iArr37[90] = 315;
        iArr13[16] = 314;
        iArr34[93] = 313;
        iArr19[10] = 312;
        iArr6[53] = 311;
        iArr32[65] = 310;
        iArr38[7] = 309;
        iArr22[46] = 308;
        iArr29[39] = 307;
        iArr37[18] = 306;
        iArr16[10] = 305;
        iArr20[53] = 304;
        iArr35[74] = 303;
        iArr38[26] = 302;
        iArr39[13] = 301;
        iArr7[34] = 300;
        iArr7[46] = 299;
        iArr11[66] = 298;
        iArr41[58] = 297;
        iArr39[56] = 296;
        iArr23[51] = 295;
        iArr3[68] = 294;
        iArr30[37] = 293;
        iArr9[84] = 292;
        iArr9[9] = 291;
        iArr16[70] = 290;
        iArr4[84] = 289;
        iArr38[64] = 288;
        iArr6[88] = 287;
        iArr17[5] = 286;
        iArr13[23] = 285;
        iArr11[27] = 284;
        iArr34[38] = 283;
        iArr6[86] = 282;
        iArr19[30] = 281;
        iArr35[63] = 280;
        iArr17[59] = 279;
        iArr34[81] = 278;
        iArr6[11] = 277;
        iArr9[21] = 276;
        iArr20[41] = 275;
        iArr29[50] = 274;
        iArr18[89] = 273;
        iArr14[87] = 272;
        iArr26[7] = 271;
        iArr30[75] = 270;
        iArr32[84] = 269;
        iArr9[25] = 268;
        iArr36[67] = 267;
        iArr6[9] = 266;
        iArr28[51] = 265;
        iArr7[7] = 264;
        iArr37[88] = 263;
        iArr12[24] = 262;
        iArr18[34] = 261;
        iArr6[75] = 260;
        iArr14[10] = 259;
        iArr38[91] = 258;
        iArr6[83] = 257;
        iArr21[75] = 256;
        iArr13[45] = 255;
        iArr24[85] = 254;
        iArr13[59] = 253;
        iArr36[2] = 252;
        iArr14[78] = 251;
        iArr39[75] = 250;
        iArr9[42] = 249;
        iArr8[67] = 248;
        iArr39[74] = 247;
        iArr21[81] = 246;
        iArr33[62] = 245;
        iArr36[55] = 244;
        iArr23[38] = 243;
        iArr18[23] = 242;
        iArr35[30] = 241;
        iArr5[28] = 240;
        iArr37[73] = 239;
        iArr18[78] = 238;
        iArr16[77] = 237;
        iArr35[87] = 236;
        iArr27[19] = 235;
        iArr35[82] = 234;
        iArr33[22] = 233;
        iArr4[30] = 232;
        iArr20[9] = 231;
        iArr6[30] = 230;
        iArr30[52] = 229;
        iArr16[84] = 228;
        iArr13[57] = 227;
        iArr27[27] = 226;
        iArr35[64] = 225;
        iArr23[43] = 224;
        iArr18[69] = 223;
        iArr38[12] = 222;
        iArr10[78] = 221;
        iArr10[1] = 220;
        iArr26[88] = 219;
        iArr40[40] = 218;
        iArr41[89] = 217;
        iArr4[28] = 216;
        iArr15[77] = 215;
        iArr25[1] = 214;
        iArr31[19] = 213;
        iArr22[55] = 212;
        iArr4[21] = 211;
        iArr27[10] = 210;
        iArr6[77] = 209;
        iArr26[37] = 208;
        iArr2[33] = 207;
        iArr4[52] = 206;
        iArr6[18] = 205;
        iArr35[13] = 204;
        iArr2[18] = 203;
        iArr2[24] = 202;
        iArr8[19] = 201;
        iArr23[53] = 200;
        int[][] iArr42 = f6835;
        int[] iArr43 = iArr42[9];
        iArr43[89] = 600;
        int[] iArr44 = iArr42[11];
        iArr44[15] = 599;
        int[] iArr45 = iArr42[3];
        iArr45[66] = 598;
        int[] iArr46 = iArr42[6];
        iArr46[121] = 597;
        iArr45[0] = 596;
        int[] iArr47 = iArr42[5];
        iArr47[82] = 595;
        iArr45[42] = 594;
        iArr47[34] = 593;
        iArr45[8] = 592;
        iArr45[6] = 591;
        iArr45[67] = 590;
        int[] iArr48 = iArr42[7];
        iArr48[139] = 589;
        int[] iArr49 = iArr42[23];
        iArr49[137] = 588;
        int[] iArr50 = iArr42[12];
        iArr50[46] = 587;
        int[] iArr51 = iArr42[4];
        iArr51[8] = 586;
        iArr51[41] = 585;
        int[] iArr52 = iArr42[18];
        iArr52[47] = 584;
        iArr50[114] = 583;
        iArr46[1] = 582;
        int[] iArr53 = iArr42[22];
        iArr53[60] = 581;
        iArr47[46] = 580;
        iArr44[79] = 579;
        iArr45[23] = 578;
        iArr48[114] = 577;
        int[] iArr54 = iArr42[29];
        iArr54[102] = 576;
        int[] iArr55 = iArr42[19];
        iArr55[14] = 575;
        iArr51[133] = 574;
        iArr45[29] = 573;
        iArr51[109] = 572;
        int[] iArr56 = iArr42[14];
        iArr56[127] = 571;
        iArr47[48] = 570;
        int[] iArr57 = iArr42[13];
        iArr57[104] = 569;
        iArr45[132] = 568;
        int[] iArr58 = iArr42[26];
        iArr58[64] = 567;
        iArr48[19] = 566;
        iArr51[12] = 565;
        iArr44[124] = 564;
        iArr48[89] = 563;
        int[] iArr59 = iArr42[15];
        iArr59[124] = 562;
        iArr51[108] = 561;
        iArr55[66] = 560;
        iArr45[21] = 559;
        int[] iArr60 = iArr42[24];
        iArr60[12] = 558;
        int[] iArr61 = iArr42[28];
        iArr61[111] = 557;
        iArr50[107] = 556;
        iArr45[112] = 555;
        int[] iArr62 = iArr42[8];
        iArr62[113] = 554;
        iArr47[40] = 553;
        iArr58[145] = 552;
        iArr45[48] = 551;
        iArr45[70] = 550;
        iArr53[17] = 549;
        int[] iArr63 = iArr42[16];
        iArr63[47] = 548;
        iArr45[53] = 547;
        iArr51[24] = 546;
        int[] iArr64 = iArr42[32];
        iArr64[120] = 545;
        iArr60[49] = 544;
        iArr60[142] = 543;
        iArr52[66] = 542;
        iArr54[150] = 541;
        iArr47[122] = 540;
        iArr47[114] = 539;
        iArr45[44] = 538;
        int[] iArr65 = iArr42[10];
        iArr65[128] = 537;
        iArr59[20] = 536;
        iArr57[33] = 535;
        iArr56[87] = 534;
        iArr45[126] = 533;
        iArr51[53] = 532;
        iArr51[40] = 531;
        iArr43[93] = 530;
        iArr59[137] = 529;
        iArr65[123] = 528;
        iArr51[56] = 527;
        iArr47[71] = 526;
        iArr65[8] = 525;
        iArr47[16] = 524;
        iArr47[146] = 523;
        iArr52[88] = 522;
        iArr60[4] = 521;
        int[] iArr66 = iArr42[20];
        iArr66[47] = 520;
        iArr47[33] = 519;
        iArr43[43] = 518;
        iArr66[12] = 517;
        iArr66[13] = 516;
        iArr47[156] = 515;
        iArr53[140] = 514;
        iArr62[146] = 513;
        int[] iArr67 = iArr42[21];
        iArr67[123] = 512;
        iArr51[90] = 511;
        iArr47[62] = 510;
        int[] iArr68 = iArr42[17];
        iArr68[59] = 509;
        iArr65[37] = 508;
        iArr52[107] = 507;
        iArr56[53] = 506;
        iArr53[51] = 505;
        iArr62[13] = 504;
        iArr47[29] = 503;
        iArr43[7] = 502;
        iArr53[14] = 501;
        iArr62[55] = 500;
        int[] iArr69 = iArr42[33];
        iArr69[9] = 499;
        iArr63[64] = 498;
        iArr48[131] = 497;
        int[] iArr70 = iArr42[34];
        iArr70[4] = 496;
        iArr48[101] = 495;
        iArr44[139] = 494;
        iArr45[135] = 493;
        iArr48[102] = 492;
        iArr68[13] = 491;
        iArr45[20] = 490;
        int[] iArr71 = iArr42[27];
        iArr71[106] = 489;
        iArr47[88] = 488;
        iArr46[33] = 487;
        iArr47[139] = 486;
        iArr46[0] = 485;
        iArr68[58] = 484;
        iArr47[133] = 483;
        iArr43[107] = 482;
        iArr49[39] = 481;
        iArr47[23] = 480;
        iArr45[79] = 479;
        iArr64[97] = 478;
        iArr45[136] = 477;
        iArr51[94] = 476;
        iArr67[61] = 475;
        iArr49[123] = 474;
        iArr58[16] = 473;
        iArr60[137] = 472;
        iArr53[18] = 471;
        iArr47[1] = 470;
        iArr66[119] = 469;
        iArr45[7] = 468;
        iArr65[79] = 467;
        iArr59[105] = 466;
        iArr45[144] = 465;
        iArr50[80] = 464;
        iArr59[73] = 463;
        iArr45[19] = 462;
        iArr62[109] = 461;
        iArr45[15] = 460;
        int[] iArr72 = iArr42[31];
        iArr72[82] = 459;
        iArr45[43] = 458;
        int[] iArr73 = iArr42[25];
        iArr73[119] = 457;
        iArr63[111] = 456;
        iArr48[77] = 455;
        iArr45[95] = 454;
        iArr60[82] = 453;
        iArr48[52] = 452;
        iArr43[151] = 451;
        iArr45[129] = 450;
        iArr47[87] = 449;
        iArr45[55] = 448;
        iArr62[153] = 447;
        iArr51[83] = 446;
        iArr45[114] = 445;
        iArr49[147] = 444;
        iArr59[31] = 443;
        iArr45[54] = 442;
        iArr44[122] = 441;
        iArr51[4] = 440;
        iArr70[149] = 439;
        iArr45[17] = 438;
        iArr67[64] = 437;
        iArr58[144] = 436;
        iArr51[62] = 435;
        iArr62[15] = 434;
        int[] iArr74 = iArr42[35];
        iArr74[80] = 433;
        iArr48[110] = 432;
        iArr49[114] = 431;
        iArr45[108] = 430;
        iArr45[62] = 429;
        iArr67[41] = 428;
        iArr59[99] = 427;
        iArr47[47] = 426;
        iArr51[96] = 425;
        iArr66[122] = 424;
        iArr47[21] = 423;
        iArr51[157] = 422;
        iArr63[14] = 421;
        iArr45[117] = 420;
        iArr48[129] = 419;
        iArr51[27] = 418;
        iArr47[30] = 417;
        iArr53[16] = 416;
        iArr47[64] = 415;
        iArr68[99] = 414;
        iArr68[57] = 413;
        iArr62[105] = 412;
        iArr47[112] = 411;
        iArr66[59] = 410;
        iArr46[129] = 409;
        iArr52[17] = 408;
        iArr45[92] = 407;
        iArr61[118] = 406;
        iArr45[109] = 405;
        iArr72[51] = 404;
        iArr57[116] = 403;
        iArr46[15] = 402;
        int[] iArr75 = iArr42[36];
        iArr75[136] = 401;
        iArr50[74] = 400;
        iArr66[88] = 399;
        iArr75[68] = 398;
        iArr45[147] = 397;
        iArr59[84] = 396;
        iArr63[32] = 395;
        iArr63[58] = 394;
        iArr48[66] = 393;
        iArr49[107] = 392;
        iArr43[6] = 391;
        iArr50[86] = 390;
        iArr49[112] = 389;
        iArr42[37][23] = 388;
        iArr45[138] = 387;
        iArr66[68] = 386;
        iArr59[116] = 385;
        iArr52[64] = 384;
        iArr50[139] = 383;
        iArr44[155] = 382;
        iArr51[156] = 381;
        iArr50[84] = 380;
        iArr52[49] = 379;
        iArr73[125] = 378;
        iArr73[147] = 377;
        iArr59[110] = 376;
        iArr55[96] = 375;
        int[] iArr76 = iArr42[30];
        iArr76[152] = 374;
        iArr46[31] = 373;
        iArr71[117] = 372;
        iArr45[10] = 371;
        iArr46[131] = 370;
        iArr57[112] = 369;
        iArr75[156] = 368;
        iArr51[60] = 367;
        iArr59[121] = 366;
        iArr51[112] = 365;
        iArr76[142] = 364;
        iArr49[154] = 363;
        iArr71[101] = 362;
        iArr43[140] = 361;
        iArr45[89] = 360;
        iArr52[148] = 359;
        iArr51[69] = 358;
        iArr63[49] = 357;
        iArr46[117] = 356;
        iArr75[55] = 355;
        iArr47[123] = 354;
        iArr51[126] = 353;
        iArr51[119] = 352;
        iArr43[95] = 351;
        iArr47[24] = 350;
        iArr63[133] = 349;
        iArr65[134] = 348;
        iArr58[59] = 347;
        iArr46[41] = 346;
        iArr46[146] = 345;
        iArr55[24] = 344;
        iArr47[113] = 343;
        iArr65[118] = 342;
        iArr70[151] = 341;
        iArr43[72] = 340;
        iArr72[25] = 339;
        iArr52[126] = 338;
        iArr52[28] = 337;
        iArr51[153] = 336;
        iArr45[84] = 335;
        iArr67[18] = 334;
        iArr73[129] = 333;
        iArr46[107] = 332;
        iArr50[25] = 331;
        iArr68[109] = 330;
        iArr48[76] = 329;
        iArr59[15] = 328;
        iArr51[14] = 327;
        iArr49[88] = 326;
        iArr52[2] = 325;
        iArr46[88] = 324;
        iArr63[84] = 323;
        iArr50[48] = 322;
        iArr48[68] = 321;
        iArr47[50] = 320;
        iArr57[54] = 319;
        iArr48[98] = 318;
        iArr44[6] = 317;
        iArr43[80] = 316;
        iArr63[41] = 315;
        iArr48[43] = 314;
        iArr61[117] = 313;
        iArr45[51] = 312;
        iArr48[3] = 311;
        iArr66[81] = 310;
        iArr51[2] = 309;
        iArr44[16] = 308;
        iArr65[4] = 307;
        iArr65[119] = 306;
        iArr46[142] = 305;
        iArr52[51] = 304;
        iArr62[144] = 303;
        iArr65[65] = 302;
        iArr44[64] = 301;
        iArr44[130] = 300;
        iArr43[92] = 299;
        iArr52[29] = 298;
        iArr52[78] = 297;
        iArr52[151] = 296;
        iArr69[127] = 295;
        iArr74[113] = 294;
        iArr65[155] = 293;
        iArr45[76] = 292;
        iArr75[123] = 291;
        iArr57[143] = 290;
        iArr47[135] = 289;
        iArr49[116] = 288;
        iArr46[101] = 287;
        iArr56[74] = 286;
        iArr48[153] = 285;
        iArr45[101] = 284;
        iArr43[74] = 283;
        iArr45[156] = 282;
        iArr51[147] = 281;
        iArr43[12] = 280;
        iArr52[133] = 279;
        iArr51[0] = 278;
        iArr48[155] = 277;
        iArr43[144] = 276;
        iArr49[49] = 275;
        iArr47[89] = 274;
        iArr65[11] = 273;
        iArr45[110] = 272;
        iArr45[40] = 271;
        iArr54[115] = 270;
        iArr43[100] = 269;
        iArr67[67] = 268;
        iArr49[145] = 267;
        iArr65[47] = 266;
        iArr51[31] = 265;
        iArr51[81] = 264;
        iArr53[62] = 263;
        iArr51[28] = 262;
        iArr71[39] = 261;
        iArr71[54] = 260;
        iArr64[46] = 259;
        iArr51[76] = 258;
        iArr58[15] = 257;
        iArr50[154] = 256;
        iArr43[150] = 255;
        iArr59[17] = 254;
        iArr47[129] = 253;
        iArr65[40] = 252;
        iArr57[37] = 251;
        iArr72[104] = 250;
        iArr45[152] = 249;
        iArr47[22] = 248;
        iArr62[48] = 247;
        iArr51[74] = 246;
        iArr46[17] = 245;
        iArr76[82] = 244;
        iArr51[116] = 243;
        iArr63[42] = 242;
        iArr47[55] = 241;
        iArr51[64] = 240;
        iArr56[19] = 239;
        iArr74[82] = 238;
        iArr76[139] = 237;
        iArr58[152] = 236;
        iArr64[32] = 235;
        iArr67[102] = 234;
        iArr65[131] = 233;
        iArr43[128] = 232;
        iArr45[87] = 231;
        iArr51[51] = 230;
        iArr65[15] = 229;
        iArr51[150] = 228;
        iArr48[4] = 227;
        iArr48[51] = 226;
        iArr48[157] = 225;
        iArr51[146] = 224;
        iArr51[91] = 223;
        iArr48[13] = 222;
        iArr68[116] = 221;
        iArr49[21] = 220;
        iArr47[106] = 219;
        iArr56[100] = 218;
        iArr65[152] = 217;
        iArr56[89] = 216;
        iArr46[138] = 215;
        iArr50[157] = 214;
        iArr65[102] = 213;
        iArr55[94] = 212;
        iArr48[74] = 211;
        iArr52[128] = 210;
        iArr71[111] = 209;
        iArr44[57] = 208;
        iArr45[131] = 207;
        iArr76[23] = 206;
        iArr76[126] = 205;
        iArr51[36] = 204;
        iArr58[124] = 203;
        iArr51[19] = 202;
        iArr43[152] = 201;
        int[][] iArr77 = f6836;
        int[] iArr78 = iArr77[48];
        iArr78[49] = 599;
        int[] iArr79 = iArr77[35];
        iArr79[65] = 598;
        int[] iArr80 = iArr77[41];
        iArr80[27] = 597;
        iArr79[0] = 596;
        int[] iArr81 = iArr77[39];
        iArr81[19] = 595;
        iArr79[42] = 594;
        int[] iArr82 = iArr77[38];
        iArr82[66] = 593;
        iArr79[8] = 592;
        iArr79[6] = 591;
        iArr79[66] = 590;
        int[] iArr83 = iArr77[43];
        iArr83[14] = 589;
        int[] iArr84 = iArr77[69];
        iArr84[80] = 588;
        int[] iArr85 = iArr77[50];
        iArr85[48] = 587;
        int[] iArr86 = iArr77[36];
        iArr86[71] = 586;
        int[] iArr87 = iArr77[37];
        iArr87[10] = 585;
        int[] iArr88 = iArr77[60];
        iArr88[52] = 584;
        int[] iArr89 = iArr77[51];
        iArr89[21] = 583;
        int[] iArr90 = iArr77[40];
        iArr90[2] = 582;
        int[] iArr91 = iArr77[67];
        iArr91[35] = 581;
        iArr82[78] = 580;
        int[] iArr92 = iArr77[49];
        iArr92[18] = 579;
        iArr79[23] = 578;
        int[] iArr93 = iArr77[42];
        iArr93[83] = 577;
        int[] iArr94 = iArr77[79];
        iArr94[47] = 576;
        int[] iArr95 = iArr77[61];
        iArr95[82] = 575;
        iArr82[7] = 574;
        iArr79[29] = 573;
        iArr87[77] = 572;
        int[] iArr96 = iArr77[54];
        iArr96[67] = 571;
        iArr82[80] = 570;
        int[] iArr97 = iArr77[52];
        iArr97[74] = 569;
        iArr86[37] = 568;
        int[] iArr98 = iArr77[74];
        iArr98[8] = 567;
        iArr80[83] = 566;
        iArr86[75] = 565;
        iArr92[63] = 564;
        iArr93[58] = 563;
        int[] iArr99 = iArr77[56];
        iArr99[33] = 562;
        iArr87[76] = 561;
        int[] iArr100 = iArr77[62];
        iArr100[39] = 560;
        iArr79[21] = 559;
        int[] iArr101 = iArr77[70];
        iArr101[19] = 558;
        iArr77[77][88] = 557;
        iArr89[14] = 556;
        iArr86[17] = 555;
        int[] iArr102 = iArr77[44];
        iArr102[51] = 554;
        iArr82[72] = 553;
        iArr98[90] = 552;
        iArr79[48] = 551;
        iArr79[69] = 550;
        int[] iArr103 = iArr77[66];
        iArr103[86] = 549;
        int[] iArr104 = iArr77[57];
        iArr104[20] = 548;
        iArr79[53] = 547;
        iArr86[87] = 546;
        int[] iArr105 = iArr77[84];
        iArr105[67] = 545;
        iArr101[56] = 544;
        int[] iArr106 = iArr77[71];
        iArr106[54] = 543;
        iArr88[70] = 542;
        int[] iArr107 = iArr77[80];
        iArr107[1] = 541;
        iArr81[59] = 540;
        iArr81[51] = 539;
        iArr79[44] = 538;
        iArr78[4] = 537;
        int[] iArr108 = iArr77[55];
        iArr108[24] = 536;
        iArr97[4] = 535;
        iArr96[26] = 534;
        iArr86[31] = 533;
        iArr87[22] = 532;
        iArr87[9] = 531;
        int[] iArr109 = iArr77[46];
        iArr109[0] = 530;
        iArr99[46] = 529;
        int[] iArr110 = iArr77[47];
        iArr110[93] = 528;
        iArr87[25] = 527;
        iArr81[8] = 526;
        iArr109[73] = 525;
        iArr82[48] = 524;
        iArr81[83] = 523;
        iArr88[92] = 522;
        iArr101[11] = 521;
        int[] iArr111 = iArr77[63];
        iArr111[84] = 520;
        iArr82[65] = 519;
        int[] iArr112 = iArr77[45];
        iArr112[45] = 518;
        iArr111[49] = 517;
        iArr111[50] = 516;
        iArr81[93] = 515;
        int[] iArr113 = iArr77[68];
        iArr113[20] = 514;
        iArr102[84] = 513;
        iArr103[34] = 512;
        iArr87[58] = 511;
        iArr81[0] = 510;
        int[] iArr114 = iArr77[59];
        iArr114[1] = 509;
        iArr110[8] = 508;
        iArr95[17] = 507;
        int[] iArr115 = iArr77[53];
        iArr115[87] = 506;
        iArr91[26] = 505;
        iArr83[46] = 504;
        iArr82[61] = 503;
        iArr112[9] = 502;
        iArr103[83] = 501;
        iArr83[88] = 500;
        iArr77[85][20] = 499;
        iArr104[36] = 498;
        iArr83[6] = 497;
        int[] iArr116 = iArr77[86];
        iArr116[77] = 496;
        iArr93[70] = 495;
        iArr92[78] = 494;
        iArr86[40] = 493;
        iArr93[71] = 492;
        int[] iArr117 = iArr77[58];
        iArr117[49] = 491;
        iArr79[20] = 490;
        int[] iArr118 = iArr77[76];
        iArr118[20] = 489;
        iArr81[25] = 488;
        iArr90[34] = 487;
        iArr81[76] = 486;
        iArr90[1] = 485;
        iArr114[0] = 484;
        iArr81[70] = 483;
        iArr109[14] = 482;
        iArr113[77] = 481;
        iArr82[55] = 480;
        iArr79[78] = 479;
        iArr105[44] = 478;
        iArr86[41] = 477;
        iArr87[62] = 476;
        int[] iArr119 = iArr77[65];
        iArr119[67] = 475;
        iArr84[66] = 474;
        int[] iArr120 = iArr77[73];
        iArr120[55] = 473;
        iArr106[49] = 472;
        iArr103[87] = 471;
        iArr82[33] = 470;
        int[] iArr121 = iArr77[64];
        iArr121[61] = 469;
        iArr79[7] = 468;
        iArr110[49] = 467;
        iArr99[14] = 466;
        iArr86[49] = 465;
        iArr85[81] = 464;
        iArr108[76] = 463;
        iArr79[19] = 462;
        iArr102[47] = 461;
        iArr79[15] = 460;
        int[] iArr122 = iArr77[82];
        iArr122[59] = 459;
        iArr79[43] = 458;
        iArr120[0] = 457;
        iArr104[83] = 456;
        iArr93[46] = 455;
        iArr86[0] = 454;
        iArr101[88] = 453;
        iArr93[22] = 452;
        iArr109[58] = 451;
        iArr86[34] = 450;
        iArr81[24] = 449;
        iArr79[55] = 448;
        iArr102[91] = 447;
        iArr87[51] = 446;
        iArr86[19] = 445;
        iArr84[90] = 444;
        iArr108[35] = 443;
        iArr79[54] = 442;
        iArr92[61] = 441;
        iArr86[67] = 440;
        int[] iArr123 = iArr77[88];
        iArr123[34] = 439;
        iArr79[17] = 438;
        iArr119[69] = 437;
        iArr98[89] = 436;
        iArr87[31] = 435;
        iArr83[48] = 434;
        int[] iArr124 = iArr77[89];
        iArr124[27] = 433;
        iArr93[79] = 432;
        iArr84[57] = 431;
        iArr86[13] = 430;
        iArr79[62] = 429;
        iArr119[47] = 428;
        iArr99[8] = 427;
        iArr82[79] = 426;
        iArr87[64] = 425;
        iArr121[64] = 424;
        iArr82[53] = 423;
        iArr82[31] = 422;
        iArr99[81] = 421;
        iArr86[22] = 420;
        iArr83[4] = 419;
        iArr86[90] = 418;
        iArr82[62] = 417;
        iArr103[85] = 416;
        iArr81[1] = 415;
        iArr114[40] = 414;
        iArr117[93] = 413;
        iArr102[43] = 412;
        iArr81[49] = 411;
        iArr121[2] = 410;
        iArr80[35] = 409;
        iArr88[22] = 408;
        iArr79[91] = 407;
        int[] iArr125 = iArr77[78];
        iArr125[1] = 406;
        iArr86[14] = 405;
        iArr122[29] = 404;
        iArr97[86] = 403;
        iArr90[16] = 402;
        int[] iArr126 = iArr77[91];
        iArr126[52] = 401;
        iArr85[75] = 400;
        iArr121[30] = 399;
        int[] iArr127 = iArr77[90];
        iArr127[78] = 398;
        iArr86[52] = 397;
        iArr108[87] = 396;
        iArr104[5] = 395;
        iArr104[31] = 394;
        iArr93[35] = 393;
        iArr84[50] = 392;
        iArr112[8] = 391;
        iArr85[87] = 390;
        iArr84[55] = 389;
        iArr77[92][3] = 388;
        iArr86[43] = 387;
        iArr121[10] = 386;
        iArr99[25] = 385;
        iArr88[68] = 384;
        iArr89[46] = 383;
        iArr85[0] = 382;
        iArr82[30] = 381;
        iArr85[85] = 380;
        iArr88[54] = 379;
        iArr120[6] = 378;
        iArr120[28] = 377;
        iArr99[19] = 376;
        iArr100[69] = 375;
        int[] iArr128 = iArr77[81];
        iArr128[66] = 374;
        iArr90[32] = 373;
        iArr118[31] = 372;
        iArr79[10] = 371;
        iArr80[37] = 370;
        iArr97[82] = 369;
        iArr126[72] = 368;
        iArr87[29] = 367;
        iArr99[30] = 366;
        iArr87[80] = 365;
        iArr128[56] = 364;
        iArr101[3] = 363;
        iArr118[15] = 362;
        iArr109[47] = 361;
        iArr79[88] = 360;
        iArr95[58] = 359;
        iArr87[37] = 358;
        iArr104[22] = 357;
        iArr80[23] = 356;
        iArr127[66] = 355;
        iArr81[60] = 354;
        iArr82[0] = 353;
        iArr87[87] = 352;
        iArr109[2] = 351;
        iArr82[56] = 350;
        iArr117[11] = 349;
        iArr78[10] = 348;
        iArr98[4] = 347;
        iArr90[42] = 346;
        iArr80[52] = 345;
        iArr95[92] = 344;
        iArr81[50] = 343;
        iArr110[88] = 342;
        iArr123[36] = 341;
        iArr112[73] = 340;
        iArr122[3] = 339;
        iArr95[36] = 338;
        iArr88[33] = 337;
        iArr82[27] = 336;
        iArr79[83] = 335;
        iArr119[24] = 334;
        iArr120[10] = 333;
        iArr80[13] = 332;
        iArr85[27] = 331;
        iArr114[50] = 330;
        iArr93[45] = 329;
        iArr108[19] = 328;
        iArr86[77] = 327;
        iArr84[31] = 326;
        iArr88[7] = 325;
        iArr90[88] = 324;
        iArr104[56] = 323;
        iArr85[50] = 322;
        iArr93[37] = 321;
        iArr82[82] = 320;
        iArr97[25] = 319;
        iArr93[67] = 318;
        iArr78[40] = 317;
        iArr112[81] = 316;
        iArr104[14] = 315;
        iArr93[13] = 314;
        iArr125[0] = 313;
        iArr79[51] = 312;
        iArr80[67] = 311;
        iArr121[23] = 310;
        iArr86[65] = 309;
        iArr78[50] = 308;
        iArr109[69] = 307;
        iArr110[89] = 306;
        iArr80[48] = 305;
        iArr88[56] = 304;
        iArr102[82] = 303;
        iArr110[35] = 302;
        iArr92[3] = 301;
        iArr92[69] = 300;
        iArr112[93] = 299;
        iArr88[34] = 298;
        iArr88[82] = 297;
        iArr95[61] = 296;
        iArr116[42] = 295;
        iArr124[60] = 294;
        iArr78[31] = 293;
        iArr79[75] = 292;
        iArr126[39] = 291;
        iArr115[19] = 290;
        iArr81[72] = 289;
        iArr84[59] = 288;
        iArr80[7] = 287;
        iArr96[13] = 286;
        iArr83[28] = 285;
        iArr86[6] = 284;
        iArr112[75] = 283;
        iArr86[61] = 282;
        iArr82[21] = 281;
        iArr112[14] = 280;
        iArr95[43] = 279;
        iArr86[63] = 278;
        iArr83[30] = 277;
        iArr109[51] = 276;
        iArr113[87] = 275;
        iArr81[26] = 274;
        iArr109[76] = 273;
        iArr86[15] = 272;
        iArr79[40] = 271;
        iArr94[60] = 270;
        iArr109[7] = 269;
        iArr119[72] = 268;
        iArr84[88] = 267;
        iArr110[18] = 266;
        iArr87[0] = 265;
        iArr87[49] = 264;
        iArr91[37] = 263;
        iArr86[91] = 262;
        int[] iArr129 = iArr77[75];
        iArr129[48] = 261;
        iArr129[63] = 260;
        int[] iArr130 = iArr77[83];
        iArr130[87] = 259;
        iArr87[44] = 258;
        iArr120[54] = 257;
        iArr89[61] = 256;
        iArr109[57] = 255;
        iArr108[21] = 254;
        iArr81[66] = 253;
        iArr110[11] = 252;
        iArr97[8] = 251;
        iArr122[81] = 250;
        iArr86[57] = 249;
        iArr82[54] = 248;
        iArr83[81] = 247;
        iArr87[42] = 246;
        iArr90[18] = 245;
        iArr107[90] = 244;
        iArr87[84] = 243;
        iArr104[15] = 242;
        iArr82[87] = 241;
        iArr87[32] = 240;
        iArr115[53] = 239;
        iArr124[29] = 238;
        iArr128[53] = 237;
        iArr129[3] = 236;
        iArr130[73] = 235;
        iArr103[13] = 234;
        iArr78[7] = 233;
        iArr109[35] = 232;
        iArr79[86] = 231;
        iArr87[20] = 230;
        iArr109[80] = 229;
        iArr82[24] = 228;
        iArr80[68] = 227;
        iArr93[21] = 226;
        iArr83[32] = 225;
        iArr82[20] = 224;
        iArr87[59] = 223;
        iArr80[77] = 222;
        iArr114[57] = 221;
        iArr113[59] = 220;
        iArr81[43] = 219;
        iArr96[39] = 218;
        iArr78[28] = 217;
        iArr96[28] = 216;
        iArr80[44] = 215;
        iArr89[64] = 214;
        iArr110[72] = 213;
        iArr100[67] = 212;
        iArr93[43] = 211;
        iArr95[38] = 210;
        iArr118[25] = 209;
        iArr78[91] = 208;
        iArr86[36] = 207;
        iArr107[32] = 206;
        iArr128[40] = 205;
        iArr87[5] = 204;
        iArr98[69] = 203;
        iArr86[82] = 202;
        iArr109[59] = 201;
        int[][] iArr131 = f6834;
        int[] iArr132 = iArr131[52];
        iArr132[132] = 600;
        int[] iArr133 = iArr131[73];
        iArr133[135] = 599;
        int[] iArr134 = iArr131[49];
        iArr134[123] = 598;
        int[] iArr135 = iArr131[77];
        iArr135[146] = 597;
        int[] iArr136 = iArr131[81];
        iArr136[123] = 596;
        int[] iArr137 = iArr131[82];
        iArr137[144] = 595;
        int[] iArr138 = iArr131[51];
        iArr138[179] = 594;
        int[] iArr139 = iArr131[83];
        iArr139[154] = 593;
        int[] iArr140 = iArr131[71];
        iArr140[139] = 592;
        int[] iArr141 = iArr131[64];
        iArr141[139] = 591;
        int[] iArr142 = iArr131[85];
        iArr142[144] = 590;
        iArr132[125] = 589;
        int[] iArr143 = iArr131[88];
        iArr143[25] = 588;
        iArr136[106] = 587;
        iArr136[148] = 586;
        int[] iArr144 = iArr131[62];
        iArr144[137] = 585;
        int[] iArr145 = iArr131[94];
        iArr145[0] = 584;
        int[] iArr146 = iArr131[1];
        iArr146[64] = 583;
        int[] iArr147 = iArr131[67];
        iArr147[163] = 582;
        int[] iArr148 = iArr131[20];
        iArr148[190] = 581;
        int[] iArr149 = iArr131[57];
        iArr149[131] = 580;
        int[] iArr150 = iArr131[29];
        iArr150[169] = 579;
        int[] iArr151 = iArr131[72];
        iArr151[143] = 578;
        int[] iArr152 = iArr131[0];
        iArr152[173] = 577;
        int[] iArr153 = iArr131[11];
        iArr153[23] = 576;
        int[] iArr154 = iArr131[61];
        iArr154[141] = 575;
        int[] iArr155 = iArr131[60];
        iArr155[123] = 574;
        iArr136[114] = 573;
        iArr137[131] = 572;
        iArr147[156] = 571;
        iArr140[167] = 570;
        iArr148[50] = 569;
        iArr135[132] = 568;
        int[] iArr156 = iArr131[84];
        iArr156[38] = 567;
        iArr131[26][29] = 566;
        int[] iArr157 = iArr131[74];
        iArr157[187] = 565;
        iArr144[116] = 564;
        iArr147[135] = 563;
        int[] iArr158 = iArr131[5];
        iArr158[86] = 562;
        iArr151[186] = 561;
        int[] iArr159 = iArr131[75];
        iArr159[161] = 560;
        int[] iArr160 = iArr131[78];
        iArr160[130] = 559;
        iArr145[30] = 558;
        iArr156[72] = 557;
        iArr146[67] = 556;
        iArr159[172] = 555;
        iArr157[185] = 554;
        int[] iArr161 = iArr131[53];
        iArr161[160] = 553;
        int[] iArr162 = iArr131[123];
        iArr162[14] = 552;
        int[] iArr163 = iArr131[79];
        iArr163[97] = 551;
        iArr142[110] = 550;
        iArr160[171] = 549;
        iArr132[131] = 548;
        int[] iArr164 = iArr131[56];
        iArr164[100] = 547;
        int[] iArr165 = iArr131[50];
        iArr165[182] = 546;
        iArr145[64] = 545;
        int[] iArr166 = iArr131[106];
        iArr166[74] = 544;
        iArr153[102] = 543;
        iArr161[124] = 542;
        iArr131[24][3] = 541;
        int[] iArr167 = iArr131[86];
        iArr167[148] = 540;
        iArr161[184] = 539;
        iArr167[147] = 538;
        iArr131[96][161] = 537;
        iArr137[77] = 536;
        int[] iArr168 = iArr131[59];
        iArr168[146] = 535;
        iArr156[126] = 534;
        iArr163[132] = 533;
        iArr142[123] = 532;
        iArr140[101] = 531;
        iArr142[106] = 530;
        iArr131[6][184] = 529;
        iArr149[156] = 528;
        iArr159[104] = 527;
        iArr165[137] = 526;
        iArr163[133] = 525;
        int[] iArr169 = iArr131[76];
        iArr169[108] = 524;
        iArr149[142] = 523;
        iArr156[130] = 522;
        iArr132[128] = 521;
        int[] iArr170 = iArr131[47];
        iArr170[44] = 520;
        iArr132[152] = 519;
        int[] iArr171 = iArr131[54];
        iArr171[104] = 518;
        iArr131[30][47] = 517;
        iArr140[123] = 516;
        iArr132[107] = 515;
        iArr131[45][84] = 514;
        iArr131[107][118] = 513;
        iArr158[161] = 512;
        int[] iArr172 = iArr131[48];
        iArr172[126] = 511;
        iArr147[170] = 510;
        iArr131[43][6] = 509;
        int[] iArr173 = iArr131[70];
        iArr173[112] = 508;
        iArr167[174] = 507;
        iArr156[166] = 506;
        iArr163[130] = 505;
        iArr149[141] = 504;
        iArr136[178] = 503;
        iArr164[187] = 502;
        iArr136[162] = 501;
        iArr161[104] = 500;
        iArr162[35] = 499;
        iArr173[169] = 498;
        int[] iArr174 = iArr131[69];
        iArr174[164] = 497;
        int[] iArr175 = iArr131[109];
        iArr175[61] = 496;
        iArr133[130] = 495;
        iArr144[134] = 494;
        iArr171[125] = 493;
        iArr163[105] = 492;
        iArr173[165] = 491;
        iArr140[189] = 490;
        int[] iArr176 = iArr131[23];
        iArr176[147] = 489;
        iArr138[139] = 488;
        iArr170[137] = 487;
        iArr135[123] = 486;
        iArr167[183] = 485;
        int[] iArr177 = iArr131[63];
        iArr177[173] = 484;
        iArr163[144] = 483;
        iArr156[159] = 482;
        iArr155[91] = 481;
        int[] iArr178 = iArr131[66];
        iArr178[187] = 480;
        iArr133[114] = 479;
        iArr142[56] = 478;
        iArr140[149] = 477;
        iArr156[189] = 476;
        int[] iArr179 = iArr131[104];
        iArr179[31] = 475;
        iArr139[82] = 474;
        int[] iArr180 = iArr131[68];
        iArr180[35] = 473;
        iArr153[77] = 472;
        iArr131[15][155] = 471;
        iArr139[153] = 470;
        iArr140[1] = 469;
        iArr161[190] = 468;
        iArr165[135] = 467;
        int[] iArr181 = iArr131[3];
        iArr181[147] = 466;
        iArr172[136] = 465;
        iArr178[166] = 464;
        int[] iArr182 = iArr131[55];
        iArr182[159] = 463;
        iArr137[150] = 462;
        int[] iArr183 = iArr131[58];
        iArr183[178] = 461;
        iArr141[102] = 460;
        iArr131[16][106] = 459;
        iArr180[110] = 458;
        iArr171[14] = 457;
        iArr155[140] = 456;
        iArr131[91][71] = 455;
        iArr171[150] = 454;
        iArr160[177] = 453;
        iArr160[117] = 452;
        iArr179[12] = 451;
        iArr133[150] = 450;
        iArr138[142] = 449;
        iArr136[145] = 448;
        iArr178[183] = 447;
        iArr138[178] = 446;
        iArr159[107] = 445;
        int[] iArr184 = iArr131[65];
        iArr184[119] = 444;
        iArr174[176] = 443;
        iArr168[122] = 442;
        iArr160[160] = 441;
        iArr142[183] = 440;
        iArr131[105][16] = 439;
        iArr133[110] = 438;
        iArr179[39] = 437;
        iArr131[119][16] = 436;
        iArr169[162] = 435;
        iArr147[152] = 434;
        iArr137[24] = 433;
        iArr133[121] = 432;
        iArr139[83] = 431;
        iArr137[145] = 430;
        iArr134[133] = 429;
        iArr145[13] = 428;
        iArr183[139] = 427;
        iArr157[189] = 426;
        iArr178[177] = 425;
        iArr142[184] = 424;
        iArr182[183] = 423;
        iArr140[107] = 422;
        iArr153[98] = 421;
        iArr151[153] = 420;
        int[] iArr185 = iArr131[2];
        iArr185[137] = 419;
        iArr168[147] = 418;
        iArr183[152] = 417;
        iArr182[144] = 416;
        iArr133[125] = 415;
        iArr132[154] = 414;
        iArr173[178] = 413;
        iArr163[148] = 412;
        iArr177[143] = 411;
        iArr165[140] = 410;
        iArr170[145] = 409;
        iArr172[123] = 408;
        iArr164[107] = 407;
        iArr156[83] = 406;
        iArr168[112] = 405;
        iArr131[124][72] = 404;
        iArr163[99] = 403;
        iArr181[37] = 402;
        iArr131[114][55] = 401;
        iArr142[152] = 400;
        iArr155[47] = 399;
        iArr184[96] = 398;
        iArr157[110] = 397;
        iArr167[182] = 396;
        iArr165[99] = 395;
        iArr147[186] = 394;
        iArr136[74] = 393;
        int[] iArr186 = iArr131[80];
        iArr186[37] = 392;
        iArr131[21][60] = 391;
        iArr131[110][12] = 390;
        iArr155[162] = 389;
        iArr150[115] = 388;
        iArr139[130] = 387;
        iArr132[136] = 386;
        iArr177[114] = 385;
        iArr134[127] = 384;
        iArr139[109] = 383;
        iArr178[128] = 382;
        iArr160[136] = 381;
        iArr136[180] = 380;
        iArr169[104] = 379;
        iArr164[156] = 378;
        iArr154[23] = 377;
        iArr131[4][30] = 376;
        iArr174[154] = 375;
        iArr131[100][37] = 374;
        iArr171[177] = 373;
        iArr176[119] = 372;
        iArr140[171] = 371;
        iArr156[146] = 370;
        iArr148[184] = 369;
        iArr167[76] = 368;
        iArr157[132] = 367;
        iArr170[97] = 366;
        iArr137[137] = 365;
        iArr145[56] = 364;
        iArr131[92][30] = 363;
        iArr131[19][117] = 362;
        iArr172[173] = 361;
        iArr185[136] = 360;
        iArr131[7][182] = 359;
        iArr157[188] = 358;
        int[] iArr187 = iArr131[14];
        iArr187[132] = 357;
        iArr144[172] = 356;
        iArr131[25][39] = 355;
        iArr142[129] = 354;
        iArr141[98] = 353;
        iArr147[127] = 352;
        iArr151[167] = 351;
        iArr149[143] = 350;
        iArr169[187] = 349;
        iArr139[181] = 348;
        iArr156[10] = 347;
        iArr182[166] = 346;
        iArr182[188] = 345;
        int[] iArr188 = iArr131[13];
        iArr188[151] = 344;
        iArr144[124] = 343;
        iArr161[136] = 342;
        iArr166[57] = 341;
        iArr170[166] = 340;
        iArr175[30] = 339;
        iArr160[114] = 338;
        iArr139[19] = 337;
        iArr164[162] = 336;
        iArr155[177] = 335;
        iArr143[9] = 334;
        iArr157[163] = 333;
        iArr132[156] = 332;
        iArr140[180] = 331;
        iArr155[57] = 330;
        iArr151[173] = 329;
        iArr137[91] = 328;
        iArr138[186] = 327;
        iArr159[86] = 326;
        iArr159[78] = 325;
        iArr169[170] = 324;
        iArr155[147] = 323;
        iArr137[75] = 322;
        iArr186[148] = 321;
        iArr167[150] = 320;
        iArr188[95] = 319;
        iArr152[11] = 318;
        iArr156[190] = 317;
        iArr169[166] = 316;
        iArr187[72] = 315;
        iArr147[144] = 314;
        iArr156[44] = 313;
        iArr151[125] = 312;
        iArr178[127] = 311;
        iArr155[25] = 310;
        iArr173[146] = 309;
        iArr163[135] = 308;
        iArr171[135] = 307;
        iArr155[104] = 306;
        iArr182[132] = 305;
        iArr145[2] = 304;
        iArr171[133] = 303;
        iArr164[190] = 302;
        iArr183[174] = 301;
        iArr186[144] = 300;
        iArr142[113] = 299;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int m6765(byte[] bArr, int i, int i2) {
        if (!this.f6857 && i2 >= 2) {
            byte b = bArr[i];
            if (-2 == b && -1 == bArr[i + 1]) {
                return 100;
            }
            if (-1 == b && -2 == bArr[i + 1]) {
                return 100;
            }
            this.f6857 = true;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int m6766(byte[] bArr, int i, int i2) {
        int i3;
        byte b;
        byte b2;
        int i4;
        byte b3;
        int i5 = i + i2;
        while (i < i5) {
            byte b4 = bArr[i];
            if ((b4 & 127) == b4) {
                this.f6855++;
            } else if (-64 <= b4 && b4 <= -33 && (i4 = i + 1) < i5 && -128 <= (b3 = bArr[i4]) && b3 <= -65) {
                this.f6854 += 2;
                i = i4;
            } else if (-32 <= b4 && b4 <= -17 && (i3 = i + 2) < i5 && -128 <= (b = bArr[i + 1]) && b <= -65 && -128 <= (b2 = bArr[i3]) && b2 <= -65) {
                this.f6854 += 3;
                i = i3;
            }
            i++;
        }
        int i6 = this.f6855;
        if (i6 == i2) {
            return 0;
        }
        int i7 = this.f6856 + (i2 - i6);
        this.f6856 = i7;
        int i8 = this.f6854;
        int i9 = (int) ((i8 / i7) * 100.0f);
        if (i9 > 98) {
            return i9;
        }
        if (i9 > 95 && i8 > 30) {
            return i9;
        }
        this.f6854 = 0;
        return 0;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Charset m6767() {
        return f6831[this.f6837];
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m6768(byte[] bArr) {
        m6769(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m6769(byte[] bArr, int i, int i2) {
        int[] iArr = {m6766(bArr, i, i2), m6762(bArr, i, i2), m6763(bArr, i, i2), m6765(bArr, i, i2), m6759(bArr, i, i2), m6760(bArr, i, i2), m6761(bArr, i, i2), 0};
        int i3 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = iArr[i4];
            if (i5 > i3) {
                this.f6837 = i4;
                i3 = i5;
            }
        }
        if (i3 <= 50) {
            this.f6837 = 7;
        }
    }
}
