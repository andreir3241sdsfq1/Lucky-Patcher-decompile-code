package p006;

import java.util.List;
import p005.C1956;
import p009.AbstractC2047;
import p013.InterfaceC2102;
import p014.InterfaceC2121;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻˆ.ˉˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1998 extends AbstractC1982 implements InterfaceC2121 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final int f6245;

    /* JADX INFO: renamed from: ʻˆ.ˉˉ$ʻ, reason: contains not printable characters */
    class C1999 extends AbstractC2047<InterfaceC2102> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f6246;

        /* JADX INFO: renamed from: ʻˆ.ˉˉ$ʻ$ʻ, reason: contains not printable characters */
        class C2000 implements InterfaceC2102 {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f6248;

            C2000(int i) {
                this.f6248 = i;
            }

            @Override // p013.InterfaceC2102
            public int getKey() {
                return C1999.this.f6246 + this.f6248;
            }

            @Override // p013.InterfaceC2102
            public int getOffset() {
                C1998 c1998 = C1998.this;
                return c1998.f6232.m5682(c1998.f6234 + 8 + (this.f6248 * 4));
            }
        }

        C1999(int i) {
            this.f6246 = i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return C1998.this.f6245;
        }

        @Override // p009.AbstractC2047
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC2102 mo5762(int i) {
            return new C2000(i);
        }
    }

    public C1998(C1956 c1956, int i) {
        super(c1956, EnumC4442.f12282, i);
        this.f6245 = c1956.m5688(i + 2);
    }

    @Override // p006.AbstractC1982, p013.InterfaceC2096
    public int getCodeUnits() {
        return (this.f6245 * 2) + 4;
    }

    @Override // p013.InterfaceC2103
    public List<? extends InterfaceC2102> getSwitchElements() {
        return new C1999(this.f6232.m5682(this.f6234 + 4));
    }
}
