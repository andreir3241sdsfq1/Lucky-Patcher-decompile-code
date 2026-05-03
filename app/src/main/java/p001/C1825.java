package p001;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import org.jf.dexlib2.analysis.RegisterType;

/* JADX INFO: renamed from: ʻʻ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1825 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static final InterfaceC1846 f5889;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final String f5890;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final String f5891;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static final C1825 f5892;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static final C1825 f5893;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final boolean f5894;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f5895;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC1846 f5896;

    /* JADX INFO: renamed from: ʻʻ.ʻ$ʻ, reason: contains not printable characters */
    public static final class C1826 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f5897;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f5898;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private InterfaceC1846 f5899;

        public C1826() {
            m5528(C1825.m5519(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static C1825 m5527(boolean z) {
            return z ? C1825.f5893 : C1825.f5892;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private void m5528(boolean z) {
            this.f5897 = z;
            this.f5899 = C1825.f5889;
            this.f5898 = 2;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C1825 m5529() {
            return (this.f5898 == 2 && this.f5899 == C1825.f5889) ? m5527(this.f5897) : new C1825(this.f5897, this.f5898, this.f5899);
        }
    }

    /* JADX INFO: renamed from: ʻʻ.ʻ$ʼ, reason: contains not printable characters */
    private static class C1827 {

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private static final byte[] f5900 = new byte[1792];

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final CharSequence f5901;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f5902;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final int f5903;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f5904;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private char f5905;

        static {
            for (int i = 0; i < 1792; i++) {
                f5900[i] = Character.getDirectionality(i);
            }
        }

        C1827(CharSequence charSequence, boolean z) {
            this.f5901 = charSequence;
            this.f5902 = z;
            this.f5903 = charSequence.length();
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static byte m5530(char c) {
            return c < 1792 ? f5900[c] : Character.getDirectionality(c);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private byte m5531() {
            char cCharAt;
            int i = this.f5904;
            do {
                int i2 = this.f5904;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5901;
                int i3 = i2 - 1;
                this.f5904 = i3;
                cCharAt = charSequence.charAt(i3);
                this.f5905 = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f5904 = i;
            this.f5905 = ';';
            return RegisterType.LONG_HI;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private byte m5532() {
            char cCharAt;
            do {
                int i = this.f5904;
                if (i >= this.f5903) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5901;
                this.f5904 = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f5905 = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private byte m5533() {
            char cCharAt;
            int i = this.f5904;
            while (true) {
                int i2 = this.f5904;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5901;
                int i3 = i2 - 1;
                this.f5904 = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f5905 = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.f5904;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f5901;
                            int i5 = i4 - 1;
                            this.f5904 = i5;
                            cCharAt = charSequence2.charAt(i5);
                            this.f5905 = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f5904 = i;
            this.f5905 = '>';
            return RegisterType.LONG_HI;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private byte m5534() {
            char cCharAt;
            int i = this.f5904;
            while (true) {
                int i2 = this.f5904;
                if (i2 >= this.f5903) {
                    this.f5904 = i;
                    this.f5905 = '<';
                    return RegisterType.LONG_HI;
                }
                CharSequence charSequence = this.f5901;
                this.f5904 = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.f5905 = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.f5904;
                        if (i3 < this.f5903) {
                            CharSequence charSequence2 = this.f5901;
                            this.f5904 = i3 + 1;
                            cCharAt = charSequence2.charAt(i3);
                            this.f5905 = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        byte m5535() {
            char cCharAt = this.f5901.charAt(this.f5904 - 1);
            this.f5905 = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f5901, this.f5904);
                this.f5904 -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f5904--;
            byte bM5530 = m5530(this.f5905);
            if (!this.f5902) {
                return bM5530;
            }
            char c = this.f5905;
            return c == '>' ? m5533() : c == ';' ? m5531() : bM5530;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        byte m5536() {
            char cCharAt = this.f5901.charAt(this.f5904);
            this.f5905 = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f5901, this.f5904);
                this.f5904 += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f5904++;
            byte bM5530 = m5530(this.f5905);
            if (!this.f5902) {
                return bM5530;
            }
            char c = this.f5905;
            return c == '<' ? m5534() : c == '&' ? m5532() : bM5530;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int m5537() {
            this.f5904 = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5904 < this.f5903 && i == 0) {
                byte bM5536 = m5536();
                if (bM5536 != 0) {
                    if (bM5536 == 1 || bM5536 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (bM5536 != 9) {
                        switch (bM5536) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f5904 > 0) {
                switch (m5535()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int m5538() {
            this.f5904 = this.f5903;
            int i = 0;
            int i2 = 0;
            while (this.f5904 > 0) {
                byte bM5535 = m5535();
                if (bM5535 == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bM5535 == 1 || bM5535 == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bM5535 != 9) {
                    switch (bM5535) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 == 0) {
                                i2 = i;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        InterfaceC1846 interfaceC1846 = C1848.f5911;
        f5889 = interfaceC1846;
        f5890 = Character.toString((char) 8206);
        f5891 = Character.toString((char) 8207);
        f5892 = new C1825(false, 2, interfaceC1846);
        f5893 = new C1825(true, 2, interfaceC1846);
    }

    C1825(boolean z, int i, InterfaceC1846 interfaceC1846) {
        this.f5894 = z;
        this.f5895 = i;
        this.f5896 = interfaceC1846;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int m5516(CharSequence charSequence) {
        return new C1827(charSequence, false).m5537();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m5517(CharSequence charSequence) {
        return new C1827(charSequence, false).m5538();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static C1825 m5518() {
        return new C1826().m5529();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static boolean m5519(Locale locale) {
        return C1831.m5543(locale) == 1;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private String m5520(CharSequence charSequence, InterfaceC1846 interfaceC1846) {
        boolean zMo5560 = interfaceC1846.mo5560(charSequence, 0, charSequence.length());
        return (this.f5894 || !(zMo5560 || m5517(charSequence) == 1)) ? this.f5894 ? (!zMo5560 || m5517(charSequence) == -1) ? f5891 : "" : "" : f5890;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private String m5521(CharSequence charSequence, InterfaceC1846 interfaceC1846) {
        boolean zMo5560 = interfaceC1846.mo5560(charSequence, 0, charSequence.length());
        return (this.f5894 || !(zMo5560 || m5516(charSequence) == 1)) ? this.f5894 ? (!zMo5560 || m5516(charSequence) == -1) ? f5891 : "" : "" : f5890;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m5522() {
        return (this.f5895 & 2) != 0;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public CharSequence m5523(CharSequence charSequence) {
        return m5524(charSequence, this.f5896, true);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public CharSequence m5524(CharSequence charSequence, InterfaceC1846 interfaceC1846, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zMo5560 = interfaceC1846.mo5560(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m5522() && z) {
            spannableStringBuilder.append((CharSequence) m5521(charSequence, zMo5560 ? C1848.f5910 : C1848.f5909));
        }
        if (zMo5560 != this.f5894) {
            spannableStringBuilder.append(zMo5560 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m5520(charSequence, zMo5560 ? C1848.f5910 : C1848.f5909));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public String m5525(String str) {
        return m5526(str, this.f5896, true);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public String m5526(String str, InterfaceC1846 interfaceC1846, boolean z) {
        if (str == null) {
            return null;
        }
        return m5524(str, interfaceC1846, z).toString();
    }
}
