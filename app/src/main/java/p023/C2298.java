package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p015.InterfaceC2147;
import p015.InterfaceC2148;
import p018.C2183;
import p021.C2204;
import p022.InterfaceC2231;

/* JADX INFO: renamed from: ʻﹳ.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2298 extends C2235 implements InterfaceC2231<C2303, C2310, C2287, C2304> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<InterfaceC2147, C2287> f6578;

    /* JADX INFO: renamed from: ʻﹳ.ᵎ$ʻ, reason: contains not printable characters */
    class C2299 extends AbstractC2279<C2287> {
        C2299(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2287 c2287) {
            return c2287.f6555;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2287 c2287, int i) {
            int i2 = c2287.f6555;
            c2287.f6555 = i;
            return i2;
        }
    }

    public C2298(C2288 c2288) {
        super(c2288);
        this.f6578 = C1398.m5083();
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6578.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2287, Integer>> getItems() {
        return new C2299(this.f6578.values());
    }

    @Override // p022.InterfaceC2224
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo6026(C2287 c2287) {
        return c2287.m6135();
    }

    @Override // p022.InterfaceC2231
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2304 getParameters(C2287 c2287) {
        return c2287.f6553;
    }

    @Override // p022.InterfaceC2231
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 getReturnType(C2287 c2287) {
        return c2287.f6554;
    }

    @Override // p022.InterfaceC2231
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 getShorty(C2287 c2287) {
        return c2287.f6552;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C2287 m6186(InterfaceC2147 interfaceC2147) {
        C2287 c2287 = this.f6578.get(interfaceC2147);
        if (c2287 != null) {
            return c2287;
        }
        C2287 c22872 = new C2287(((C2301) this.f6464.f6441).m6193(C2204.m5857(interfaceC2147.getParameterTypes(), interfaceC2147.getReturnType())), ((C2305) this.f6464.f6413).m6199(interfaceC2147.getParameterTypes()), ((C2308) this.f6464.f6442).m6207(interfaceC2147.getReturnType()));
        C2287 c2287PutIfAbsent = this.f6578.putIfAbsent(c22872, c22872);
        return c2287PutIfAbsent == null ? c22872 : c2287PutIfAbsent;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public C2287 m6187(InterfaceC2148 interfaceC2148) {
        return m6186(new C2183(interfaceC2148.getParameterTypes(), interfaceC2148.getReturnType()));
    }
}
