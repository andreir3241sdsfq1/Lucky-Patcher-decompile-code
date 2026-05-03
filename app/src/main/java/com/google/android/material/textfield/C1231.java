package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C0194;
import androidx.core.widget.C0563;
import java.util.ArrayList;
import java.util.List;
import p028.C2377;
import p053.C2798;
import p053.C2800;
import p054.C2806;
import p054.C2807;
import p068.C2852;

/* JADX INFO: renamed from: com.google.android.material.textfield.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1231 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f4268;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final TextInputLayout f4269;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private LinearLayout f4270;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f4271;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private FrameLayout f4272;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Animator f4273;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final float f4274;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f4275;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f4276;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private CharSequence f4277;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f4278;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private TextView f4279;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private CharSequence f4280;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private int f4281;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private ColorStateList f4282;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private CharSequence f4283;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f4284;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private TextView f4285;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int f4286;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private ColorStateList f4287;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private Typeface f4288;

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˊ$ʻ, reason: contains not printable characters */
    class C1232 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f4289;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f4290;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f4291;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ TextView f4292;

        C1232(int i, TextView textView, int i2, TextView textView2) {
            this.f4289 = i;
            this.f4290 = textView;
            this.f4291 = i2;
            this.f4292 = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1231.this.f4275 = this.f4289;
            C1231.this.f4273 = null;
            TextView textView = this.f4290;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f4291 == 1 && C1231.this.f4279 != null) {
                    C1231.this.f4279.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f4292;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f4292.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f4292;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public C1231(TextInputLayout textInputLayout) {
        this.f4268 = textInputLayout.getContext();
        this.f4269 = textInputLayout;
        this.f4274 = r0.getResources().getDimensionPixelSize(C2798.f8199);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean m4744() {
        return (this.f4270 == null || this.f4269.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private void m4745(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private void m4746(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m4747(List<Animator> list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            list.add(m4748(textView, i3 == i));
            if (i3 == i) {
                list.add(m4749(textView));
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ObjectAnimator m4748(TextView textView, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(C2806.f8726);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ObjectAnimator m4749(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f4274, 0.0f);
        objectAnimatorOfFloat.setDuration(217L);
        objectAnimatorOfFloat.setInterpolator(C2806.f8729);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean m4750(TextView textView, CharSequence charSequence) {
        return C2377.m6375(this.f4269) && this.f4269.isEnabled() && !(this.f4276 == this.f4275 && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private void m4751(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f4273 = animatorSet;
            ArrayList arrayList = new ArrayList();
            m4747(arrayList, this.f4284, this.f4285, 2, i, i2);
            m4747(arrayList, this.f4278, this.f4279, 1, i, i2);
            C2807.m7515(animatorSet, arrayList);
            animatorSet.addListener(new C1232(i2, m4752(i), i, m4752(i2)));
            animatorSet.start();
        } else {
            m4753(i, i2);
        }
        this.f4269.m4668();
        this.f4269.m4669(z);
        this.f4269.m4670();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private TextView m4752(int i) {
        if (i == 1) {
            return this.f4279;
        }
        if (i != 2) {
            return null;
        }
        return this.f4285;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private void m4753(int i, int i2) {
        TextView textViewM4752;
        TextView textViewM47522;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (textViewM47522 = m4752(i2)) != null) {
            textViewM47522.setVisibility(0);
            textViewM47522.setAlpha(1.0f);
        }
        if (i != 0 && (textViewM4752 = m4752(i)) != null) {
            textViewM4752.setVisibility(4);
            if (i == 1) {
                textViewM4752.setText((CharSequence) null);
            }
        }
        this.f4275 = i2;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int m4754(boolean z, int i, int i2) {
        return z ? this.f4268.getResources().getDimensionPixelSize(i) : i2;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean m4755(int i) {
        return (i != 1 || this.f4279 == null || TextUtils.isEmpty(this.f4277)) ? false : true;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    void m4756(boolean z) {
        if (this.f4278 == z) {
            return;
        }
        m4763();
        if (z) {
            C0194 c0194 = new C0194(this.f4268);
            this.f4279 = c0194;
            c0194.setId(C2800.f8252);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f4279.setTextAlignment(5);
            }
            Typeface typeface = this.f4288;
            if (typeface != null) {
                this.f4279.setTypeface(typeface);
            }
            m4758(this.f4281);
            m4757(this.f4282);
            m4775(this.f4280);
            this.f4279.setVisibility(4);
            C2377.m6317(this.f4279, 1);
            m4759(this.f4279, 0);
        } else {
            m4776();
            m4781(this.f4279, 0);
            this.f4279 = null;
            this.f4269.m4668();
            this.f4269.m4670();
        }
        this.f4278 = z;
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    void m4757(ColorStateList colorStateList) {
        this.f4282 = colorStateList;
        TextView textView = this.f4279;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    void m4758(int i) {
        this.f4281 = i;
        TextView textView = this.f4279;
        if (textView != null) {
            this.f4269.m4666(textView, i);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    void m4759(TextView textView, int i) {
        if (this.f4270 == null && this.f4272 == null) {
            LinearLayout linearLayout = new LinearLayout(this.f4268);
            this.f4270 = linearLayout;
            linearLayout.setOrientation(0);
            this.f4269.addView(this.f4270, -1, -2);
            this.f4272 = new FrameLayout(this.f4268);
            this.f4270.addView(this.f4272, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f4269.getEditText() != null) {
                m4761();
            }
        }
        if (m4778(i)) {
            this.f4272.setVisibility(0);
            this.f4272.addView(textView);
        } else {
            this.f4270.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f4270.setVisibility(0);
        this.f4271++;
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    void m4760(boolean z) {
        if (this.f4284 == z) {
            return;
        }
        m4763();
        if (z) {
            C0194 c0194 = new C0194(this.f4268);
            this.f4285 = c0194;
            c0194.setId(C2800.f8250);
            if (Build.VERSION.SDK_INT >= 17) {
                this.f4285.setTextAlignment(5);
            }
            Typeface typeface = this.f4288;
            if (typeface != null) {
                this.f4285.setTypeface(typeface);
            }
            this.f4285.setVisibility(4);
            C2377.m6317(this.f4285, 1);
            m4762(this.f4286);
            m4771(this.f4287);
            m4759(this.f4285, 1);
        } else {
            m4777();
            m4781(this.f4285, 1);
            this.f4285 = null;
            this.f4269.m4668();
            this.f4269.m4670();
        }
        this.f4284 = z;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    void m4761() {
        if (m4744()) {
            EditText editText = this.f4269.getEditText();
            boolean zM7599 = C2852.m7599(this.f4268);
            LinearLayout linearLayout = this.f4270;
            int i = C2798.f8222;
            C2377.m6329(linearLayout, m4754(zM7599, i, C2377.m6343(editText)), m4754(zM7599, C2798.f8224, this.f4268.getResources().getDimensionPixelSize(C2798.f8220)), m4754(zM7599, i, C2377.m6361(editText)), 0);
        }
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    void m4762(int i) {
        this.f4286 = i;
        TextView textView = this.f4285;
        if (textView != null) {
            C0563.m1707(textView, i);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    void m4763() {
        Animator animator = this.f4273;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    void m4764(Typeface typeface) {
        if (typeface != this.f4288) {
            this.f4288 = typeface;
            m4745(this.f4279, typeface);
            m4745(this.f4285, typeface);
        }
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    void m4765(CharSequence charSequence) {
        m4763();
        this.f4277 = charSequence;
        this.f4279.setText(charSequence);
        int i = this.f4275;
        if (i != 1) {
            this.f4276 = 1;
        }
        m4751(i, this.f4276, m4750(this.f4279, charSequence));
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean m4766() {
        return m4755(this.f4276);
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    void m4767(CharSequence charSequence) {
        m4763();
        this.f4283 = charSequence;
        this.f4285.setText(charSequence);
        int i = this.f4275;
        if (i != 2) {
            this.f4276 = 2;
        }
        m4751(i, this.f4276, m4750(this.f4285, charSequence));
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    CharSequence m4768() {
        return this.f4280;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    CharSequence m4769() {
        return this.f4277;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    int m4770() {
        TextView textView = this.f4279;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    void m4771(ColorStateList colorStateList) {
        this.f4287 = colorStateList;
        TextView textView = this.f4285;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    ColorStateList m4772() {
        TextView textView = this.f4279;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    CharSequence m4773() {
        return this.f4283;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    int m4774() {
        TextView textView = this.f4285;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    void m4775(CharSequence charSequence) {
        this.f4280 = charSequence;
        TextView textView = this.f4279;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    void m4776() {
        this.f4277 = null;
        m4763();
        if (this.f4275 == 1) {
            if (!this.f4284 || TextUtils.isEmpty(this.f4283)) {
                this.f4276 = 0;
            } else {
                this.f4276 = 2;
            }
        }
        m4751(this.f4275, this.f4276, m4750(this.f4279, null));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    void m4777() {
        m4763();
        int i = this.f4275;
        if (i == 2) {
            this.f4276 = 0;
        }
        m4751(i, this.f4276, m4750(this.f4285, null));
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    boolean m4778(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    boolean m4779() {
        return this.f4278;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    boolean m4780() {
        return this.f4284;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    void m4781(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f4270 == null) {
            return;
        }
        if (!m4778(i) || (frameLayout = this.f4272) == null) {
            this.f4270.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f4271 - 1;
        this.f4271 = i2;
        m4746(this.f4270, i2);
    }
}
