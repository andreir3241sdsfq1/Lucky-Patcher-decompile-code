package p061;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: ʽˊ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnTouchListenerC2842 implements View.OnTouchListener {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Dialog f8767;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f8768;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f8769;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final int f8770;

    public ViewOnTouchListenerC2842(Dialog dialog, Rect rect) {
        this.f8767 = dialog;
        this.f8768 = rect.left;
        this.f8769 = rect.top;
        this.f8770 = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f8768 + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        if (new RectF(left, this.f8769 + viewFindViewById.getTop(), width, viewFindViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i = this.f8770;
            motionEventObtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f8767.onTouchEvent(motionEventObtain);
    }
}
