package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AbstractC0037;
import androidx.appcompat.view.menu.C0128;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.widget.C0299;
import androidx.appcompat.widget.InterfaceC0223;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p028.C2377;
import p105.WindowCallbackC4064;

/* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0098 extends AbstractC0037 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    InterfaceC0223 f355;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    boolean f356;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Window.Callback f357;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f358;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f359;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ArrayList<AbstractC0037.InterfaceC0039> f360 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final Runnable f361 = new RunnableC0099();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final Toolbar.InterfaceC0180 f362;

    /* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ$ʻ, reason: contains not printable characters */
    class RunnableC0099 implements Runnable {
        RunnableC0099() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0098.this.m307();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ$ʼ, reason: contains not printable characters */
    class C0100 implements Toolbar.InterfaceC0180 {
        C0100() {
        }

        @Override // androidx.appcompat.widget.Toolbar.InterfaceC0180
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C0098.this.f357.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ$ʽ, reason: contains not printable characters */
    private final class C0101 implements InterfaceC0137.InterfaceC0138 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f365;

        C0101() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʻ */
        public void mo275(C0128 c0128, boolean z) {
            if (this.f365) {
                return;
            }
            this.f365 = true;
            C0098.this.f355.mo796();
            Window.Callback callback = C0098.this.f357;
            if (callback != null) {
                callback.onPanelClosed(108, c0128);
            }
            this.f365 = false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
        /* JADX INFO: renamed from: ʼ */
        public boolean mo276(C0128 c0128) {
            Window.Callback callback = C0098.this.f357;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(108, c0128);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ$ʾ, reason: contains not printable characters */
    private final class C0102 implements C0128.InterfaceC0129 {
        C0102() {
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʻ */
        public boolean mo148(C0128 c0128, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0128.InterfaceC0129
        /* JADX INFO: renamed from: ʼ */
        public void mo149(C0128 c0128) {
            C0098 c0098 = C0098.this;
            if (c0098.f357 != null) {
                if (c0098.f355.mo791()) {
                    C0098.this.f357.onPanelClosed(108, c0128);
                } else if (C0098.this.f357.onPreparePanel(0, null, c0128)) {
                    C0098.this.f357.onMenuOpened(108, c0128);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ᐧᐧ$ʿ, reason: contains not printable characters */
    private class C0103 extends WindowCallbackC4064 {
        public C0103(Window.Callback callback) {
            super(callback);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(C0098.this.f355.mo806()) : super.onCreatePanelView(i);
        }

        @Override // p105.WindowCallbackC4064, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (zOnPreparePanel) {
                C0098 c0098 = C0098.this;
                if (!c0098.f356) {
                    c0098.f355.mo794();
                    C0098.this.f356 = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    C0098(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        C0100 c0100 = new C0100();
        this.f362 = c0100;
        this.f355 = new C0299(toolbar, false);
        C0103 c0103 = new C0103(callback);
        this.f357 = c0103;
        this.f355.setWindowCallback(c0103);
        toolbar.setOnMenuItemClickListener(c0100);
        this.f355.setWindowTitle(charSequence);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private Menu m305() {
        if (!this.f358) {
            this.f355.mo797(new C0101(), new C0102());
            this.f358 = true;
        }
        return this.f355.mo800();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˈ */
    public boolean mo77() {
        return this.f355.mo792();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˉ */
    public boolean mo78() {
        if (!this.f355.mo810()) {
            return false;
        }
        this.f355.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˊ */
    public void mo79(boolean z) {
        if (z == this.f359) {
            return;
        }
        this.f359 = z;
        int size = this.f360.size();
        for (int i = 0; i < size; i++) {
            this.f360.get(i).m94(z);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˋ */
    public int mo80() {
        return this.f355.mo798();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˎ */
    public Context mo81() {
        return this.f355.mo806();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˏ */
    public boolean mo82() {
        this.f355.mo803().removeCallbacks(this.f361);
        C2377.m6307(this.f355.mo803(), this.f361);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ˑ */
    public void mo83(Configuration configuration) {
        super.mo83(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: י */
    void mo84() {
        this.f355.mo803().removeCallbacks(this.f361);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ـ */
    public boolean mo85(int i, KeyEvent keyEvent) {
        Menu menuM305 = m305();
        if (menuM305 == null) {
            return false;
        }
        menuM305.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM305.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ٴ */
    public boolean mo86(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo87();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᐧ */
    public boolean mo87() {
        return this.f355.mo793();
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᴵ */
    public void mo88(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵎ */
    public void mo89(int i) {
        this.f355.mo804(i);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵔ */
    public void mo90(Drawable drawable) {
        this.f355.mo812(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ᵢ */
    public void mo91(boolean z) {
    }

    @Override // androidx.appcompat.app.AbstractC0037
    /* JADX INFO: renamed from: ⁱ */
    public void mo92(CharSequence charSequence) {
        this.f355.setWindowTitle(charSequence);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public Window.Callback m306() {
        return this.f357;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m307() {
        Menu menuM305 = m305();
        C0128 c0128 = menuM305 instanceof C0128 ? (C0128) menuM305 : null;
        if (c0128 != null) {
            c0128.m439();
        }
        try {
            menuM305.clear();
            if (!this.f357.onCreatePanelMenu(0, menuM305) || !this.f357.onPreparePanel(0, null, menuM305)) {
                menuM305.clear();
            }
            if (c0128 != null) {
                c0128.m438();
            }
        } catch (Throwable th) {
            if (c0128 != null) {
                c0128.m438();
            }
            throw th;
        }
    }
}
