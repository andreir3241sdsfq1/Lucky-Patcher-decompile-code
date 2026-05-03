package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p015.InterfaceC2146;
import p018.C2182;
import p022.InterfaceC2223;

/* JADX INFO: renamed from: ʻﹳ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2276 extends C2235 implements InterfaceC2223<C2303, C2310, C2278, C2275> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<InterfaceC2146, C2278> f6525;

    /* JADX INFO: renamed from: ʻﹳ.ˎ$ʻ, reason: contains not printable characters */
    class C2277 extends AbstractC2279<C2278> {
        C2277(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2278 c2278) {
            return c2278.f6530;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2278 c2278, int i) {
            int i2 = c2278.f6530;
            c2278.f6530 = i;
            return i2;
        }
    }

    public C2276(C2288 c2288) {
        super(c2288);
        this.f6525 = C1398.m5083();
    }

    @Override // p022.InterfaceC2224
    public int getItemCount() {
        return this.f6525.size();
    }

    @Override // p022.InterfaceC2224
    public Collection<? extends Map.Entry<? extends C2278, Integer>> getItems() {
        return new C2277(this.f6525.values());
    }

    @Override // p022.InterfaceC2223
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 mo5978(C2278 c2278) {
        return c2278.f6527;
    }

    @Override // p022.InterfaceC2223
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getFieldIndex(C2275 c2275) {
        return c2275.f6521.m6116();
    }

    @Override // p022.InterfaceC2223
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 mo5976(C2278 c2278) {
        return c2278.f6529;
    }

    @Override // p022.InterfaceC2224
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo6026(C2278 c2278) {
        return c2278.f6530;
    }

    @Override // p022.InterfaceC2223
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 mo5977(C2278 c2278) {
        return c2278.f6528;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    C2278 m6112(String str, String str2, String str3) {
        return m6113(new C2182(str, str2, str3));
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public C2278 m6113(InterfaceC2146 interfaceC2146) {
        C2278 c2278 = this.f6525.get(interfaceC2146);
        if (c2278 != null) {
            return c2278;
        }
        C2278 c22782 = new C2278(((C2308) this.f6464.f6442).m6207(interfaceC2146.getDefiningClass()), ((C2301) this.f6464.f6441).m6193(interfaceC2146.getName()), ((C2308) this.f6464.f6442).m6207(interfaceC2146.getType()));
        C2278 c2278PutIfAbsent = this.f6525.putIfAbsent(c22782, c22782);
        return c2278PutIfAbsent == null ? c22782 : c2278PutIfAbsent;
    }
}
