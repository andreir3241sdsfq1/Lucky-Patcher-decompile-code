package p077;

import net.lingala.zip4j.crypto.PBKDF2.BinTools;

/* JADX INFO: renamed from: ʽﾞ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2915 implements InterfaceC2939<Character> {

    /* JADX INFO: renamed from: ʽﾞ.ʾ$ʻ, reason: contains not printable characters */
    static abstract class AbstractC2916 extends AbstractC2915 {
        AbstractC2916() {
        }

        @Override // p077.InterfaceC2939
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.m7848(ch);
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ʾ$ʼ, reason: contains not printable characters */
    private static final class C2917 extends AbstractC2916 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final char f8977;

        C2917(char c) {
            this.f8977 = c;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC2915.m7847(this.f8977) + "')";
        }

        @Override // p077.AbstractC2915
        /* JADX INFO: renamed from: ʿ */
        public boolean mo7850(char c) {
            return c == this.f8977;
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ʾ$ʽ, reason: contains not printable characters */
    static abstract class AbstractC2918 extends AbstractC2916 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f8978;

        AbstractC2918(String str) {
            this.f8978 = (String) C2938.m7895(str);
        }

        public final String toString() {
            return this.f8978;
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ʾ$ʾ, reason: contains not printable characters */
    private static final class C2919 extends AbstractC2918 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final C2919 f8979 = new C2919();

        private C2919() {
            super("CharMatcher.none()");
        }

        @Override // p077.AbstractC2915
        /* JADX INFO: renamed from: ʽ */
        public int mo7849(CharSequence charSequence, int i) {
            C2938.m7897(i, charSequence.length());
            return -1;
        }

        @Override // p077.AbstractC2915
        /* JADX INFO: renamed from: ʿ */
        public boolean mo7850(char c) {
            return false;
        }
    }

    protected AbstractC2915() {
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static AbstractC2915 m7845(char c) {
        return new C2917(c);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static AbstractC2915 m7846() {
        return C2919.f8979;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static String m7847(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = BinTools.hex.charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m7848(Character ch) {
        return mo7850(ch.charValue());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int mo7849(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C2938.m7897(i, length);
        while (i < length) {
            if (mo7850(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public abstract boolean mo7850(char c);
}
