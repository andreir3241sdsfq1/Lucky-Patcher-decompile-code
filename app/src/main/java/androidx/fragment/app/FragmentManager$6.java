package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0729;
import androidx.lifecycle.InterfaceC0733;
import androidx.lifecycle.InterfaceC0735;

/* JADX INFO: loaded from: classes.dex */
class FragmentManager$6 implements InterfaceC0733 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final /* synthetic */ String f2182;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final /* synthetic */ AbstractC0729 f2183;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final /* synthetic */ AbstractC0649 f2184;

    @Override // androidx.lifecycle.InterfaceC0733
    /* JADX INFO: renamed from: ʾ */
    public void mo0(InterfaceC0735 interfaceC0735, AbstractC0729.EnumC0731 enumC0731) {
        if (enumC0731 == AbstractC0729.EnumC0731.ON_START && ((Bundle) this.f2184.f2324.get(this.f2182)) != null) {
            throw null;
        }
        if (enumC0731 == AbstractC0729.EnumC0731.ON_DESTROY) {
            this.f2183.mo2416(this);
            this.f2184.f2326.remove(this.f2182);
        }
    }
}
