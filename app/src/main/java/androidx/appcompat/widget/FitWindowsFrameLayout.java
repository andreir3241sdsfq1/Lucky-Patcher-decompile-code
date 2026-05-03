package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.widget.InterfaceC0230;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements InterfaceC0230 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private InterfaceC0230.InterfaceC0231 f683;

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        InterfaceC0230.InterfaceC0231 interfaceC0231 = this.f683;
        if (interfaceC0231 != null) {
            interfaceC0231.mo272(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC0230
    public void setOnFitSystemWindowsListener(InterfaceC0230.InterfaceC0231 interfaceC0231) {
        this.f683 = interfaceC0231;
    }
}
