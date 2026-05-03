package com.google.common.cache;

import com.google.common.cache.AbstractC1291;
import com.google.common.cache.C1285;
import com.google.common.collect.AbstractC1402;
import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1452;
import com.google.common.util.concurrent.C1516;
import com.google.common.util.concurrent.C1521;
import com.google.common.util.concurrent.C1529;
import com.google.common.util.concurrent.C1532;
import com.google.common.util.concurrent.C1533;
import com.google.common.util.concurrent.C1534;
import com.google.common.util.concurrent.InterfaceFutureC1527;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.tukaani.xz.common.Util;
import p077.AbstractC2920;
import p077.AbstractC2963;
import p077.C2938;
import p077.C2954;
import p077.InterfaceC2924;
import p083.C3000;

/* JADX INFO: renamed from: com.google.common.cache.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class ConcurrentMapC1300<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    static final Logger f4446 = Logger.getLogger(ConcurrentMapC1300.class.getName());

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    static final InterfaceC1352<Object, Object> f4447 = new C1301();

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    static final Queue<?> f4448 = new C1303();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final int f4449;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final int f4450;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final C1337<K, V>[] f4451;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final int f4452;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final AbstractC2920<Object> f4453;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final AbstractC2920<Object> f4454;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final EnumC1341 f4455;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    final EnumC1341 f4456;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final long f4457;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final InterfaceC1372<K, V> f4458;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final long f4459;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final long f4460;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    final long f4461;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    final Queue<C1368<K, V>> f4462;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    final InterfaceC1367<K, V> f4463;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    final AbstractC2963 f4464;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    final EnumC1313 f4465;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    final InterfaceC1283 f4466;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    final AbstractC1291<? super K, V> f4467;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    Set<K> f4468;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    Collection<V> f4469;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    Set<Map.Entry<K, V>> f4470;

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʻ, reason: contains not printable characters */
    static class C1301 implements InterfaceC1352<Object, Object> {
        C1301() {
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public boolean mo4945() {
            return false;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public InterfaceC1352<Object, Object> mo4946(ReferenceQueue<Object> referenceQueue, Object obj, InterfaceC1360<Object, Object> interfaceC1360) {
            return this;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public void mo4947(Object obj) {
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public InterfaceC1360<Object, Object> mo4948() {
            return null;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public Object mo4949() {
            return null;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public int mo4950() {
            return 0;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public boolean mo4951() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʻʻ, reason: contains not printable characters */
    static class C1302<K, V> extends WeakReference<K> implements InterfaceC1360<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final int f4471;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4472;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        volatile InterfaceC1352<K, V> f4473;

        C1302(ReferenceQueue<K> referenceQueue, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(k, referenceQueue);
            this.f4473 = ConcurrentMapC1300.m4910();
            this.f4471 = i;
            this.f4472 = interfaceC1360;
        }

        @Override // com.google.common.cache.InterfaceC1360
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4952(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public InterfaceC1360<K, V> mo4953() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public InterfaceC1352<K, V> mo4954() {
            return this.f4473;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public void mo4958(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public InterfaceC1360<K, V> mo4959() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void mo4960(InterfaceC1352<K, V> interfaceC1352) {
            this.f4473 = interfaceC1352;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public InterfaceC1360<K, V> mo4961() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public InterfaceC1360<K, V> mo4962() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        public InterfaceC1360<K, V> mo4963() {
            return this.f4472;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        public long mo4964() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        public long mo4965() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        public int mo4967() {
            return this.f4471;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʼ, reason: contains not printable characters */
    static class C1303 extends AbstractQueue<Object> {
        C1303() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return AbstractC1478.m5280().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʼʼ, reason: contains not printable characters */
    static final class C1304<K, V> extends C1302<K, V> {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        volatile long f4474;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4475;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4476;

        C1304(ReferenceQueue<K> referenceQueue, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(referenceQueue, k, i, interfaceC1360);
            this.f4474 = Util.VLI_MAX;
            this.f4475 = ConcurrentMapC1300.m4915();
            this.f4476 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
            this.f4474 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            this.f4475 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            this.f4476 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<K, V> mo4959() {
            return this.f4476;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<K, V> mo4961() {
            return this.f4475;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            return this.f4474;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʽ, reason: contains not printable characters */
    abstract class AbstractC1305<T> extends AbstractSet<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ConcurrentMap<?, ?> f4477;

        AbstractC1305(ConcurrentMap<?, ?> concurrentMap) {
            this.f4477 = concurrentMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f4477.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f4477.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f4477.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return ConcurrentMapC1300.m4912(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) ConcurrentMapC1300.m4912(this).toArray(eArr);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʽʽ, reason: contains not printable characters */
    static class C1306<K, V> extends WeakReference<V> implements InterfaceC1352<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4479;

        C1306(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            super(v, referenceQueue);
            this.f4479 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʻ */
        public boolean mo4945() {
            return false;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return new C1306(referenceQueue, v, interfaceC1360);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʽ */
        public void mo4947(V v) {
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1360<K, V> mo4948() {
            return this.f4479;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʿ */
        public V mo4949() {
            return get();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return 1;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˈ */
        public boolean mo4951() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʾ, reason: contains not printable characters */
    static abstract class AbstractC1307<K, V> implements InterfaceC1360<K, V> {
        AbstractC1307() {
        }

        @Override // com.google.common.cache.InterfaceC1360
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<K, V> mo4953() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1352<K, V> mo4954() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<K, V> mo4959() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˎ */
        public void mo4960(InterfaceC1352<K, V> interfaceC1352) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<K, V> mo4961() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<K, V> mo4962() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: י */
        public InterfaceC1360<K, V> mo4963() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᴵ */
        public int mo4967() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʾʾ, reason: contains not printable characters */
    static final class C1308<K, V> extends C1349<K, V> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f4480;

        C1308(V v, int i) {
            super(v);
            this.f4480 = i;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1349, com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return this.f4480;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʿ, reason: contains not printable characters */
    static final class C1309<K, V> extends AbstractQueue<InterfaceC1360<K, V>> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4481 = new C1310();

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʿ$ʻ, reason: contains not printable characters */
        class C1310 extends AbstractC1307<K, V> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            InterfaceC1360<K, V> f4482 = this;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            InterfaceC1360<K, V> f4483 = this;

            C1310() {
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ʼ */
            public InterfaceC1360<K, V> mo4953() {
                return this.f4483;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˈ */
            public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
                this.f4483 = interfaceC1360;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˊ */
            public void mo4958(long j) {
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˑ */
            public InterfaceC1360<K, V> mo4962() {
                return this.f4482;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ـ */
            public long mo4964() {
                return Util.VLI_MAX;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ᐧ */
            public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
                this.f4482 = interfaceC1360;
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʿ$ʼ, reason: contains not printable characters */
        class C1311 extends AbstractC1402<InterfaceC1360<K, V>> {
            C1311(InterfaceC1360 interfaceC1360) {
                super(interfaceC1360);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractC1402
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC1360<K, V> mo4971(InterfaceC1360<K, V> interfaceC1360) {
                InterfaceC1360<K, V> interfaceC1360Mo4962 = interfaceC1360.mo4962();
                if (interfaceC1360Mo4962 == C1309.this.f4481) {
                    return null;
                }
                return interfaceC1360Mo4962;
            }
        }

        C1309() {
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            InterfaceC1360<K, V> interfaceC1360Mo4962 = this.f4481.mo4962();
            while (true) {
                InterfaceC1360<K, V> interfaceC1360 = this.f4481;
                if (interfaceC1360Mo4962 == interfaceC1360) {
                    interfaceC1360.mo4966(interfaceC1360);
                    InterfaceC1360<K, V> interfaceC13602 = this.f4481;
                    interfaceC13602.mo4957(interfaceC13602);
                    return;
                } else {
                    InterfaceC1360<K, V> interfaceC1360Mo49622 = interfaceC1360Mo4962.mo4962();
                    ConcurrentMapC1300.m4917(interfaceC1360Mo4962);
                    interfaceC1360Mo4962 = interfaceC1360Mo49622;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((InterfaceC1360) obj).mo4962() != EnumC1335.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f4481.mo4962() == this.f4481;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<InterfaceC1360<K, V>> iterator() {
            return new C1311(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            InterfaceC1360 interfaceC1360 = (InterfaceC1360) obj;
            InterfaceC1360<K, V> interfaceC1360Mo4953 = interfaceC1360.mo4953();
            InterfaceC1360<K, V> interfaceC1360Mo4962 = interfaceC1360.mo4962();
            ConcurrentMapC1300.m4911(interfaceC1360Mo4953, interfaceC1360Mo4962);
            ConcurrentMapC1300.m4917(interfaceC1360);
            return interfaceC1360Mo4962 != EnumC1335.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (InterfaceC1360<K, V> interfaceC1360Mo4962 = this.f4481.mo4962(); interfaceC1360Mo4962 != this.f4481; interfaceC1360Mo4962 = interfaceC1360Mo4962.mo4962()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean offer(InterfaceC1360<K, V> interfaceC1360) {
            ConcurrentMapC1300.m4911(interfaceC1360.mo4953(), interfaceC1360.mo4962());
            ConcurrentMapC1300.m4911(this.f4481.mo4953(), interfaceC1360);
            ConcurrentMapC1300.m4911(interfaceC1360, this.f4481);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1360<K, V> peek() {
            InterfaceC1360<K, V> interfaceC1360Mo4962 = this.f4481.mo4962();
            if (interfaceC1360Mo4962 == this.f4481) {
                return null;
            }
            return interfaceC1360Mo4962;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1360<K, V> poll() {
            InterfaceC1360<K, V> interfaceC1360Mo4962 = this.f4481.mo4962();
            if (interfaceC1360Mo4962 == this.f4481) {
                return null;
            }
            remove(interfaceC1360Mo4962);
            return interfaceC1360Mo4962;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ʿʿ, reason: contains not printable characters */
    static final class C1312<K, V> extends C1339<K, V> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f4486;

        C1312(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360, int i) {
            super(referenceQueue, v, interfaceC1360);
            this.f4486 = i;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1339, com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return new C1312(referenceQueue, v, interfaceC1360, this.f4486);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1339, com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return this.f4486;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ, reason: contains not printable characters */
    static abstract class EnumC1313 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC1313 f4487;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC1313 f4488;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final EnumC1313 f4489;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public static final EnumC1313 f4490;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public static final EnumC1313 f4491;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public static final EnumC1313 f4492;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public static final EnumC1313 f4493;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public static final EnumC1313 f4494;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static final EnumC1313[] f4495;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC1313[] f4496;

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ʻ, reason: contains not printable characters */
        enum C1314 extends EnumC1313 {
            C1314(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1348(k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ʼ, reason: contains not printable characters */
        enum C1315 extends EnumC1313 {
            C1315(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4974(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1346(k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ʽ, reason: contains not printable characters */
        enum C1316 extends EnumC1313 {
            C1316(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4976(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1350(k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ʾ, reason: contains not printable characters */
        enum C1317 extends EnumC1313 {
            C1317(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4974(interfaceC1360, interfaceC1360Mo4975);
                m4976(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1347(k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ʿ, reason: contains not printable characters */
        enum C1318 extends EnumC1313 {
            C1318(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1302(c1337.f4532, k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ˆ, reason: contains not printable characters */
        enum C1319 extends EnumC1313 {
            C1319(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4974(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1340(c1337.f4532, k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ˈ, reason: contains not printable characters */
        enum C1320 extends EnumC1313 {
            C1320(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4976(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1304(c1337.f4532, k, i, interfaceC1360);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆ$ˉ, reason: contains not printable characters */
        enum C1321 extends EnumC1313 {
            C1321(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360Mo4975 = super.mo4975(c1337, interfaceC1360, interfaceC13602);
                m4974(interfaceC1360, interfaceC1360Mo4975);
                m4976(interfaceC1360, interfaceC1360Mo4975);
                return interfaceC1360Mo4975;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1313
            /* JADX INFO: renamed from: ˆ */
            <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
                return new C1345(c1337.f4532, k, i, interfaceC1360);
            }
        }

        static {
            C1314 c1314 = new C1314("STRONG", 0);
            f4487 = c1314;
            C1315 c1315 = new C1315("STRONG_ACCESS", 1);
            f4488 = c1315;
            C1316 c1316 = new C1316("STRONG_WRITE", 2);
            f4489 = c1316;
            C1317 c1317 = new C1317("STRONG_ACCESS_WRITE", 3);
            f4490 = c1317;
            C1318 c1318 = new C1318("WEAK", 4);
            f4491 = c1318;
            C1319 c1319 = new C1319("WEAK_ACCESS", 5);
            f4492 = c1319;
            C1320 c1320 = new C1320("WEAK_WRITE", 6);
            f4493 = c1320;
            C1321 c1321 = new C1321("WEAK_ACCESS_WRITE", 7);
            f4494 = c1321;
            f4496 = new EnumC1313[]{c1314, c1315, c1316, c1317, c1318, c1319, c1320, c1321};
            f4495 = new EnumC1313[]{c1314, c1315, c1316, c1317, c1318, c1319, c1320, c1321};
        }

        private EnumC1313(String str, int i) {
        }

        public static EnumC1313 valueOf(String str) {
            return (EnumC1313) Enum.valueOf(EnumC1313.class, str);
        }

        public static EnumC1313[] values() {
            return (EnumC1313[]) f4496.clone();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        static EnumC1313 m4973(EnumC1341 enumC1341, boolean z, boolean z2) {
            return f4495[(enumC1341 == EnumC1341.f4550 ? 4 : 0) | (z ? 1 : 0) | (z2 ? 2 : 0)];
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        <K, V> void m4974(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
            interfaceC13602.mo4958(interfaceC1360.mo4964());
            ConcurrentMapC1300.m4911(interfaceC1360.mo4953(), interfaceC13602);
            ConcurrentMapC1300.m4911(interfaceC13602, interfaceC1360.mo4962());
            ConcurrentMapC1300.m4917(interfaceC1360);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        <K, V> InterfaceC1360<K, V> mo4975(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
            return mo4977(c1337, interfaceC1360.getKey(), interfaceC1360.mo4967(), interfaceC13602);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        <K, V> void m4976(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
            interfaceC13602.mo4952(interfaceC1360.mo4965());
            ConcurrentMapC1300.m4913(interfaceC1360.mo4959(), interfaceC13602);
            ConcurrentMapC1300.m4913(interfaceC13602, interfaceC1360.mo4961());
            ConcurrentMapC1300.m4918(interfaceC1360);
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        abstract <K, V> InterfaceC1360<K, V> mo4977(C1337<K, V> c1337, K k, int i, InterfaceC1360<K, V> interfaceC1360);

        /* synthetic */ EnumC1313(String str, int i, C1301 c1301) {
            this(str, i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆˆ, reason: contains not printable characters */
    static final class C1322<K, V> extends AbstractQueue<InterfaceC1360<K, V>> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4497 = new C1323();

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆˆ$ʻ, reason: contains not printable characters */
        class C1323 extends AbstractC1307<K, V> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            InterfaceC1360<K, V> f4498 = this;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            InterfaceC1360<K, V> f4499 = this;

            C1323() {
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ʻ */
            public void mo4952(long j) {
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ʿ */
            public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
                this.f4498 = interfaceC1360;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˆ */
            public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
                this.f4499 = interfaceC1360;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˋ */
            public InterfaceC1360<K, V> mo4959() {
                return this.f4499;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ˏ */
            public InterfaceC1360<K, V> mo4961() {
                return this.f4498;
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
            /* JADX INFO: renamed from: ٴ */
            public long mo4965() {
                return Util.VLI_MAX;
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˆˆ$ʼ, reason: contains not printable characters */
        class C1324 extends AbstractC1402<InterfaceC1360<K, V>> {
            C1324(InterfaceC1360 interfaceC1360) {
                super(interfaceC1360);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractC1402
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InterfaceC1360<K, V> mo4971(InterfaceC1360<K, V> interfaceC1360) {
                InterfaceC1360<K, V> interfaceC1360Mo4961 = interfaceC1360.mo4961();
                if (interfaceC1360Mo4961 == C1322.this.f4497) {
                    return null;
                }
                return interfaceC1360Mo4961;
            }
        }

        C1322() {
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            InterfaceC1360<K, V> interfaceC1360Mo4961 = this.f4497.mo4961();
            while (true) {
                InterfaceC1360<K, V> interfaceC1360 = this.f4497;
                if (interfaceC1360Mo4961 == interfaceC1360) {
                    interfaceC1360.mo4955(interfaceC1360);
                    InterfaceC1360<K, V> interfaceC13602 = this.f4497;
                    interfaceC13602.mo4956(interfaceC13602);
                    return;
                } else {
                    InterfaceC1360<K, V> interfaceC1360Mo49612 = interfaceC1360Mo4961.mo4961();
                    ConcurrentMapC1300.m4918(interfaceC1360Mo4961);
                    interfaceC1360Mo4961 = interfaceC1360Mo49612;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((InterfaceC1360) obj).mo4961() != EnumC1335.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f4497.mo4961() == this.f4497;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<InterfaceC1360<K, V>> iterator() {
            return new C1324(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            InterfaceC1360 interfaceC1360 = (InterfaceC1360) obj;
            InterfaceC1360<K, V> interfaceC1360Mo4959 = interfaceC1360.mo4959();
            InterfaceC1360<K, V> interfaceC1360Mo4961 = interfaceC1360.mo4961();
            ConcurrentMapC1300.m4913(interfaceC1360Mo4959, interfaceC1360Mo4961);
            ConcurrentMapC1300.m4918(interfaceC1360);
            return interfaceC1360Mo4961 != EnumC1335.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (InterfaceC1360<K, V> interfaceC1360Mo4961 = this.f4497.mo4961(); interfaceC1360Mo4961 != this.f4497; interfaceC1360Mo4961 = interfaceC1360Mo4961.mo4961()) {
                i++;
            }
            return i;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean offer(InterfaceC1360<K, V> interfaceC1360) {
            ConcurrentMapC1300.m4913(interfaceC1360.mo4959(), interfaceC1360.mo4961());
            ConcurrentMapC1300.m4913(this.f4497.mo4959(), interfaceC1360);
            ConcurrentMapC1300.m4913(interfaceC1360, this.f4497);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1360<K, V> peek() {
            InterfaceC1360<K, V> interfaceC1360Mo4961 = this.f4497.mo4961();
            if (interfaceC1360Mo4961 == this.f4497) {
                return null;
            }
            return interfaceC1360Mo4961;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1360<K, V> poll() {
            InterfaceC1360<K, V> interfaceC1360Mo4961 = this.f4497.mo4961();
            if (interfaceC1360Mo4961 == this.f4497) {
                return null;
            }
            remove(interfaceC1360Mo4961);
            return interfaceC1360Mo4961;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˈ, reason: contains not printable characters */
    final class C1325 extends ConcurrentMapC1300<K, V>.AbstractC1328<Map.Entry<K, V>> {
        C1325() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return m4985();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˉ, reason: contains not printable characters */
    final class C1326 extends ConcurrentMapC1300<K, V>.AbstractC1305<Map.Entry<K, V>> {
        C1326(ConcurrentMap<?, ?> concurrentMap) {
            super(concurrentMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = ConcurrentMapC1300.this.get(key)) != null && ConcurrentMapC1300.this.f4454.m7855(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C1325();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && ConcurrentMapC1300.this.remove(key, entry.getValue());
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˉˉ, reason: contains not printable characters */
    final class C1327 implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final K f4504;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        V f4505;

        C1327(K k, V v) {
            this.f4504 = k;
            this.f4505 = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f4504.equals(entry.getKey()) && this.f4505.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f4504;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4505;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f4504.hashCode() ^ this.f4505.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) ConcurrentMapC1300.this.put(this.f4504, v);
            this.f4505 = v;
            return v2;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˊ, reason: contains not printable characters */
    abstract class AbstractC1328<T> implements Iterator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f4507;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f4508 = -1;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C1337<K, V> f4509;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        AtomicReferenceArray<InterfaceC1360<K, V>> f4510;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4511;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        ConcurrentMapC1300<K, V>.C1327 f4512;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        ConcurrentMapC1300<K, V>.C1327 f4513;

        AbstractC1328() {
            this.f4507 = ConcurrentMapC1300.this.f4451.length - 1;
            m4983();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4512 != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            C2938.m7900(this.f4513 != null);
            ConcurrentMapC1300.this.remove(this.f4513.getKey());
            this.f4513 = null;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final void m4983() {
            this.f4512 = null;
            if (m4986() || m4987()) {
                return;
            }
            while (true) {
                int i = this.f4507;
                if (i < 0) {
                    return;
                }
                C1337<K, V>[] c1337Arr = ConcurrentMapC1300.this.f4451;
                this.f4507 = i - 1;
                C1337<K, V> c1337 = c1337Arr[i];
                this.f4509 = c1337;
                if (c1337.f4526 != 0) {
                    this.f4510 = this.f4509.f4530;
                    this.f4508 = r0.length() - 1;
                    if (m4987()) {
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        boolean m4984(InterfaceC1360<K, V> interfaceC1360) {
            try {
                long jMo4905 = ConcurrentMapC1300.this.f4464.mo4905();
                K key = interfaceC1360.getKey();
                Object objM4931 = ConcurrentMapC1300.this.m4931(interfaceC1360, jMo4905);
                if (objM4931 == null) {
                    this.f4509.m5005();
                    return false;
                }
                this.f4512 = new C1327(key, objM4931);
                this.f4509.m5005();
                return true;
            } catch (Throwable th) {
                this.f4509.m5005();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        ConcurrentMapC1300<K, V>.C1327 m4985() {
            ConcurrentMapC1300<K, V>.C1327 c1327 = this.f4512;
            if (c1327 == null) {
                throw new NoSuchElementException();
            }
            this.f4513 = c1327;
            m4983();
            return this.f4513;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean m4986() {
            InterfaceC1360<K, V> interfaceC1360 = this.f4511;
            if (interfaceC1360 == null) {
                return false;
            }
            while (true) {
                this.f4511 = interfaceC1360.mo4963();
                InterfaceC1360<K, V> interfaceC13602 = this.f4511;
                if (interfaceC13602 == null) {
                    return false;
                }
                if (m4984(interfaceC13602)) {
                    return true;
                }
                interfaceC1360 = this.f4511;
            }
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        boolean m4987() {
            while (true) {
                int i = this.f4508;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4510;
                this.f4508 = i - 1;
                InterfaceC1360<K, V> interfaceC1360 = atomicReferenceArray.get(i);
                this.f4511 = interfaceC1360;
                if (interfaceC1360 != null && (m4984(interfaceC1360) || m4986())) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˋ, reason: contains not printable characters */
    final class C1329 extends ConcurrentMapC1300<K, V>.AbstractC1328<K> {
        C1329() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return m4985().getKey();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˎ, reason: contains not printable characters */
    final class C1330 extends ConcurrentMapC1300<K, V>.AbstractC1305<K> {
        C1330(ConcurrentMap<?, ?> concurrentMap) {
            super(concurrentMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f4477.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C1329();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.f4477.remove(obj) != null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˏ, reason: contains not printable characters */
    static class C1331<K, V> implements InterfaceC1352<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        volatile InterfaceC1352<K, V> f4517;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final C1532<V> f4518;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final C2954 f4519;

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˏ$ʻ, reason: contains not printable characters */
        class C1332 implements InterfaceC2924<V, V> {
            C1332() {
            }

            @Override // p077.InterfaceC2924
            public V apply(V v) {
                C1331.this.m4992(v);
                return v;
            }
        }

        public C1331() {
            this(ConcurrentMapC1300.m4910());
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private InterfaceFutureC1527<V> m4988(Throwable th) {
            return C1521.m5396(th);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        public V get() {
            return this.f4517.get();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʻ */
        public boolean mo4945() {
            return true;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return this;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʽ */
        public void mo4947(V v) {
            if (v != null) {
                m4992(v);
            } else {
                this.f4517 = ConcurrentMapC1300.m4910();
            }
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1360<K, V> mo4948() {
            return null;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʿ */
        public V mo4949() throws ExecutionException {
            return (V) C1534.m5403(this.f4518);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return this.f4517.mo4950();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˈ */
        public boolean mo4951() {
            return this.f4517.mo4951();
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public long m4989() {
            return this.f4519.m7922(TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public InterfaceC1352<K, V> m4990() {
            return this.f4517;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public InterfaceFutureC1527<V> m4991(K k, AbstractC1291<? super K, V> abstractC1291) {
            try {
                this.f4519.m7923();
                V v = this.f4517.get();
                if (v == null) {
                    V vLoad = abstractC1291.load(k);
                    return m4992(vLoad) ? this.f4518 : C1521.m5397(vLoad);
                }
                InterfaceFutureC1527<V> interfaceFutureC1527Reload = abstractC1291.reload(k, v);
                return interfaceFutureC1527Reload == null ? C1521.m5397(null) : C1521.m5398(interfaceFutureC1527Reload, new C1332(), C1529.m5400());
            } catch (Throwable th) {
                InterfaceFutureC1527<V> interfaceFutureC1527M4988 = m4993(th) ? this.f4518 : m4988(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return interfaceFutureC1527M4988;
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public boolean m4992(V v) {
            return this.f4518.mo5373(v);
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        public boolean m4993(Throwable th) {
            return this.f4518.mo5374(th);
        }

        public C1331(InterfaceC1352<K, V> interfaceC1352) {
            this.f4518 = C1532.m5402();
            this.f4519 = C2954.m7920();
            this.f4517 = interfaceC1352;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ˑ, reason: contains not printable characters */
    static class C1333<K, V> extends C1334<K, V> implements InterfaceC1299<K, V> {
        C1333(C1285<? super K, ? super V> c1285, AbstractC1291<? super K, V> abstractC1291) {
            super(new ConcurrentMapC1300(c1285, (AbstractC1291) C2938.m7895(abstractC1291)), null);
        }

        @Override // p077.InterfaceC2924
        public final V apply(K k) {
            return mo4908(k);
        }

        @Override // com.google.common.cache.InterfaceC1299
        /* JADX INFO: renamed from: ʻ */
        public V mo4908(K k) {
            try {
                return m4994(k);
            } catch (ExecutionException e) {
                throw new C1533(e.getCause());
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public V m4994(K k) throws ExecutionException {
            return this.f4521.m4932(k);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$י, reason: contains not printable characters */
    static class C1334<K, V> implements InterfaceC1284<K, V>, Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ConcurrentMapC1300<K, V> f4521;

        /* synthetic */ C1334(ConcurrentMapC1300 concurrentMapC1300, C1301 c1301) {
            this(concurrentMapC1300);
        }

        @Override // com.google.common.cache.InterfaceC1284
        public void put(K k, V v) {
            this.f4521.put(k, v);
        }

        private C1334(ConcurrentMapC1300<K, V> concurrentMapC1300) {
            this.f4521 = concurrentMapC1300;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ـ, reason: contains not printable characters */
    private enum EnumC1335 implements InterfaceC1360<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC1360
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<Object, Object> mo4953() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1352<Object, Object> mo4954() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<Object, Object> interfaceC1360) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<Object, Object> interfaceC1360) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<Object, Object> interfaceC1360) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<Object, Object> mo4959() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˎ */
        public void mo4960(InterfaceC1352<Object, Object> interfaceC1352) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<Object, Object> mo4961() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<Object, Object> mo4962() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: י */
        public InterfaceC1360<Object, Object> mo4963() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            return 0L;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            return 0L;
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<Object, Object> interfaceC1360) {
        }

        @Override // com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᴵ */
        public int mo4967() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ــ, reason: contains not printable characters */
    static final class C1336<K, V> extends C1306<K, V> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f4524;

        C1336(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360, int i) {
            super(referenceQueue, v, interfaceC1360);
            this.f4524 = i;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1306, com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return new C1336(referenceQueue, v, interfaceC1360, this.f4524);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1306, com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return this.f4524;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ٴ, reason: contains not printable characters */
    static class C1337<K, V> extends ReentrantLock {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ConcurrentMapC1300<K, V> f4525;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        volatile int f4526;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        long f4527;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f4528;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f4529;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        volatile AtomicReferenceArray<InterfaceC1360<K, V>> f4530;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final long f4531;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final ReferenceQueue<K> f4532;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final ReferenceQueue<V> f4533;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final Queue<InterfaceC1360<K, V>> f4534;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final AtomicInteger f4535 = new AtomicInteger();

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final Queue<InterfaceC1360<K, V>> f4536;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        final Queue<InterfaceC1360<K, V>> f4537;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        final InterfaceC1283 f4538;

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ٴ$ʻ, reason: contains not printable characters */
        class RunnableC1338 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Object f4539;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ int f4540;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ C1331 f4541;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ InterfaceFutureC1527 f4542;

            RunnableC1338(Object obj, int i, C1331 c1331, InterfaceFutureC1527 interfaceFutureC1527) {
                this.f4539 = obj;
                this.f4540 = i;
                this.f4541 = c1331;
                this.f4542 = interfaceFutureC1527;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C1337.this.m5036(this.f4539, this.f4540, this.f4541, this.f4542);
                } catch (Throwable th) {
                    ConcurrentMapC1300.f4446.log(Level.WARNING, "Exception thrown during refresh", th);
                    this.f4541.m4993(th);
                }
            }
        }

        C1337(ConcurrentMapC1300<K, V> concurrentMapC1300, int i, long j, InterfaceC1283 interfaceC1283) {
            this.f4525 = concurrentMapC1300;
            this.f4531 = j;
            this.f4538 = (InterfaceC1283) C2938.m7895(interfaceC1283);
            m5048(m5007(i));
            this.f4532 = concurrentMapC1300.m4935() ? new ReferenceQueue<>() : null;
            this.f4533 = concurrentMapC1300.m4924() ? new ReferenceQueue<>() : null;
            this.f4534 = concurrentMapC1300.m4920() ? new ConcurrentLinkedQueue<>() : ConcurrentMapC1300.m4914();
            this.f4536 = concurrentMapC1300.m4925() ? new C1322<>() : ConcurrentMapC1300.m4914();
            this.f4537 = concurrentMapC1300.m4920() ? new C1309<>() : ConcurrentMapC1300.m4914();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m4995() {
            m5049(this.f4525.f4464.mo4905());
            m4997();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        InterfaceC1360<K, V> m4996(K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            return this.f4525.f4465.mo4977(this, C2938.m7895(k), i, interfaceC1360);
        }

        /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
        void m4997() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.f4525.m4939();
        }

        /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
        V m4998(InterfaceC1360<K, V> interfaceC1360, K k, int i, V v, long j, AbstractC1291<? super K, V> abstractC1291) {
            V vM5025;
            return (!this.f4525.m4938() || j - interfaceC1360.mo4965() <= this.f4525.f4461 || interfaceC1360.mo4954().mo4945() || (vM5025 = m5025(k, i, abstractC1291, true)) == null) ? v : vM5025;
        }

        /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
        void m4999(InterfaceC1360<K, V> interfaceC1360, K k, V v, long j) {
            InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360.mo4954();
            int iMo4907 = this.f4525.f4458.mo4907(k, v);
            C2938.m7901(iMo4907 >= 0, "Weights must be non-negative");
            interfaceC1360.mo4960(this.f4525.f4456.mo5053(this, interfaceC1360, v, iMo4907));
            m5019(interfaceC1360, iMo4907, j);
            interfaceC1352Mo4954.mo4947(v);
        }

        /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
        boolean m5000(K k, int i, C1331<K, V> c1331, V v) {
            lock();
            try {
                long jMo4905 = this.f4525.f4464.mo4905();
                m5009(jMo4905);
                int i2 = this.f4526 + 1;
                if (i2 > this.f4529) {
                    m5028();
                    i2 = this.f4526 + 1;
                }
                int i3 = i2;
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = i & (atomicReferenceArray.length() - 1);
                InterfaceC1360<K, V> interfaceC1360 = atomicReferenceArray.get(length);
                InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC1360;
                while (true) {
                    if (interfaceC1360Mo4963 == null) {
                        this.f4528++;
                        InterfaceC1360<K, V> interfaceC1360M4996 = m4996(k, i, interfaceC1360);
                        m4999(interfaceC1360M4996, k, v, jMo4905);
                        atomicReferenceArray.set(length, interfaceC1360M4996);
                        this.f4526 = i3;
                        m5026(interfaceC1360M4996);
                        break;
                    }
                    K key = interfaceC1360Mo4963.getKey();
                    if (interfaceC1360Mo4963.mo4967() == i && key != null && this.f4525.f4453.m7855(k, key)) {
                        InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360Mo4963.mo4954();
                        V v2 = interfaceC1352Mo4954.get();
                        if (c1331 != interfaceC1352Mo4954 && (v2 != null || interfaceC1352Mo4954 == ConcurrentMapC1300.f4447)) {
                            m5024(k, i, v, 0, EnumC1361.f4580);
                            unlock();
                            m5011();
                            return false;
                        }
                        this.f4528++;
                        if (c1331.mo4951()) {
                            m5024(k, i, v2, c1331.mo4950(), v2 == null ? EnumC1361.f4581 : EnumC1361.f4580);
                            i3--;
                        }
                        m4999(interfaceC1360Mo4963, k, v, jMo4905);
                        this.f4526 = i3;
                        m5026(interfaceC1360Mo4963);
                    } else {
                        interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963();
                    }
                }
                unlock();
                m5011();
                return true;
            } catch (Throwable th) {
                unlock();
                m5011();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
        void m5001() {
            if (tryLock()) {
                try {
                    m5020();
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
        void m5002(long j) {
            if (tryLock()) {
                try {
                    m5030(j);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
        V m5003(InterfaceC1360<K, V> interfaceC1360, K k, InterfaceC1352<K, V> interfaceC1352) throws ExecutionException {
            if (!interfaceC1352.mo4945()) {
                throw new AssertionError();
            }
            C2938.m7902(!Thread.holdsLock(interfaceC1360), "Recursive load of: %s", k);
            try {
                V vMo4949 = interfaceC1352.mo4949();
                if (vMo4949 != null) {
                    m5021(interfaceC1360, this.f4525.f4464.mo4905());
                    return vMo4949;
                }
                throw new AbstractC1291.C1295("CacheLoader returned null for key " + k + ".");
            } finally {
                this.f4538.mo4882(1);
            }
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m5004() {
            if (this.f4526 != 0) {
                lock();
                try {
                    m5009(this.f4525.f4464.mo4905());
                    AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (InterfaceC1360<K, V> interfaceC1360Mo4963 = atomicReferenceArray.get(i); interfaceC1360Mo4963 != null; interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963()) {
                            if (interfaceC1360Mo4963.mo4954().mo4951()) {
                                K key = interfaceC1360Mo4963.getKey();
                                V v = interfaceC1360Mo4963.mo4954().get();
                                m5024(key, interfaceC1360Mo4963.mo4967(), v, interfaceC1360Mo4963.mo4954().mo4950(), (key == null || v == null) ? EnumC1361.f4581 : EnumC1361.f4579);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    m5008();
                    this.f4536.clear();
                    this.f4537.clear();
                    this.f4535.set(0);
                    this.f4528++;
                    this.f4526 = 0;
                    unlock();
                    m5011();
                } catch (Throwable th) {
                    unlock();
                    m5011();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        void m5005() {
            if ((this.f4535.incrementAndGet() & 63) == 0) {
                m4995();
            }
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        void m5006() {
            while (this.f4532.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        AtomicReferenceArray<InterfaceC1360<K, V>> m5007(int i) {
            return new AtomicReferenceArray<>(i);
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m5008() {
            if (this.f4525.m4935()) {
                m5006();
            }
            if (this.f4525.m4924()) {
                m5010();
            }
        }

        /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
        void m5009(long j) {
            m5049(j);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        void m5010() {
            while (this.f4533.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
        void m5011() {
            m4997();
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        boolean m5012(Object obj, int i) {
            try {
                if (this.f4526 == 0) {
                    return false;
                }
                InterfaceC1360<K, V> interfaceC1360M5042 = m5042(obj, i, this.f4525.f4464.mo4905());
                if (interfaceC1360M5042 == null) {
                    return false;
                }
                return interfaceC1360M5042.mo4954().get() != null;
            } finally {
                m5005();
            }
        }

        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
        boolean m5013(InterfaceC1360<K, V> interfaceC1360, int i) {
            lock();
            try {
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1360<K, V> interfaceC13602 = atomicReferenceArray.get(length);
                for (InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC13602; interfaceC1360Mo4963 != null; interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963()) {
                    if (interfaceC1360Mo4963 == interfaceC1360) {
                        this.f4528++;
                        InterfaceC1360<K, V> interfaceC1360M5045 = m5045(interfaceC13602, interfaceC1360Mo4963, interfaceC1360Mo4963.getKey(), i, interfaceC1360Mo4963.mo4954().get(), interfaceC1360Mo4963.mo4954(), EnumC1361.f4581);
                        int i2 = this.f4526 - 1;
                        atomicReferenceArray.set(length, interfaceC1360M5045);
                        this.f4526 = i2;
                        return true;
                    }
                }
                unlock();
                m5011();
                return false;
            } finally {
                unlock();
                m5011();
            }
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5014(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
            if (interfaceC1360.getKey() == null) {
                return null;
            }
            InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360.mo4954();
            V v = interfaceC1352Mo4954.get();
            if (v == null && interfaceC1352Mo4954.mo4951()) {
                return null;
            }
            InterfaceC1360<K, V> interfaceC1360Mo4975 = this.f4525.f4465.mo4975(this, interfaceC1360, interfaceC13602);
            interfaceC1360Mo4975.mo4960(interfaceC1352Mo4954.mo4946(this.f4533, v, interfaceC1360Mo4975));
            return interfaceC1360Mo4975;
        }

        /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
        void m5015(InterfaceC1360<K, V> interfaceC1360, long j) {
            if (this.f4525.m4942()) {
                interfaceC1360.mo4958(j);
            }
            this.f4537.add(interfaceC1360);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m5016() {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.f4532.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f4525.m4940((InterfaceC1360) referencePoll);
                i++;
            } while (i != 16);
        }

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        boolean m5017(K k, int i, InterfaceC1352<K, V> interfaceC1352) {
            lock();
            try {
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1360<K, V> interfaceC1360 = atomicReferenceArray.get(length);
                for (InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC1360; interfaceC1360Mo4963 != null; interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963()) {
                    K key = interfaceC1360Mo4963.getKey();
                    if (interfaceC1360Mo4963.mo4967() == i && key != null && this.f4525.f4453.m7855(k, key)) {
                        if (interfaceC1360Mo4963.mo4954() != interfaceC1352) {
                            unlock();
                            if (!isHeldByCurrentThread()) {
                                m5011();
                            }
                            return false;
                        }
                        this.f4528++;
                        InterfaceC1360<K, V> interfaceC1360M5045 = m5045(interfaceC1360, interfaceC1360Mo4963, key, i, interfaceC1352.get(), interfaceC1352, EnumC1361.f4581);
                        int i2 = this.f4526 - 1;
                        atomicReferenceArray.set(length, interfaceC1360M5045);
                        this.f4526 = i2;
                        return true;
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    m5011();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    m5011();
                }
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        void m5018() {
            while (true) {
                InterfaceC1360<K, V> interfaceC1360Poll = this.f4534.poll();
                if (interfaceC1360Poll == null) {
                    return;
                }
                if (this.f4537.contains(interfaceC1360Poll)) {
                    this.f4537.add(interfaceC1360Poll);
                }
            }
        }

        /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
        void m5019(InterfaceC1360<K, V> interfaceC1360, int i, long j) {
            m5018();
            this.f4527 += (long) i;
            if (this.f4525.m4942()) {
                interfaceC1360.mo4958(j);
            }
            if (this.f4525.m4944()) {
                interfaceC1360.mo4952(j);
            }
            this.f4537.add(interfaceC1360);
            this.f4536.add(interfaceC1360);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        void m5020() {
            if (this.f4525.m4935()) {
                m5016();
            }
            if (this.f4525.m4924()) {
                m5022();
            }
        }

        /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
        void m5021(InterfaceC1360<K, V> interfaceC1360, long j) {
            if (this.f4525.m4942()) {
                interfaceC1360.mo4958(j);
            }
            this.f4534.add(interfaceC1360);
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        void m5022() {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.f4533.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f4525.m4941((InterfaceC1352) referencePoll);
                i++;
            } while (i != 16);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.mo4954();
            r12 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r12 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r2 = com.google.common.cache.EnumC1361.f4579;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        
            if (r9.mo4951() == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            r2 = com.google.common.cache.EnumC1361.f4581;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            r11.f4528++;
            r13 = m5045(r4, r5, r6, r13, r12, r9, r10);
            r2 = r11.f4526 - 1;
            r0.set(r1, r13);
            r11.f4526 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            unlock();
            m5011();
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
        
            return r12;
         */
        /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V m5023(java.lang.Object r12, int r13) {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.ˉ<K, V> r0 = r11.f4525     // Catch: java.lang.Throwable -> L46
                ʽﾞ.ﾞ r0 = r0.f4464     // Catch: java.lang.Throwable -> L46
                long r0 = r0.mo4905()     // Catch: java.lang.Throwable -> L46
                r11.m5009(r0)     // Catch: java.lang.Throwable -> L46
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ˏ<K, V>> r0 = r11.f4530     // Catch: java.lang.Throwable -> L46
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L46
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L46
                r4 = r2
                com.google.common.cache.ˏ r4 = (com.google.common.cache.InterfaceC1360) r4     // Catch: java.lang.Throwable -> L46
                r5 = r4
            L1f:
                r2 = 0
                if (r5 == 0) goto L6e
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L46
                int r3 = r5.mo4967()     // Catch: java.lang.Throwable -> L46
                if (r3 != r13) goto L75
                if (r6 == 0) goto L75
                com.google.common.cache.ˉ<K, V> r3 = r11.f4525     // Catch: java.lang.Throwable -> L46
                ʽﾞ.ʿ<java.lang.Object> r3 = r3.f4453     // Catch: java.lang.Throwable -> L46
                boolean r3 = r3.m7855(r12, r6)     // Catch: java.lang.Throwable -> L46
                if (r3 == 0) goto L75
                com.google.common.cache.ˉ$ﾞ r9 = r5.mo4954()     // Catch: java.lang.Throwable -> L46
                java.lang.Object r12 = r9.get()     // Catch: java.lang.Throwable -> L46
                if (r12 == 0) goto L48
                com.google.common.cache.ˑ r2 = com.google.common.cache.EnumC1361.f4579     // Catch: java.lang.Throwable -> L46
            L44:
                r10 = r2
                goto L51
            L46:
                r12 = move-exception
                goto L7a
            L48:
                boolean r3 = r9.mo4951()     // Catch: java.lang.Throwable -> L46
                if (r3 == 0) goto L6e
                com.google.common.cache.ˑ r2 = com.google.common.cache.EnumC1361.f4581     // Catch: java.lang.Throwable -> L46
                goto L44
            L51:
                int r2 = r11.f4528     // Catch: java.lang.Throwable -> L46
                int r2 = r2 + 1
                r11.f4528 = r2     // Catch: java.lang.Throwable -> L46
                r3 = r11
                r7 = r13
                r8 = r12
                com.google.common.cache.ˏ r13 = r3.m5045(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L46
                int r2 = r11.f4526     // Catch: java.lang.Throwable -> L46
                int r2 = r2 + (-1)
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L46
                r11.f4526 = r2     // Catch: java.lang.Throwable -> L46
                r11.unlock()
                r11.m5011()
                return r12
            L6e:
                r11.unlock()
                r11.m5011()
                return r2
            L75:
                com.google.common.cache.ˏ r5 = r5.mo4963()     // Catch: java.lang.Throwable -> L46
                goto L1f
            L7a:
                r11.unlock()
                r11.m5011()
                goto L82
            L81:
                throw r12
            L82:
                goto L81
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.ConcurrentMapC1300.C1337.m5023(java.lang.Object, int):java.lang.Object");
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        void m5024(K k, int i, V v, int i2, EnumC1361 enumC1361) {
            this.f4527 -= (long) i2;
            if (enumC1361.mo5061()) {
                this.f4538.mo4884();
            }
            if (this.f4525.f4462 != ConcurrentMapC1300.f4448) {
                this.f4525.f4462.offer(C1368.m5062(k, v, enumC1361));
            }
        }

        /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
        V m5025(K k, int i, AbstractC1291<? super K, V> abstractC1291, boolean z) {
            C1331<K, V> c1331M5050 = m5050(k, i, z);
            if (c1331M5050 == null) {
                return null;
            }
            InterfaceFutureC1527<V> interfaceFutureC1527M5051 = m5051(k, i, c1331M5050, abstractC1291);
            if (interfaceFutureC1527M5051.isDone()) {
                try {
                    return (V) C1534.m5403(interfaceFutureC1527M5051);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        void m5026(InterfaceC1360<K, V> interfaceC1360) {
            if (this.f4525.m4926()) {
                m5018();
                if (interfaceC1360.mo4954().mo4950() > this.f4531 && !m5029(interfaceC1360, interfaceC1360.mo4967(), EnumC1361.f4583)) {
                    throw new AssertionError();
                }
                while (this.f4527 > this.f4531) {
                    InterfaceC1360<K, V> interfaceC1360M5046 = m5046();
                    if (!m5029(interfaceC1360M5046, interfaceC1360M5046.mo4967(), EnumC1361.f4583)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.mo4954();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.f4525.f4454.m7855(r15, r9) == false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.EnumC1361.f4579;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            if (r9 != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        
            if (r10.mo4951() == false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        
            r13 = com.google.common.cache.EnumC1361.f4581;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            r12.f4528++;
            r14 = m5045(r5, r6, r7, r14, r9, r10, r13);
            r15 = r12.f4526 - 1;
            r0.set(r1, r14);
            r12.f4526 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
        
            if (r13 != com.google.common.cache.EnumC1361.f4579) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
        
            unlock();
            m5011();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
        
            return r2;
         */
        /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean m5027(java.lang.Object r13, int r14, java.lang.Object r15) {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.ˉ<K, V> r0 = r12.f4525     // Catch: java.lang.Throwable -> L4d
                ʽﾞ.ﾞ r0 = r0.f4464     // Catch: java.lang.Throwable -> L4d
                long r0 = r0.mo4905()     // Catch: java.lang.Throwable -> L4d
                r12.m5009(r0)     // Catch: java.lang.Throwable -> L4d
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ˏ<K, V>> r0 = r12.f4530     // Catch: java.lang.Throwable -> L4d
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L4d
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L4d
                r5 = r3
                com.google.common.cache.ˏ r5 = (com.google.common.cache.InterfaceC1360) r5     // Catch: java.lang.Throwable -> L4d
                r6 = r5
            L1f:
                r3 = 0
                if (r6 == 0) goto L7a
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L4d
                int r4 = r6.mo4967()     // Catch: java.lang.Throwable -> L4d
                if (r4 != r14) goto L81
                if (r7 == 0) goto L81
                com.google.common.cache.ˉ<K, V> r4 = r12.f4525     // Catch: java.lang.Throwable -> L4d
                ʽﾞ.ʿ<java.lang.Object> r4 = r4.f4453     // Catch: java.lang.Throwable -> L4d
                boolean r4 = r4.m7855(r13, r7)     // Catch: java.lang.Throwable -> L4d
                if (r4 == 0) goto L81
                com.google.common.cache.ˉ$ﾞ r10 = r6.mo4954()     // Catch: java.lang.Throwable -> L4d
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L4d
                com.google.common.cache.ˉ<K, V> r13 = r12.f4525     // Catch: java.lang.Throwable -> L4d
                ʽﾞ.ʿ<java.lang.Object> r13 = r13.f4454     // Catch: java.lang.Throwable -> L4d
                boolean r13 = r13.m7855(r15, r9)     // Catch: java.lang.Throwable -> L4d
                if (r13 == 0) goto L4f
                com.google.common.cache.ˑ r13 = com.google.common.cache.EnumC1361.f4579     // Catch: java.lang.Throwable -> L4d
                goto L59
            L4d:
                r13 = move-exception
                goto L86
            L4f:
                if (r9 != 0) goto L7a
                boolean r13 = r10.mo4951()     // Catch: java.lang.Throwable -> L4d
                if (r13 == 0) goto L7a
                com.google.common.cache.ˑ r13 = com.google.common.cache.EnumC1361.f4581     // Catch: java.lang.Throwable -> L4d
            L59:
                int r15 = r12.f4528     // Catch: java.lang.Throwable -> L4d
                int r15 = r15 + r2
                r12.f4528 = r15     // Catch: java.lang.Throwable -> L4d
                r4 = r12
                r8 = r14
                r11 = r13
                com.google.common.cache.ˏ r14 = r4.m5045(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L4d
                int r15 = r12.f4526     // Catch: java.lang.Throwable -> L4d
                int r15 = r15 - r2
                r0.set(r1, r14)     // Catch: java.lang.Throwable -> L4d
                r12.f4526 = r15     // Catch: java.lang.Throwable -> L4d
                com.google.common.cache.ˑ r14 = com.google.common.cache.EnumC1361.f4579     // Catch: java.lang.Throwable -> L4d
                if (r13 != r14) goto L72
                goto L73
            L72:
                r2 = 0
            L73:
                r12.unlock()
                r12.m5011()
                return r2
            L7a:
                r12.unlock()
                r12.m5011()
                return r3
            L81:
                com.google.common.cache.ˏ r6 = r6.mo4963()     // Catch: java.lang.Throwable -> L4d
                goto L1f
            L86:
                r12.unlock()
                r12.m5011()
                goto L8e
            L8d:
                throw r13
            L8e:
                goto L8d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.ConcurrentMapC1300.C1337.m5027(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        void m5028() {
            AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.f4526;
            AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArrayM5007 = m5007(length << 1);
            this.f4529 = (atomicReferenceArrayM5007.length() * 3) / 4;
            int length2 = atomicReferenceArrayM5007.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                InterfaceC1360<K, V> interfaceC1360Mo4963 = atomicReferenceArray.get(i2);
                if (interfaceC1360Mo4963 != null) {
                    InterfaceC1360<K, V> interfaceC1360Mo49632 = interfaceC1360Mo4963.mo4963();
                    int iMo4967 = interfaceC1360Mo4963.mo4967() & length2;
                    if (interfaceC1360Mo49632 == null) {
                        atomicReferenceArrayM5007.set(iMo4967, interfaceC1360Mo4963);
                    } else {
                        InterfaceC1360<K, V> interfaceC1360 = interfaceC1360Mo4963;
                        while (interfaceC1360Mo49632 != null) {
                            int iMo49672 = interfaceC1360Mo49632.mo4967() & length2;
                            if (iMo49672 != iMo4967) {
                                interfaceC1360 = interfaceC1360Mo49632;
                                iMo4967 = iMo49672;
                            }
                            interfaceC1360Mo49632 = interfaceC1360Mo49632.mo4963();
                        }
                        atomicReferenceArrayM5007.set(iMo4967, interfaceC1360);
                        while (interfaceC1360Mo4963 != interfaceC1360) {
                            int iMo49673 = interfaceC1360Mo4963.mo4967() & length2;
                            InterfaceC1360<K, V> interfaceC1360M5014 = m5014(interfaceC1360Mo4963, atomicReferenceArrayM5007.get(iMo49673));
                            if (interfaceC1360M5014 != null) {
                                atomicReferenceArrayM5007.set(iMo49673, interfaceC1360M5014);
                            } else {
                                m5041(interfaceC1360Mo4963);
                                i--;
                            }
                            interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963();
                        }
                    }
                }
            }
            this.f4530 = atomicReferenceArrayM5007;
            this.f4526 = i;
        }

        /* JADX INFO: renamed from: יי, reason: contains not printable characters */
        boolean m5029(InterfaceC1360<K, V> interfaceC1360, int i, EnumC1361 enumC1361) {
            AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
            int length = (atomicReferenceArray.length() - 1) & i;
            InterfaceC1360<K, V> interfaceC13602 = atomicReferenceArray.get(length);
            for (InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC13602; interfaceC1360Mo4963 != null; interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963()) {
                if (interfaceC1360Mo4963 == interfaceC1360) {
                    this.f4528++;
                    InterfaceC1360<K, V> interfaceC1360M5045 = m5045(interfaceC13602, interfaceC1360Mo4963, interfaceC1360Mo4963.getKey(), i, interfaceC1360Mo4963.mo4954().get(), interfaceC1360Mo4963.mo4954(), enumC1361);
                    int i2 = this.f4526 - 1;
                    atomicReferenceArray.set(length, interfaceC1360M5045);
                    this.f4526 = i2;
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        void m5030(long j) {
            InterfaceC1360<K, V> interfaceC1360Peek;
            InterfaceC1360<K, V> interfaceC1360Peek2;
            m5018();
            do {
                interfaceC1360Peek = this.f4536.peek();
                if (interfaceC1360Peek == null || !this.f4525.m4934(interfaceC1360Peek, j)) {
                    do {
                        interfaceC1360Peek2 = this.f4537.peek();
                        if (interfaceC1360Peek2 == null || !this.f4525.m4934(interfaceC1360Peek2, j)) {
                            return;
                        }
                    } while (m5029(interfaceC1360Peek2, interfaceC1360Peek2.mo4967(), EnumC1361.f4582));
                    throw new AssertionError();
                }
            } while (m5029(interfaceC1360Peek, interfaceC1360Peek.mo4967(), EnumC1361.f4582));
            throw new AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
        
            unlock();
            m5011();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
        
            return null;
         */
        /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V m5031(K r15, int r16, V r17, boolean r18) {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.ConcurrentMapC1300.C1337.m5031(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        V m5032(Object obj, int i) {
            try {
                if (this.f4526 != 0) {
                    long jMo4905 = this.f4525.f4464.mo4905();
                    InterfaceC1360<K, V> interfaceC1360M5042 = m5042(obj, i, jMo4905);
                    if (interfaceC1360M5042 == null) {
                        return null;
                    }
                    V v = interfaceC1360M5042.mo4954().get();
                    if (v != null) {
                        m5021(interfaceC1360M5042, jMo4905);
                        return m4998(interfaceC1360M5042, interfaceC1360M5042.getKey(), i, v, jMo4905, this.f4525.f4467);
                    }
                    m5001();
                }
                return null;
            } finally {
                m5005();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
        
            return false;
         */
        /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean m5033(K r18, int r19, V r20, V r21) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.ˉ<K, V> r1 = r9.f4525     // Catch: java.lang.Throwable -> L6a
                ʽﾞ.ﾞ r1 = r1.f4464     // Catch: java.lang.Throwable -> L6a
                long r7 = r1.mo4905()     // Catch: java.lang.Throwable -> L6a
                r9.m5009(r7)     // Catch: java.lang.Throwable -> L6a
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ˏ<K, V>> r10 = r9.f4530     // Catch: java.lang.Throwable -> L6a
                int r1 = r10.length()     // Catch: java.lang.Throwable -> L6a
                r11 = 1
                int r1 = r1 - r11
                r12 = r0 & r1
                java.lang.Object r1 = r10.get(r12)     // Catch: java.lang.Throwable -> L6a
                r2 = r1
                com.google.common.cache.ˏ r2 = (com.google.common.cache.InterfaceC1360) r2     // Catch: java.lang.Throwable -> L6a
                r13 = r2
            L24:
                r14 = 0
                if (r13 == 0) goto L6c
                java.lang.Object r4 = r13.getKey()     // Catch: java.lang.Throwable -> L6a
                int r1 = r13.mo4967()     // Catch: java.lang.Throwable -> L6a
                if (r1 != r0) goto Lb1
                if (r4 == 0) goto Lb1
                com.google.common.cache.ˉ<K, V> r1 = r9.f4525     // Catch: java.lang.Throwable -> L6a
                ʽﾞ.ʿ<java.lang.Object> r1 = r1.f4453     // Catch: java.lang.Throwable -> L6a
                r15 = r18
                boolean r1 = r1.m7855(r15, r4)     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto Lae
                com.google.common.cache.ˉ$ﾞ r16 = r13.mo4954()     // Catch: java.lang.Throwable -> L6a
                java.lang.Object r6 = r16.get()     // Catch: java.lang.Throwable -> L6a
                if (r6 != 0) goto L73
                boolean r1 = r16.mo4951()     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto L6c
                int r1 = r9.f4528     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 + r11
                r9.f4528 = r1     // Catch: java.lang.Throwable -> L6a
                com.google.common.cache.ˑ r8 = com.google.common.cache.EnumC1361.f4581     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r3 = r13
                r5 = r19
                r7 = r16
                com.google.common.cache.ˏ r0 = r1.m5045(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6a
                int r1 = r9.f4526     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 - r11
                r10.set(r12, r0)     // Catch: java.lang.Throwable -> L6a
                r9.f4526 = r1     // Catch: java.lang.Throwable -> L6a
                goto L6c
            L6a:
                r0 = move-exception
                goto Lba
            L6c:
                r17.unlock()
                r17.m5011()
                return r14
            L73:
                com.google.common.cache.ˉ<K, V> r1 = r9.f4525     // Catch: java.lang.Throwable -> L6a
                ʽﾞ.ʿ<java.lang.Object> r1 = r1.f4454     // Catch: java.lang.Throwable -> L6a
                r3 = r20
                boolean r1 = r1.m7855(r3, r6)     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto Laa
                int r1 = r9.f4528     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 + r11
                r9.f4528 = r1     // Catch: java.lang.Throwable -> L6a
                int r5 = r16.mo4950()     // Catch: java.lang.Throwable -> L6a
                com.google.common.cache.ˑ r10 = com.google.common.cache.EnumC1361.f4580     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r6
                r6 = r10
                r1.m5024(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r2 = r13
                r3 = r18
                r4 = r21
                r5 = r7
                r1.m4999(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L6a
                r9.m5026(r13)     // Catch: java.lang.Throwable -> L6a
                r17.unlock()
                r17.m5011()
                return r11
            Laa:
                r9.m5015(r13, r7)     // Catch: java.lang.Throwable -> L6a
                goto L6c
            Lae:
                r3 = r20
                goto Lb4
            Lb1:
                r15 = r18
                goto Lae
            Lb4:
                com.google.common.cache.ˏ r13 = r13.mo4963()     // Catch: java.lang.Throwable -> L6a
                goto L24
            Lba:
                r17.unlock()
                r17.m5011()
                goto Lc2
            Lc1:
                throw r0
            Lc2:
                goto Lc1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.ConcurrentMapC1300.C1337.m5033(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        V m5034(K k, int i, AbstractC1291<? super K, V> abstractC1291) throws ExecutionException {
            InterfaceC1360<K, V> interfaceC1360M5038;
            C2938.m7895(k);
            C2938.m7895(abstractC1291);
            try {
                try {
                    if (this.f4526 != 0 && (interfaceC1360M5038 = m5038(k, i)) != null) {
                        long jMo4905 = this.f4525.f4464.mo4905();
                        V vM5044 = m5044(interfaceC1360M5038, jMo4905);
                        if (vM5044 != null) {
                            m5021(interfaceC1360M5038, jMo4905);
                            this.f4538.mo4885(1);
                            return m4998(interfaceC1360M5038, k, i, vM5044, jMo4905, abstractC1291);
                        }
                        InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360M5038.mo4954();
                        if (interfaceC1352Mo4954.mo4945()) {
                            return m5003(interfaceC1360M5038, k, interfaceC1352Mo4954);
                        }
                    }
                    return m5037(k, i, abstractC1291);
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Error) {
                        throw new C1516((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new C1533(cause);
                    }
                    throw e;
                }
            } finally {
                m5005();
            }
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        V m5035(K k, int i, C1331<K, V> c1331, AbstractC1291<? super K, V> abstractC1291) throws ExecutionException {
            return m5036(k, i, c1331, c1331.m4991(k, abstractC1291));
        }

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        V m5036(K k, int i, C1331<K, V> c1331, InterfaceFutureC1527<V> interfaceFutureC1527) throws Throwable {
            V v;
            try {
                v = (V) C1534.m5403(interfaceFutureC1527);
                try {
                    if (v != null) {
                        this.f4538.mo4886(c1331.m4989());
                        m5000(k, i, c1331, v);
                        return v;
                    }
                    throw new AbstractC1291.C1295("CacheLoader returned null for key " + k + ".");
                } catch (Throwable th) {
                    th = th;
                    if (v == null) {
                        this.f4538.mo4883(c1331.m4989());
                        m5043(k, i, c1331);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v = null;
            }
        }

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        V m5037(K k, int i, AbstractC1291<? super K, V> abstractC1291) throws ExecutionException {
            C1331<K, V> c1331;
            InterfaceC1352<K, V> interfaceC1352;
            boolean z;
            V vM5035;
            lock();
            try {
                long jMo4905 = this.f4525.f4464.mo4905();
                m5009(jMo4905);
                int i2 = this.f4526 - 1;
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = i & (atomicReferenceArray.length() - 1);
                InterfaceC1360<K, V> interfaceC1360 = atomicReferenceArray.get(length);
                InterfaceC1360<K, V> interfaceC1360M4996 = interfaceC1360;
                while (true) {
                    c1331 = null;
                    if (interfaceC1360M4996 == null) {
                        interfaceC1352 = null;
                        break;
                    }
                    K key = interfaceC1360M4996.getKey();
                    if (interfaceC1360M4996.mo4967() == i && key != null && this.f4525.f4453.m7855(k, key)) {
                        InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360M4996.mo4954();
                        if (interfaceC1352Mo4954.mo4945()) {
                            z = false;
                            interfaceC1352 = interfaceC1352Mo4954;
                        } else {
                            V v = interfaceC1352Mo4954.get();
                            if (v == null) {
                                m5024(key, i, v, interfaceC1352Mo4954.mo4950(), EnumC1361.f4581);
                            } else {
                                if (!this.f4525.m4934(interfaceC1360M4996, jMo4905)) {
                                    m5015(interfaceC1360M4996, jMo4905);
                                    this.f4538.mo4885(1);
                                    unlock();
                                    m5011();
                                    return v;
                                }
                                m5024(key, i, v, interfaceC1352Mo4954.mo4950(), EnumC1361.f4582);
                            }
                            this.f4536.remove(interfaceC1360M4996);
                            this.f4537.remove(interfaceC1360M4996);
                            this.f4526 = i2;
                            interfaceC1352 = interfaceC1352Mo4954;
                        }
                    } else {
                        interfaceC1360M4996 = interfaceC1360M4996.mo4963();
                    }
                }
                z = true;
                if (z) {
                    c1331 = new C1331<>();
                    if (interfaceC1360M4996 == null) {
                        interfaceC1360M4996 = m4996(k, i, interfaceC1360);
                        interfaceC1360M4996.mo4960(c1331);
                        atomicReferenceArray.set(length, interfaceC1360M4996);
                    } else {
                        interfaceC1360M4996.mo4960(c1331);
                    }
                }
                unlock();
                m5011();
                if (!z) {
                    return m5003(interfaceC1360M4996, k, interfaceC1352);
                }
                try {
                    synchronized (interfaceC1360M4996) {
                        vM5035 = m5035(k, i, c1331, abstractC1291);
                    }
                    return vM5035;
                } finally {
                    this.f4538.mo4882(1);
                }
            } catch (Throwable th) {
                unlock();
                m5011();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5038(Object obj, int i) {
            for (InterfaceC1360<K, V> interfaceC1360M5040 = m5040(i); interfaceC1360M5040 != null; interfaceC1360M5040 = interfaceC1360M5040.mo4963()) {
                if (interfaceC1360M5040.mo4967() == i) {
                    K key = interfaceC1360M5040.getKey();
                    if (key == null) {
                        m5001();
                    } else if (this.f4525.f4453.m7855(obj, key)) {
                        return interfaceC1360M5040;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5039(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
            int i = this.f4526;
            InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC13602.mo4963();
            while (interfaceC1360 != interfaceC13602) {
                InterfaceC1360<K, V> interfaceC1360M5014 = m5014(interfaceC1360, interfaceC1360Mo4963);
                if (interfaceC1360M5014 != null) {
                    interfaceC1360Mo4963 = interfaceC1360M5014;
                } else {
                    m5041(interfaceC1360);
                    i--;
                }
                interfaceC1360 = interfaceC1360.mo4963();
            }
            this.f4526 = i;
            return interfaceC1360Mo4963;
        }

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5040(int i) {
            return this.f4530.get(i & (r0.length() - 1));
        }

        /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
        void m5041(InterfaceC1360<K, V> interfaceC1360) {
            m5024(interfaceC1360.getKey(), interfaceC1360.mo4967(), interfaceC1360.mo4954().get(), interfaceC1360.mo4954().mo4950(), EnumC1361.f4581);
            this.f4536.remove(interfaceC1360);
            this.f4537.remove(interfaceC1360);
        }

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5042(Object obj, int i, long j) {
            InterfaceC1360<K, V> interfaceC1360M5038 = m5038(obj, i);
            if (interfaceC1360M5038 == null) {
                return null;
            }
            if (!this.f4525.m4934(interfaceC1360M5038, j)) {
                return interfaceC1360M5038;
            }
            m5002(j);
            return null;
        }

        /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
        boolean m5043(K k, int i, C1331<K, V> c1331) {
            lock();
            try {
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1360<K, V> interfaceC1360 = atomicReferenceArray.get(length);
                InterfaceC1360<K, V> interfaceC1360Mo4963 = interfaceC1360;
                while (true) {
                    if (interfaceC1360Mo4963 == null) {
                        break;
                    }
                    K key = interfaceC1360Mo4963.getKey();
                    if (interfaceC1360Mo4963.mo4967() != i || key == null || !this.f4525.f4453.m7855(k, key)) {
                        interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963();
                    } else if (interfaceC1360Mo4963.mo4954() == c1331) {
                        if (c1331.mo4951()) {
                            interfaceC1360Mo4963.mo4960(c1331.m4990());
                        } else {
                            atomicReferenceArray.set(length, m5039(interfaceC1360, interfaceC1360Mo4963));
                        }
                        unlock();
                        m5011();
                        return true;
                    }
                }
                unlock();
                m5011();
                return false;
            } catch (Throwable th) {
                unlock();
                m5011();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        V m5044(InterfaceC1360<K, V> interfaceC1360, long j) {
            if (interfaceC1360.getKey() == null) {
                m5001();
                return null;
            }
            V v = interfaceC1360.mo4954().get();
            if (v == null) {
                m5001();
                return null;
            }
            if (!this.f4525.m4934(interfaceC1360, j)) {
                return v;
            }
            m5002(j);
            return null;
        }

        /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5045(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602, K k, int i, V v, InterfaceC1352<K, V> interfaceC1352, EnumC1361 enumC1361) {
            m5024(k, i, v, interfaceC1352.mo4950(), enumC1361);
            this.f4536.remove(interfaceC13602);
            this.f4537.remove(interfaceC13602);
            if (!interfaceC1352.mo4945()) {
                return m5039(interfaceC1360, interfaceC13602);
            }
            interfaceC1352.mo4947(null);
            return interfaceC1360;
        }

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        InterfaceC1360<K, V> m5046() {
            for (InterfaceC1360<K, V> interfaceC1360 : this.f4537) {
                if (interfaceC1360.mo4954().mo4950() > 0) {
                    return interfaceC1360;
                }
            }
            throw new AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        
            return null;
         */
        /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V m5047(K r18, int r19, V r20) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.ˉ<K, V> r1 = r9.f4525     // Catch: java.lang.Throwable -> L6d
                ʽﾞ.ﾞ r1 = r1.f4464     // Catch: java.lang.Throwable -> L6d
                long r7 = r1.mo4905()     // Catch: java.lang.Throwable -> L6d
                r9.m5009(r7)     // Catch: java.lang.Throwable -> L6d
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ˏ<K, V>> r10 = r9.f4530     // Catch: java.lang.Throwable -> L6d
                int r1 = r10.length()     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + (-1)
                r11 = r0 & r1
                java.lang.Object r1 = r10.get(r11)     // Catch: java.lang.Throwable -> L6d
                r2 = r1
                com.google.common.cache.ˏ r2 = (com.google.common.cache.InterfaceC1360) r2     // Catch: java.lang.Throwable -> L6d
                r12 = r2
            L24:
                r13 = 0
                if (r12 == 0) goto L6f
                java.lang.Object r4 = r12.getKey()     // Catch: java.lang.Throwable -> L6d
                int r1 = r12.mo4967()     // Catch: java.lang.Throwable -> L6d
                if (r1 != r0) goto La2
                if (r4 == 0) goto La2
                com.google.common.cache.ˉ<K, V> r1 = r9.f4525     // Catch: java.lang.Throwable -> L6d
                ʽﾞ.ʿ<java.lang.Object> r1 = r1.f4453     // Catch: java.lang.Throwable -> L6d
                r14 = r18
                boolean r1 = r1.m7855(r14, r4)     // Catch: java.lang.Throwable -> L6d
                if (r1 == 0) goto La4
                com.google.common.cache.ˉ$ﾞ r15 = r12.mo4954()     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r16 = r15.get()     // Catch: java.lang.Throwable -> L6d
                if (r16 != 0) goto L76
                boolean r1 = r15.mo4951()     // Catch: java.lang.Throwable -> L6d
                if (r1 == 0) goto L6f
                int r1 = r9.f4528     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + 1
                r9.f4528 = r1     // Catch: java.lang.Throwable -> L6d
                com.google.common.cache.ˑ r8 = com.google.common.cache.EnumC1361.f4581     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r3 = r12
                r5 = r19
                r6 = r16
                r7 = r15
                com.google.common.cache.ˏ r0 = r1.m5045(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6d
                int r1 = r9.f4526     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + (-1)
                r10.set(r11, r0)     // Catch: java.lang.Throwable -> L6d
                r9.f4526 = r1     // Catch: java.lang.Throwable -> L6d
                goto L6f
            L6d:
                r0 = move-exception
                goto Laa
            L6f:
                r17.unlock()
                r17.m5011()
                return r13
            L76:
                int r1 = r9.f4528     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + 1
                r9.f4528 = r1     // Catch: java.lang.Throwable -> L6d
                int r5 = r15.mo4950()     // Catch: java.lang.Throwable -> L6d
                com.google.common.cache.ˑ r6 = com.google.common.cache.EnumC1361.f4580     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r16
                r1.m5024(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r2 = r12
                r3 = r18
                r4 = r20
                r5 = r7
                r1.m4999(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L6d
                r9.m5026(r12)     // Catch: java.lang.Throwable -> L6d
                r17.unlock()
                r17.m5011()
                return r16
            La2:
                r14 = r18
            La4:
                com.google.common.cache.ˏ r12 = r12.mo4963()     // Catch: java.lang.Throwable -> L6d
                goto L24
            Laa:
                r17.unlock()
                r17.m5011()
                goto Lb2
            Lb1:
                throw r0
            Lb2:
                goto Lb1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.ConcurrentMapC1300.C1337.m5047(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        void m5048(AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray) {
            this.f4529 = (atomicReferenceArray.length() * 3) / 4;
            if (!this.f4525.m4923()) {
                int i = this.f4529;
                if (i == this.f4531) {
                    this.f4529 = i + 1;
                }
            }
            this.f4530 = atomicReferenceArray;
        }

        /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
        void m5049(long j) {
            if (tryLock()) {
                try {
                    m5020();
                    m5030(j);
                    this.f4535.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX WARN: Finally extract failed */
        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        C1331<K, V> m5050(K k, int i, boolean z) {
            lock();
            try {
                long jMo4905 = this.f4525.f4464.mo4905();
                m5009(jMo4905);
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = this.f4530;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1360<K, V> interfaceC1360 = (InterfaceC1360) atomicReferenceArray.get(length);
                for (InterfaceC1360 interfaceC1360Mo4963 = interfaceC1360; interfaceC1360Mo4963 != null; interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963()) {
                    Object key = interfaceC1360Mo4963.getKey();
                    if (interfaceC1360Mo4963.mo4967() == i && key != null && this.f4525.f4453.m7855(k, key)) {
                        InterfaceC1352<K, V> interfaceC1352Mo4954 = interfaceC1360Mo4963.mo4954();
                        if (!interfaceC1352Mo4954.mo4945() && (!z || jMo4905 - interfaceC1360Mo4963.mo4965() >= this.f4525.f4461)) {
                            this.f4528++;
                            C1331<K, V> c1331 = new C1331<>(interfaceC1352Mo4954);
                            interfaceC1360Mo4963.mo4960(c1331);
                            unlock();
                            m5011();
                            return c1331;
                        }
                        unlock();
                        m5011();
                        return null;
                    }
                }
                this.f4528++;
                C1331<K, V> c13312 = new C1331<>();
                InterfaceC1360<K, V> interfaceC1360M4996 = m4996(k, i, interfaceC1360);
                interfaceC1360M4996.mo4960(c13312);
                atomicReferenceArray.set(length, interfaceC1360M4996);
                unlock();
                m5011();
                return c13312;
            } catch (Throwable th) {
                unlock();
                m5011();
                throw th;
            }
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        InterfaceFutureC1527<V> m5051(K k, int i, C1331<K, V> c1331, AbstractC1291<? super K, V> abstractC1291) {
            InterfaceFutureC1527<V> interfaceFutureC1527M4991 = c1331.m4991(k, abstractC1291);
            interfaceFutureC1527M4991.mo5368(new RunnableC1338(k, i, c1331, interfaceFutureC1527M4991), C1529.m5400());
            return interfaceFutureC1527M4991;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᐧ, reason: contains not printable characters */
    static class C1339<K, V> extends SoftReference<V> implements InterfaceC1352<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4544;

        C1339(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            super(v, referenceQueue);
            this.f4544 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʻ */
        public boolean mo4945() {
            return false;
        }

        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return new C1339(referenceQueue, v, interfaceC1360);
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʽ */
        public void mo4947(V v) {
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1360<K, V> mo4948() {
            return this.f4544;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʿ */
        public V mo4949() {
            return get();
        }

        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return 1;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˈ */
        public boolean mo4951() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᐧᐧ, reason: contains not printable characters */
    static final class C1340<K, V> extends C1302<K, V> {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        volatile long f4545;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4546;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4547;

        C1340(ReferenceQueue<K> referenceQueue, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(referenceQueue, k, i, interfaceC1360);
            this.f4545 = Util.VLI_MAX;
            this.f4546 = ConcurrentMapC1300.m4915();
            this.f4547 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<K, V> mo4953() {
            return this.f4547;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            this.f4547 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
            this.f4545 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<K, V> mo4962() {
            return this.f4546;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            return this.f4545;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            this.f4546 = interfaceC1360;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᴵ, reason: contains not printable characters */
    static abstract class EnumC1341 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public static final EnumC1341 f4548;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public static final EnumC1341 f4549;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public static final EnumC1341 f4550;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC1341[] f4551;

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᴵ$ʻ, reason: contains not printable characters */
        enum C1342 extends EnumC1341 {
            C1342(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʻ */
            AbstractC2920<Object> mo5052() {
                return AbstractC2920.m7851();
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1352<K, V> mo5053(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, V v, int i) {
                return i == 1 ? new C1349(v) : new C1308(v, i);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᴵ$ʼ, reason: contains not printable characters */
        enum C1343 extends EnumC1341 {
            C1343(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʻ */
            AbstractC2920<Object> mo5052() {
                return AbstractC2920.m7852();
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1352<K, V> mo5053(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, V v, int i) {
                return i == 1 ? new C1339(c1337.f4533, v, interfaceC1360) : new C1312(c1337.f4533, v, interfaceC1360, i);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᴵ$ʽ, reason: contains not printable characters */
        enum C1344 extends EnumC1341 {
            C1344(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʻ */
            AbstractC2920<Object> mo5052() {
                return AbstractC2920.m7852();
            }

            @Override // com.google.common.cache.ConcurrentMapC1300.EnumC1341
            /* JADX INFO: renamed from: ʼ */
            <K, V> InterfaceC1352<K, V> mo5053(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, V v, int i) {
                return i == 1 ? new C1306(c1337.f4533, v, interfaceC1360) : new C1336(c1337.f4533, v, interfaceC1360, i);
            }
        }

        static {
            C1342 c1342 = new C1342("STRONG", 0);
            f4548 = c1342;
            C1343 c1343 = new C1343("SOFT", 1);
            f4549 = c1343;
            C1344 c1344 = new C1344("WEAK", 2);
            f4550 = c1344;
            f4551 = new EnumC1341[]{c1342, c1343, c1344};
        }

        private EnumC1341(String str, int i) {
        }

        public static EnumC1341 valueOf(String str) {
            return (EnumC1341) Enum.valueOf(EnumC1341.class, str);
        }

        public static EnumC1341[] values() {
            return (EnumC1341[]) f4551.clone();
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        abstract AbstractC2920<Object> mo5052();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        abstract <K, V> InterfaceC1352<K, V> mo5053(C1337<K, V> c1337, InterfaceC1360<K, V> interfaceC1360, V v, int i);

        /* synthetic */ EnumC1341(String str, int i, C1301 c1301) {
            this(str, i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᴵᴵ, reason: contains not printable characters */
    static final class C1345<K, V> extends C1302<K, V> {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        volatile long f4552;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4553;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4554;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        volatile long f4555;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4556;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4557;

        C1345(ReferenceQueue<K> referenceQueue, K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(referenceQueue, k, i, interfaceC1360);
            this.f4552 = Util.VLI_MAX;
            this.f4553 = ConcurrentMapC1300.m4915();
            this.f4554 = ConcurrentMapC1300.m4915();
            this.f4555 = Util.VLI_MAX;
            this.f4556 = ConcurrentMapC1300.m4915();
            this.f4557 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
            this.f4555 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<K, V> mo4953() {
            return this.f4554;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            this.f4556 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            this.f4557 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            this.f4554 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
            this.f4552 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<K, V> mo4959() {
            return this.f4557;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<K, V> mo4961() {
            return this.f4556;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<K, V> mo4962() {
            return this.f4553;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            return this.f4552;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            return this.f4555;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.C1302, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            this.f4553 = interfaceC1360;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᵎ, reason: contains not printable characters */
    static final class C1346<K, V> extends C1348<K, V> {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        volatile long f4558;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4559;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4560;

        C1346(K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(k, i, interfaceC1360);
            this.f4558 = Util.VLI_MAX;
            this.f4559 = ConcurrentMapC1300.m4915();
            this.f4560 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<K, V> mo4953() {
            return this.f4560;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            this.f4560 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
            this.f4558 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<K, V> mo4962() {
            return this.f4559;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            return this.f4558;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            this.f4559 = interfaceC1360;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᵔ, reason: contains not printable characters */
    static final class C1347<K, V> extends C1348<K, V> {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        volatile long f4561;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4562;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4563;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        volatile long f4564;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4565;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4566;

        C1347(K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(k, i, interfaceC1360);
            this.f4561 = Util.VLI_MAX;
            this.f4562 = ConcurrentMapC1300.m4915();
            this.f4563 = ConcurrentMapC1300.m4915();
            this.f4564 = Util.VLI_MAX;
            this.f4565 = ConcurrentMapC1300.m4915();
            this.f4566 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
            this.f4564 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1360<K, V> mo4953() {
            return this.f4563;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            this.f4565 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            this.f4566 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˈ */
        public void mo4957(InterfaceC1360<K, V> interfaceC1360) {
            this.f4563 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˊ */
        public void mo4958(long j) {
            this.f4561 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<K, V> mo4959() {
            return this.f4566;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<K, V> mo4961() {
            return this.f4565;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˑ */
        public InterfaceC1360<K, V> mo4962() {
            return this.f4562;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ـ */
        public long mo4964() {
            return this.f4561;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            return this.f4564;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᐧ */
        public void mo4966(InterfaceC1360<K, V> interfaceC1360) {
            this.f4562 = interfaceC1360;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ᵢ, reason: contains not printable characters */
    static class C1348<K, V> extends AbstractC1307<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final K f4567;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f4568;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final InterfaceC1360<K, V> f4569;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        volatile InterfaceC1352<K, V> f4570 = ConcurrentMapC1300.m4910();

        C1348(K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            this.f4567 = k;
            this.f4568 = i;
            this.f4569 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        public K getKey() {
            return this.f4567;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1352<K, V> mo4954() {
            return this.f4570;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˎ */
        public void mo4960(InterfaceC1352<K, V> interfaceC1352) {
            this.f4570 = interfaceC1352;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: י */
        public InterfaceC1360<K, V> mo4963() {
            return this.f4569;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ᴵ */
        public int mo4967() {
            return this.f4568;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ⁱ, reason: contains not printable characters */
    static class C1349<K, V> implements InterfaceC1352<K, V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final V f4571;

        C1349(V v) {
            this.f4571 = v;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        public V get() {
            return this.f4571;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʻ */
        public boolean mo4945() {
            return false;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʼ */
        public InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360) {
            return this;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʽ */
        public void mo4947(V v) {
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʾ */
        public InterfaceC1360<K, V> mo4948() {
            return null;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ʿ */
        public V mo4949() {
            return get();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˆ */
        public int mo4950() {
            return 1;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.InterfaceC1352
        /* JADX INFO: renamed from: ˈ */
        public boolean mo4951() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ﹳ, reason: contains not printable characters */
    static final class C1350<K, V> extends C1348<K, V> {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        volatile long f4572;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4573;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        InterfaceC1360<K, V> f4574;

        C1350(K k, int i, InterfaceC1360<K, V> interfaceC1360) {
            super(k, i, interfaceC1360);
            this.f4572 = Util.VLI_MAX;
            this.f4573 = ConcurrentMapC1300.m4915();
            this.f4574 = ConcurrentMapC1300.m4915();
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʻ */
        public void mo4952(long j) {
            this.f4572 = j;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ʿ */
        public void mo4955(InterfaceC1360<K, V> interfaceC1360) {
            this.f4573 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˆ */
        public void mo4956(InterfaceC1360<K, V> interfaceC1360) {
            this.f4574 = interfaceC1360;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˋ */
        public InterfaceC1360<K, V> mo4959() {
            return this.f4574;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ˏ */
        public InterfaceC1360<K, V> mo4961() {
            return this.f4573;
        }

        @Override // com.google.common.cache.ConcurrentMapC1300.AbstractC1307, com.google.common.cache.InterfaceC1360
        /* JADX INFO: renamed from: ٴ */
        public long mo4965() {
            return this.f4572;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ﹶ, reason: contains not printable characters */
    final class C1351 extends ConcurrentMapC1300<K, V>.AbstractC1328<V> {
        C1351() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return m4985().getValue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ﾞ, reason: contains not printable characters */
    interface InterfaceC1352<K, V> {
        V get();

        /* JADX INFO: renamed from: ʻ */
        boolean mo4945();

        /* JADX INFO: renamed from: ʼ */
        InterfaceC1352<K, V> mo4946(ReferenceQueue<V> referenceQueue, V v, InterfaceC1360<K, V> interfaceC1360);

        /* JADX INFO: renamed from: ʽ */
        void mo4947(V v);

        /* JADX INFO: renamed from: ʾ */
        InterfaceC1360<K, V> mo4948();

        /* JADX INFO: renamed from: ʿ */
        V mo4949() throws ExecutionException;

        /* JADX INFO: renamed from: ˆ */
        int mo4950();

        /* JADX INFO: renamed from: ˈ */
        boolean mo4951();
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˉ$ﾞﾞ, reason: contains not printable characters */
    final class C1353 extends AbstractCollection<V> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final ConcurrentMap<?, ?> f4576;

        C1353(ConcurrentMap<?, ?> concurrentMap) {
            this.f4576 = concurrentMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f4576.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f4576.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f4576.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new C1351();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f4576.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return ConcurrentMapC1300.m4912(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) ConcurrentMapC1300.m4912(this).toArray(eArr);
        }
    }

    ConcurrentMapC1300(C1285<? super K, ? super V> c1285, AbstractC1291<? super K, V> abstractC1291) {
        this.f4452 = Math.min(c1285.m4890(), 65536);
        EnumC1341 enumC1341M4895 = c1285.m4895();
        this.f4455 = enumC1341M4895;
        this.f4456 = c1285.m4902();
        this.f4453 = c1285.m4894();
        this.f4454 = c1285.m4901();
        long jM4896 = c1285.m4896();
        this.f4457 = jM4896;
        this.f4458 = (InterfaceC1372<K, V>) c1285.m4903();
        this.f4459 = c1285.m4891();
        this.f4460 = c1285.m4892();
        this.f4461 = c1285.m4897();
        C1285.EnumC1289 enumC1289 = (InterfaceC1367<K, V>) c1285.m4898();
        this.f4463 = enumC1289;
        this.f4462 = enumC1289 == C1285.EnumC1289.INSTANCE ? m4914() : new ConcurrentLinkedQueue<>();
        this.f4464 = c1285.m4900(m4943());
        this.f4465 = EnumC1313.m4973(enumC1341M4895, m4922(), m4927());
        this.f4466 = c1285.m4899().get();
        this.f4467 = abstractC1291;
        int iMin = Math.min(c1285.m4893(), 1073741824);
        if (m4926() && !m4923()) {
            iMin = (int) Math.min(iMin, jM4896);
        }
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.f4452 && (!m4926() || i3 * 20 <= this.f4457)) {
            i4++;
            i3 <<= 1;
        }
        this.f4450 = 32 - i4;
        this.f4449 = i3 - 1;
        this.f4451 = m4937(i3);
        int i5 = iMin / i3;
        while (i2 < (i5 * i3 < iMin ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        if (m4926()) {
            long j = this.f4457;
            long j2 = i3;
            long j3 = (j / j2) + 1;
            long j4 = j % j2;
            while (true) {
                C1337<K, V>[] c1337Arr = this.f4451;
                if (i >= c1337Arr.length) {
                    return;
                }
                if (i == j4) {
                    j3--;
                }
                c1337Arr[i] = m4921(i2, j3, c1285.m4899().get());
                i++;
            }
        } else {
            while (true) {
                C1337<K, V>[] c1337Arr2 = this.f4451;
                if (i >= c1337Arr2.length) {
                    return;
                }
                c1337Arr2[i] = m4921(i2, -1L, c1285.m4899().get());
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    static <K, V> InterfaceC1352<K, V> m4910() {
        return (InterfaceC1352<K, V>) f4447;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static <K, V> void m4911(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
        interfaceC1360.mo4966(interfaceC13602);
        interfaceC13602.mo4957(interfaceC1360);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static <E> ArrayList<E> m4912(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        C1452.m5222(arrayList, collection.iterator());
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static <K, V> void m4913(InterfaceC1360<K, V> interfaceC1360, InterfaceC1360<K, V> interfaceC13602) {
        interfaceC1360.mo4955(interfaceC13602);
        interfaceC13602.mo4956(interfaceC1360);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static <E> Queue<E> m4914() {
        return (Queue<E>) f4448;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    static <K, V> InterfaceC1360<K, V> m4915() {
        return EnumC1335.INSTANCE;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    static int m4916(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    static <K, V> void m4917(InterfaceC1360<K, V> interfaceC1360) {
        InterfaceC1360<K, V> interfaceC1360M4915 = m4915();
        interfaceC1360.mo4966(interfaceC1360M4915);
        interfaceC1360.mo4957(interfaceC1360M4915);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    static <K, V> void m4918(InterfaceC1360<K, V> interfaceC1360) {
        InterfaceC1360<K, V> interfaceC1360M4915 = m4915();
        interfaceC1360.mo4955(interfaceC1360M4915);
        interfaceC1360.mo4956(interfaceC1360M4915);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (C1337<K, V> c1337 : this.f4451) {
            c1337.m5004();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM4933 = m4933(obj);
        return m4919(iM4933).m5012(obj, iM4933);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        long jMo4905 = this.f4464.mo4905();
        C1337<K, V>[] c1337Arr = this.f4451;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = c1337Arr.length;
            long j2 = 0;
            int i2 = 0;
            while (i2 < length) {
                C1337<K, V> c1337 = c1337Arr[i2];
                int i3 = c1337.f4526;
                AtomicReferenceArray<InterfaceC1360<K, V>> atomicReferenceArray = c1337.f4530;
                for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                    InterfaceC1360<K, V> interfaceC1360Mo4963 = atomicReferenceArray.get(i4);
                    while (interfaceC1360Mo4963 != null) {
                        C1337<K, V>[] c1337Arr2 = c1337Arr;
                        V vM5044 = c1337.m5044(interfaceC1360Mo4963, jMo4905);
                        long j3 = jMo4905;
                        if (vM5044 != null && this.f4454.m7855(obj, vM5044)) {
                            return true;
                        }
                        interfaceC1360Mo4963 = interfaceC1360Mo4963.mo4963();
                        c1337Arr = c1337Arr2;
                        jMo4905 = j3;
                    }
                }
                j2 += (long) c1337.f4528;
                i2++;
                jMo4905 = jMo4905;
            }
            long j4 = jMo4905;
            C1337<K, V>[] c1337Arr3 = c1337Arr;
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
            c1337Arr = c1337Arr3;
            jMo4905 = j4;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f4470;
        if (set != null) {
            return set;
        }
        C1326 c1326 = new C1326(this);
        this.f4470 = c1326;
        return c1326;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM4933 = m4933(obj);
        return m4919(iM4933).m5032(obj, iM4933);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        C1337<K, V>[] c1337Arr = this.f4451;
        long j = 0;
        for (int i = 0; i < c1337Arr.length; i++) {
            if (c1337Arr[i].f4526 != 0) {
                return false;
            }
            j += (long) c1337Arr[i].f4528;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < c1337Arr.length; i2++) {
            if (c1337Arr[i2].f4526 != 0) {
                return false;
            }
            j -= (long) c1337Arr[i2].f4528;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f4468;
        if (set != null) {
            return set;
        }
        C1330 c1330 = new C1330(this);
        this.f4468 = c1330;
        return c1330;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        C2938.m7895(k);
        C2938.m7895(v);
        int iM4933 = m4933(k);
        return m4919(iM4933).m5031(k, iM4933, v, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v) {
        C2938.m7895(k);
        C2938.m7895(v);
        int iM4933 = m4933(k);
        return m4919(iM4933).m5031(k, iM4933, v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM4933 = m4933(obj);
        return m4919(iM4933).m5023(obj, iM4933);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v, V v2) {
        C2938.m7895(k);
        C2938.m7895(v2);
        if (v == null) {
            return false;
        }
        int iM4933 = m4933(k);
        return m4919(iM4933).m5033(k, iM4933, v, v2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return C3000.m8002(m4936());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f4469;
        if (collection != null) {
            return collection;
        }
        C1353 c1353 = new C1353(this);
        this.f4469 = c1353;
        return c1353;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    C1337<K, V> m4919(int i) {
        return this.f4451[(i >>> this.f4450) & this.f4449];
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    boolean m4920() {
        return m4928() || m4926();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    C1337<K, V> m4921(int i, long j, InterfaceC1283 interfaceC1283) {
        return new C1337<>(this, i, j, interfaceC1283);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    boolean m4922() {
        return m4920() || m4942();
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean m4923() {
        return this.f4458 != C1285.EnumC1290.INSTANCE;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    boolean m4924() {
        return this.f4456 != EnumC1341.f4548;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    boolean m4925() {
        return m4929();
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean m4926() {
        return this.f4457 >= 0;
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    boolean m4927() {
        return m4925() || m4944();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean m4928() {
        return this.f4459 > 0;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean m4929() {
        return this.f4460 > 0;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    V m4930(K k, AbstractC1291<? super K, V> abstractC1291) throws ExecutionException {
        int iM4933 = m4933(C2938.m7895(k));
        return m4919(iM4933).m5034(k, iM4933, abstractC1291);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    V m4931(InterfaceC1360<K, V> interfaceC1360, long j) {
        V v;
        if (interfaceC1360.getKey() == null || (v = interfaceC1360.mo4954().get()) == null || m4934(interfaceC1360, j)) {
            return null;
        }
        return v;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    V m4932(K k) throws ExecutionException {
        return m4930(k, this.f4467);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int m4933(Object obj) {
        return m4916(this.f4453.m7856(obj));
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    boolean m4934(InterfaceC1360<K, V> interfaceC1360, long j) {
        C2938.m7895(interfaceC1360);
        if (!m4928() || j - interfaceC1360.mo4964() < this.f4459) {
            return m4929() && j - interfaceC1360.mo4965() >= this.f4460;
        }
        return true;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    boolean m4935() {
        return this.f4455 != EnumC1341.f4548;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    long m4936() {
        long jMax = 0;
        for (C1337<K, V> c1337 : this.f4451) {
            jMax += (long) Math.max(0, c1337.f4526);
        }
        return jMax;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    final C1337<K, V>[] m4937(int i) {
        return new C1337[i];
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean m4938() {
        return this.f4461 > 0;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m4939() {
        while (true) {
            C1368<K, V> c1368Poll = this.f4462.poll();
            if (c1368Poll == null) {
                return;
            }
            try {
                this.f4463.mo4906(c1368Poll);
            } catch (Throwable th) {
                f4446.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m4940(InterfaceC1360<K, V> interfaceC1360) {
        int iMo4967 = interfaceC1360.mo4967();
        m4919(iMo4967).m5013(interfaceC1360, iMo4967);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    void m4941(InterfaceC1352<K, V> interfaceC1352) {
        InterfaceC1360<K, V> interfaceC1360Mo4948 = interfaceC1352.mo4948();
        int iMo4967 = interfaceC1360Mo4948.mo4967();
        m4919(iMo4967).m5017(interfaceC1360Mo4948.getKey(), iMo4967, interfaceC1352);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean m4942() {
        return m4928();
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    boolean m4943() {
        return m4944() || m4942();
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    boolean m4944() {
        return m4929() || m4938();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM4933 = m4933(obj);
        return m4919(iM4933).m5027(obj, iM4933, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v) {
        C2938.m7895(k);
        C2938.m7895(v);
        int iM4933 = m4933(k);
        return m4919(iM4933).m5047(k, iM4933, v);
    }
}
