package p113;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p113.C4126;

/* JADX INFO: renamed from: ˎ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4120 implements InterfaceC4123 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final RectF f11095 = new RectF();

    /* JADX INFO: renamed from: ˎ.ʾ$ʻ, reason: contains not printable characters */
    class C4121 implements C4126.InterfaceC4127 {
        C4121() {
        }

        @Override // p113.C4126.InterfaceC4127
        /* JADX INFO: renamed from: ʻ */
        public void mo9048(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float fWidth = (rectF.width() - f2) - 1.0f;
            float fHeight = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                C4120.this.f11095.set(f4, f4, f3, f3);
                int iSave = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(C4120.this.f11095, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C4120.this.f11095, 180.0f, 90.0f, true, paint);
                canvas.translate(fHeight, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C4120.this.f11095, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C4120.this.f11095, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(iSave);
                float f5 = (rectF.left + f3) - 1.0f;
                float f6 = rectF.top;
                canvas.drawRect(f5, f6, (rectF.right - f3) + 1.0f, f6 + f3, paint);
                float f7 = (rectF.left + f3) - 1.0f;
                float f8 = rectF.bottom;
                canvas.drawRect(f7, f8 - f3, (rectF.right - f3) + 1.0f, f8, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    C4120() {
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C4126 m9063(InterfaceC4122 interfaceC4122) {
        return (C4126) interfaceC4122.m9068();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʻ */
    public void mo9050(InterfaceC4122 interfaceC4122, float f) {
        m9063(interfaceC4122).m9099(f);
        m9064(interfaceC4122);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʼ */
    public void mo9051(InterfaceC4122 interfaceC4122, ColorStateList colorStateList) {
        m9063(interfaceC4122).m9097(colorStateList);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʽ */
    public ColorStateList mo9052(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9089();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʾ */
    public void mo9053(InterfaceC4122 interfaceC4122) {
        m9063(interfaceC4122).m9096(interfaceC4122.m9070());
        m9064(interfaceC4122);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʿ */
    public float mo9054(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9095();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˆ */
    public void mo9055(InterfaceC4122 interfaceC4122, float f) {
        m9063(interfaceC4122).m9100(f);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˈ */
    public float mo9056(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9094();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˉ */
    public float mo9057(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9093();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˋ */
    public float mo9059(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9092();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˎ */
    public void mo9047() {
        C4126.f11109 = new C4121();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˏ */
    public void mo9060(InterfaceC4122 interfaceC4122, float f) {
        m9063(interfaceC4122).m9098(f);
        m9064(interfaceC4122);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˑ */
    public float mo9061(InterfaceC4122 interfaceC4122) {
        return m9063(interfaceC4122).m9090();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m9064(InterfaceC4122 interfaceC4122) {
        Rect rect = new Rect();
        m9063(interfaceC4122).m9091(rect);
        interfaceC4122.m9069((int) Math.ceil(mo9056(interfaceC4122)), (int) Math.ceil(mo9057(interfaceC4122)));
        interfaceC4122.m9065(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˊ */
    public void mo9058(InterfaceC4122 interfaceC4122) {
    }
}
