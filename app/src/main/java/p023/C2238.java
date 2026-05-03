package p023;

import com.google.common.collect.C1398;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import p011.InterfaceC2072;
import p022.InterfaceC2209;
import p023.AbstractC2257;

/* JADX INFO: renamed from: ʻﹳ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C2238 extends C2235 implements InterfaceC2209<C2303, C2310, C2236, C2237, AbstractC2257.InterfaceC2264> {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ConcurrentMap<InterfaceC2072, C2236> f6471;

    /* JADX INFO: renamed from: ʻﹳ.ʾ$ʻ, reason: contains not printable characters */
    class C2239 extends AbstractC2279<C2236> {
        C2239(Collection collection) {
            super(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6034(C2236 c2236) {
            return c2236.f6468;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023.AbstractC2279
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo6035(C2236 c2236, int i) {
            int i2 = c2236.f6468;
            c2236.f6468 = i;
            return i2;
        }
    }

    public C2238(C2288 c2288) {
        super(c2288);
        this.f6471 = C1398.m5083();
    }

    @Override // p022.InterfaceC2230
    public Collection<? extends Map.Entry<? extends C2236, Integer>> getItems() {
        return new C2239(this.f6471.values());
    }

    @Override // p022.InterfaceC2209
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2303 getElementName(C2237 c2237) {
        return c2237.f6469;
    }

    @Override // p022.InterfaceC2209
    /* JADX INFO: renamed from: י, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2257.InterfaceC2264 getElementValue(C2237 c2237) {
        return c2237.f6470;
    }

    @Override // p022.InterfaceC2209
    /* JADX INFO: renamed from: ـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<? extends C2237> getElements(C2236 c2236) {
        return c2236.f6467;
    }

    @Override // p022.InterfaceC2230
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getItemOffset(C2236 c2236) {
        return c2236.f6468;
    }

    @Override // p022.InterfaceC2209
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2310 getType(C2236 c2236) {
        return c2236.f6466;
    }

    @Override // p022.InterfaceC2209
    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int getVisibility(C2236 c2236) {
        return c2236.f6465;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public C2236 m6033(InterfaceC2072 interfaceC2072) {
        C2236 c2236 = this.f6471.get(interfaceC2072);
        if (c2236 != null) {
            return c2236;
        }
        C2236 c22362 = new C2236(interfaceC2072.getVisibility(), ((C2308) this.f6464.f6442).m6207(interfaceC2072.getType()), this.f6464.m6162(interfaceC2072.getElements()));
        C2236 c2236PutIfAbsent = this.f6471.putIfAbsent(c22362, c22362);
        return c2236PutIfAbsent == null ? c22362 : c2236PutIfAbsent;
    }
}
