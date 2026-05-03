package p006;

import java.util.List;
import p005.C1956;
import p009.AbstractC2047;
import p013.InterfaceC2102;
import p014.InterfaceC2124;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ˈˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1994 extends AbstractC1982 implements InterfaceC2124 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final int f6239;

    /* JADX INFO: renamed from: ʻˆ.ˈˈ$ʻ, reason: contains not printable characters */
    class C1995 extends AbstractC2047<InterfaceC2102> {

        /* JADX INFO: renamed from: ʻˆ.ˈˈ$ʻ$ʻ, reason: contains not printable characters */
        class C1996 implements InterfaceC2102 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f6241;

            C1996(int i) {
                this.f6241 = i;
            }

            @Override // p013.InterfaceC2102
            public int getKey() {
                C1994 c1994 = C1994.this;
                return c1994.f6232.m5682(c1994.f6234 + 4 + (this.f6241 * 4));
            }

            @Override // p013.InterfaceC2102
            public int getOffset() {
                C1994 c1994 = C1994.this;
                return c1994.f6232.m5682(c1994.f6234 + 4 + (c1994.f6239 * 4) + (this.f6241 * 4));
            }
        }

        C1995() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return C1994.this.f6239;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC2102 mo5762(int i) {
            return new C1996(i);
        }
    }

    public C1994(C1956 c1956, int i) {
        super(c1956, EnumC4442.f12283, i);
        this.f6239 = c1956.m5688(i + 2);
    }

    @Override // p006.AbstractC1982, p013.InterfaceC2096
    public int getCodeUnits() {
        return (this.f6239 * 4) + 2;
    }

    @Override // p013.InterfaceC2103
    public List<? extends InterfaceC2102> getSwitchElements() {
        return new C1995();
    }
}
