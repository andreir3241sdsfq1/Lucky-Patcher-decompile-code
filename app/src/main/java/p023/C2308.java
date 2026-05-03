package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p022.InterfaceC2234;

/* JADX INFO: renamed from: ʻﹳ.ﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2308 extends C2235 implements InterfaceC2234<C2303, C2310, C2310> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<String, C2310> f6590;

    /* JADX INFO: renamed from: ʻﹳ.ﾞ$ʻ, reason: contains not printable characters */
    class C2309 extends AbstractC2279<C2310> {
        C2309(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2310 c2310) {
            return c2310.f6593;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2310 c2310, int i) {
            int i2 = c2310.f6593;
            c2310.f6593 = i;
            return i2;
        }
    }

    public C2308(C2288 c2288) {
        super(c2288);
        this.f6590 = C1398.m5083();
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6590.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2310, Integer>> getItems() {
        return new C2309(this.f6590.values());
    }

    @Override // p022.InterfaceC2234
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public int mo6026(C2310 c2310) {
        return c2310.m6210();
    }

    @Override // p022.InterfaceC2228
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getNullableItemIndex(C2310 c2310) {
        if (c2310 == null) {
            return -1;
        }
        return c2310.f6593;
    }

    @Override // p022.InterfaceC2234
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 getString(C2310 c2310) {
        return c2310.f6592;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C2310 m6206(String str) {
        if (str == null) {
            return null;
        }
        return m6207(str);
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C2310 m6207(String str) {
        C2310 c2310 = this.f6590.get(str);
        if (c2310 != null) {
            return c2310;
        }
        C2310 c23102 = new C2310(((C2301) this.f6464.f6441).m6193(str));
        C2310 c2310PutIfAbsent = this.f6590.putIfAbsent(str, c23102);
        return c2310PutIfAbsent == null ? c23102 : c2310PutIfAbsent;
    }
}
