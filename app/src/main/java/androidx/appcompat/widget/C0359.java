package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import p052.C2785;

/* JADX INFO: renamed from: androidx.appcompat.widget.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0359 extends RatingBar {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0355 f1206;

    public C0359(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7713);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmapM1170 = this.f1206.m1170();
        if (bitmapM1170 != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM1170.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }

    public C0359(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0293.m1005(this, getContext());
        C0355 c0355 = new C0355(this);
        this.f1206 = c0355;
        c0355.mo1156(attributeSet, i);
    }
}
