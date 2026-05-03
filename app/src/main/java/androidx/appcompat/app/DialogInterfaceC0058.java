package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import p052.C2785;

/* JADX INFO: renamed from: androidx.appcompat.app.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC0058 extends DialogC0108 implements DialogInterface {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final AlertController f249;

    /* JADX INFO: renamed from: androidx.appcompat.app.ˆ$ʻ, reason: contains not printable characters */
    public static class C0059 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final AlertController.C0030 f250;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final int f251;

        public C0059(Context context) {
            this(context, DialogInterfaceC0058.m169(context, 0));
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public DialogInterfaceC0058 m171() {
            DialogInterfaceC0058 dialogInterfaceC0058 = new DialogInterfaceC0058(this.f250.f124, this.f251);
            this.f250.m76(dialogInterfaceC0058.f249);
            dialogInterfaceC0058.setCancelable(this.f250.f155);
            if (this.f250.f155) {
                dialogInterfaceC0058.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0058.setOnCancelListener(this.f250.f157);
            dialogInterfaceC0058.setOnDismissListener(this.f250.f158);
            DialogInterface.OnKeyListener onKeyListener = this.f250.f159;
            if (onKeyListener != null) {
                dialogInterfaceC0058.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0058;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public Context m172() {
            return this.f250.f124;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C0059 m173(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0030 c0030 = this.f250;
            c0030.f161 = listAdapter;
            c0030.f162 = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public C0059 m174(View view) {
            this.f250.f136 = view;
            return this;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public C0059 m175(Drawable drawable) {
            this.f250.f130 = drawable;
            return this;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public C0059 m176(DialogInterface.OnKeyListener onKeyListener) {
            this.f250.f159 = onKeyListener;
            return this;
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public C0059 m177(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0030 c0030 = this.f250;
            c0030.f161 = listAdapter;
            c0030.f162 = onClickListener;
            c0030.f135 = i;
            c0030.f151 = true;
            return this;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public C0059 m178(CharSequence charSequence) {
            this.f250.f134 = charSequence;
            return this;
        }

        public C0059(Context context, int i) {
            this.f250 = new AlertController.C0030(new ContextThemeWrapper(context, DialogInterfaceC0058.m169(context, i)));
            this.f251 = i;
        }
    }

    protected DialogInterfaceC0058(Context context, int i) {
        super(context, m169(context, i));
        this.f249 = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static int m169(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C2785.f7725, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.DialogC0108, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f249.m61();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f249.m62(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f249.m63(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0108, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f249.m69(charSequence);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public ListView m170() {
        return this.f249.m60();
    }
}
