package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p028.C2482;
import p052.C2785;
import p105.AbstractC4047;

/* JADX INFO: renamed from: androidx.appcompat.app.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0108 extends Dialog implements InterfaceC0063 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private AbstractC0064 f373;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C2482.InterfaceC2483 f374;

    /* JADX INFO: renamed from: androidx.appcompat.app.ᵢ$ʻ, reason: contains not printable characters */
    class C0109 implements C2482.InterfaceC2483 {
        C0109() {
        }

        @Override // p028.C2482.InterfaceC2483
        public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return DialogC0108.this.m315(keyEvent);
        }
    }

    public DialogC0108(Context context, int i) {
        super(context, m313(context, i));
        this.f374 = new C0109();
        AbstractC0064 abstractC0064M314 = m314();
        abstractC0064M314.mo191(m313(context, i));
        abstractC0064M314.mo203(null);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m313(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C2785.f7739, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m314().mo188(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m314().mo205();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C2482.m6583(this.f374, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) m314().mo193(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m314().mo200();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        m314().mo198();
        super.onCreate(bundle);
        m314().mo203(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m314().mo210();
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public AbstractC4047 onWindowStartingSupportActionMode(AbstractC4047.InterfaceC4048 interfaceC4048) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m314().mo204(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m314().mo189(charSequence);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public AbstractC0064 m314() {
        if (this.f373 == null) {
            this.f373 = AbstractC0064.m181(this, this);
        }
        return this.f373;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    boolean m315(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean m316(int i) {
        return m314().mo202(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m314().mo185(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m314().mo187(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m314().mo189(getContext().getString(i));
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public void onSupportActionModeFinished(AbstractC4047 abstractC4047) {
    }

    @Override // androidx.appcompat.app.InterfaceC0063
    public void onSupportActionModeStarted(AbstractC4047 abstractC4047) {
    }
}
