package p043;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p045.C2759;

/* JADX INFO: renamed from: ʼᐧ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC2737 implements ServiceConnection {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f7658 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final BlockingQueue<IBinder> f7659 = new LinkedBlockingQueue();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f7659.add(iBinder);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public IBinder m7453(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C2759.m7476("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f7658) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f7658 = true;
        IBinder iBinderPoll = this.f7659.poll(j, timeUnit);
        if (iBinderPoll != null) {
            return iBinderPoll;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
