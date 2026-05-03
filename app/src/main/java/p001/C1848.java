package p001;

import java.util.Locale;

/* JADX INFO: renamed from: ʻʻ.ᴵᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1848 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static final InterfaceC1846 f5909 = new C1853(null, false);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static final InterfaceC1846 f5910 = new C1853(null, true);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static final InterfaceC1846 f5911;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static final InterfaceC1846 f5912;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final InterfaceC1846 f5913;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static final InterfaceC1846 f5914;

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ʻ, reason: contains not printable characters */
    private static class C1849 implements InterfaceC1851 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final C1849 f5915 = new C1849(true);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final boolean f5916;

        private C1849(boolean z) {
            this.f5916 = z;
        }

        @Override // p001.C1848.InterfaceC1851
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int mo5564(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iM5562 = C1848.m5562(Character.getDirectionality(charSequence.charAt(i)));
                if (iM5562 != 0) {
                    if (iM5562 != 1) {
                        continue;
                        i++;
                    } else if (!this.f5916) {
                        return 1;
                    }
                } else if (this.f5916) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f5916 ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ʼ, reason: contains not printable characters */
    private static class C1850 implements InterfaceC1851 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final C1850 f5917 = new C1850();

        private C1850() {
        }

        @Override // p001.C1848.InterfaceC1851
        /* JADX INFO: renamed from: ʻ */
        public int mo5564(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iM5563 = 2;
            while (i < i3 && iM5563 == 2) {
                iM5563 = C1848.m5563(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iM5563;
        }
    }

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ʽ, reason: contains not printable characters */
    private interface InterfaceC1851 {
        /* JADX INFO: renamed from: ʻ */
        int mo5564(CharSequence charSequence, int i, int i2);
    }

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ʾ, reason: contains not printable characters */
    private static abstract class AbstractC1852 implements InterfaceC1846 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final InterfaceC1851 f5918;

        AbstractC1852(InterfaceC1851 interfaceC1851) {
            this.f5918 = interfaceC1851;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private boolean m5565(CharSequence charSequence, int i, int i2) {
            int iMo5564 = this.f5918.mo5564(charSequence, i, i2);
            if (iMo5564 == 0) {
                return true;
            }
            if (iMo5564 != 1) {
                return mo5566();
            }
            return false;
        }

        @Override // p001.InterfaceC1846
        /* JADX INFO: renamed from: ʻ */
        public boolean mo5560(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f5918 == null ? mo5566() : m5565(charSequence, i, i2);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        protected abstract boolean mo5566();
    }

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ʿ, reason: contains not printable characters */
    private static class C1853 extends AbstractC1852 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final boolean f5919;

        C1853(InterfaceC1851 interfaceC1851, boolean z) {
            super(interfaceC1851);
            this.f5919 = z;
        }

        @Override // p001.C1848.AbstractC1852
        /* JADX INFO: renamed from: ʼ */
        protected boolean mo5566() {
            return this.f5919;
        }
    }

    /* JADX INFO: renamed from: ʻʻ.ᴵᴵ$ˆ, reason: contains not printable characters */
    private static class C1854 extends AbstractC1852 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final C1854 f5920 = new C1854();

        C1854() {
            super(null);
        }

        @Override // p001.C1848.AbstractC1852
        /* JADX INFO: renamed from: ʼ */
        protected boolean mo5566() {
            return C1831.m5543(Locale.getDefault()) == 1;
        }
    }

    static {
        C1850 c1850 = C1850.f5917;
        f5911 = new C1853(c1850, false);
        f5912 = new C1853(c1850, true);
        f5913 = new C1853(C1849.f5915, false);
        f5914 = C1854.f5920;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static int m5562(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m5563(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
