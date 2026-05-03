package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.C0748;
import androidx.lifecycle.C0763;
import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0742;
import androidx.savedstate.C0881;

/* JADX INFO: renamed from: androidx.fragment.app.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0611 extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private Handler f2244;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private boolean f2253;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private Dialog f2255;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private boolean f2256;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private boolean f2257;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private boolean f2258;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private Runnable f2245 = new RunnableC0612();

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private DialogInterface.OnCancelListener f2246 = new DialogInterfaceOnCancelListenerC0613();

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private DialogInterface.OnDismissListener f2247 = new DialogInterfaceOnDismissListenerC0614();

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private int f2248 = 0;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private int f2249 = 0;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private boolean f2250 = true;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private boolean f2251 = true;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private int f2252 = -1;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private InterfaceC0742<InterfaceC0735> f2254 = new C0615();

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    private boolean f2259 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.ʾ$ʻ, reason: contains not printable characters */
    class RunnableC0612 implements Runnable {
        RunnableC0612() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogInterfaceOnCancelListenerC0611.this.f2247.onDismiss(DialogInterfaceOnCancelListenerC0611.this.f2255);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʾ$ʼ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC0613 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC0613() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0611.this.f2255 != null) {
                DialogInterfaceOnCancelListenerC0611 dialogInterfaceOnCancelListenerC0611 = DialogInterfaceOnCancelListenerC0611.this;
                dialogInterfaceOnCancelListenerC0611.onCancel(dialogInterfaceOnCancelListenerC0611.f2255);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʾ$ʽ, reason: contains not printable characters */
    class DialogInterfaceOnDismissListenerC0614 implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC0614() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0611.this.f2255 != null) {
                DialogInterfaceOnCancelListenerC0611 dialogInterfaceOnCancelListenerC0611 = DialogInterfaceOnCancelListenerC0611.this;
                dialogInterfaceOnCancelListenerC0611.onDismiss(dialogInterfaceOnCancelListenerC0611.f2255);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʾ$ʾ, reason: contains not printable characters */
    class C0615 implements InterfaceC0742<InterfaceC0735> {
        C0615() {
        }

        @Override // androidx.lifecycle.InterfaceC0742
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1997(InterfaceC0735 interfaceC0735) {
            if (interfaceC0735 == null || !DialogInterfaceOnCancelListenerC0611.this.f2251) {
                return;
            }
            View viewM1870 = DialogInterfaceOnCancelListenerC0611.this.m1870();
            if (viewM1870.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC0611.this.f2255 != null) {
                if (AbstractC0649.m2082(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC0611.this.f2255);
                }
                DialogInterfaceOnCancelListenerC0611.this.f2255.setContentView(viewM1870);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.ʾ$ʿ, reason: contains not printable characters */
    class C0616 extends AbstractC0631 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AbstractC0631 f2264;

        C0616(AbstractC0631 abstractC0631) {
            this.f2264 = abstractC0631;
        }

        @Override // androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʽ */
        public View mo1932(int i) {
            return this.f2264.mo1933() ? this.f2264.mo1932(i) : DialogInterfaceOnCancelListenerC0611.this.m1993(i);
        }

        @Override // androidx.fragment.app.AbstractC0631
        /* JADX INFO: renamed from: ʾ */
        public boolean mo1933() {
            return this.f2264.mo1933() || DialogInterfaceOnCancelListenerC0611.this.m1994();
        }
    }

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    private void m1987(boolean z, boolean z2) {
        if (this.f2257) {
            return;
        }
        this.f2257 = true;
        this.f2258 = false;
        Dialog dialog = this.f2255;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f2255.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.f2244.getLooper()) {
                    onDismiss(this.f2255);
                } else {
                    this.f2244.post(this.f2245);
                }
            }
        }
        this.f2256 = true;
        if (this.f2252 >= 0) {
            m1931().m2147(this.f2252, 1);
            this.f2252 = -1;
            return;
        }
        AbstractC0695 abstractC0695M2176 = m1931().m2176();
        abstractC0695M2176.mo1946(this);
        if (z) {
            abstractC0695M2176.mo1942();
        } else {
            abstractC0695M2176.mo1941();
        }
    }

    /* JADX INFO: renamed from: ʿʼ, reason: contains not printable characters */
    private void m1988(Bundle bundle) {
        if (this.f2251 && !this.f2259) {
            try {
                this.f2253 = true;
                Dialog dialogMo1992 = mo1992(bundle);
                this.f2255 = dialogMo1992;
                if (this.f2251) {
                    m1996(dialogMo1992, this.f2248);
                    Context contextMo1909 = mo1909();
                    if (contextMo1909 instanceof Activity) {
                        this.f2255.setOwnerActivity((Activity) contextMo1909);
                    }
                    this.f2255.setCancelable(this.f2250);
                    this.f2255.setOnCancelListener(this.f2246);
                    this.f2255.setOnDismissListener(this.f2247);
                    this.f2259 = true;
                } else {
                    this.f2255 = null;
                }
                this.f2253 = false;
            } catch (Throwable th) {
                this.f2253 = false;
                throw th;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f2256) {
            return;
        }
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        m1987(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˊ */
    public void mo1809(Context context) {
        super.mo1809(context);
        m1906().m2384(this.f2254);
        if (this.f2258) {
            return;
        }
        this.f2257 = false;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public void mo1812(Bundle bundle) {
        super.mo1812(bundle);
        this.f2244 = new Handler();
        this.f2251 = this.f2151 == 0;
        if (bundle != null) {
            this.f2248 = bundle.getInt("android:style", 0);
            this.f2249 = bundle.getInt("android:theme", 0);
            this.f2250 = bundle.getBoolean("android:cancelable", true);
            this.f2251 = bundle.getBoolean("android:showsDialog", this.f2251);
            this.f2252 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᵎ */
    public void mo1819() {
        super.mo1819();
        Dialog dialog = this.f2255;
        if (dialog != null) {
            this.f2256 = true;
            dialog.setOnDismissListener(null);
            this.f2255.dismiss();
            if (!this.f2257) {
                onDismiss(this.f2255);
            }
            this.f2255 = null;
            this.f2259 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᵔ */
    public void mo1820() {
        super.mo1820();
        if (!this.f2258 && !this.f2257) {
            this.f2257 = true;
        }
        m1906().mo2387(this.f2254);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᵢ */
    public LayoutInflater mo1821(Bundle bundle) {
        LayoutInflater layoutInflaterMo1821 = super.mo1821(bundle);
        if (this.f2251 && !this.f2253) {
            m1988(bundle);
            if (AbstractC0649.m2082(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f2255;
            return dialog != null ? layoutInflaterMo1821.cloneInContext(dialog.getContext()) : layoutInflaterMo1821;
        }
        if (AbstractC0649.m2082(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (this.f2251) {
                Log.d("FragmentManager", "mCreatingDialog = true: " + str);
            } else {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
            }
        }
        return layoutInflaterMo1821;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼ */
    AbstractC0631 mo1826() {
        return new C0616(super.mo1826());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˋ */
    public void mo1836(Bundle bundle) {
        super.mo1836(bundle);
        Dialog dialog = this.f2255;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f2248;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f2249;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f2250;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f2251;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f2252;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˎ */
    public void mo1837() {
        super.mo1837();
        Dialog dialog = this.f2255;
        if (dialog != null) {
            this.f2256 = false;
            dialog.show();
            View decorView = this.f2255.getWindow().getDecorView();
            C0763.m2474(decorView, this);
            C0748.m2452(decorView, this);
            C0881.m3407(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˏ */
    public void mo1838() {
        super.mo1838();
        Dialog dialog = this.f2255;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼי */
    public void mo1840(Bundle bundle) {
        Bundle bundle2;
        super.mo1840(bundle);
        if (this.f2255 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f2255.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼᵢ */
    void mo1847(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo1847(layoutInflater, viewGroup, bundle);
        if (this.f2114 != null || this.f2255 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f2255.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: ʾᵔ, reason: contains not printable characters */
    public void m1989() {
        m1987(false, false);
    }

    /* JADX INFO: renamed from: ʾⁱ, reason: contains not printable characters */
    public Dialog m1990() {
        return this.f2255;
    }

    /* JADX INFO: renamed from: ʾﹳ, reason: contains not printable characters */
    public int m1991() {
        return this.f2249;
    }

    /* JADX INFO: renamed from: ʾﹶ, reason: contains not printable characters */
    public Dialog mo1992(Bundle bundle) {
        if (AbstractC0649.m2082(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(m1869(), m1991());
    }

    /* JADX INFO: renamed from: ʾﾞ, reason: contains not printable characters */
    View m1993(int i) {
        Dialog dialog = this.f2255;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ʿʻ, reason: contains not printable characters */
    boolean m1994() {
        return this.f2259;
    }

    /* JADX INFO: renamed from: ʿʽ, reason: contains not printable characters */
    public final Dialog m1995() {
        Dialog dialogM1990 = m1990();
        if (dialogM1990 != null) {
            return dialogM1990;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    /* JADX INFO: renamed from: ʿʾ, reason: contains not printable characters */
    public void m1996(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }
}
