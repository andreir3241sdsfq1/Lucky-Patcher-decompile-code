package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.widget.C0254;
import p028.C2377;
import p052.C2788;
import p052.C2791;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC0141 extends AbstractC0134 implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC0137, View.OnKeyListener {

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private static final int f568 = C2791.f7863;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Context f569;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final C0128 f570;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final C0127 f571;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final boolean f572;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int f573;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private final int f574;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final int f575;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final C0254 f576;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private PopupWindow.OnDismissListener f579;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private View f580;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    View f581;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f582;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    ViewTreeObserver f583;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f584;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f585;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f586;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f588;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final ViewTreeObserver.OnGlobalLayoutListener f577 = new ViewTreeObserverOnGlobalLayoutListenerC0142();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final View.OnAttachStateChangeListener f578 = new ViewOnAttachStateChangeListenerC0143();

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f587 = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ˏ$ʻ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC0142 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0142() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0141.this.mo392() || ViewOnKeyListenerC0141.this.f576.m889()) {
                return;
            }
            View view = ViewOnKeyListenerC0141.this.f581;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0141.this.dismiss();
            } else {
                ViewOnKeyListenerC0141.this.f576.mo395();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ˏ$ʼ, reason: contains not printable characters */
    class ViewOnAttachStateChangeListenerC0143 implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0143() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0141.this.f583;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0141.this.f583 = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0141 viewOnKeyListenerC0141 = ViewOnKeyListenerC0141.this;
                viewOnKeyListenerC0141.f583.removeGlobalOnLayoutListener(viewOnKeyListenerC0141.f577);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0141(Context context, C0128 c0128, View view, int i, int i2, boolean z) {
        this.f569 = context;
        this.f570 = c0128;
        this.f572 = z;
        this.f571 = new C0127(c0128, LayoutInflater.from(context), z, f568);
        this.f574 = i;
        this.f575 = i2;
        Resources resources = context.getResources();
        this.f573 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C2788.f7752));
        this.f580 = view;
        this.f576 = new C0254(context, null, i, i2);
        c0128.m442(this, context);
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private boolean m529() {
        View view;
        if (mo392()) {
            return true;
        }
        if (this.f584 || (view = this.f580) == null) {
            return false;
        }
        this.f581 = view;
        this.f576.m876(this);
        this.f576.m881(this);
        this.f576.m878(true);
        View view2 = this.f581;
        boolean z = this.f583 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f583 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f577);
        }
        view2.addOnAttachStateChangeListener(this.f578);
        this.f576.m870(view2);
        this.f576.m872(this.f587);
        if (!this.f585) {
            this.f586 = AbstractC0134.m511(this.f571, null, this.f569, this.f573);
            this.f585 = true;
        }
        this.f576.m874(this.f586);
        this.f576.m875(2);
        this.f576.m886(m513());
        this.f576.mo395();
        ListView listViewMo397 = this.f576.mo397();
        listViewMo397.setOnKeyListener(this);
        if (this.f588 && this.f570.m479() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f569).inflate(C2791.f7862, (ViewGroup) listViewMo397, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f570.m479());
            }
            frameLayout.setEnabled(false);
            listViewMo397.addHeaderView(frameLayout, null, false);
        }
        this.f576.mo885(this.f571);
        this.f576.mo395();
        return true;
    }

    @Override // p107.InterfaceC4080
    public void dismiss() {
        if (mo392()) {
            this.f576.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f584 = true;
        this.f570.close();
        ViewTreeObserver viewTreeObserver = this.f583;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f583 = this.f581.getViewTreeObserver();
            }
            this.f583.removeGlobalOnLayoutListener(this.f577);
            this.f583 = null;
        }
        this.f581.removeOnAttachStateChangeListener(this.f578);
        PopupWindow.OnDismissListener onDismissListener = this.f579;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ */
    public void mo368(C0128 c0128, boolean z) {
        if (c0128 != this.f570) {
            return;
        }
        dismiss();
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f582;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, z);
        }
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ʼ */
    public boolean mo392() {
        return !this.f584 && this.f576.mo392();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʾ */
    public boolean mo393() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʿ */
    public Parcelable mo394() {
        return null;
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˈ */
    public void mo395() {
        if (!m529()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˉ */
    public void mo396(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˎ */
    public void mo375(InterfaceC0137.InterfaceC0138 interfaceC0138) {
        this.f582 = interfaceC0138;
    }

    @Override // p107.InterfaceC4080
    /* JADX INFO: renamed from: ˏ */
    public ListView mo397() {
        return this.f576.mo397();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        if (subMenuC0144.hasVisibleItems()) {
            C0135 c0135 = new C0135(this.f569, subMenuC0144, this.f581, this.f572, this.f574, this.f575);
            c0135.m525(this.f582);
            c0135.m522(AbstractC0134.m510(subMenuC0144));
            c0135.m524(this.f579);
            this.f579 = null;
            this.f570.m445(false);
            int iM873 = this.f576.m873();
            int iM877 = this.f576.m877();
            if ((Gravity.getAbsoluteGravity(this.f587, C2377.m6297(this.f580)) & 7) == 5) {
                iM873 += this.f580.getWidth();
            }
            if (c0135.m528(iM873, iM877)) {
                InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f582;
                if (interfaceC0138 == null) {
                    return true;
                }
                interfaceC0138.mo276(subMenuC0144);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י */
    public void mo378(boolean z) {
        this.f585 = false;
        C0127 c0127 = this.f571;
        if (c0127 != null) {
            c0127.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ـ */
    public void mo398(C0128 c0128) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ᵎ */
    public void mo400(View view) {
        this.f580 = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ᵢ */
    public void mo401(boolean z) {
        this.f571.m419(z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ⁱ */
    public void mo402(int i) {
        this.f587 = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﹳ */
    public void mo403(int i) {
        this.f576.m871(i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﹶ */
    public void mo404(PopupWindow.OnDismissListener onDismissListener) {
        this.f579 = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﾞ */
    public void mo405(boolean z) {
        this.f588 = z;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0134
    /* JADX INFO: renamed from: ﾞﾞ */
    public void mo406(int i) {
        this.f576.m884(i);
    }
}
