package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final int[] f671 = {R.attr.background};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0298 c0298M1015 = C0298.m1015(context, attributeSet, f671);
        setBackgroundDrawable(c0298M1015.m1023(0));
        c0298M1015.m1036();
    }
}
