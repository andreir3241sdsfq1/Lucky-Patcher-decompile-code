package p094;

import java.util.Locale;
import net.lingala.zip4j.util.InternalZipConstants;
import p095.C3902;
import p095.C3905;
import p095.C3909;
import p095.C3911;
import p096.C3914;

/* JADX INFO: renamed from: ʾٴ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3883 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected final int f10653;

    /* JADX INFO: renamed from: ʾٴ.ʼ$ʼ, reason: contains not printable characters */
    private static class C3885 extends AbstractC3883 {
        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            return String.valueOf(this.f10653 != 0);
        }

        private C3885(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ʽ, reason: contains not printable characters */
    private static class C3886 extends AbstractC3883 {
        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            return String.valueOf(this.f10653);
        }

        private C3886(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ʾ, reason: contains not printable characters */
    private static class C3887 extends AbstractC3883 {
        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            String str;
            short s = (short) (this.f10653 & 255);
            if (s == 0) {
                str = "px";
            } else if (s == 1) {
                str = "dp";
            } else if (s == 2) {
                str = "sp";
            } else if (s == 3) {
                str = "pt";
            } else if (s == 4) {
                str = "in";
            } else if (s != 5) {
                str = "unknown unit:0x" + Integer.toHexString(s);
            } else {
                str = "mm";
            }
            return (this.f10653 >> 8) + str;
        }

        private C3887(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ʿ, reason: contains not printable characters */
    private static class C3888 extends AbstractC3883 {
        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            String str;
            short s = (short) (this.f10653 & 15);
            if (s == 0) {
                str = "%";
            } else if (s != 1) {
                str = "unknown type:0x" + Integer.toHexString(s);
            } else {
                str = "%p";
            }
            return Float.intBitsToFloat(this.f10653 >> 4) + str;
        }

        private C3888(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˆ, reason: contains not printable characters */
    private static class C3889 extends AbstractC3883 {
        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            return "0x" + Integer.toHexString(this.f10653);
        }

        private C3889(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˈ, reason: contains not printable characters */
    private static class C3890 extends AbstractC3883 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static final C3890 f10654 = new C3890();

        private C3890() {
            super(-1);
        }

        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            return "";
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˉ, reason: contains not printable characters */
    private static class C3891 extends AbstractC3883 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f10655;

        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            StringBuilder sb = new StringBuilder();
            for (int i = (this.f10655 / 2) - 1; i >= 0; i--) {
                sb.append(Integer.toHexString((this.f10653 >> (i * 8)) & 255));
            }
            return sb.toString();
        }

        private C3891(int i, int i2) {
            super(i);
            this.f10655 = i2;
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˊ, reason: contains not printable characters */
    private static class C3892 extends AbstractC3883 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final short f10656;

        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            return "{" + ((int) this.f10656) + ":" + (((long) this.f10653) & InternalZipConstants.ZIP_64_LIMIT) + "}";
        }

        private C3892(int i, short s) {
            super(i);
            this.f10656 = s;
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˋ, reason: contains not printable characters */
    public static class C3893 extends AbstractC3883 {
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int m8480(int i) {
            if (i == 65534 || i == 65535) {
                return -1;
            }
            if (i == 0) {
                return 0;
            }
            return i;
        }

        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            long jM8481 = m8481();
            String str = "resourceId:0x" + Long.toHexString(jM8481);
            if (c3905 == null) {
                return str;
            }
            int i = -1;
            C3902 c3902 = null;
            C3911 c3911 = null;
            int i2 = -1;
            for (C3905.C3906 c3906 : c3905.m8539(jM8481)) {
                C3909 c3909M8542 = c3906.m8542();
                C3911 c3911M8543 = c3906.m8543();
                C3902 c3902M8541 = c3906.m8541();
                int iM8590 = C3914.m8590(locale, c3909M8542.m8553());
                int iM8480 = m8480(c3909M8542.m8551());
                if (iM8590 > i) {
                    c3902 = c3902M8541;
                    i2 = iM8480;
                    i = iM8590;
                } else if (iM8480 > i2) {
                    c3902 = c3902M8541;
                    i2 = iM8480;
                }
                c3911 = c3911M8543;
            }
            if (c3902 == null) {
                return str;
            }
            if (locale != null) {
                return c3902.mo8523(c3905, locale);
            }
            return "@" + c3911.m8572() + InternalZipConstants.ZIP_FILE_SEPARATOR + c3902.m8516();
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public long m8481() {
            return ((long) this.f10653) & InternalZipConstants.ZIP_64_LIMIT;
        }

        private C3893(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʾٴ.ʼ$ˎ, reason: contains not printable characters */
    private static class C3894 extends AbstractC3883 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final C3895 f10657;

        public String toString() {
            return this.f10653 + ":" + this.f10657.m8482(this.f10653);
        }

        @Override // p094.AbstractC3883
        /* JADX INFO: renamed from: ˎ */
        public String mo8478(C3905 c3905, Locale locale) {
            int i = this.f10653;
            if (i >= 0) {
                return this.f10657.m8482(i);
            }
            return null;
        }

        private C3894(int i, C3895 c3895) {
            super(i);
            this.f10657 = c3895;
        }
    }

    protected AbstractC3883(int i) {
        this.f10653 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static AbstractC3883 m8468(int i) {
        return new C3885(i);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static AbstractC3883 m8469(int i) {
        return new C3886(i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static AbstractC3883 m8470(int i) {
        return new C3887(i);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static AbstractC3883 m8471(int i) {
        return new C3888(i);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static AbstractC3883 m8472(int i) {
        return new C3889(i);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static AbstractC3883 m8473() {
        return C3890.f10654;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static AbstractC3883 m8474(int i, short s) {
        return new C3892(i, s);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static AbstractC3883 m8475(int i) {
        return new C3893(i);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static AbstractC3883 m8476(int i, int i2) {
        return new C3891(i, i2);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static AbstractC3883 m8477(int i, C3895 c3895) {
        return new C3894(i, c3895);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract String mo8478(C3905 c3905, Locale locale);
}
