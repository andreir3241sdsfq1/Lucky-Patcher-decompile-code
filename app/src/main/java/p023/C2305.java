package p023;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1398;
import com.google.common.collect.C1491;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p022.InterfaceC2233;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: ʻﹳ.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2305 extends C2235 implements InterfaceC2233<C2310, C2304> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<List<? extends CharSequence>, C2304> f6587;

    /* JADX INFO: renamed from: ʻﹳ.ﹶ$ʻ, reason: contains not printable characters */
    class C2306 implements InterfaceC2924<CharSequence, C2310> {
        C2306() {
        }

        @Override // p077.InterfaceC2924
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C2310 apply(CharSequence charSequence) {
            return ((C2308) C2305.this.f6464.f6442).m6207(charSequence.toString());
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ﹶ$ʼ, reason: contains not printable characters */
    class C2307 extends AbstractC2279<C2304> {
        C2307(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2304 c2304) {
            return c2304.f6586;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2304 c2304, int i) {
            int i2 = c2304.f6586;
            c2304.f6586 = i;
            return i2;
        }
    }

    public C2305(C2288 c2288) {
        super(c2288);
        this.f6587 = C1398.m5083();
    }

    @Override // p022.InterfaceC2230
    public Collection<? extends Map.Entry<? extends C2304, Integer>> getItems() {
        return new C2307(this.f6587.values());
    }

    @Override // p022.InterfaceC2233, p022.InterfaceC2229
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getNullableItemOffset(C2304 c2304) {
        if (c2304 == null || c2304.size() == 0) {
            return 0;
        }
        return c2304.f6586;
    }

    @Override // p022.InterfaceC2233
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2310> getTypes(C2304 c2304) {
        return c2304 == null ? C2304.f6584 : c2304.f6585;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C2304 m6199(List<? extends CharSequence> list) {
        if (list == null || list.size() == 0) {
            return C2304.f6584;
        }
        C2304 c2304 = this.f6587.get(list);
        if (c2304 != null) {
            return c2304;
        }
        C2304 c23042 = new C2304(AbstractC1447.m5205(C1491.m5345(list, new C2306())));
        C2304 c2304PutIfAbsent = this.f6587.putIfAbsent(c23042, c23042);
        return c2304PutIfAbsent == null ? c23042 : c2304PutIfAbsent;
    }
}
