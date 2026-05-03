package com.google.android.material.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.google.android.material.internal.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1136 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final ThreadLocal<Matrix> f3993 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final ThreadLocal<RectF> f3994 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static void m4472(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m4474(viewGroup, view, rect);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static void m4473(ViewParent viewParent, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            m4473(viewParent, (View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (view.getMatrix().isIdentity()) {
            return;
        }
        matrix.preConcat(view.getMatrix());
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m4474(ViewGroup viewGroup, View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = f3993;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        m4473(viewGroup, view, matrix);
        ThreadLocal<RectF> threadLocal2 = f3994;
        RectF rectF = threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }
}
