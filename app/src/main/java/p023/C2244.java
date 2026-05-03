package p023;

import com.google.common.collect.AbstractC1444;
import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1487;
import com.google.common.collect.C1452;
import com.google.common.collect.C1465;
import com.google.common.collect.C1491;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import p011.InterfaceC2074;
import p021.C2200;
import p021.C2204;
import p077.C2925;
import p140.AbstractC4487;

/* JADX INFO: renamed from: ʻﹳ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2244 extends AbstractC4487 implements InterfaceC2074 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final C2310 f6479;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f6480;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C2310 f6481;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final C2304 f6482;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final C2303 f6483;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final C2240 f6484;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final SortedSet<C2275> f6485;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final SortedSet<C2275> f6486;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final SortedSet<C2282> f6487;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final SortedSet<C2282> f6488;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f6489 = -1;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    int f6490 = 0;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    int f6491 = 0;

    /* JADX INFO: renamed from: ʻﹳ.ˈ$ʻ, reason: contains not printable characters */
    class C2245 extends AbstractCollection<C2275> {
        C2245() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<C2275> iterator() {
            return C1452.m5237(AbstractC1447.m5210(C2244.this.f6485.iterator(), C2244.this.f6486.iterator()), AbstractC1444.m5197());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C2244.this.f6485.size() + C2244.this.f6486.size();
        }
    }

    /* JADX INFO: renamed from: ʻﹳ.ˈ$ʼ, reason: contains not printable characters */
    class C2246 extends AbstractCollection<C2282> {
        C2246() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<C2282> iterator() {
            return C1452.m5237(AbstractC1447.m5210(C2244.this.f6487.iterator(), C2244.this.f6488.iterator()), AbstractC1444.m5197());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C2244.this.f6487.size() + C2244.this.f6488.size();
        }
    }

    C2244(C2310 c2310, int i, C2310 c23102, C2304 c2304, C2303 c2303, C2240 c2240, Iterable<? extends C2275> iterable, Iterable<? extends C2282> iterable2) {
        iterable = iterable == null ? AbstractC1447.m5208() : iterable;
        iterable2 = iterable2 == null ? AbstractC1447.m5208() : iterable2;
        this.f6479 = c2310;
        this.f6480 = i;
        this.f6481 = c23102;
        this.f6482 = c2304;
        this.f6483 = c2303;
        this.f6484 = c2240;
        this.f6485 = AbstractC1487.m5313(C1491.m5337(iterable, C2200.f6396));
        this.f6486 = AbstractC1487.m5313(C1491.m5337(iterable, C2200.f6397));
        this.f6487 = AbstractC1487.m5313(C1491.m5337(iterable2, C2204.f6399));
        this.f6488 = AbstractC1487.m5313(C1491.m5337(iterable2, C2204.f6400));
    }

    @Override // p011.InterfaceC2074
    public int getAccessFlags() {
        return this.f6480;
    }

    @Override // p011.InterfaceC2074
    public List<String> getInterfaces() {
        return C1465.m5263(this.f6482, C2925.m7857());
    }

    @Override // p011.InterfaceC2074
    public String getSourceFile() {
        C2303 c2303 = this.f6483;
        if (c2303 == null) {
            return null;
        }
        return c2303.getString();
    }

    @Override // p011.InterfaceC2074
    public String getSuperclass() {
        C2310 c2310 = this.f6481;
        if (c2310 == null) {
            return null;
        }
        return c2310.getType();
    }

    @Override // p015.InterfaceC2151, p011.InterfaceC2074
    public String getType() {
        return this.f6479.getType();
    }

    @Override // p011.InterfaceC2074
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C2240 getAnnotations() {
        return this.f6484;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public SortedSet<C2282> m6046() {
        return this.f6487;
    }

    @Override // p011.InterfaceC2074
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<C2275> getFields() {
        return new C2245();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public SortedSet<C2275> m6048() {
        return this.f6486;
    }

    @Override // p011.InterfaceC2074
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Collection<C2282> getMethods() {
        return new C2246();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public SortedSet<C2275> m6050() {
        return this.f6485;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public SortedSet<C2282> m6051() {
        return this.f6488;
    }
}
