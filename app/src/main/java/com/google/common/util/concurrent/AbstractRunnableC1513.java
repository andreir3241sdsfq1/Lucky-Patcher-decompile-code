package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC1519;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p077.C2938;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractRunnableC1513<I, O, F, T> extends AbstractC1519.AbstractC1520<O> implements Runnable {

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    InterfaceFutureC1527<? extends I> f4787;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    F f4788;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʾ$ʻ, reason: contains not printable characters */
    private static final class C1514<I, O> extends AbstractRunnableC1513<I, O, InterfaceC2924<? super I, ? extends O>, O> {
        C1514(InterfaceFutureC1527<? extends I> interfaceFutureC1527, InterfaceC2924<? super I, ? extends O> interfaceC2924) {
            super(interfaceFutureC1527, interfaceC2924);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractRunnableC1513
        /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public O mo5389(InterfaceC2924<? super I, ? extends O> interfaceC2924, I i) {
            return interfaceC2924.apply(i);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC1513
        /* JADX INFO: renamed from: ــ */
        void mo5390(O o) {
            mo5373(o);
        }
    }

    AbstractRunnableC1513(InterfaceFutureC1527<? extends I> interfaceFutureC1527, F f) {
        this.f4787 = (InterfaceFutureC1527) C2938.m7895(interfaceFutureC1527);
        this.f4788 = (F) C2938.m7895(f);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    static <I, O> InterfaceFutureC1527<O> m5388(InterfaceFutureC1527<I> interfaceFutureC1527, InterfaceC2924<? super I, ? extends O> interfaceC2924, Executor executor) {
        C2938.m7895(interfaceC2924);
        C1514 c1514 = new C1514(interfaceFutureC1527, interfaceC2924);
        interfaceFutureC1527.mo5368(c1514, C1529.m5401(executor, c1514));
        return c1514;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC1527<? extends I> interfaceFutureC1527 = this.f4787;
        F f = this.f4788;
        if ((isCancelled() | (interfaceFutureC1527 == null)) || (f == null)) {
            return;
        }
        this.f4787 = null;
        if (interfaceFutureC1527.isCancelled()) {
            m5369(interfaceFutureC1527);
            return;
        }
        try {
            try {
                Object objMo5389 = mo5389(f, C1521.m5395(interfaceFutureC1527));
                this.f4788 = null;
                mo5390(objMo5389);
            } catch (Throwable th) {
                try {
                    mo5374(th);
                } finally {
                    this.f4788 = null;
                }
            }
        } catch (Error e) {
            mo5374(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e2) {
            mo5374(e2);
        } catch (ExecutionException e3) {
            mo5374(e3.getCause());
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    abstract T mo5389(F f, I i) throws Exception;

    @Override // com.google.common.util.concurrent.AbstractC1496
    /* JADX INFO: renamed from: י */
    protected final void mo5372() {
        m5376(this.f4787);
        this.f4787 = null;
        this.f4788 = null;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    abstract void mo5390(T t);

    @Override // com.google.common.util.concurrent.AbstractC1496
    /* JADX INFO: renamed from: ﹶ */
    protected String mo5377() {
        String str;
        InterfaceFutureC1527<? extends I> interfaceFutureC1527 = this.f4787;
        F f = this.f4788;
        String strMo5377 = super.mo5377();
        if (interfaceFutureC1527 != null) {
            str = "inputFuture=[" + interfaceFutureC1527 + "], ";
        } else {
            str = "";
        }
        if (f != null) {
            return str + "function=[" + f + "]";
        }
        if (strMo5377 == null) {
            return null;
        }
        return str + strMo5377;
    }
}
