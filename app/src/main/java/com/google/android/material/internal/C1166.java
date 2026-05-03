package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p068.AbstractC2857;
import p068.C2853;

/* JADX INFO: renamed from: com.google.android.material.internal.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1166 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float f4069;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private C2853 f4072;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final TextPaint f4067 = new TextPaint(1);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final AbstractC2857 f4068 = new C1167();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f4070 = true;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private WeakReference<InterfaceC1168> f4071 = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.google.android.material.internal.ᐧ$ʻ, reason: contains not printable characters */
    class C1167 extends AbstractC2857 {
        C1167() {
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʻ */
        public void mo3951(int i) {
            C1166.this.f4070 = true;
            InterfaceC1168 interfaceC1168 = (InterfaceC1168) C1166.this.f4071.get();
            if (interfaceC1168 != null) {
                interfaceC1168.mo4017();
            }
        }

        @Override // p068.AbstractC2857
        /* JADX INFO: renamed from: ʼ */
        public void mo3952(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C1166.this.f4070 = true;
            InterfaceC1168 interfaceC1168 = (InterfaceC1168) C1166.this.f4071.get();
            if (interfaceC1168 != null) {
                interfaceC1168.mo4017();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ᐧ$ʼ, reason: contains not printable characters */
    public interface InterfaceC1168 {
        int[] getState();

        boolean onStateChange(int[] iArr);

        /* JADX INFO: renamed from: ʻ */
        void mo4017();
    }

    public C1166(InterfaceC1168 interfaceC1168) {
        m4548(interfaceC1168);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private float m4544(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f4067.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C2853 m4545() {
        return this.f4072;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public TextPaint m4546() {
        return this.f4067;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public float m4547(String str) {
        if (!this.f4070) {
            return this.f4069;
        }
        float fM4544 = m4544(str);
        this.f4069 = fM4544;
        this.f4070 = false;
        return fM4544;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m4548(InterfaceC1168 interfaceC1168) {
        this.f4071 = new WeakReference<>(interfaceC1168);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m4549(C2853 c2853, Context context) {
        if (this.f4072 != c2853) {
            this.f4072 = c2853;
            if (c2853 != null) {
                c2853.m7611(context, this.f4067, this.f4068);
                InterfaceC1168 interfaceC1168 = this.f4071.get();
                if (interfaceC1168 != null) {
                    this.f4067.drawableState = interfaceC1168.getState();
                }
                c2853.m7610(context, this.f4067, this.f4068);
                this.f4070 = true;
            }
            InterfaceC1168 interfaceC11682 = this.f4071.get();
            if (interfaceC11682 != null) {
                interfaceC11682.mo4017();
                interfaceC11682.onStateChange(interfaceC11682.getState());
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m4550(boolean z) {
        this.f4070 = z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m4551(Context context) {
        this.f4072.m7610(context, this.f4067, this.f4068);
    }
}
