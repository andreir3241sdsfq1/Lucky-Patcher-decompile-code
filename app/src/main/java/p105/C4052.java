package p105;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p105.AbstractC4047;

/* JADX INFO: renamed from: ˈ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4052 extends AbstractC4047 implements C0128.InterfaceC0129 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Context f10895;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private ActionBarContextView f10896;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private AbstractC4047.InterfaceC4048 f10897;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private WeakReference<View> f10898;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f10899;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f10900;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private C0128 f10901;

    public C4052(Context context, ActionBarContextView actionBarContextView, AbstractC4047.InterfaceC4048 interfaceC4048, boolean z) {
        this.f10895 = context;
        this.f10896 = actionBarContextView;
        this.f10897 = interfaceC4048;
        C0128 c0128M461 = new C0128(actionBarContextView.getContext()).m461(1);
        this.f10901 = c0128M461;
        c0128M461.mo475(this);
        this.f10900 = z;
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
    /* JADX INFO: renamed from: ʻ */
    public boolean mo148(C0128 c0128, MenuItem menuItem) {
        return this.f10897.mo280(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
    /* JADX INFO: renamed from: ʼ */
    public void mo149(C0128 c0128) {
        mo156();
        this.f10896.m539();
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ʽ */
    public void mo150() {
        if (this.f10899) {
            return;
        }
        this.f10899 = true;
        this.f10896.sendAccessibilityEvent(32);
        this.f10897.mo279(this);
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ʾ */
    public View mo151() {
        WeakReference<View> weakReference = this.f10898;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ʿ */
    public Menu mo152() {
        return this.f10901;
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˆ */
    public MenuInflater mo153() {
        return new C4055(this.f10896.getContext());
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˈ */
    public CharSequence mo154() {
        return this.f10896.getSubtitle();
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˊ */
    public CharSequence mo155() {
        return this.f10896.getTitle();
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˎ */
    public void mo156() {
        this.f10897.mo278(this, this.f10901);
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˏ */
    public boolean mo157() {
        return this.f10896.m537();
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ˑ */
    public void mo158(View view) {
        this.f10896.setCustomView(view);
        this.f10898 = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: י */
    public void mo159(int i) {
        mo160(this.f10895.getString(i));
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ـ */
    public void mo160(CharSequence charSequence) {
        this.f10896.setSubtitle(charSequence);
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ᐧ */
    public void mo161(int i) {
        mo162(this.f10895.getString(i));
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ᴵ */
    public void mo162(CharSequence charSequence) {
        this.f10896.setTitle(charSequence);
    }

    @Override // p105.AbstractC4047
    /* JADX INFO: renamed from: ᵎ */
    public void mo163(boolean z) {
        super.mo163(z);
        this.f10896.setTitleOptional(z);
    }
}
