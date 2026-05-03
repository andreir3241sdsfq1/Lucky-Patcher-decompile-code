package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.InterfaceC0230;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements InterfaceC0230 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private InterfaceC0230.InterfaceC0231 f684;

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        InterfaceC0230.InterfaceC0231 interfaceC0231 = this.f684;
        if (interfaceC0231 != null) {
            interfaceC0231.mo272(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC0230
    public void setOnFitSystemWindowsListener(InterfaceC0230.InterfaceC0231 interfaceC0231) {
        this.f684 = interfaceC0231;
    }
}
