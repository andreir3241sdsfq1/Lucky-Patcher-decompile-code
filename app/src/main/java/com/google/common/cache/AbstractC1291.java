package com.google.common.cache;

import com.google.common.util.concurrent.C1521;
import com.google.common.util.concurrent.C1528;
import com.google.common.util.concurrent.InterfaceFutureC1527;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p077.C2938;
import p077.InterfaceC2924;
import p077.InterfaceC2957;

/* JADX INFO: renamed from: com.google.common.cache.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1291<K, V> {

    /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʻ, reason: contains not printable characters */
    static class C1292 extends AbstractC1291<K, V> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Executor f4434;

        /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʻ$ʻ, reason: contains not printable characters */
        class CallableC1293 implements Callable<V> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Object f4435;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ Object f4436;

            CallableC1293(Object obj, Object obj2) {
                this.f4435 = obj;
                this.f4436 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public V call() throws Exception {
                return AbstractC1291.this.reload(this.f4435, this.f4436).get();
            }
        }

        C1292(Executor executor) {
            this.f4434 = executor;
        }

        @Override // com.google.common.cache.AbstractC1291
        public V load(K k) throws Exception {
            return (V) AbstractC1291.this.load(k);
        }

        @Override // com.google.common.cache.AbstractC1291
        public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
            return AbstractC1291.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.AbstractC1291
        public InterfaceFutureC1527<V> reload(K k, V v) throws Exception {
            C1528 c1528M5399 = C1528.m5399(new CallableC1293(k, v));
            this.f4434.execute(c1528M5399);
            return c1528M5399;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʼ, reason: contains not printable characters */
    private static final class C1294<K, V> extends AbstractC1291<K, V> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final InterfaceC2924<K, V> f4438;

        public C1294(InterfaceC2924<K, V> interfaceC2924) {
            this.f4438 = (InterfaceC2924) C2938.m7895(interfaceC2924);
        }

        @Override // com.google.common.cache.AbstractC1291
        public V load(K k) {
            return this.f4438.apply((K) C2938.m7895(k));
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʽ, reason: contains not printable characters */
    public static final class C1295 extends RuntimeException {
        public C1295(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʾ, reason: contains not printable characters */
    private static final class C1296<V> extends AbstractC1291<Object, V> implements Serializable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final InterfaceC2957<V> f4439;

        public C1296(InterfaceC2957<V> interfaceC2957) {
            this.f4439 = (InterfaceC2957) C2938.m7895(interfaceC2957);
        }

        @Override // com.google.common.cache.AbstractC1291
        public V load(Object obj) {
            C2938.m7895(obj);
            return this.f4439.get();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ʿ$ʿ, reason: contains not printable characters */
    public static final class C1297 extends UnsupportedOperationException {
        C1297() {
        }
    }

    protected AbstractC1291() {
    }

    public static <K, V> AbstractC1291<K, V> asyncReloading(AbstractC1291<K, V> abstractC1291, Executor executor) {
        C2938.m7895(abstractC1291);
        C2938.m7895(executor);
        return abstractC1291.new C1292(executor);
    }

    public static <K, V> AbstractC1291<K, V> from(InterfaceC2924<K, V> interfaceC2924) {
        return new C1294(interfaceC2924);
    }

    public abstract V load(K k) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
        throw new C1297();
    }

    public InterfaceFutureC1527<V> reload(K k, V v) throws Exception {
        C2938.m7895(k);
        C2938.m7895(v);
        return C1521.m5397(load(k));
    }

    public static <V> AbstractC1291<Object, V> from(InterfaceC2957<V> interfaceC2957) {
        return new C1296(interfaceC2957);
    }
}
