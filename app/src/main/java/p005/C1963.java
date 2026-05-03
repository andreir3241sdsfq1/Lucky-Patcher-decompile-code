package p005;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1478;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p009.AbstractC2032;
import p009.AbstractC2047;
import p009.C2050;
import p011.InterfaceC2072;
import p011.InterfaceC2077;
import p011.InterfaceC2079;
import p027.AbstractC2326;
import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻʿ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1963 extends AbstractC4485 implements InterfaceC2077 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6184;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final C1946 f6185;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6186;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f6187;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f6188;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int f6189;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final int f6190;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f6191;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f6192;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f6193;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f6194 = -1;

    /* JADX INFO: renamed from: ʻʿ.ˋ$ʻ, reason: contains not printable characters */
    class C1964 extends AbstractC2326<InterfaceC2079> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ List f6195;

        C1964(List list) {
            this.f6195 = list;
        }

        @Override // p027.AbstractC2326, java.util.AbstractSequentialList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<InterfaceC2079> iterator() {
            return new C2050(this.f6195, C1963.this.m5760(), C1963.this.m5761());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6195.size();
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˋ$ʼ, reason: contains not printable characters */
    class C1965 extends AbstractC2047<String> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6197;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6198;

        C1965(int i, int i2) {
            this.f6197 = i;
            this.f6198 = i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6198;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo5762(int i) {
            C1956 c1956 = C1963.this.f6184;
            return c1956.m5747(c1956.m5688(this.f6197 + (i * 2)));
        }
    }

    public C1963(C1974 c1974, C1946 c1946, int i, AbstractC2032.InterfaceC2036 interfaceC2036, AbstractC2032.InterfaceC2036 interfaceC20362) {
        this.f6184 = (C1956) c1974.f6094;
        this.f6185 = c1946;
        this.f6191 = c1974.m5690();
        int iM5696 = c1974.m5696() + i;
        this.f6190 = iM5696;
        this.f6186 = c1974.m5703();
        this.f6187 = c1974.m5703();
        this.f6189 = interfaceC2036.seekTo(iM5696);
        this.f6188 = interfaceC20362.seekTo(iM5696);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int m5755() {
        if (this.f6192 == 0) {
            this.f6192 = this.f6184.m5739(this.f6190);
        }
        return this.f6192;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int m5756() {
        if (this.f6194 == -1) {
            this.f6194 = this.f6184.m5686(m5757() + 8);
        }
        return this.f6194;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int m5757() {
        if (this.f6193 == 0) {
            this.f6193 = this.f6184.m5744(this.f6184.m5688(m5755() + 2));
        }
        return this.f6193;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m5758(C1974 c1974, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            c1974.m5708();
            c1974.m5708();
            c1974.m5708();
        }
    }

    @Override // p011.InterfaceC2077
    public int getAccessFlags() {
        return this.f6186;
    }

    @Override // p011.InterfaceC2077
    public Set<? extends InterfaceC2072> getAnnotations() {
        return AbstractC2032.m5790(this.f6184, this.f6189);
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getDefiningClass() {
        return this.f6185.getType();
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getName() {
        C1956 c1956 = this.f6184;
        return c1956.m5745(c1956.m5686(m5755() + 4));
    }

    @Override // p015.InterfaceC2148
    public List<String> getParameterTypes() {
        int iM5756 = m5756();
        if (iM5756 <= 0) {
            return AbstractC1447.m5208();
        }
        return new C1965(iM5756 + 4, this.f6184.m5686(iM5756));
    }

    @Override // p011.InterfaceC2077
    public List<? extends InterfaceC2079> getParameters() {
        return m5756() > 0 ? new C1964(getParameterTypes()) : AbstractC1447.m5208();
    }

    @Override // p015.InterfaceC2148, p011.InterfaceC2077
    public String getReturnType() {
        C1956 c1956 = this.f6184;
        return c1956.m5747(c1956.m5686(m5757() + 4));
    }

    @Override // p011.InterfaceC2077
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1966 getImplementation() {
        int i = this.f6187;
        if (i > 0) {
            return new C1966(this.f6184, this, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public List<? extends Set<? extends C1942>> m5760() {
        return AbstractC2032.m5791(this.f6184, this.f6188);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Iterator<String> m5761() {
        C1966 implementation = getImplementation();
        return implementation != null ? implementation.m5765(null) : AbstractC1478.m5280().iterator();
    }
}
