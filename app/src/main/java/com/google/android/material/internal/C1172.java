package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import p028.C2377;
import p028.C2426;
import p028.InterfaceC2368;

/* JADX INFO: renamed from: com.google.android.material.internal.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1172 {

    /* JADX INFO: renamed from: com.google.android.material.internal.ᵢ$ʻ, reason: contains not printable characters */
    static class C1173 implements InterfaceC2368 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ InterfaceC1175 f4076;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C1176 f4077;

        C1173(InterfaceC1175 interfaceC1175, C1176 c1176) {
            this.f4076 = interfaceC1175;
            this.f4077 = c1176;
        }

        @Override // p028.InterfaceC2368
        /* JADX INFO: renamed from: ʻ */
        public C2426 mo271(View view, C2426 c2426) {
            return this.f4076.mo3821(view, c2426, new C1176(this.f4077));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ᵢ$ʼ, reason: contains not printable characters */
    static class ViewOnAttachStateChangeListenerC1174 implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC1174() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C2377.m6312(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ᵢ$ʽ, reason: contains not printable characters */
    public interface InterfaceC1175 {
        /* JADX INFO: renamed from: ʻ */
        C2426 mo3821(View view, C2426 c2426, C1176 c1176);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m4564(View view, InterfaceC1175 interfaceC1175) {
        C2377.m6328(view, new C1173(interfaceC1175, new C1176(C2377.m6343(view), view.getPaddingTop(), C2377.m6361(view), view.getPaddingBottom())));
        m4569(view);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static float m4565(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static float m4566(View view) {
        float fM6376 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM6376 += C2377.m6376((View) parent);
        }
        return fM6376;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean m4567(View view) {
        return C2377.m6297(view) == 1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static PorterDuff.Mode m4568(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m4569(View view) {
        if (C2377.m6373(view)) {
            C2377.m6312(view);
        } else {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1174());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ᵢ$ʾ, reason: contains not printable characters */
    public static class C1176 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f4078;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public int f4079;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public int f4080;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public int f4081;

        public C1176(int i, int i2, int i3, int i4) {
            this.f4078 = i;
            this.f4079 = i2;
            this.f4080 = i3;
            this.f4081 = i4;
        }

        public C1176(C1176 c1176) {
            this.f4078 = c1176.f4078;
            this.f4079 = c1176.f4079;
            this.f4080 = c1176.f4080;
            this.f4081 = c1176.f4081;
        }
    }
}
