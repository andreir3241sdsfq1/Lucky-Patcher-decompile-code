package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p015.InterfaceC2148;
import p022.InterfaceC2227;
import p140.AbstractC4485;

/* JADX INFO: renamed from: ʻﹳ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2284 extends C2235 implements InterfaceC2227<C2303, C2310, C2287, C2297, C2282> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<InterfaceC2148, C2297> f6546;

    /* JADX INFO: renamed from: ʻﹳ.ٴ$ʻ, reason: contains not printable characters */
    class C2285 extends AbstractC2279<C2297> {
        C2285(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2297 c2297) {
            return c2297.f6577;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2297 c2297, int i) {
            int i2 = c2297.f6577;
            c2297.f6577 = i;
            return i2;
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ٴ$ʼ, reason: contains not printable characters */
    private static class C2286 extends AbstractC4485 implements InterfaceC2148 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final String f6548;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final String f6549;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final List<? extends CharSequence> f6550;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final String f6551;

        public C2286(String str, String str2, List<? extends CharSequence> list, String str3) {
            this.f6548 = str;
            this.f6549 = str2;
            this.f6550 = list;
            this.f6551 = str3;
        }

        @Override // p015.InterfaceC2148, p011.InterfaceC2077
        public String getDefiningClass() {
            return this.f6548;
        }

        @Override // p015.InterfaceC2148, p011.InterfaceC2077
        public String getName() {
            return this.f6549;
        }

        @Override // p015.InterfaceC2148
        public List<? extends CharSequence> getParameterTypes() {
            return this.f6550;
        }

        @Override // p015.InterfaceC2148, p011.InterfaceC2077
        public String getReturnType() {
            return this.f6551;
        }
    }

    public C2284(C2288 c2288) {
        super(c2288);
        this.f6546 = C1398.m5083();
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6546.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2297, Integer>> getItems() {
        return new C2285(this.f6546.values());
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 mo6022(C2297 c2297) {
        return c2297.f6574;
    }

    @Override // p022.InterfaceC2224
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo6026(C2297 c2297) {
        return c2297.f6577;
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getMethodIndex(C2282 c2282) {
        return c2282.f6536.f6577;
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2297 getMethodReference(C2282 c2282) {
        return c2282.f6536;
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 mo6023(C2297 c2297) {
        return c2297.f6575;
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2287 getPrototype(C2282 c2282) {
        return c2282.f6536.f6576;
    }

    @Override // p022.InterfaceC2227
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2287 mo6024(C2297 c2297) {
        return c2297.f6576;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public C2297 m6131(String str, String str2, List<? extends CharSequence> list, String str3) {
        return m6132(new C2286(str, str2, list, str3));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public C2297 m6132(InterfaceC2148 interfaceC2148) {
        C2297 c2297 = this.f6546.get(interfaceC2148);
        if (c2297 != null) {
            return c2297;
        }
        C2297 c22972 = new C2297(((C2308) this.f6464.f6442).m6207(interfaceC2148.getDefiningClass()), ((C2301) this.f6464.f6441).m6193(interfaceC2148.getName()), ((C2298) this.f6464.f6432).m6187(interfaceC2148));
        C2297 c2297PutIfAbsent = this.f6546.putIfAbsent(c22972, c22972);
        return c2297PutIfAbsent == null ? c22972 : c2297PutIfAbsent;
    }
}
