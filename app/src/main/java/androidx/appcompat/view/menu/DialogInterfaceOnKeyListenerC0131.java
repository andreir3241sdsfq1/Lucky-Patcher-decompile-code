package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0058;
import androidx.appcompat.view.menu.InterfaceC0137;
import p052.C2791;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnKeyListenerC0131 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0137.InterfaceC0138 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C0128 f518;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private DialogInterfaceC0058 f519;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    C0125 f520;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f521;

    public DialogInterfaceOnKeyListenerC0131(C0128 c0128) {
        this.f518 = c0128;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f518.m455((C0132) this.f520.m410().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f520.mo368(this.f518, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f519.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f519.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f518.m445(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f518.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
    /* JADX INFO: renamed from: ʻ */
    public void mo275(C0128 c0128, boolean z) {
        if (z || c0128 == this.f518) {
            m480();
        }
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f521;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, z);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137.InterfaceC0138
    /* JADX INFO: renamed from: ʼ */
    public boolean mo276(C0128 c0128) {
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f521;
        if (interfaceC0138 != null) {
            return interfaceC0138.mo276(c0128);
        }
        return false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m480() {
        DialogInterfaceC0058 dialogInterfaceC0058 = this.f519;
        if (dialogInterfaceC0058 != null) {
            dialogInterfaceC0058.dismiss();
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m481(IBinder iBinder) {
        C0128 c0128 = this.f518;
        DialogInterfaceC0058.C0059 c0059 = new DialogInterfaceC0058.C0059(c0128.m474());
        C0125 c0125 = new C0125(c0059.m172(), C2791.f7860);
        this.f520 = c0125;
        c0125.mo375(this);
        this.f518.m440(this.f520);
        c0059.m173(this.f520.m410(), this);
        View viewM463 = c0128.m463();
        if (viewM463 != null) {
            c0059.m174(viewM463);
        } else {
            c0059.m175(c0128.m478()).m178(c0128.m479());
        }
        c0059.m176(this);
        DialogInterfaceC0058 dialogInterfaceC0058M171 = c0059.m171();
        this.f519 = dialogInterfaceC0058M171;
        dialogInterfaceC0058M171.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f519.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f519.show();
    }
}
