package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p022.InterfaceC2232;

/* JADX INFO: renamed from: ʻﹳ.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2301 implements InterfaceC2232<C2303, C2303> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final ConcurrentMap<String, C2303> f6580 = C1398.m5083();

    /* JADX INFO: renamed from: ʻﹳ.ᵢ$ʻ, reason: contains not printable characters */
    class C2302 extends AbstractC2279<C2303> {
        C2302(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2303 c2303) {
            return c2303.f6583;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2303 c2303, int i) {
            int i2 = c2303.f6583;
            c2303.f6583 = i;
            return i2;
        }
    }

    C2301() {
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6580.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2303, Integer>> getItems() {
        return new C2302(this.f6580.values());
    }

    @Override // p022.InterfaceC2232
    public boolean hasJumboIndexes() {
        return this.f6580.size() > 65536;
    }

    @Override // p022.InterfaceC2232
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public int mo6025(C2303 c2303) {
        return c2303.f6583;
    }

    @Override // p022.InterfaceC2228
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getNullableItemIndex(C2303 c2303) {
        if (c2303 == null) {
            return -1;
        }
        return c2303.f6583;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    C2303 m6192(String str) {
        if (str == null) {
            return null;
        }
        return m6193(str);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    C2303 m6193(String str) {
        C2303 c2303 = this.f6580.get(str);
        if (c2303 != null) {
            return c2303;
        }
        C2303 c23032 = new C2303(str);
        C2303 c2303PutIfAbsent = this.f6580.putIfAbsent(str, c23032);
        return c2303PutIfAbsent == null ? c23032 : c2303PutIfAbsent;
    }
}
