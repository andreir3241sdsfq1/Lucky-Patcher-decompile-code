package p005;

import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractList;
import java.util.List;
import java.util.Set;
import p008.C2027;
import p009.AbstractC2048;
import p021.C2196;
import p027.C2332;
import p037.C2604;
import p080.C2971;
import p085.C3069;
import p138.C4444;

/* JADX INFO: renamed from: ʻʿ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1956 extends C1940 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C4444 f6159;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f6160;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f6161;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f6162;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f6163;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f6164;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f6165;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final int f6166;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final int f6167;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final int f6168;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private final int f6169;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private final int f6170;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private final int f6171;

    /* JADX INFO: renamed from: ʻʿ.ˈ$ʻ, reason: contains not printable characters */
    class C1957 extends AbstractC2048<C1946> {
        C1957() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1956.this.f6170;
        }

        @Override // p009.AbstractC2048
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1946 mo5750(int i) {
            C1956 c1956 = C1956.this;
            return new C1946(c1956, c1956.m5734(i));
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˈ$ʼ, reason: contains not printable characters */
    class C1958 extends AbstractList<C2027> {
        C1958() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return C1956.this.m5738();
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2027 get(int i) {
            if (i < 0 || i >= C1956.this.m5738()) {
                throw new IndexOutOfBoundsException();
            }
            return new C2027(C1956.this, i);
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˈ$ʽ, reason: contains not printable characters */
    public static class C1959 extends C2332 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f6174;

        public C1959(int i, String str, Object... objArr) {
            super(str, objArr);
            this.f6174 = i;
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˈ$ʾ, reason: contains not printable characters */
    public static class C1960 extends RuntimeException {
        public C1960(String str) {
            super(str);
        }
    }

    protected C1956(C4444 c4444, byte[] bArr, int i, boolean z) {
        super(bArr, i);
        this.f6159 = c4444;
        if (z) {
            C2196.m5848(bArr, i);
        }
        this.f6160 = m5686(56);
        this.f6161 = m5686(60);
        this.f6162 = m5686(64);
        this.f6163 = m5686(68);
        this.f6164 = m5686(72);
        this.f6165 = m5686(76);
        this.f6166 = m5686(80);
        this.f6167 = m5686(84);
        this.f6168 = m5686(88);
        this.f6169 = m5686(92);
        this.f6170 = m5686(96);
        this.f6171 = m5686(100);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static C1956 m5733(C4444 c4444, InputStream inputStream) throws IOException {
        C2196.m5847(inputStream);
        return new C1956(c4444, C2971.m7959(inputStream), 0, false);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int m5734(int i) {
        if (i < 0 || i >= this.f6170) {
            throw new C1959(i, "Class index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6171 + (i * 32);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public Set<? extends C1946> m5735() {
        return new C1957();
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public int m5736() {
        return this.f6166;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m5737(int i) {
        if (i < 0 || i >= this.f6166) {
            throw new C1959(i, "Field index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6167 + (i * 8);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public int m5738() {
        return this.f6168;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public int m5739(int i) {
        if (i < 0 || i >= this.f6168) {
            throw new C1959(i, "Method index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6169 + (i * 8);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public List<C2027> m5740() {
        return new C1958();
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public C4444 m5741() {
        return this.f6159;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public String m5742(int i) {
        if (i == -1) {
            return null;
        }
        return m5745(i);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public String m5743(int i) {
        if (i == -1) {
            return null;
        }
        return m5747(i);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public int m5744(int i) {
        if (i < 0 || i >= this.f6164) {
            throw new C1959(i, "Proto index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6165 + (i * 12);
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public String m5745(int i) {
        C1974 c1974M5749 = m5749(m5686(m5746(i)));
        String strM5704 = c1974M5749.m5704(c1974M5749.m5703());
        if (C3069.f9341 && strM5704.startsWith("MIIB") && strM5704.endsWith("IDAQAB")) {
            C3069.f9342 = true;
            return C2604.f7081;
        }
        if (C3069.f9337.size() <= 0) {
            return strM5704;
        }
        for (String[] strArr : C3069.f9337) {
            if (strM5704.equals(strArr[0])) {
                return strArr[1];
            }
        }
        return strM5704;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public int m5746(int i) {
        if (i < 0 || i >= this.f6160) {
            throw new C1959(i, "String index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6161 + (i * 4);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public String m5747(int i) {
        return m5745(m5686(m5748(i)));
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public int m5748(int i) {
        if (i < 0 || i >= this.f6162) {
            throw new C1959(i, "Type index out of bounds: %d", Integer.valueOf(i));
        }
        return this.f6163 + (i * 4);
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public C1974 m5749(int i) {
        return new C1974(this, i);
    }
}
