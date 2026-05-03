package p109;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ˊ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4094 extends AbstractC4100 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static volatile C4094 f11037;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final Executor f11038 = new ExecutorC4095();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static final Executor f11039 = new ExecutorC4096();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private AbstractC4100 f11040;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private AbstractC4100 f11041;

    /* JADX INFO: renamed from: ˊ.ʻ$ʻ, reason: contains not printable characters */
    static class ExecutorC4095 implements Executor {
        ExecutorC4095() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C4094.m9027().mo9030(runnable);
        }
    }

    /* JADX INFO: renamed from: ˊ.ʻ$ʼ, reason: contains not printable characters */
    static class ExecutorC4096 implements Executor {
        ExecutorC4096() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C4094.m9027().mo9028(runnable);
        }
    }

    private C4094() {
        C4098 c4098 = new C4098();
        this.f11041 = c4098;
        this.f11040 = c4098;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static C4094 m9027() {
        if (f11037 != null) {
            return f11037;
        }
        synchronized (C4094.class) {
            try {
                if (f11037 == null) {
                    f11037 = new C4094();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11037;
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo9028(Runnable runnable) {
        this.f11040.mo9028(runnable);
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo9029() {
        return this.f11040.mo9029();
    }

    @Override // p109.AbstractC4100
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void mo9030(Runnable runnable) {
        this.f11040.mo9030(runnable);
    }
}
