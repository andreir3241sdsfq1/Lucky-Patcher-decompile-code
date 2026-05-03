package p005;

import com.google.common.collect.AbstractC1447;
import java.util.Iterator;
import java.util.List;
import p006.AbstractC1982;
import p009.AbstractC2040;
import p009.AbstractC2047;
import p009.AbstractC2059;
import p011.InterfaceC2078;
import p012.InterfaceC2082;
import p013.InterfaceC2096;
import p027.AbstractC2329;
import p027.C2332;

/* JADX INFO: renamed from: ʻʿ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1966 implements InterfaceC2078 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final C1956 f6200;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final C1963 f6201;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final int f6202;

    /* JADX INFO: renamed from: ʻʿ.ˎ$ʻ, reason: contains not printable characters */
    class C1967 implements Iterable<InterfaceC2096> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6203;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6204;

        /* JADX INFO: renamed from: ʻʿ.ˎ$ʻ$ʻ, reason: contains not printable characters */
        class C1968 extends AbstractC2059<InterfaceC2096> {
            C1968(C1956 c1956, int i) {
                super(c1956, i);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // p009.AbstractC2059
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC2096 mo5727(C1974 c1974) {
                if (c1974.m5690() >= C1967.this.f6204) {
                    return endOfData();
                }
                InterfaceC2096 interfaceC2096M5776 = AbstractC1982.m5776(c1974);
                int iM5690 = c1974.m5690();
                if (iM5690 > C1967.this.f6204 || iM5690 < 0) {
                    throw new C2332("The last instruction in method %s is truncated", C1966.this.f6201);
                }
                return interfaceC2096M5776;
            }
        }

        C1967(int i, int i2) {
            this.f6203 = i;
            this.f6204 = i2;
        }

        @Override // java.lang.Iterable
        public Iterator<InterfaceC2096> iterator() {
            return new C1968(C1966.this.f6200, this.f6203);
        }
    }

    /* JADX INFO: renamed from: ʻʿ.ˎ$ʼ, reason: contains not printable characters */
    class C1969 extends AbstractC2047<C1970> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6207;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ int f6208;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f6209;

        C1969(int i, int i2, int i3) {
            this.f6207 = i;
            this.f6208 = i2;
            this.f6209 = i3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6209;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1970 mo5762(int i) {
            return new C1970(C1966.this.f6200, this.f6207 + (i * 8), this.f6208);
        }
    }

    public C1966(C1956 c1956, C1963 c1963, int i) {
        this.f6200 = c1956;
        this.f6201 = c1963;
        this.f6202 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private AbstractC2040 m5764() {
        int iM5682 = this.f6200.m5682(this.f6202 + 8);
        if (iM5682 == -1 || iM5682 == 0) {
            return AbstractC2040.m5802(this.f6200, 0, this);
        }
        if (iM5682 < 0) {
            System.err.println(String.format("%s: Invalid debug offset", this.f6201));
            return AbstractC2040.m5802(this.f6200, 0, this);
        }
        C1956 c1956 = this.f6200;
        if (iM5682 < c1956.f6092.length) {
            return AbstractC2040.m5802(c1956, iM5682, this);
        }
        System.err.println(String.format("%s: Invalid debug offset", this.f6201));
        return AbstractC2040.m5802(this.f6200, 0, this);
    }

    @Override // p011.InterfaceC2078
    public Iterable<? extends InterfaceC2082> getDebugItems() {
        return m5764();
    }

    @Override // p011.InterfaceC2078
    public Iterable<? extends InterfaceC2096> getInstructions() {
        int iM5686 = this.f6200.m5686(this.f6202 + 12);
        int i = this.f6202 + 16;
        return new C1967(i, (iM5686 * 2) + i);
    }

    @Override // p011.InterfaceC2078
    public int getRegisterCount() {
        return this.f6200.m5688(this.f6202);
    }

    @Override // p011.InterfaceC2078
    public List<? extends C1970> getTryBlocks() {
        int iM5688 = this.f6200.m5688(this.f6202 + 6);
        if (iM5688 <= 0) {
            return AbstractC1447.m5208();
        }
        int iM6240 = AbstractC2329.m6240(this.f6202 + 16 + (this.f6200.m5686(this.f6202 + 12) * 2), 4);
        return new C1969(iM6240, (iM5688 * 8) + iM6240, iM5688);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Iterator<String> m5765(C1974 c1974) {
        return m5764().mo5803(c1974);
    }
}
