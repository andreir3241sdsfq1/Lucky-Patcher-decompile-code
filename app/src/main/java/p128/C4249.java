package p128;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p055.InterfaceC2817;

/* JADX INFO: renamed from: ᴵᴵ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4249 {

    /* JADX INFO: renamed from: ᴵᴵ.ˉ$ʻ, reason: contains not printable characters */
    private static class ThreadFactoryC4250 implements ThreadFactory {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private String f11609;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f11610;

        /* JADX INFO: renamed from: ᴵᴵ.ˉ$ʻ$ʻ, reason: contains not printable characters */
        private static class C4251 extends Thread {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private final int f11611;

            C4251(Runnable runnable, String str, int i) {
                super(runnable, str);
                this.f11611 = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f11611);
                super.run();
            }
        }

        ThreadFactoryC4250(String str, int i) {
            this.f11609 = str;
            this.f11610 = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C4251(runnable, this.f11609, this.f11610);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˉ$ʼ, reason: contains not printable characters */
    private static class RunnableC4252<T> implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Callable<T> f11612;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private InterfaceC2817<T> f11613;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private Handler f11614;

        /* JADX INFO: renamed from: ᴵᴵ.ˉ$ʼ$ʻ, reason: contains not printable characters */
        class RunnableC4253 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ InterfaceC2817 f11615;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ Object f11616;

            RunnableC4253(InterfaceC2817 interfaceC2817, Object obj) {
                this.f11615 = interfaceC2817;
                this.f11616 = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f11615.mo7541(this.f11616);
            }
        }

        RunnableC4252(Handler handler, Callable<T> callable, InterfaceC2817<T> interfaceC2817) {
            this.f11612 = callable;
            this.f11613 = interfaceC2817;
            this.f11614 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f11612.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f11614.post(new RunnableC4253(this.f11613, tCall));
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static ThreadPoolExecutor m9548(String str, int i, int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i2, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC4250(str, i));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static <T> void m9549(Executor executor, Callable<T> callable, InterfaceC2817<T> interfaceC2817) {
        executor.execute(new RunnableC4252(C4234.m9510(), callable, interfaceC2817));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static <T> T m9550(ExecutorService executorService, Callable<T> callable, int i) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw e;
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
