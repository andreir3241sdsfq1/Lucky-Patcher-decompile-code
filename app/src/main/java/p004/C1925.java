package p004;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1465;
import java.util.List;
import p003.AbstractC1887;
import p003.C1903;
import p014.InterfaceC2124;
import p077.InterfaceC2924;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ــ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1925 extends AbstractC1887 implements InterfaceC2124 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4442 f6035 = EnumC4442.f12283;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final List<C1915> f6036;

    /* JADX INFO: renamed from: ʻʾ.ــ$ʻ, reason: contains not printable characters */
    class C1926 implements InterfaceC2924<C1903, C1915> {
        C1926() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1915 apply(C1903 c1903) {
            return new C1915(C1925.this, c1903.f5974, c1903.f5975);
        }
    }

    public C1925(List<? extends C1903> list) {
        super(f6035);
        if (list == null) {
            this.f6036 = AbstractC1447.m5208();
        } else {
            this.f6036 = C1465.m5263(list, new C1926());
        }
    }

    @Override // p003.AbstractC1885, p013.InterfaceC2096
    public int getCodeUnits() {
        return (this.f6036.size() * 4) + 2;
    }

    @Override // p013.InterfaceC2103
    public List<C1915> getSwitchElements() {
        return this.f6036;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f6035.f12324;
    }
}
