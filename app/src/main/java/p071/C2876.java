package p071;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C1172;

/* JADX INFO: renamed from: ʽᵎ.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2876 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C2867 m7690(int i) {
        return i != 0 ? i != 1 ? m7691() : new C2868() : new C2878();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static C2867 m7691() {
        return new C2878();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static C2869 m7692() {
        return new C2869();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m7693(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof C2872) {
            ((C2872) background).m7682(f);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m7694(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C2872) {
            m7695(view, (C2872) background);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m7695(View view, C2872 c2872) {
        if (c2872.m7668()) {
            c2872.m7656(C1172.m4566(view));
        }
    }
}
