package p023;

import java.util.List;
import java.util.Set;
import p002.AbstractC1865;
import p002.AbstractC1866;
import p002.AbstractC1867;
import p002.AbstractC1871;
import p002.AbstractC1872;
import p002.AbstractC1876;
import p002.AbstractC1877;
import p002.AbstractC1879;
import p002.AbstractC1880;
import p016.InterfaceC2158;
import p020.C2188;
import p020.C2189;
import p020.C2190;
import p020.C2191;
import p020.C2192;
import p020.C2193;
import p020.C2195;
import p027.C2332;

/* JADX INFO: renamed from: ʻﹳ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2257 {

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ʻ, reason: contains not printable characters */
    public static class C2258 extends AbstractC1865 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2310 f6509;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Set<? extends C2237> f6510;

        C2258(C2310 c2310, Set<? extends C2237> set) {
            this.f6509 = c2310;
            this.f6510 = set;
        }

        @Override // p016.InterfaceC2152
        public Set<? extends C2237> getElements() {
            return this.f6510;
        }

        @Override // p016.InterfaceC2152
        public String getType() {
            return this.f6509.getType();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ʼ, reason: contains not printable characters */
    public static class C2259 extends AbstractC1866 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final List<? extends InterfaceC2264> f6511;

        C2259(List<? extends InterfaceC2264> list) {
            this.f6511 = list;
        }

        @Override // p016.InterfaceC2153
        public List<? extends InterfaceC2158> getValue() {
            return this.f6511;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ʽ, reason: contains not printable characters */
    public static class C2260 extends AbstractC1867 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final C2260 f6512 = new C2260(true);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final C2260 f6513 = new C2260(false);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final boolean f6514;

        private C2260(boolean z) {
            this.f6514 = z;
        }

        @Override // p016.InterfaceC2154
        public boolean getValue() {
            return this.f6514;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ʾ, reason: contains not printable characters */
    public static class C2261 extends C2188 implements InterfaceC2264 {
        public C2261(byte b) {
            super(b);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ʿ, reason: contains not printable characters */
    public static class C2262 extends C2189 implements InterfaceC2264 {
        public C2262(char c) {
            super(c);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˆ, reason: contains not printable characters */
    public static class C2263 extends C2190 implements InterfaceC2264 {
        public C2263(double d) {
            super(d);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˈ, reason: contains not printable characters */
    public interface InterfaceC2264 extends InterfaceC2158 {
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˉ, reason: contains not printable characters */
    public static class C2265 extends AbstractC1871 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2278 f6515;

        C2265(C2278 c2278) {
            this.f6515 = c2278;
        }

        @Override // p016.InterfaceC2159
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2278 getValue() {
            return this.f6515;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˊ, reason: contains not printable characters */
    public static class C2266 extends AbstractC1872 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2278 f6516;

        C2266(C2278 c2278) {
            this.f6516 = c2278;
        }

        @Override // p016.InterfaceC2160
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2278 getValue() {
            return this.f6516;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˋ, reason: contains not printable characters */
    public static class C2267 extends C2191 implements InterfaceC2264 {
        public C2267(float f) {
            super(f);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˎ, reason: contains not printable characters */
    public static class C2268 extends C2192 implements InterfaceC2264 {
        public C2268(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˏ, reason: contains not printable characters */
    public static class C2269 extends C2193 implements InterfaceC2264 {
        public C2269(long j) {
            super(j);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ˑ, reason: contains not printable characters */
    public static class C2270 extends AbstractC1876 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2297 f6517;

        C2270(C2297 c2297) {
            this.f6517 = c2297;
        }

        @Override // p016.InterfaceC2164
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2297 getValue() {
            return this.f6517;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$י, reason: contains not printable characters */
    public static class C2271 extends AbstractC1877 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final C2271 f6518 = new C2271();

        private C2271() {
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ـ, reason: contains not printable characters */
    public static class C2272 extends C2195 implements InterfaceC2264 {
        public C2272(short s) {
            super(s);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ٴ, reason: contains not printable characters */
    public static class C2273 extends AbstractC1879 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2303 f6519;

        C2273(C2303 c2303) {
            this.f6519 = c2303;
        }

        @Override // p016.InterfaceC2167
        public String getValue() {
            return this.f6519.getString();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˊ$ᐧ, reason: contains not printable characters */
    public static class C2274 extends AbstractC1880 implements InterfaceC2264 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final C2310 f6520;

        C2274(C2310 c2310) {
            this.f6520 = c2310;
        }

        @Override // p016.InterfaceC2168
        public String getValue() {
            return this.f6520.getType();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC2264 m6101(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'F') {
            return new C2267(0.0f);
        }
        if (cCharAt != 'L') {
            if (cCharAt == 'S') {
                return new C2272((short) 0);
            }
            if (cCharAt == 'I') {
                return new C2268(0);
            }
            if (cCharAt == 'J') {
                return new C2269(0L);
            }
            if (cCharAt == 'Z') {
                return C2260.f6513;
            }
            if (cCharAt != '[') {
                switch (cCharAt) {
                    case 'B':
                        return new C2261((byte) 0);
                    case 'C':
                        return new C2262((char) 0);
                    case 'D':
                        return new C2263(0.0d);
                    default:
                        throw new C2332("Unrecognized type: %s", str);
                }
            }
        }
        return C2271.f6518;
    }
}
