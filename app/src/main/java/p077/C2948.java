package p077;

import java.util.Iterator;

/* JADX INFO: renamed from: ʽﾞ.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2948 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final AbstractC2915 f9000;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final boolean f9001;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final InterfaceC2953 f9002;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f9003;

    /* JADX INFO: renamed from: ʽﾞ.ᵎ$ʻ, reason: contains not printable characters */
    static class C2949 implements InterfaceC2953 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC2915 f9004;

        /* JADX INFO: renamed from: ʽﾞ.ᵎ$ʻ$ʻ, reason: contains not printable characters */
        class C2950 extends AbstractC2952 {
            C2950(C2948 c2948, CharSequence charSequence) {
                super(c2948, charSequence);
            }

            @Override // p077.C2948.AbstractC2952
            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            int mo7915(int i) {
                return i + 1;
            }

            @Override // p077.C2948.AbstractC2952
            /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
            int mo7916(int i) {
                return C2949.this.f9004.mo7849(this.f9008, i);
            }
        }

        C2949(AbstractC2915 abstractC2915) {
            this.f9004 = abstractC2915;
        }

        @Override // p077.C2948.InterfaceC2953
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AbstractC2952 mo7913(C2948 c2948, CharSequence charSequence) {
            return new C2950(c2948, charSequence);
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ᵎ$ʼ, reason: contains not printable characters */
    class C2951 implements Iterable<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ CharSequence f9006;

        C2951(CharSequence charSequence) {
            this.f9006 = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return C2948.this.m7911(this.f9006);
        }

        public String toString() {
            C2927 c2927M7860 = C2927.m7860(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            StringBuilder sbM7862 = c2927M7860.m7862(sb, this);
            sbM7862.append(']');
            return sbM7862.toString();
        }
    }

    /* JADX INFO: renamed from: ʽﾞ.ᵎ$ʽ, reason: contains not printable characters */
    private static abstract class AbstractC2952 extends AbstractC2911<String> {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final CharSequence f9008;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final AbstractC2915 f9009;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final boolean f9010;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        int f9011 = 0;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        int f9012;

        protected AbstractC2952(C2948 c2948, CharSequence charSequence) {
            this.f9009 = c2948.f9000;
            this.f9010 = c2948.f9001;
            this.f9012 = c2948.f9003;
            this.f9008 = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p077.AbstractC2911
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo7840() {
            int iMo7916;
            int i = this.f9011;
            while (true) {
                int i2 = this.f9011;
                if (i2 == -1) {
                    return m7841();
                }
                iMo7916 = mo7916(i2);
                if (iMo7916 == -1) {
                    iMo7916 = this.f9008.length();
                    this.f9011 = -1;
                } else {
                    this.f9011 = mo7915(iMo7916);
                }
                int i3 = this.f9011;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f9011 = i4;
                    if (i4 > this.f9008.length()) {
                        this.f9011 = -1;
                    }
                } else {
                    while (i < iMo7916 && this.f9009.mo7850(this.f9008.charAt(i))) {
                        i++;
                    }
                    while (iMo7916 > i && this.f9009.mo7850(this.f9008.charAt(iMo7916 - 1))) {
                        iMo7916--;
                    }
                    if (!this.f9010 || i != iMo7916) {
                        break;
                    }
                    i = this.f9011;
                }
            }
            int i5 = this.f9012;
            if (i5 == 1) {
                iMo7916 = this.f9008.length();
                this.f9011 = -1;
                while (iMo7916 > i && this.f9009.mo7850(this.f9008.charAt(iMo7916 - 1))) {
                    iMo7916--;
                }
            } else {
                this.f9012 = i5 - 1;
            }
            return this.f9008.subSequence(i, iMo7916).toString();
        }

        /* JADX INFO: renamed from: ʿ */
        abstract int mo7915(int i);

        /* JADX INFO: renamed from: ˆ */
        abstract int mo7916(int i);
    }

    /* JADX INFO: renamed from: ʽﾞ.ᵎ$ʾ, reason: contains not printable characters */
    private interface InterfaceC2953 {
        /* JADX INFO: renamed from: ʻ */
        Iterator<String> mo7913(C2948 c2948, CharSequence charSequence);
    }

    private C2948(InterfaceC2953 interfaceC2953) {
        this(interfaceC2953, false, AbstractC2915.m7846(), Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static C2948 m7909(char c) {
        return m7910(AbstractC2915.m7845(c));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C2948 m7910(AbstractC2915 abstractC2915) {
        C2938.m7895(abstractC2915);
        return new C2948(new C2949(abstractC2915));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public Iterator<String> m7911(CharSequence charSequence) {
        return this.f9002.mo7913(this, charSequence);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public Iterable<String> m7912(CharSequence charSequence) {
        C2938.m7895(charSequence);
        return new C2951(charSequence);
    }

    private C2948(InterfaceC2953 interfaceC2953, boolean z, AbstractC2915 abstractC2915, int i) {
        this.f9002 = interfaceC2953;
        this.f9001 = z;
        this.f9000 = abstractC2915;
        this.f9003 = i;
    }
}
