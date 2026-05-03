package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p052.C2785;

/* JADX INFO: renamed from: androidx.appcompat.widget.ﾞﾞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0366 extends SeekBar {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0348 f1208;

    public C0366(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7717);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f1208.m1158();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f1208.m1159();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1208.m1157(canvas);
    }

    public C0366(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0293.m1005(this, getContext());
        C0348 c0348 = new C0348(this);
        this.f1208 = c0348;
        c0348.mo1156(attributeSet, i);
    }
}
