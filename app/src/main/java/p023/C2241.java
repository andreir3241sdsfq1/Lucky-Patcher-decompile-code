package p023;

import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1398;
import com.google.common.collect.C1452;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import p011.InterfaceC2072;
import p022.InterfaceC2210;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: ʻﹳ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2241 extends C2235 implements InterfaceC2210<C2236, C2240> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<Set<? extends InterfaceC2072>, C2240> f6476;

    /* JADX INFO: renamed from: ʻﹳ.ˆ$ʻ, reason: contains not printable characters */
    class C2242 implements InterfaceC2924<InterfaceC2072, C2236> {
        C2242() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2236 apply(InterfaceC2072 interfaceC2072) {
            return ((C2238) C2241.this.f6464.f6419).m6033(interfaceC2072);
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˆ$ʼ, reason: contains not printable characters */
    class C2243 extends AbstractC2279<C2240> {
        C2243(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2240 c2240) {
            return c2240.f6475;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2240 c2240, int i) {
            int i2 = c2240.f6475;
            c2240.f6475 = i;
            return i2;
        }
    }

    public C2241(C2288 c2288) {
        super(c2288);
        this.f6476 = C1398.m5083();
    }

    @Override // p022.InterfaceC2230
    public Collection<? extends Map.Entry<? extends C2240, Integer>> getItems() {
        return new C2243(this.f6476.values());
    }

    @Override // p022.InterfaceC2210
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2236> getAnnotations(C2240 c2240) {
        return c2240.f6474;
    }

    @Override // p022.InterfaceC2230
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getItemOffset(C2240 c2240) {
        return c2240.f6475;
    }

    @Override // p022.InterfaceC2229
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getNullableItemOffset(C2240 c2240) {
        if (c2240 == null) {
            return 0;
        }
        return c2240.f6475;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C2240 m6041(Set<? extends InterfaceC2072> set) {
        if (set == null) {
            return C2240.f6473;
        }
        C2240 c2240 = this.f6476.get(set);
        if (c2240 != null) {
            return c2240;
        }
        C2240 c22402 = new C2240(AbstractC1478.m5279(C1452.m5242(set.iterator(), new C2242())));
        C2240 c2240PutIfAbsent = this.f6476.putIfAbsent(c22402, c22402);
        return c2240PutIfAbsent == null ? c22402 : c2240PutIfAbsent;
    }
}
