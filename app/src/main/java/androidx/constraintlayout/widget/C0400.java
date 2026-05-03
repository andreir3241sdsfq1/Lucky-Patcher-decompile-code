package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import p123.C4179;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0400 extends View {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f1466;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private View f1467;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f1468;

    public View getContent() {
        return this.f1467;
    }

    public int getEmptyVisibility() {
        return this.f1468;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f1466 == i) {
            return;
        }
        View view = this.f1467;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C0368) this.f1467.getLayoutParams()).f1241 = false;
            this.f1467 = null;
        }
        this.f1466 = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f1468 = i;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m1275(ConstraintLayout constraintLayout) {
        if (this.f1467 == null) {
            return;
        }
        ConstraintLayout.C0368 c0368 = (ConstraintLayout.C0368) getLayoutParams();
        ConstraintLayout.C0368 c03682 = (ConstraintLayout.C0368) this.f1467.getLayoutParams();
        c03682.f1253.m9351(0);
        C4179.EnumC4181 enumC4181M9392 = c0368.f1253.m9392();
        C4179.EnumC4181 enumC4181 = C4179.EnumC4181.FIXED;
        if (enumC4181M9392 != enumC4181) {
            c0368.f1253.m9352(c03682.f1253.m9372());
        }
        if (c0368.f1253.m9363() != enumC4181) {
            c0368.f1253.m9328(c03682.f1253.m9386());
        }
        c03682.f1253.m9351(8);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m1276(ConstraintLayout constraintLayout) {
        if (this.f1466 == -1 && !isInEditMode()) {
            setVisibility(this.f1468);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f1466);
        this.f1467 = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.C0368) viewFindViewById.getLayoutParams()).f1241 = true;
            this.f1467.setVisibility(0);
            setVisibility(0);
        }
    }
}
