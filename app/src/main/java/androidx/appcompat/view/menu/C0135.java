package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.InterfaceC0137;
import p028.C2377;
import p028.C2480;
import p052.C2788;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0135 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f555;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0128 f556;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final boolean f557;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f558;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f559;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private View f560;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int f561;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f562;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f563;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private AbstractC0134 f564;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private PopupWindow.OnDismissListener f565;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final PopupWindow.OnDismissListener f566;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ˊ$ʻ, reason: contains not printable characters */
    class C0136 implements PopupWindow.OnDismissListener {
        C0136() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0135.this.mo520();
        }
    }

    public C0135(Context context, C0128 c0128, View view, boolean z, int i) {
        this(context, c0128, view, z, i, 0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private AbstractC0134 m515() {
        Display defaultDisplay = ((WindowManager) this.f555.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        AbstractC0134 viewOnKeyListenerC0119 = Math.min(point.x, point.y) >= this.f555.getResources().getDimensionPixelSize(C2788.f7751) ? new ViewOnKeyListenerC0119(this.f555, this.f560, this.f558, this.f559, this.f557) : new ViewOnKeyListenerC0141(this.f555, this.f556, this.f560, this.f558, this.f559, this.f557);
        viewOnKeyListenerC0119.mo398(this.f556);
        viewOnKeyListenerC0119.mo404(this.f566);
        viewOnKeyListenerC0119.mo400(this.f560);
        viewOnKeyListenerC0119.mo375(this.f563);
        viewOnKeyListenerC0119.mo401(this.f562);
        viewOnKeyListenerC0119.mo402(this.f561);
        return viewOnKeyListenerC0119;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m516(int i, int i2, boolean z, boolean z2) {
        AbstractC0134 abstractC0134M518 = m518();
        abstractC0134M518.mo405(z2);
        if (z) {
            if ((C2480.m6577(this.f561, C2377.m6297(this.f560)) & 7) == 5) {
                i -= this.f560.getWidth();
            }
            abstractC0134M518.mo403(i);
            abstractC0134M518.mo406(i2);
            int i3 = (int) ((this.f555.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC0134M518.m514(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        abstractC0134M518.mo395();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m517() {
        if (m519()) {
            this.f564.dismiss();
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public AbstractC0134 m518() {
        if (this.f564 == null) {
            this.f564 = m515();
        }
        return this.f564;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m519() {
        AbstractC0134 abstractC0134 = this.f564;
        return abstractC0134 != null && abstractC0134.mo392();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected void mo520() {
        this.f564 = null;
        PopupWindow.OnDismissListener onDismissListener = this.f565;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m521(View view) {
        this.f560 = view;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m522(boolean z) {
        this.f562 = z;
        AbstractC0134 abstractC0134 = this.f564;
        if (abstractC0134 != null) {
            abstractC0134.mo401(z);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m523(int i) {
        this.f561 = i;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m524(PopupWindow.OnDismissListener onDismissListener) {
        this.f565 = onDismissListener;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m525(InterfaceC0137.InterfaceC0138 interfaceC0138) {
        this.f563 = interfaceC0138;
        AbstractC0134 abstractC0134 = this.f564;
        if (abstractC0134 != null) {
            abstractC0134.mo375(interfaceC0138);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m526() {
        if (!m527()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean m527() {
        if (m519()) {
            return true;
        }
        if (this.f560 == null) {
            return false;
        }
        m516(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m528(int i, int i2) {
        if (m519()) {
            return true;
        }
        if (this.f560 == null) {
            return false;
        }
        m516(i, i2, true, true);
        return true;
    }

    public C0135(Context context, C0128 c0128, View view, boolean z, int i, int i2) {
        this.f561 = 8388611;
        this.f566 = new C0136();
        this.f555 = context;
        this.f556 = c0128;
        this.f560 = view;
        this.f557 = z;
        this.f558 = i;
        this.f559 = i2;
    }
}
