package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$5 implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final /* synthetic */ Handler f3233;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final /* synthetic */ Runnable f3234;

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        if (enumC0731 == AbstractC0729.EnumC0731.ON_DESTROY) {
            this.f3233.removeCallbacks(this.f3234);
            interfaceC0735.getLifecycle().mo2416(this);
        }
    }
}
