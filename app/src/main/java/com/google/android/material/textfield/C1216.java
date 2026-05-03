package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.internal.C1169;
import com.google.android.material.textfield.TextInputLayout;
import org.tukaani.xz.common.Util;
import p028.C2377;
import p053.C2796;
import p053.C2798;
import p053.C2799;
import p053.C2803;
import p054.C2806;
import p060.C2841;
import p071.C2872;
import p071.C2879;
import p078.C2966;
import p102.C3968;

/* JADX INFO: renamed from: com.google.android.material.textfield.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1216 extends AbstractC1229 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static final boolean f4236;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final TextWatcher f4237;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final View.OnFocusChangeListener f4238;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final TextInputLayout.C1196 f4239;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private final TextInputLayout.InterfaceC1197 f4240;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    @SuppressLint({"ClickableViewAccessibility"})
    private final TextInputLayout.InterfaceC1198 f4241;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f4242;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f4243;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private long f4244;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private StateListDrawable f4245;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private C2872 f4246;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private AccessibilityManager f4247;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private ValueAnimator f4248;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private ValueAnimator f4249;

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʻ, reason: contains not printable characters */
    class C1217 extends C1169 {

        /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC1218 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ AutoCompleteTextView f4251;

            RunnableC1218(AutoCompleteTextView autoCompleteTextView) {
                this.f4251 = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f4251.isPopupShowing();
                C1216.this.m4709(zIsPopupShowing);
                C1216.this.f4242 = zIsPopupShowing;
            }
        }

        C1217() {
        }

        @Override // com.google.android.material.internal.C1169, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewM4736 = C1216.m4736(C1216.this.f4265.getEditText());
            if (C1216.this.f4247.isTouchExplorationEnabled() && C1216.m4710(autoCompleteTextViewM4736) && !C1216.this.f4267.hasFocus()) {
                autoCompleteTextViewM4736.dismissDropDown();
            }
            autoCompleteTextViewM4736.post(new RunnableC1218(autoCompleteTextViewM4736));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʼ, reason: contains not printable characters */
    class C1219 implements ValueAnimator.AnimatorUpdateListener {
        C1219() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1216.this.f4267.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʽ, reason: contains not printable characters */
    class ViewOnFocusChangeListenerC1220 implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC1220() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            C1216.this.f4265.setEndIconActivated(z);
            if (z) {
                return;
            }
            C1216.this.m4709(false);
            C1216.this.f4242 = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʾ, reason: contains not printable characters */
    class C1221 extends TextInputLayout.C1196 {
        C1221(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.C1196, p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            if (!C1216.m4710(C1216.this.f4265.getEditText())) {
                c3968.m8734(Spinner.class.getName());
            }
            if (c3968.m8775()) {
                c3968.m8744(null);
            }
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˉ */
        public void mo3339(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3339(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewM4736 = C1216.m4736(C1216.this.f4265.getEditText());
            if (accessibilityEvent.getEventType() == 1 && C1216.this.f4247.isTouchExplorationEnabled() && !C1216.m4710(C1216.this.f4265.getEditText())) {
                C1216.this.m4724(autoCompleteTextViewM4736);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ʿ, reason: contains not printable characters */
    class C1222 implements TextInputLayout.InterfaceC1197 {
        C1222() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1197
        /* JADX INFO: renamed from: ʻ */
        public void mo4681(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewM4736 = C1216.m4736(textInputLayout.getEditText());
            C1216.this.m4713(autoCompleteTextViewM4736);
            C1216.this.m4733(autoCompleteTextViewM4736);
            C1216.this.m4711(autoCompleteTextViewM4736);
            autoCompleteTextViewM4736.setThreshold(0);
            autoCompleteTextViewM4736.removeTextChangedListener(C1216.this.f4237);
            autoCompleteTextViewM4736.addTextChangedListener(C1216.this.f4237);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C1216.m4710(autoCompleteTextViewM4736)) {
                C2377.m6326(C1216.this.f4267, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(C1216.this.f4239);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˆ, reason: contains not printable characters */
    class C1223 implements TextInputLayout.InterfaceC1198 {

        /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˆ$ʻ, reason: contains not printable characters */
        class RunnableC1224 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ AutoCompleteTextView f4258;

            RunnableC1224(AutoCompleteTextView autoCompleteTextView) {
                this.f4258 = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f4258.removeTextChangedListener(C1216.this.f4237);
            }
        }

        C1223() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1198
        /* JADX INFO: renamed from: ʻ */
        public void mo4682(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new RunnableC1224(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == C1216.this.f4238) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (C1216.f4236) {
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˈ, reason: contains not printable characters */
    class ViewOnClickListenerC1225 implements View.OnClickListener {
        ViewOnClickListenerC1225() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1216.this.m4724((AutoCompleteTextView) C1216.this.f4265.getEditText());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˉ, reason: contains not printable characters */
    class ViewOnTouchListenerC1226 implements View.OnTouchListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ AutoCompleteTextView f4261;

        ViewOnTouchListenerC1226(AutoCompleteTextView autoCompleteTextView) {
            this.f4261 = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (C1216.this.m4708()) {
                    C1216.this.f4242 = false;
                }
                C1216.this.m4724(this.f4261);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˊ, reason: contains not printable characters */
    class C1227 implements AutoCompleteTextView.OnDismissListener {
        C1227() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            C1216.this.f4242 = true;
            C1216.this.f4244 = System.currentTimeMillis();
            C1216.this.m4709(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.ˆ$ˋ, reason: contains not printable characters */
    class C1228 extends AnimatorListenerAdapter {
        C1228() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1216 c1216 = C1216.this;
            c1216.f4267.setChecked(c1216.f4243);
            C1216.this.f4249.start();
        }
    }

    static {
        f4236 = Build.VERSION.SDK_INT >= 21;
    }

    C1216(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f4237 = new C1217();
        this.f4238 = new ViewOnFocusChangeListenerC1220();
        this.f4239 = new C1221(this.f4265);
        this.f4240 = new C1222();
        this.f4241 = new C1223();
        this.f4242 = false;
        this.f4243 = false;
        this.f4244 = Util.VLI_MAX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public boolean m4708() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f4244;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public void m4709(boolean z) {
        if (this.f4243 != z) {
            this.f4243 = z;
            this.f4249.cancel();
            this.f4248.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static boolean m4710(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public void m4711(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC1226(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f4238);
        if (f4236) {
            autoCompleteTextView.setOnDismissListener(new C1227());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void m4713(AutoCompleteTextView autoCompleteTextView) {
        if (f4236) {
            int boxBackgroundMode = this.f4265.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f4246);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f4245);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public void m4724(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (m4708()) {
            this.f4242 = false;
        }
        if (this.f4242) {
            this.f4242 = false;
            return;
        }
        if (f4236) {
            m4709(!this.f4243);
        } else {
            this.f4243 = !this.f4243;
            this.f4267.toggle();
        }
        if (!this.f4243) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private C2872 m4727(float f, float f2, float f3, int i) {
        C2879 c2879M7738 = C2879.m7696().m7742(f).m7735(f).m7745(f2).m7749(f2).m7738();
        C2872 c2872M7645 = C2872.m7645(this.f4266, f3);
        c2872M7645.setShapeAppearanceModel(c2879M7738);
        c2872M7645.m7655(0, i, 0, i);
        return c2872M7645;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m4729() {
        this.f4249 = m4737(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM4737 = m4737(50, 1.0f, 0.0f);
        this.f4248 = valueAnimatorM4737;
        valueAnimatorM4737.addListener(new C1228());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public void m4733(AutoCompleteTextView autoCompleteTextView) {
        if (m4710(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f4265.getBoxBackgroundMode();
        C2872 boxBackground = this.f4265.getBoxBackground();
        int iM7571 = C2841.m7571(autoCompleteTextView, C2796.f8155);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            m4735(autoCompleteTextView, iM7571, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            m4734(autoCompleteTextView, iM7571, iArr, boxBackground);
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m4734(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2872 c2872) {
        int boxBackgroundColor = this.f4265.getBoxBackgroundColor();
        int[] iArr2 = {C2841.m7574(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f4236) {
            C2377.m6318(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), c2872, c2872));
            return;
        }
        C2872 c28722 = new C2872(c2872.m7654());
        c28722.m7673(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2872, c28722});
        int iM6343 = C2377.m6343(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int iM6361 = C2377.m6361(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        C2377.m6318(autoCompleteTextView, layerDrawable);
        C2377.m6329(autoCompleteTextView, iM6343, paddingTop, iM6361, paddingBottom);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m4735(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2872 c2872) {
        LayerDrawable layerDrawable;
        int iM7571 = C2841.m7571(autoCompleteTextView, C2796.f8159);
        C2872 c28722 = new C2872(c2872.m7654());
        int iM7574 = C2841.m7574(i, iM7571, 0.1f);
        c28722.m7673(new ColorStateList(iArr, new int[]{iM7574, 0}));
        if (f4236) {
            c28722.setTint(iM7571);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM7574, iM7571});
            C2872 c28723 = new C2872(c2872.m7654());
            c28723.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c28722, c28723), c2872});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{c28722, c2872});
        }
        C2377.m6318(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static AutoCompleteTextView m4736(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private ValueAnimator m4737(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(C2806.f8726);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new C1219());
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʻ */
    void mo4695() {
        float dimensionPixelOffset = this.f4266.getResources().getDimensionPixelOffset(C2798.f8208);
        float dimensionPixelOffset2 = this.f4266.getResources().getDimensionPixelOffset(C2798.f8200);
        int dimensionPixelOffset3 = this.f4266.getResources().getDimensionPixelOffset(C2798.f8206);
        C2872 c2872M4727 = m4727(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        C2872 c2872M47272 = m4727(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f4246 = c2872M4727;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f4245 = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, c2872M4727);
        this.f4245.addState(new int[0], c2872M47272);
        this.f4265.setEndIconDrawable(C2966.m7943(this.f4266, f4236 ? C2799.f8233 : C2799.f8234));
        TextInputLayout textInputLayout = this.f4265;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2803.f8307));
        this.f4265.setEndIconOnClickListener(new ViewOnClickListenerC1225());
        this.f4265.m4671(this.f4240);
        this.f4265.m4672(this.f4241);
        m4729();
        this.f4247 = (AccessibilityManager) this.f4266.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    boolean mo4738(int i) {
        return i != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC1229
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    boolean mo4739() {
        return true;
    }
}
