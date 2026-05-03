package p109;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ˊ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4098 extends AbstractC4100 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object f11042 = new Object();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final ExecutorService f11043 = Executors.newFixedThreadPool(4, new ThreadFactoryC4099());

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private volatile Handler f11044;

    /* JADX INFO: renamed from: ˊ.ʽ$ʻ, reason: contains not printable characters */
    class ThreadFactoryC4099 implements ThreadFactory {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final AtomicInteger f11045 = new AtomicInteger(0);

        ThreadFactoryC4099() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f11045.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static Handler m9032(Looper looper) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return Handler.createAsync(looper);
        }
        if (i >= 16) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            } catch (InvocationTargetException unused2) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʻ */
    public void mo9028(Runnable runnable) {
        this.f11043.execute(runnable);
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʼ */
    public boolean mo9029() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʽ */
    public void mo9030(Runnable runnable) {
        if (this.f11044 == null) {
            synchronized (this.f11042) {
                try {
                    if (this.f11044 == null) {
                        this.f11044 = m9032(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f11044.post(runnable);
    }
}
