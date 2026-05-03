package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.C0567;
import p052.C2794;

/* JADX INFO: renamed from: androidx.appcompat.widget.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0353 extends PopupWindow {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final boolean f1196;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f1197;

    static {
        f1196 = Build.VERSION.SDK_INT < 21;
    }

    public C0353(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m1163(context, attributeSet, i, i2);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1163(Context context, AttributeSet attributeSet, int i, int i2) {
        C0298 c0298M1016 = C0298.m1016(context, attributeSet, C2794.f8013, i, i2);
        int i3 = C2794.f8015;
        if (c0298M1016.m1035(i3)) {
            m1164(c0298M1016.m1017(i3, false));
        }
        setBackgroundDrawable(c0298M1016.m1023(C2794.f8014));
        c0298M1016.m1036();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m1164(boolean z) {
        if (f1196) {
            this.f1197 = z;
        } else {
            C0567.m1717(this, z);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f1196 && this.f1197) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (f1196 && this.f1197) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f1196 && this.f1197) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
