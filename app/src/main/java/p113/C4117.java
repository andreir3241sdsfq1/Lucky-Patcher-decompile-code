package p113;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p113.C4126;

/* JADX INFO: renamed from: ˎ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4117 extends C4120 {

    /* JADX INFO: renamed from: ˎ.ʼ$ʻ, reason: contains not printable characters */
    class C4118 implements C4126.InterfaceC4127 {
        C4118() {
        }

        @Override // p113.C4126.InterfaceC4127
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo9048(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    C4117() {
    }

    @Override // p113.C4120, p113.InterfaceC4123
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void mo9047() {
        C4126.f11109 = new C4118();
    }
}
