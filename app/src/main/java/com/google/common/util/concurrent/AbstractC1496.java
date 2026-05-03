package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p077.C2938;
import p077.C2962;
import p084.AbstractC3003;
import p084.C3004;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1496<V> extends AbstractC3003 implements InterfaceFutureC1527<V> {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final boolean f4754 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Logger f4755 = Logger.getLogger(AbstractC1496.class.getName());

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private static final AbstractC1498 f4756;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final Object f4757;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private volatile Object f4758;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private volatile C1502 f4759;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private volatile C1510 f4760;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ʼ, reason: contains not printable characters */
    private static abstract class AbstractC1498 {
        private AbstractC1498() {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        abstract boolean mo5378(AbstractC1496<?> abstractC1496, C1502 c1502, C1502 c15022);

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        abstract boolean mo5379(AbstractC1496<?> abstractC1496, Object obj, Object obj2);

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        abstract boolean mo5380(AbstractC1496<?> abstractC1496, C1510 c1510, C1510 c15102);

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        abstract void mo5381(C1510 c1510, C1510 c15102);

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        abstract void mo5382(C1510 c1510, Thread thread);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ʽ, reason: contains not printable characters */
    private static final class C1499 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static final C1499 f4761;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        static final C1499 f4762;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final boolean f4763;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Throwable f4764;

        static {
            if (AbstractC1496.f4754) {
                f4762 = null;
                f4761 = null;
            } else {
                f4762 = new C1499(false, null);
                f4761 = new C1499(true, null);
            }
        }

        C1499(boolean z, Throwable th) {
            this.f4763 = z;
            this.f4764 = th;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ʾ, reason: contains not printable characters */
    private static final class C1500 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final C1500 f4765 = new C1500(new C1501("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Throwable f4766;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ʾ$ʻ, reason: contains not printable characters */
        static class C1501 extends Throwable {
            C1501(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        C1500(Throwable th) {
            this.f4766 = (Throwable) C2938.m7895(th);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ʿ, reason: contains not printable characters */
    private static final class C1502 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        static final C1502 f4767 = new C1502(null, null);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Runnable f4768;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Executor f4769;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C1502 f4770;

        C1502(Runnable runnable, Executor executor) {
            this.f4768 = runnable;
            this.f4769 = executor;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˆ, reason: contains not printable characters */
    private static final class C1503 extends AbstractC1498 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final AtomicReferenceFieldUpdater<C1510, Thread> f4771;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final AtomicReferenceFieldUpdater<C1510, C1510> f4772;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final AtomicReferenceFieldUpdater<AbstractC1496, C1510> f4773;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final AtomicReferenceFieldUpdater<AbstractC1496, C1502> f4774;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final AtomicReferenceFieldUpdater<AbstractC1496, Object> f4775;

        C1503(AtomicReferenceFieldUpdater<C1510, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<C1510, C1510> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC1496, C1510> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC1496, C1502> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC1496, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f4771 = atomicReferenceFieldUpdater;
            this.f4772 = atomicReferenceFieldUpdater2;
            this.f4773 = atomicReferenceFieldUpdater3;
            this.f4774 = atomicReferenceFieldUpdater4;
            this.f4775 = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʻ */
        boolean mo5378(AbstractC1496<?> abstractC1496, C1502 c1502, C1502 c15022) {
            return C1511.m5386(this.f4774, abstractC1496, c1502, c15022);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʼ */
        boolean mo5379(AbstractC1496<?> abstractC1496, Object obj, Object obj2) {
            return C1511.m5386(this.f4775, abstractC1496, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʽ */
        boolean mo5380(AbstractC1496<?> abstractC1496, C1510 c1510, C1510 c15102) {
            return C1511.m5386(this.f4773, abstractC1496, c1510, c15102);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʾ */
        void mo5381(C1510 c1510, C1510 c15102) {
            this.f4772.lazySet(c1510, c15102);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʿ */
        void mo5382(C1510 c1510, Thread thread) {
            this.f4771.lazySet(c1510, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˈ, reason: contains not printable characters */
    private static final class RunnableC1504<V> implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final AbstractC1496<V> f4776;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final InterfaceFutureC1527<? extends V> f4777;

        RunnableC1504(AbstractC1496<V> abstractC1496, InterfaceFutureC1527<? extends V> interfaceFutureC1527) {
            this.f4776 = abstractC1496;
            this.f4777 = interfaceFutureC1527;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC1496) this.f4776).f4758 != this) {
                return;
            }
            if (AbstractC1496.f4756.mo5379(this.f4776, this, AbstractC1496.m5364(this.f4777))) {
                AbstractC1496.m5361(this.f4776);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˉ, reason: contains not printable characters */
    private static final class C1505 extends AbstractC1498 {
        private C1505() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʻ */
        boolean mo5378(AbstractC1496<?> abstractC1496, C1502 c1502, C1502 c15022) {
            synchronized (abstractC1496) {
                try {
                    if (((AbstractC1496) abstractC1496).f4759 != c1502) {
                        return false;
                    }
                    ((AbstractC1496) abstractC1496).f4759 = c15022;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʼ */
        boolean mo5379(AbstractC1496<?> abstractC1496, Object obj, Object obj2) {
            synchronized (abstractC1496) {
                try {
                    if (((AbstractC1496) abstractC1496).f4758 != obj) {
                        return false;
                    }
                    ((AbstractC1496) abstractC1496).f4758 = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʽ */
        boolean mo5380(AbstractC1496<?> abstractC1496, C1510 c1510, C1510 c15102) {
            synchronized (abstractC1496) {
                try {
                    if (((AbstractC1496) abstractC1496).f4760 != c1510) {
                        return false;
                    }
                    ((AbstractC1496) abstractC1496).f4760 = c15102;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʾ */
        void mo5381(C1510 c1510, C1510 c15102) {
            c1510.f4786 = c15102;
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʿ */
        void mo5382(C1510 c1510, Thread thread) {
            c1510.f4785 = thread;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˊ, reason: contains not printable characters */
    interface InterfaceC1506<V> extends InterfaceFutureC1527<V> {
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˋ, reason: contains not printable characters */
    static abstract class AbstractC1507<V> extends AbstractC1496<V> implements InterfaceC1506<V> {
        AbstractC1507() {
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, com.google.common.util.concurrent.InterfaceFutureC1527
        /* JADX INFO: renamed from: ʻ */
        public final void mo5368(Runnable runnable, Executor executor) {
            super.mo5368(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˎ, reason: contains not printable characters */
    private static final class C1508 extends AbstractC1498 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final Unsafe f4778;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        static final long f4779;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static final long f4780;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        static final long f4781;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        static final long f4782;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        static final long f4783;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˎ$ʻ, reason: contains not printable characters */
        static class C1509 implements PrivilegedExceptionAction<Unsafe> {
            C1509() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new C1509());
                }
                try {
                    f4780 = unsafe.objectFieldOffset(AbstractC1496.class.getDeclaredField("ʽ"));
                    f4779 = unsafe.objectFieldOffset(AbstractC1496.class.getDeclaredField("ʼ"));
                    f4781 = unsafe.objectFieldOffset(AbstractC1496.class.getDeclaredField("ʻ"));
                    f4782 = unsafe.objectFieldOffset(C1510.class.getDeclaredField("ʻ"));
                    f4783 = unsafe.objectFieldOffset(C1510.class.getDeclaredField("ʼ"));
                    f4778 = unsafe;
                } catch (Exception e) {
                    C2962.m7937(e);
                    throw new RuntimeException(e);
                }
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        }

        private C1508() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʻ */
        boolean mo5378(AbstractC1496<?> abstractC1496, C1502 c1502, C1502 c15022) {
            return C1512.m5387(f4778, abstractC1496, f4779, c1502, c15022);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʼ */
        boolean mo5379(AbstractC1496<?> abstractC1496, Object obj, Object obj2) {
            return C1512.m5387(f4778, abstractC1496, f4781, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʽ */
        boolean mo5380(AbstractC1496<?> abstractC1496, C1510 c1510, C1510 c15102) {
            return C1512.m5387(f4778, abstractC1496, f4780, c1510, c15102);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʾ */
        void mo5381(C1510 c1510, C1510 c15102) {
            f4778.putObject(c1510, f4783, c15102);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496.AbstractC1498
        /* JADX INFO: renamed from: ʿ */
        void mo5382(C1510 c1510, Thread thread) {
            f4778.putObject(c1510, f4782, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ʻ$ˏ, reason: contains not printable characters */
    private static final class C1510 {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        static final C1510 f4784 = new C1510(false);

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        volatile Thread f4785;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        volatile C1510 f4786;

        C1510(boolean z) {
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m5384(C1510 c1510) {
            AbstractC1496.f4756.mo5381(this, c1510);
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        void m5385() {
            Thread thread = this.f4785;
            if (thread != null) {
                this.f4785 = null;
                LockSupport.unpark(thread);
            }
        }

        C1510() {
            AbstractC1496.f4756.mo5382(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.common.util.concurrent.ʻ$ʻ] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    static {
        AbstractC1498 c1505;
        ?? r4 = 0;
        r4 = 0;
        try {
            c1505 = new C1508();
            th = null;
        } catch (Throwable th) {
            th = th;
            try {
                c1505 = new C1503(AtomicReferenceFieldUpdater.newUpdater(C1510.class, Thread.class, "ʻ"), AtomicReferenceFieldUpdater.newUpdater(C1510.class, C1510.class, "ʼ"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1496.class, C1510.class, "ʽ"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1496.class, C1502.class, "ʼ"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1496.class, Object.class, "ʻ"));
            } catch (Throwable th2) {
                c1505 = new C1505();
                r4 = th2;
            }
        }
        f4756 = c1505;
        if (r4 != 0) {
            ?? r0 = f4755;
            Level level = Level.SEVERE;
            r0.log(level, "UnsafeAtomicHelper is broken!", th);
            r0.log(level, "SafeAtomicHelper is broken!", r4);
        }
        f4757 = new Object();
    }

    protected AbstractC1496() {
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private String m5348(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m5358(StringBuilder sb) {
        try {
            Object objM5365 = m5365(this);
            sb.append("SUCCESS, result=[");
            sb.append(m5348(objM5365));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private static CancellationException m5359(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private C1502 m5360(C1502 c1502) {
        C1502 c15022;
        do {
            c15022 = this.f4759;
        } while (!f4756.mo5378(this, c15022, C1502.f4767));
        C1502 c15023 = c1502;
        C1502 c15024 = c15022;
        while (c15024 != null) {
            C1502 c15025 = c15024.f4770;
            c15024.f4770 = c15023;
            c15023 = c15024;
            c15024 = c15025;
        }
        return c15023;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static void m5361(AbstractC1496<?> abstractC1496) {
        C1502 c1502 = null;
        while (true) {
            abstractC1496.m5366();
            abstractC1496.mo5372();
            C1502 c1502M5360 = abstractC1496.m5360(c1502);
            while (c1502M5360 != null) {
                c1502 = c1502M5360.f4770;
                Runnable runnable = c1502M5360.f4768;
                if (runnable instanceof RunnableC1504) {
                    RunnableC1504 runnableC1504 = (RunnableC1504) runnable;
                    abstractC1496 = runnableC1504.f4776;
                    if (((AbstractC1496) abstractC1496).f4758 == runnableC1504) {
                        if (f4756.mo5379(abstractC1496, runnableC1504, m5364(runnableC1504.f4777))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m5362(runnable, c1502M5360.f4769);
                }
                c1502M5360 = c1502;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private static void m5362(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f4755.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private V m5363(Object obj) throws ExecutionException {
        if (obj instanceof C1499) {
            throw m5359("Task was cancelled.", ((C1499) obj).f4764);
        }
        if (obj instanceof C1500) {
            throw new ExecutionException(((C1500) obj).f4766);
        }
        if (obj == f4757) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static Object m5364(InterfaceFutureC1527<?> interfaceFutureC1527) {
        Throwable thM8005;
        if (interfaceFutureC1527 instanceof InterfaceC1506) {
            Object obj = ((AbstractC1496) interfaceFutureC1527).f4758;
            if (!(obj instanceof C1499)) {
                return obj;
            }
            C1499 c1499 = (C1499) obj;
            return c1499.f4763 ? c1499.f4764 != null ? new C1499(false, c1499.f4764) : C1499.f4762 : obj;
        }
        if ((interfaceFutureC1527 instanceof AbstractC3003) && (thM8005 = C3004.m8005((AbstractC3003) interfaceFutureC1527)) != null) {
            return new C1500(thM8005);
        }
        boolean zIsCancelled = interfaceFutureC1527.isCancelled();
        if ((!f4754) && zIsCancelled) {
            return C1499.f4762;
        }
        try {
            Object objM5365 = m5365(interfaceFutureC1527);
            if (!zIsCancelled) {
                return objM5365 == null ? f4757 : objM5365;
            }
            return new C1499(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC1527));
        } catch (CancellationException e) {
            if (zIsCancelled) {
                return new C1499(false, e);
            }
            return new C1500(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC1527, e));
        } catch (ExecutionException e2) {
            if (!zIsCancelled) {
                return new C1500(e2.getCause());
            }
            return new C1499(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC1527, e2));
        } catch (Throwable th) {
            return new C1500(th);
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private static <V> V m5365(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m5366() {
        C1510 c1510;
        do {
            c1510 = this.f4760;
        } while (!f4756.mo5380(this, c1510, C1510.f4784));
        while (c1510 != null) {
            c1510.m5385();
            c1510 = c1510.f4786;
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m5367(C1510 c1510) {
        c1510.f4785 = null;
        while (true) {
            C1510 c15102 = this.f4760;
            if (c15102 == C1510.f4784) {
                return;
            }
            C1510 c15103 = null;
            while (c15102 != null) {
                C1510 c15104 = c15102.f4786;
                if (c15102.f4785 != null) {
                    c15103 = c15102;
                } else if (c15103 != null) {
                    c15103.f4786 = c15104;
                    if (c15103.f4785 == null) {
                        break;
                    }
                } else if (!f4756.mo5380(this, c15102, c15104)) {
                    break;
                }
                c15102 = c15104;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Object obj = this.f4758;
        if (!(obj == null) && !(obj instanceof RunnableC1504)) {
            return false;
        }
        C1499 c1499 = f4754 ? new C1499(z, new CancellationException("Future.cancel() was called.")) : z ? C1499.f4761 : C1499.f4762;
        boolean z2 = false;
        AbstractC1496<V> abstractC1496 = this;
        while (true) {
            if (f4756.mo5379(abstractC1496, obj, c1499)) {
                if (z) {
                    abstractC1496.m5375();
                }
                m5361(abstractC1496);
                if (!(obj instanceof RunnableC1504)) {
                    return true;
                }
                InterfaceFutureC1527<? extends V> interfaceFutureC1527 = ((RunnableC1504) obj).f4777;
                if (!(interfaceFutureC1527 instanceof InterfaceC1506)) {
                    interfaceFutureC1527.cancel(z);
                    return true;
                }
                abstractC1496 = (AbstractC1496) interfaceFutureC1527;
                obj = abstractC1496.f4758;
                if (!(obj == null) && !(obj instanceof RunnableC1504)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = abstractC1496.f4758;
                if (!(obj instanceof RunnableC1504)) {
                    return z2;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f4758;
        if ((obj != null) && (!(obj instanceof RunnableC1504))) {
            return m5363(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1510 c1510 = this.f4760;
            if (c1510 != C1510.f4784) {
                C1510 c15102 = new C1510();
                do {
                    c15102.m5384(c1510);
                    if (f4756.mo5380(this, c1510, c15102)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m5367(c15102);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f4758;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1504))) {
                                return m5363(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m5367(c15102);
                    } else {
                        c1510 = this.f4760;
                    }
                } while (c1510 != C1510.f4784);
            }
            return m5363(this.f4758);
        }
        while (nanos > 0) {
            Object obj3 = this.f4758;
            if ((obj3 != null) && (!(obj3 instanceof RunnableC1504))) {
                return m5363(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f4758 instanceof C1499;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof RunnableC1504)) & (this.f4758 != null);
    }

    public String toString() {
        String strMo5377;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m5358(sb);
        } else {
            try {
                strMo5377 = mo5377();
            } catch (RuntimeException e) {
                strMo5377 = "Exception thrown from implementation: " + e.getClass();
            }
            if (strMo5377 != null && !strMo5377.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo5377);
                sb.append("]");
            } else if (isDone()) {
                m5358(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC1527
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo5368(Runnable runnable, Executor executor) {
        C1502 c1502;
        C2938.m7896(runnable, "Runnable was null.");
        C2938.m7896(executor, "Executor was null.");
        if (!isDone() && (c1502 = this.f4759) != C1502.f4767) {
            C1502 c15022 = new C1502(runnable, executor);
            do {
                c15022.f4770 = c1502;
                if (f4756.mo5378(this, c1502, c15022)) {
                    return;
                } else {
                    c1502 = this.f4759;
                }
            } while (c1502 != C1502.f4767);
        }
        m5362(runnable, executor);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    protected boolean m5369(InterfaceFutureC1527<? extends V> interfaceFutureC1527) {
        C1500 c1500;
        C2938.m7895(interfaceFutureC1527);
        Object obj = this.f4758;
        if (obj == null) {
            if (interfaceFutureC1527.isDone()) {
                if (!f4756.mo5379(this, null, m5364(interfaceFutureC1527))) {
                    return false;
                }
                m5361(this);
                return true;
            }
            RunnableC1504 runnableC1504 = new RunnableC1504(this, interfaceFutureC1527);
            if (f4756.mo5379(this, null, runnableC1504)) {
                try {
                    interfaceFutureC1527.mo5368(runnableC1504, EnumC1515.INSTANCE);
                } catch (Throwable th) {
                    try {
                        c1500 = new C1500(th);
                    } catch (Throwable unused) {
                        c1500 = C1500.f4765;
                    }
                    f4756.mo5379(this, runnableC1504, c1500);
                }
                return true;
            }
            obj = this.f4758;
        }
        if (obj instanceof C1499) {
            interfaceFutureC1527.cancel(((C1499) obj).f4763);
        }
        return false;
    }

    @Override // p084.AbstractC3003
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final Throwable mo5370() {
        if (!(this instanceof InterfaceC1506)) {
            return null;
        }
        Object obj = this.f4758;
        if (obj instanceof C1500) {
            return ((C1500) obj).f4766;
        }
        return null;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    protected final boolean m5371() {
        Object obj = this.f4758;
        return (obj instanceof C1499) && ((C1499) obj).f4763;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    protected void mo5372() {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    protected boolean mo5373(V v) {
        if (v == null) {
            v = (V) f4757;
        }
        if (!f4756.mo5379(this, null, v)) {
            return false;
        }
        m5361(this);
        return true;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    protected boolean mo5374(Throwable th) {
        if (!f4756.mo5379(this, null, new C1500((Throwable) C2938.m7895(th)))) {
            return false;
        }
        m5361(this);
        return true;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    protected void m5375() {
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    final void m5376(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m5371());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    protected String mo5377() {
        Object obj = this.f4758;
        if (obj instanceof RunnableC1504) {
            return "setFuture=[" + m5348(((RunnableC1504) obj).f4777) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f4758;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1504))) {
                return m5363(obj2);
            }
            C1510 c1510 = this.f4760;
            if (c1510 != C1510.f4784) {
                C1510 c15102 = new C1510();
                do {
                    c15102.m5384(c1510);
                    if (f4756.mo5380(this, c1510, c15102)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f4758;
                            } else {
                                m5367(c15102);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1504))));
                        return m5363(obj);
                    }
                    c1510 = this.f4760;
                } while (c1510 != C1510.f4784);
            }
            return m5363(this.f4758);
        }
        throw new InterruptedException();
    }
}
