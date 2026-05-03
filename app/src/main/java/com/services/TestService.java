package com.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.services.InterfaceC1536;

/* JADX INFO: loaded from: classes.dex */
public class TestService extends Service {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final InterfaceC1536.AbstractBinderC1537 f4807 = new BinderC1535();

    /* JADX INFO: renamed from: com.services.TestService$ʻ, reason: contains not printable characters */
    class BinderC1535 extends InterfaceC1536.AbstractBinderC1537 {
        BinderC1535() {
        }

        @Override // com.services.InterfaceC1536
        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        public boolean mo5411() throws RemoteException {
            TestService.this.stopSelf();
            return true;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4807;
    }
}
