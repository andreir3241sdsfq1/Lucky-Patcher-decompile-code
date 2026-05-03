package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import p052.C2788;
import p052.C2790;
import p052.C2791;
import p052.C2793;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0307 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f1104;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final View f1105;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final TextView f1106;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final WindowManager.LayoutParams f1107;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final Rect f1108;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final int[] f1109;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final int[] f1110;

    C0307(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1107 = layoutParams;
        this.f1108 = new Rect();
        this.f1109 = new int[2];
        this.f1110 = new int[2];
        this.f1104 = context;
        View viewInflate = LayoutInflater.from(context).inflate(C2791.f7869, (ViewGroup) null);
        this.f1105 = viewInflate;
        this.f1106 = (TextView) viewInflate.findViewById(C2790.f7843);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C2793.f7883;
        layoutParams.flags = 24;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m1058(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1104.getResources().getDimensionPixelOffset(C2788.f7761);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1104.getResources().getDimensionPixelOffset(C2788.f7760);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1104.getResources().getDimensionPixelOffset(z ? C2788.f7763 : C2788.f7762);
        View viewM1059 = m1059(view);
        if (viewM1059 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewM1059.getWindowVisibleDisplayFrame(this.f1108);
        Rect rect = this.f1108;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1104.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1108.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewM1059.getLocationOnScreen(this.f1110);
        view.getLocationOnScreen(this.f1109);
        int[] iArr = this.f1109;
        int i4 = iArr[0];
        int[] iArr2 = this.f1110;
        int i5 = i4 - iArr2[0];
        iArr[0] = i5;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i5 + i) - (viewM1059.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1105.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f1105.getMeasuredHeight();
        int i6 = this.f1109[1];
        int i7 = ((i3 + i6) - dimensionPixelOffset3) - measuredHeight;
        int i8 = i6 + height + dimensionPixelOffset3;
        if (z) {
            if (i7 >= 0) {
                layoutParams.y = i7;
                return;
            } else {
                layoutParams.y = i8;
                return;
            }
        }
        if (measuredHeight + i8 <= this.f1108.height()) {
            layoutParams.y = i8;
        } else {
            layoutParams.y = i7;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static View m1059(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    void m1060() {
        if (m1061()) {
            ((WindowManager) this.f1104.getSystemService("window")).removeView(this.f1105);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean m1061() {
        return this.f1105.getParent() != null;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m1062(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (m1061()) {
            m1060();
        }
        this.f1106.setText(charSequence);
        m1058(view, i, i2, z, this.f1107);
        ((WindowManager) this.f1104.getSystemService("window")).addView(this.f1105, this.f1107);
    }
}
