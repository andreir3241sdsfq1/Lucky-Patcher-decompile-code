package p028;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: ʼʼ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2469 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f6701;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private InterfaceC2470 f6702;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private InterfaceC2471 f6703;

    /* JADX INFO: renamed from: ʼʼ.ʿ$ʻ, reason: contains not printable characters */
    public interface InterfaceC2470 {
    }

    /* JADX INFO: renamed from: ʼʼ.ʿ$ʼ, reason: contains not printable characters */
    public interface InterfaceC2471 {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public AbstractC2469(Context context) {
        this.f6701 = context;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean mo6553() {
        return false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean mo6554() {
        return true;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public abstract View mo6555();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public View mo6556(MenuItem menuItem) {
        return mo6555();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean mo6557() {
        return false;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean mo6559() {
        return false;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m6560() {
        this.f6703 = null;
        this.f6702 = null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m6561(InterfaceC2470 interfaceC2470) {
        this.f6702 = interfaceC2470;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void mo6562(InterfaceC2471 interfaceC2471) {
        if (this.f6703 != null && interfaceC2471 != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f6703 = interfaceC2471;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo6558(SubMenu subMenu) {
    }
}
