package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C0194;
import androidx.appcompat.widget.C0224;
import androidx.appcompat.widget.C0298;
import androidx.appcompat.widget.C0336;
import androidx.core.widget.C0563;
import com.google.android.material.internal.C1133;
import com.google.android.material.internal.C1136;
import com.google.android.material.internal.C1170;
import com.google.android.material.internal.C1172;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import net.lingala.zip4j.util.InternalZipConstants;
import p001.C1825;
import p028.C2377;
import p028.C2447;
import p028.C2495;
import p053.C2796;
import p053.C2797;
import p053.C2798;
import p053.C2800;
import p053.C2802;
import p053.C2803;
import p053.C2804;
import p053.C2805;
import p054.C2806;
import p060.C2841;
import p068.C2852;
import p071.C2872;
import p071.C2879;
import p073.C2903;
import p078.C2966;
import p102.C3968;
import p104.AbstractC4043;
import p131.C4362;
import p139.C4470;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    private static final int f4118 = C2804.f8325;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private CharSequence f4119;

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    private boolean f4120;

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private Drawable f4121;

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private int f4122;

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private View.OnLongClickListener f4123;

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private final LinkedHashSet<InterfaceC1197> f4124;

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private int f4125;

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    private final SparseArray<AbstractC1229> f4126;

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private final CheckableImageButton f4127;

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private final LinkedHashSet<InterfaceC1198> f4128;

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private ColorStateList f4129;

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private boolean f4130;

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private PorterDuff.Mode f4131;

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private boolean f4132;

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private Drawable f4133;

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private int f4134;

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    private Drawable f4135;

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private View.OnLongClickListener f4136;

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private View.OnLongClickListener f4137;

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private final CheckableImageButton f4138;

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    private ColorStateList f4139;

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private ColorStateList f4140;

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private ColorStateList f4141;

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private int f4142;

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    private int f4143;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final FrameLayout f4144;

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private int f4145;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private C2872 f4146;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    private ColorStateList f4147;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private int f4148;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private int f4149;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private int f4150;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private int f4151;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private int f4152;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    private boolean f4153;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    final C1133 f4154;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    private boolean f4155;

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    private boolean f4156;

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    private ValueAnimator f4157;

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    private boolean f4158;

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    private boolean f4159;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final LinearLayout f4160;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f4161;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final LinearLayout f4162;

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private C2879 f4163;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final FrameLayout f4164;

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private C2872 f4165;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    EditText f4166;

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private int f4167;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private CharSequence f4168;

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private int f4169;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f4170;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private int f4171;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f4172;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private int f4173;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final C1231 f4174;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private int f4175;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f4176;

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private int f4177;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f4178;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private int f4179;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private boolean f4180;

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private int f4181;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private TextView f4182;

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private final Rect f4183;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f4184;

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private final int f4185;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private int f4186;

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    private boolean f4187;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private CharSequence f4188;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private final TextView f4189;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f4190;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private boolean f4191;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private TextView f4192;

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private final RectF f4193;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private ColorStateList f4194;

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    private final Rect f4195;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int f4196;

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private Typeface f4197;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private ColorStateList f4198;

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private final CheckableImageButton f4199;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private ColorStateList f4200;

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    private ColorStateList f4201;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private CharSequence f4202;

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private PorterDuff.Mode f4203;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final TextView f4204;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private CharSequence f4205;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ʻ, reason: contains not printable characters */
    class C1192 implements TextWatcher {
        C1192() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.m4669(!r0.f4159);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f4176) {
                textInputLayout.m4667(editable.length());
            }
            if (TextInputLayout.this.f4190) {
                TextInputLayout.this.m4623(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ʼ, reason: contains not printable characters */
    class RunnableC1193 implements Runnable {
        RunnableC1193() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f4127.performClick();
            TextInputLayout.this.f4127.jumpDrawablesToCurrentState();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ʽ, reason: contains not printable characters */
    class RunnableC1194 implements Runnable {
        RunnableC1194() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f4166.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ʾ, reason: contains not printable characters */
    class C1195 implements ValueAnimator.AnimatorUpdateListener {
        C1195() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f4154.m4442(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ʿ, reason: contains not printable characters */
    public static class C1196 extends C2447 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private final TextInputLayout f4210;

        public C1196(TextInputLayout textInputLayout) {
            this.f4210 = textInputLayout;
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            EditText editText = this.f4210.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f4210.getHint();
            CharSequence error = this.f4210.getError();
            CharSequence placeholderText = this.f4210.getPlaceholderText();
            int counterMaxLength = this.f4210.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f4210.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean z = !zIsEmpty;
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(hint);
            boolean z4 = !this.f4210.m4677();
            boolean z5 = !TextUtils.isEmpty(error);
            if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
                z2 = false;
            }
            String string = z3 ? hint.toString() : "";
            if (z) {
                c3968.m8760(text);
            } else if (!TextUtils.isEmpty(string)) {
                c3968.m8760(string);
                if (z4 && placeholderText != null) {
                    c3968.m8760(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c3968.m8760(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c3968.m8744(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    c3968.m8760(string);
                }
                c3968.m8754(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c3968.m8746(counterMaxLength);
            if (z2) {
                if (!z5) {
                    error = counterOverflowDescription;
                }
                c3968.m8740(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(C2800.f8250);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ˆ, reason: contains not printable characters */
    public interface InterfaceC1197 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo4681(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ˈ, reason: contains not printable characters */
    public interface InterfaceC1198 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void mo4682(TextInputLayout textInputLayout, int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ˉ, reason: contains not printable characters */
    static class C1199 extends AbstractC4043 {
        public static final Parcelable.Creator<C1199> CREATOR = new C1200();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        CharSequence f4211;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        boolean f4212;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        CharSequence f4213;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        CharSequence f4214;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        CharSequence f4215;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ˉ$ʻ, reason: contains not printable characters */
        static class C1200 implements Parcelable.ClassLoaderCreator<C1199> {
            C1200() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1199 createFromParcel(Parcel parcel) {
                return new C1199(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1199 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C1199(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1199[] newArray(int i) {
                return new C1199[i];
            }
        }

        C1199(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f4211) + " hint=" + ((Object) this.f4213) + " helperText=" + ((Object) this.f4214) + " placeholderText=" + ((Object) this.f4215) + "}";
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f4211, parcel, i);
            parcel.writeInt(this.f4212 ? 1 : 0);
            TextUtils.writeToParcel(this.f4213, parcel, i);
            TextUtils.writeToParcel(this.f4214, parcel, i);
            TextUtils.writeToParcel(this.f4215, parcel, i);
        }

        C1199(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.f4211 = (CharSequence) creator.createFromParcel(parcel);
            this.f4212 = parcel.readInt() == 1;
            this.f4213 = (CharSequence) creator.createFromParcel(parcel);
            this.f4214 = (CharSequence) creator.createFromParcel(parcel);
            this.f4215 = (CharSequence) creator.createFromParcel(parcel);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2796.f8150);
    }

    private AbstractC1229 getEndIconDelegate() {
        AbstractC1229 abstractC1229 = this.f4126.get(this.f4125);
        return abstractC1229 != null ? abstractC1229 : this.f4126.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f4138.getVisibility() == 0) {
            return this.f4138;
        }
        if (m4634() && m4673()) {
            return this.f4127;
        }
        return null;
    }

    private void setEditText(EditText editText) {
        if (this.f4166 != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f4125 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f4166 = editText;
        setMinWidth(this.f4170);
        setMaxWidth(this.f4172);
        m4654();
        setTextInputAccessibilityDelegate(new C1196(this));
        this.f4154.m4447(this.f4166.getTypeface());
        this.f4154.m4441(this.f4166.getTextSize());
        int gravity = this.f4166.getGravity();
        this.f4154.m4463((gravity & (-113)) | 48);
        this.f4154.m4468(gravity);
        this.f4166.addTextChangedListener(new C1192());
        if (this.f4140 == null) {
            this.f4140 = this.f4166.getHintTextColors();
        }
        if (this.f4191) {
            if (TextUtils.isEmpty(this.f4119)) {
                CharSequence hint = this.f4166.getHint();
                this.f4168 = hint;
                setHint(hint);
                this.f4166.setHint((CharSequence) null);
            }
            this.f4161 = true;
        }
        if (this.f4182 != null) {
            m4667(this.f4166.getText().length());
        }
        m4668();
        this.f4174.m4761();
        this.f4160.bringToFront();
        this.f4162.bringToFront();
        this.f4164.bringToFront();
        this.f4138.bringToFront();
        m4652();
        m4624();
        m4627();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m4619(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.f4138.setVisibility(z ? 0 : 8);
        this.f4164.setVisibility(z ? 8 : 0);
        m4627();
        if (m4634()) {
            return;
        }
        m4615();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f4119)) {
            return;
        }
        this.f4119 = charSequence;
        this.f4154.m4445(charSequence);
        if (this.f4153) {
            return;
        }
        m4657();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f4190 == z) {
            return;
        }
        if (z) {
            C0194 c0194 = new C0194(getContext());
            this.f4192 = c0194;
            c0194.setId(C2800.f8256);
            C2377.m6317(this.f4192, 1);
            setPlaceholderTextAppearance(this.f4196);
            setPlaceholderTextColor(this.f4194);
            m4635();
        } else {
            m4599();
            this.f4192 = null;
        }
        this.f4190 = z;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m4598(int i) {
        Iterator<InterfaceC1198> it = this.f4128.iterator();
        while (it.hasNext()) {
            it.next().mo4682(this, i);
        }
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    private void m4599() {
        TextView textView = this.f4192;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private void m4600() {
        if (m4606()) {
            C2377.m6318(this.f4166, this.f4146);
        }
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    private static void m4601(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM6357 = C2377.m6357(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zM6357 || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zM6357);
        checkableImageButton.setPressable(zM6357);
        checkableImageButton.setLongClickable(z);
        C2377.m6326(checkableImageButton, z2 ? 1 : 2);
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    private static void m4602(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m4601(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    private static void m4603(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m4601(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private boolean m4604() {
        return (this.f4138.getVisibility() == 0 || ((m4634() && m4673()) || this.f4205 != null)) && this.f4162.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    private boolean m4605() {
        return !(getStartIconDrawable() == null && this.f4202 == null) && this.f4160.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    private boolean m4606() {
        EditText editText = this.f4166;
        return (editText == null || this.f4146 == null || editText.getBackground() != null || this.f4171 == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    private void m4607() {
        TextView textView = this.f4192;
        if (textView == null || !this.f4190) {
            return;
        }
        textView.setText(this.f4188);
        this.f4192.setVisibility(0);
        this.f4192.bringToFront();
    }

    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters */
    private void m4608(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m4642();
            return;
        }
        Drawable drawableMutate = C4470.m10029(getEndIconDrawable()).mutate();
        C4470.m10025(drawableMutate, this.f4174.m4770());
        this.f4127.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters */
    private void m4609() {
        if (this.f4171 == 1) {
            if (C2852.m7600(getContext())) {
                this.f4169 = getResources().getDimensionPixelSize(C2798.f8218);
            } else if (C2852.m7599(getContext())) {
                this.f4169 = getResources().getDimensionPixelSize(C2798.f8216);
            }
        }
    }

    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters */
    private void m4610(Rect rect) {
        C2872 c2872 = this.f4165;
        if (c2872 != null) {
            int i = rect.bottom;
            c2872.setBounds(rect.left, i - this.f4179, rect.right, i);
        }
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    private void m4611() {
        if (this.f4182 != null) {
            EditText editText = this.f4166;
            m4667(editText == null ? 0 : editText.getText().length());
        }
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private static void m4612(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C2803.f8303 : C2803.f8302, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
    private void m4613() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f4182;
        if (textView != null) {
            m4666(textView, this.f4180 ? this.f4184 : this.f4186);
            if (!this.f4180 && (colorStateList2 = this.f4198) != null) {
                this.f4182.setTextColor(colorStateList2);
            }
            if (!this.f4180 || (colorStateList = this.f4200) == null) {
                return;
            }
            this.f4182.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
    private void m4614() {
        if (!m4650() || this.f4153 || this.f4167 == this.f4175) {
            return;
        }
        m4663();
        m4657();
    }

    /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
    private boolean m4615() {
        boolean z;
        if (this.f4166 == null) {
            return false;
        }
        boolean z2 = true;
        if (m4605()) {
            int measuredWidth = this.f4160.getMeasuredWidth() - this.f4166.getPaddingLeft();
            if (this.f4121 == null || this.f4122 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f4121 = colorDrawable;
                this.f4122 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM1694 = C0563.m1694(this.f4166);
            Drawable drawable = drawableArrM1694[0];
            Drawable drawable2 = this.f4121;
            if (drawable != drawable2) {
                C0563.m1702(this.f4166, drawable2, drawableArrM1694[1], drawableArrM1694[2], drawableArrM1694[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f4121 != null) {
                Drawable[] drawableArrM16942 = C0563.m1694(this.f4166);
                C0563.m1702(this.f4166, null, drawableArrM16942[1], drawableArrM16942[2], drawableArrM16942[3]);
                this.f4121 = null;
                z = true;
            }
            z = false;
        }
        if (m4604()) {
            int measuredWidth2 = this.f4189.getMeasuredWidth() - this.f4166.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + C2495.m6599((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrM16943 = C0563.m1694(this.f4166);
            Drawable drawable3 = this.f4133;
            if (drawable3 == null || this.f4134 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f4133 = colorDrawable2;
                    this.f4134 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrM16943[2];
                Drawable drawable5 = this.f4133;
                if (drawable4 != drawable5) {
                    this.f4135 = drawable4;
                    C0563.m1702(this.f4166, drawableArrM16943[0], drawableArrM16943[1], drawable5, drawableArrM16943[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f4134 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C0563.m1702(this.f4166, drawableArrM16943[0], drawableArrM16943[1], this.f4133, drawableArrM16943[3]);
            }
        } else {
            if (this.f4133 == null) {
                return z;
            }
            Drawable[] drawableArrM16944 = C0563.m1694(this.f4166);
            if (drawableArrM16944[2] == this.f4133) {
                C0563.m1702(this.f4166, drawableArrM16944[0], drawableArrM16944[1], this.f4135, drawableArrM16944[3]);
            } else {
                z2 = z;
            }
            this.f4133 = null;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private boolean m4616() {
        int iMax;
        if (this.f4166 == null || this.f4166.getMeasuredHeight() >= (iMax = Math.max(this.f4162.getMeasuredHeight(), this.f4160.getMeasuredHeight()))) {
            return false;
        }
        this.f4166.setMinimumHeight(iMax);
        return true;
    }

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private void m4617() {
        if (this.f4171 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f4144.getLayoutParams();
            int iM4658 = m4658();
            if (iM4658 != layoutParams.topMargin) {
                layoutParams.topMargin = iM4658;
                this.f4144.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private void m4619(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f4166;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f4166;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        boolean zM4766 = this.f4174.m4766();
        ColorStateList colorStateList2 = this.f4140;
        if (colorStateList2 != null) {
            this.f4154.m4456(colorStateList2);
            this.f4154.m4460(this.f4140);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f4140;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f4152) : this.f4152;
            this.f4154.m4456(ColorStateList.valueOf(colorForState));
            this.f4154.m4460(ColorStateList.valueOf(colorForState));
        } else if (zM4766) {
            this.f4154.m4456(this.f4174.m4772());
        } else if (this.f4180 && (textView = this.f4182) != null) {
            this.f4154.m4456(textView.getTextColors());
        } else if (z3 && (colorStateList = this.f4141) != null) {
            this.f4154.m4456(colorStateList);
        }
        if (z4 || !this.f4155 || (isEnabled() && z3)) {
            if (z2 || this.f4153) {
                m4664(z);
                return;
            }
            return;
        }
        if (z2 || !this.f4153) {
            m4633(z);
        }
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private void m4620(Canvas canvas) {
        if (this.f4191) {
            this.f4154.m4455(canvas);
        }
    }

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    private void m4621() {
        EditText editText;
        if (this.f4192 == null || (editText = this.f4166) == null) {
            return;
        }
        this.f4192.setGravity(editText.getGravity());
        this.f4192.setPadding(this.f4166.getCompoundPaddingLeft(), this.f4166.getCompoundPaddingTop(), this.f4166.getCompoundPaddingRight(), this.f4166.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private void m4622() {
        EditText editText = this.f4166;
        m4623(editText == null ? 0 : editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    public void m4623(int i) {
        if (i != 0 || this.f4153) {
            m4637();
        } else {
            m4607();
        }
    }

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private void m4624() {
        if (this.f4166 == null) {
            return;
        }
        C2377.m6329(this.f4204, m4679() ? 0 : C2377.m6343(this.f4166), this.f4166.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C2798.f8226), this.f4166.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private void m4625() {
        this.f4204.setVisibility((this.f4202 == null || m4677()) ? 8 : 0);
        m4615();
    }

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private void m4626(boolean z, boolean z2) {
        int defaultColor = this.f4147.getDefaultColor();
        int colorForState = this.f4147.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f4147.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.f4177 = colorForState2;
        } else if (z2) {
            this.f4177 = colorForState;
        } else {
            this.f4177 = defaultColor;
        }
    }

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    private void m4627() {
        if (this.f4166 == null) {
            return;
        }
        C2377.m6329(this.f4189, getContext().getResources().getDimensionPixelSize(C2798.f8226), this.f4166.getPaddingTop(), (m4673() || m4639()) ? 0 : C2377.m6361(this.f4166), this.f4166.getPaddingBottom());
    }

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    private void m4628() {
        int visibility = this.f4189.getVisibility();
        boolean z = (this.f4205 == null || m4677()) ? false : true;
        this.f4189.setVisibility(z ? 0 : 8);
        if (visibility != this.f4189.getVisibility()) {
            getEndIconDelegate().mo4696(z);
        }
        m4615();
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private void m4630(Canvas canvas) {
        C2872 c2872 = this.f4165;
        if (c2872 != null) {
            Rect bounds = c2872.getBounds();
            bounds.top = bounds.bottom - this.f4175;
            this.f4165.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    private int m4632(int i, boolean z) {
        int compoundPaddingLeft = i + this.f4166.getCompoundPaddingLeft();
        return (this.f4202 == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f4204.getMeasuredWidth()) + this.f4204.getPaddingLeft();
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    private void m4633(boolean z) {
        ValueAnimator valueAnimator = this.f4157;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f4157.cancel();
        }
        if (z && this.f4156) {
            m4674(0.0f);
        } else {
            this.f4154.m4442(0.0f);
        }
        if (m4650() && ((C1214) this.f4146).m4703()) {
            m4663();
        }
        this.f4153 = true;
        m4637();
        m4625();
        m4628();
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    private boolean m4634() {
        return this.f4125 != 0;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m4635() {
        TextView textView = this.f4192;
        if (textView != null) {
            this.f4144.addView(textView);
            this.f4192.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private void m4636() {
        if (this.f4166 == null || this.f4171 != 1) {
            return;
        }
        if (C2852.m7600(getContext())) {
            EditText editText = this.f4166;
            C2377.m6329(editText, C2377.m6343(editText), getResources().getDimensionPixelSize(C2798.f8214), C2377.m6361(this.f4166), getResources().getDimensionPixelSize(C2798.f8213));
        } else if (C2852.m7599(getContext())) {
            EditText editText2 = this.f4166;
            C2377.m6329(editText2, C2377.m6343(editText2), getResources().getDimensionPixelSize(C2798.f8211), C2377.m6361(this.f4166), getResources().getDimensionPixelSize(C2798.f8209));
        }
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private void m4637() {
        TextView textView = this.f4192;
        if (textView == null || !this.f4190) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f4192.setVisibility(4);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m4638() {
        C2872 c2872 = this.f4146;
        if (c2872 == null) {
            return;
        }
        c2872.setShapeAppearanceModel(this.f4163);
        if (m4660()) {
            this.f4146.m7658(this.f4175, this.f4177);
        }
        int iM4649 = m4649();
        this.f4181 = iM4649;
        this.f4146.m7673(ColorStateList.valueOf(iM4649));
        if (this.f4125 == 3) {
            this.f4166.getBackground().invalidateSelf();
        }
        m4640();
        invalidate();
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private boolean m4639() {
        return this.f4138.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m4640() {
        if (this.f4165 == null) {
            return;
        }
        if (m4661()) {
            this.f4165.m7673(ColorStateList.valueOf(this.f4177));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m4641(RectF rectF) {
        float f = rectF.left;
        int i = this.f4185;
        rectF.left = f - i;
        rectF.right += i;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private void m4642() {
        m4644(this.f4127, this.f4130, this.f4129, this.f4132, this.f4131);
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private boolean m4643() {
        return this.f4171 == 1 && (Build.VERSION.SDK_INT < 16 || this.f4166.getMinLines() <= 1);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m4644(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = C4470.m10029(drawable).mutate();
            if (z) {
                C4470.m10026(drawable, colorStateList);
            }
            if (z2) {
                C4470.m10027(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    private int[] m4645(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m4646() {
        m4644(this.f4199, this.f4187, this.f4201, this.f4120, this.f4203);
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    private int m4647(int i, boolean z) {
        int compoundPaddingRight = i - this.f4166.getCompoundPaddingRight();
        return (this.f4202 == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f4204.getMeasuredWidth() - this.f4204.getPaddingRight());
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private void m4648() {
        int i = this.f4171;
        if (i == 0) {
            this.f4146 = null;
            this.f4165 = null;
            return;
        }
        if (i == 1) {
            this.f4146 = new C2872(this.f4163);
            this.f4165 = new C2872();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f4171 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f4191 || (this.f4146 instanceof C1214)) {
                this.f4146 = new C2872(this.f4163);
            } else {
                this.f4146 = new C1214(this.f4163);
            }
            this.f4165 = null;
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private int m4649() {
        return this.f4171 == 1 ? C2841.m7573(C2841.m7572(this, C2796.f8159, 0), this.f4181) : this.f4181;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private boolean m4650() {
        return this.f4191 && !TextUtils.isEmpty(this.f4119) && (this.f4146 instanceof C1214);
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private Rect m4651(Rect rect) {
        if (this.f4166 == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f4183;
        boolean z = C2377.m6297(this) == 1;
        rect2.bottom = rect.bottom;
        int i = this.f4171;
        if (i == 1) {
            rect2.left = m4632(rect.left, z);
            rect2.top = rect.top + this.f4169;
            rect2.right = m4647(rect.right, z);
            return rect2;
        }
        if (i != 2) {
            rect2.left = m4632(rect.left, z);
            rect2.top = getPaddingTop();
            rect2.right = m4647(rect.right, z);
            return rect2;
        }
        rect2.left = rect.left + this.f4166.getPaddingLeft();
        rect2.top = rect.top - m4658();
        rect2.right = rect.right - this.f4166.getPaddingRight();
        return rect2;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private void m4652() {
        Iterator<InterfaceC1197> it = this.f4124.iterator();
        while (it.hasNext()) {
            it.next().mo4681(this);
        }
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private int m4653(Rect rect, Rect rect2, float f) {
        return m4643() ? (int) (rect2.top + f) : rect.bottom - this.f4166.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    private void m4654() {
        m4648();
        m4600();
        m4670();
        m4609();
        m4636();
        if (this.f4171 != 0) {
            m4617();
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int m4655(Rect rect, float f) {
        return m4643() ? (int) (rect.centerY() - (f / 2.0f)) : rect.top + this.f4166.getCompoundPaddingTop();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private Rect m4656(Rect rect) {
        if (this.f4166 == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f4183;
        float fM4467 = this.f4154.m4467();
        rect2.left = rect.left + this.f4166.getCompoundPaddingLeft();
        rect2.top = m4655(rect, fM4467);
        rect2.right = rect.right - this.f4166.getCompoundPaddingRight();
        rect2.bottom = m4653(rect, rect2, fM4467);
        return rect2;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    private void m4657() {
        if (m4650()) {
            RectF rectF = this.f4193;
            this.f4154.m4459(rectF, this.f4166.getWidth(), this.f4166.getGravity());
            m4641(rectF);
            int i = this.f4175;
            this.f4167 = i;
            rectF.top = 0.0f;
            rectF.bottom = i;
            rectF.offset(-getPaddingLeft(), 0.0f);
            ((C1214) this.f4146).m4706(rectF);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private int m4658() {
        float fM4462;
        if (!this.f4191) {
            return 0;
        }
        int i = this.f4171;
        if (i == 0 || i == 1) {
            fM4462 = this.f4154.m4462();
        } else {
            if (i != 2) {
                return 0;
            }
            fM4462 = this.f4154.m4462() / 2.0f;
        }
        return (int) fM4462;
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    private static void m4659(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m4659((ViewGroup) childAt, z);
            }
        }
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean m4660() {
        return this.f4171 == 2 && m4661();
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean m4661() {
        return this.f4175 > -1 && this.f4177 != 0;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    private void m4662(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m4645(checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = C4470.m10029(drawable).mutate();
        C4470.m10026(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m4663() {
        if (m4650()) {
            ((C1214) this.f4146).m4704();
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private void m4664(boolean z) {
        ValueAnimator valueAnimator = this.f4157;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f4157.cancel();
        }
        if (z && this.f4156) {
            m4674(1.0f);
        } else {
            this.f4154.m4442(1.0f);
        }
        this.f4153 = false;
        if (m4650()) {
            m4657();
        }
        m4622();
        m4625();
        m4628();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f4144.addView(view, layoutParams2);
        this.f4144.setLayoutParams(layoutParams);
        m4617();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f4166;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f4168 != null) {
            boolean z = this.f4161;
            this.f4161 = false;
            CharSequence hint = editText.getHint();
            this.f4166.setHint(this.f4168);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f4166.setHint(hint);
                this.f4161 = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f4144.getChildCount());
        for (int i2 = 0; i2 < this.f4144.getChildCount(); i2++) {
            View childAt = this.f4144.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.f4166) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f4159 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f4159 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m4620(canvas);
        m4630(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f4158) {
            return;
        }
        this.f4158 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C1133 c1133 = this.f4154;
        boolean zM4444 = c1133 != null ? c1133.m4444(drawableState) : false;
        if (this.f4166 != null) {
            m4669(C2377.m6375(this) && isEnabled());
        }
        m4668();
        m4670();
        if (zM4444) {
            invalidate();
        }
        this.f4158 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f4166;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m4658() : super.getBaseline();
    }

    C2872 getBoxBackground() {
        int i = this.f4171;
        if (i == 1 || i == 2) {
            return this.f4146;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f4181;
    }

    public int getBoxBackgroundMode() {
        return this.f4171;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f4146.m7676();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f4146.m7677();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f4146.m7663();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f4146.m7664();
    }

    public int getBoxStrokeColor() {
        return this.f4145;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f4147;
    }

    public int getBoxStrokeWidth() {
        return this.f4173;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f4179;
    }

    public int getCounterMaxLength() {
        return this.f4178;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f4176 && this.f4180 && (textView = this.f4182) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f4198;
    }

    public ColorStateList getCounterTextColor() {
        return this.f4198;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f4140;
    }

    public EditText getEditText() {
        return this.f4166;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f4127.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f4127.getDrawable();
    }

    public int getEndIconMode() {
        return this.f4125;
    }

    CheckableImageButton getEndIconView() {
        return this.f4127;
    }

    public CharSequence getError() {
        if (this.f4174.m4779()) {
            return this.f4174.m4769();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f4174.m4768();
    }

    public int getErrorCurrentTextColors() {
        return this.f4174.m4770();
    }

    public Drawable getErrorIconDrawable() {
        return this.f4138.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f4174.m4770();
    }

    public CharSequence getHelperText() {
        if (this.f4174.m4780()) {
            return this.f4174.m4773();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f4174.m4774();
    }

    public CharSequence getHint() {
        if (this.f4191) {
            return this.f4119;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f4154.m4462();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f4154.m4464();
    }

    public ColorStateList getHintTextColor() {
        return this.f4141;
    }

    public int getMaxWidth() {
        return this.f4172;
    }

    public int getMinWidth() {
        return this.f4170;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f4127.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f4127.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f4190) {
            return this.f4188;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f4196;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f4194;
    }

    public CharSequence getPrefixText() {
        return this.f4202;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f4204.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f4204;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f4199.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f4199.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f4205;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f4189.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f4189;
    }

    public Typeface getTypeface() {
        return this.f4197;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f4166;
        if (editText != null) {
            Rect rect = this.f4195;
            C1136.m4472(this, editText, rect);
            m4610(rect);
            if (this.f4191) {
                this.f4154.m4441(this.f4166.getTextSize());
                int gravity = this.f4166.getGravity();
                this.f4154.m4463((gravity & (-113)) | 48);
                this.f4154.m4468(gravity);
                this.f4154.m4452(m4651(rect));
                this.f4154.m4466(m4656(rect));
                this.f4154.m4450();
                if (!m4650() || this.f4153) {
                    return;
                }
                m4657();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean zM4616 = m4616();
        boolean zM4615 = m4615();
        if (zM4616 || zM4615) {
            this.f4166.post(new RunnableC1194());
        }
        m4621();
        m4624();
        m4627();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1199)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1199 c1199 = (C1199) parcelable;
        super.onRestoreInstanceState(c1199.m8868());
        setError(c1199.f4211);
        if (c1199.f4212) {
            this.f4127.post(new RunnableC1193());
        }
        setHint(c1199.f4213);
        setHelperText(c1199.f4214);
        setPlaceholderText(c1199.f4215);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1199 c1199 = new C1199(super.onSaveInstanceState());
        if (this.f4174.m4766()) {
            c1199.f4211 = getError();
        }
        c1199.f4212 = m4634() && this.f4127.isChecked();
        c1199.f4213 = getHint();
        c1199.f4214 = getHelperText();
        c1199.f4215 = getPlaceholderText();
        return c1199;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f4181 != i) {
            this.f4181 = i;
            this.f4148 = i;
            this.f4150 = i;
            this.f4151 = i;
            m4638();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(C4362.m9747(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f4148 = defaultColor;
        this.f4181 = defaultColor;
        this.f4149 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f4150 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f4151 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m4638();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f4171) {
            return;
        }
        this.f4171 = i;
        if (this.f4166 != null) {
            m4654();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.f4145 != i) {
            this.f4145 = i;
            m4670();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f4142 = colorStateList.getDefaultColor();
            this.f4152 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f4143 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f4145 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f4145 != colorStateList.getDefaultColor()) {
            this.f4145 = colorStateList.getDefaultColor();
        }
        m4670();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f4147 != colorStateList) {
            this.f4147 = colorStateList;
            m4670();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f4173 = i;
        m4670();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f4179 = i;
        m4670();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f4176 != z) {
            if (z) {
                C0194 c0194 = new C0194(getContext());
                this.f4182 = c0194;
                c0194.setId(C2800.f8248);
                Typeface typeface = this.f4197;
                if (typeface != null) {
                    this.f4182.setTypeface(typeface);
                }
                this.f4182.setMaxLines(1);
                this.f4174.m4759(this.f4182, 2);
                C2495.m6601((ViewGroup.MarginLayoutParams) this.f4182.getLayoutParams(), getResources().getDimensionPixelOffset(C2798.f8225));
                m4613();
                m4611();
            } else {
                this.f4174.m4781(this.f4182, 2);
                this.f4182 = null;
            }
            this.f4176 = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f4178 != i) {
            if (i > 0) {
                this.f4178 = i;
            } else {
                this.f4178 = -1;
            }
            if (this.f4176) {
                m4611();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f4184 != i) {
            this.f4184 = i;
            m4613();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f4200 != colorStateList) {
            this.f4200 = colorStateList;
            m4613();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f4186 != i) {
            this.f4186 = i;
            m4613();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f4198 != colorStateList) {
            this.f4198 = colorStateList;
            m4613();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f4140 = colorStateList;
        this.f4141 = colorStateList;
        if (this.f4166 != null) {
            m4669(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m4659(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f4127.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f4127.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? C2966.m7943(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.f4125;
        this.f4125 = i;
        m4598(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo4738(this.f4171)) {
            getEndIconDelegate().mo4695();
            m4642();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f4171 + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        m4602(this.f4127, onClickListener, this.f4136);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4136 = onLongClickListener;
        m4603(this.f4127, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f4129 != colorStateList) {
            this.f4129 = colorStateList;
            this.f4130 = true;
            m4642();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f4131 != mode) {
            this.f4131 = mode;
            this.f4132 = true;
            m4642();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (m4673() != z) {
            this.f4127.setVisibility(z ? 0 : 8);
            m4627();
            m4615();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f4174.m4779()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f4174.m4776();
        } else {
            this.f4174.m4765(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f4174.m4775(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f4174.m4756(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? C2966.m7943(getContext(), i) : null);
        m4678();
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        m4602(this.f4138, onClickListener, this.f4137);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4137 = onLongClickListener;
        m4603(this.f4138, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f4139 = colorStateList;
        Drawable drawable = this.f4138.getDrawable();
        if (drawable != null) {
            drawable = C4470.m10029(drawable).mutate();
            C4470.m10026(drawable, colorStateList);
        }
        if (this.f4138.getDrawable() != drawable) {
            this.f4138.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4138.getDrawable();
        if (drawable != null) {
            drawable = C4470.m10029(drawable).mutate();
            C4470.m10027(drawable, mode);
        }
        if (this.f4138.getDrawable() != drawable) {
            this.f4138.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.f4174.m4758(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f4174.m4757(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f4155 != z) {
            this.f4155 = z;
            m4669(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m4675()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m4675()) {
                setHelperTextEnabled(true);
            }
            this.f4174.m4767(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f4174.m4771(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f4174.m4760(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f4174.m4762(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f4191) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(InternalZipConstants.UFT8_NAMES_FLAG);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f4156 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f4191) {
            this.f4191 = z;
            if (z) {
                CharSequence hint = this.f4166.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f4119)) {
                        setHint(hint);
                    }
                    this.f4166.setHint((CharSequence) null);
                }
                this.f4161 = true;
            } else {
                this.f4161 = false;
                if (!TextUtils.isEmpty(this.f4119) && TextUtils.isEmpty(this.f4166.getHint())) {
                    this.f4166.setHint(this.f4119);
                }
                setHintInternal(null);
            }
            if (this.f4166 != null) {
                m4617();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.f4154.m4454(i);
        this.f4141 = this.f4154.m4461();
        if (this.f4166 != null) {
            m4669(false);
            m4617();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f4141 != colorStateList) {
            if (this.f4140 == null) {
                this.f4154.m4456(colorStateList);
            }
            this.f4141 = colorStateList;
            if (this.f4166 != null) {
                m4669(false);
            }
        }
    }

    public void setMaxWidth(int i) {
        this.f4172 = i;
        EditText editText = this.f4166;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(int i) {
        this.f4170 = i;
        EditText editText = this.f4166;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? C2966.m7943(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.f4125 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f4129 = colorStateList;
        this.f4130 = true;
        m4642();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f4131 = mode;
        this.f4132 = true;
        m4642();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f4190 && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f4190) {
                setPlaceholderTextEnabled(true);
            }
            this.f4188 = charSequence;
        }
        m4622();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f4196 = i;
        TextView textView = this.f4192;
        if (textView != null) {
            C0563.m1707(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f4194 != colorStateList) {
            this.f4194 = colorStateList;
            TextView textView = this.f4192;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f4202 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f4204.setText(charSequence);
        m4625();
    }

    public void setPrefixTextAppearance(int i) {
        C0563.m1707(this.f4204, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f4204.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f4199.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? C2966.m7943(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        m4602(this.f4199, onClickListener, this.f4123);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4123 = onLongClickListener;
        m4603(this.f4199, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f4201 != colorStateList) {
            this.f4201 = colorStateList;
            this.f4187 = true;
            m4646();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f4203 != mode) {
            this.f4203 = mode;
            this.f4120 = true;
            m4646();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (m4679() != z) {
            this.f4199.setVisibility(z ? 0 : 8);
            m4624();
            m4615();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f4205 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f4189.setText(charSequence);
        m4628();
    }

    public void setSuffixTextAppearance(int i) {
        C0563.m1707(this.f4189, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f4189.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C1196 c1196) {
        EditText editText = this.f4166;
        if (editText != null) {
            C2377.m6315(editText, c1196);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f4197) {
            this.f4197 = typeface;
            this.f4154.m4447(typeface);
            this.f4174.m4764(typeface);
            TextView textView = this.f4182;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    public void m4665() {
        m4662(this.f4199, this.f4201);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    void m4666(TextView textView, int i) {
        try {
            C0563.m1707(textView, i);
            if (Build.VERSION.SDK_INT < 23) {
                return;
            }
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        C0563.m1707(textView, C2804.f8317);
        textView.setTextColor(C4362.m9747(getContext(), C2797.f8177));
    }

    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters */
    void m4667(int i) {
        boolean z = this.f4180;
        int i2 = this.f4178;
        if (i2 == -1) {
            this.f4182.setText(String.valueOf(i));
            this.f4182.setContentDescription(null);
            this.f4180 = false;
        } else {
            this.f4180 = i > i2;
            m4612(getContext(), this.f4182, i, this.f4178, this.f4180);
            if (z != this.f4180) {
                m4613();
            }
            this.f4182.setText(C1825.m5518().m5525(getContext().getString(C2803.f8304, Integer.valueOf(i), Integer.valueOf(this.f4178))));
        }
        if (this.f4166 == null || z == this.f4180) {
            return;
        }
        m4669(false);
        m4670();
        m4668();
    }

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    void m4668() {
        Drawable background;
        TextView textView;
        EditText editText = this.f4166;
        if (editText == null || this.f4171 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0224.m815(background)) {
            background = background.mutate();
        }
        if (this.f4174.m4766()) {
            background.setColorFilter(C0336.m1122(this.f4174.m4770(), PorterDuff.Mode.SRC_IN));
        } else if (this.f4180 && (textView = this.f4182) != null) {
            background.setColorFilter(C0336.m1122(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            C4470.m10014(background);
            this.f4166.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    void m4669(boolean z) {
        m4619(z, false);
    }

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    void m4670() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f4146 == null || this.f4171 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f4166) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f4166) != null && editText.isHovered());
        if (!isEnabled()) {
            this.f4177 = this.f4152;
        } else if (this.f4174.m4766()) {
            if (this.f4147 != null) {
                m4626(z2, z3);
            } else {
                this.f4177 = this.f4174.m4770();
            }
        } else if (!this.f4180 || (textView = this.f4182) == null) {
            if (z2) {
                this.f4177 = this.f4145;
            } else if (z3) {
                this.f4177 = this.f4143;
            } else {
                this.f4177 = this.f4142;
            }
        } else if (this.f4147 != null) {
            m4626(z2, z3);
        } else {
            this.f4177 = textView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null && this.f4174.m4779() && this.f4174.m4766()) {
            z = true;
        }
        setErrorIconVisible(z);
        m4678();
        m4665();
        m4680();
        if (getEndIconDelegate().mo4739()) {
            m4608(this.f4174.m4766());
        }
        if (z2 && isEnabled()) {
            this.f4175 = this.f4179;
        } else {
            this.f4175 = this.f4173;
        }
        if (this.f4171 == 2) {
            m4614();
        }
        if (this.f4171 == 1) {
            if (!isEnabled()) {
                this.f4181 = this.f4149;
            } else if (z3 && !z2) {
                this.f4181 = this.f4151;
            } else if (z2) {
                this.f4181 = this.f4150;
            } else {
                this.f4181 = this.f4148;
            }
        }
        m4638();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m4671(InterfaceC1197 interfaceC1197) {
        this.f4124.add(interfaceC1197);
        if (this.f4166 != null) {
            interfaceC1197.mo4681(this);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m4672(InterfaceC1198 interfaceC1198) {
        this.f4128.add(interfaceC1198);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public boolean m4673() {
        return this.f4164.getVisibility() == 0 && this.f4127.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void m4674(float f) {
        if (this.f4154.m4469() == f) {
            return;
        }
        if (this.f4157 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f4157 = valueAnimator;
            valueAnimator.setInterpolator(C2806.f8727);
            this.f4157.setDuration(167L);
            this.f4157.addUpdateListener(new C1195());
        }
        this.f4157.setFloatValues(this.f4154.m4469(), f);
        this.f4157.start();
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public boolean m4675() {
        return this.f4174.m4780();
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public boolean m4676() {
        return this.f4161;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    final boolean m4677() {
        return this.f4153;
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public void m4678() {
        m4662(this.f4138, this.f4139);
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public boolean m4679() {
        return this.f4199.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public void m4680() {
        m4662(this.f4127, this.f4129);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2;
        ?? r2;
        int i3 = f4118;
        super(C2903.m7826(context, attributeSet, i, i3), attributeSet, i);
        this.f4170 = -1;
        this.f4172 = -1;
        this.f4174 = new C1231(this);
        this.f4195 = new Rect();
        this.f4183 = new Rect();
        this.f4193 = new RectF();
        this.f4124 = new LinkedHashSet<>();
        this.f4125 = 0;
        SparseArray<AbstractC1229> sparseArray = new SparseArray<>();
        this.f4126 = sparseArray;
        this.f4128 = new LinkedHashSet<>();
        C1133 c1133 = new C1133(this);
        this.f4154 = c1133;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f4144 = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f4160 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f4162 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f4164 = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = C2806.f8726;
        c1133.m4446(timeInterpolator);
        c1133.m4443(timeInterpolator);
        c1133.m4463(8388659);
        int[] iArr = C2805.f8621;
        int i4 = C2805.f8644;
        int i5 = C2805.f8642;
        int i6 = C2805.f8658;
        int i7 = C2805.f8664;
        int i8 = C2805.f8668;
        C0298 c0298M4560 = C1170.m4560(context2, attributeSet, iArr, i, i3, i4, i5, i6, i7, i8);
        this.f4191 = c0298M4560.m1017(C2805.f8667, true);
        setHint(c0298M4560.m1032(C2805.f8627));
        this.f4156 = c0298M4560.m1017(C2805.f8666, true);
        this.f4155 = c0298M4560.m1017(C2805.f8660, true);
        int i9 = C2805.f8626;
        if (c0298M4560.m1035(i9)) {
            i2 = -1;
            setMinWidth(c0298M4560.m1022(i9, -1));
        } else {
            i2 = -1;
        }
        int i10 = C2805.f8625;
        if (c0298M4560.m1035(i10)) {
            setMaxWidth(c0298M4560.m1022(i10, i2));
        }
        this.f4163 = C2879.m7700(context2, attributeSet, i, i3).m7738();
        this.f4185 = context2.getResources().getDimensionPixelOffset(C2798.f8210);
        this.f4169 = c0298M4560.m1021(C2805.f8630, 0);
        this.f4173 = c0298M4560.m1022(C2805.f8638, context2.getResources().getDimensionPixelSize(C2798.f8219));
        this.f4179 = c0298M4560.m1022(C2805.f8639, context2.getResources().getDimensionPixelSize(C2798.f8223));
        this.f4175 = this.f4173;
        float fM1020 = c0298M4560.m1020(C2805.f8634, -1.0f);
        float fM10202 = c0298M4560.m1020(C2805.f8633, -1.0f);
        float fM10203 = c0298M4560.m1020(C2805.f8631, -1.0f);
        float fM10204 = c0298M4560.m1020(C2805.f8632, -1.0f);
        C2879.C2881 c2881M7717 = this.f4163.m7717();
        if (fM1020 >= 0.0f) {
            c2881M7717.m7742(fM1020);
        }
        if (fM10202 >= 0.0f) {
            c2881M7717.m7735(fM10202);
        }
        if (fM10203 >= 0.0f) {
            c2881M7717.m7749(fM10203);
        }
        if (fM10204 >= 0.0f) {
            c2881M7717.m7745(fM10204);
        }
        this.f4163 = c2881M7717.m7738();
        ColorStateList colorStateListM7594 = C2852.m7594(context2, c0298M4560, C2805.f8628);
        if (colorStateListM7594 != null) {
            int defaultColor = colorStateListM7594.getDefaultColor();
            this.f4148 = defaultColor;
            this.f4181 = defaultColor;
            if (colorStateListM7594.isStateful()) {
                this.f4149 = colorStateListM7594.getColorForState(new int[]{-16842910}, -1);
                this.f4150 = colorStateListM7594.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f4151 = colorStateListM7594.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f4150 = this.f4148;
                ColorStateList colorStateListM7942 = C2966.m7942(context2, C2797.f8179);
                this.f4149 = colorStateListM7942.getColorForState(new int[]{-16842910}, -1);
                this.f4151 = colorStateListM7942.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f4181 = 0;
            this.f4148 = 0;
            this.f4149 = 0;
            this.f4150 = 0;
            this.f4151 = 0;
        }
        int i11 = C2805.f8623;
        if (c0298M4560.m1035(i11)) {
            ColorStateList colorStateListM1019 = c0298M4560.m1019(i11);
            this.f4141 = colorStateListM1019;
            this.f4140 = colorStateListM1019;
        }
        int i12 = C2805.f8635;
        ColorStateList colorStateListM75942 = C2852.m7594(context2, c0298M4560, i12);
        this.f4145 = c0298M4560.m1018(i12, 0);
        this.f4142 = C4362.m9747(context2, C2797.f8180);
        this.f4152 = C4362.m9747(context2, C2797.f8181);
        this.f4143 = C4362.m9747(context2, C2797.f8182);
        if (colorStateListM75942 != null) {
            setBoxStrokeColorStateList(colorStateListM75942);
        }
        int i13 = C2805.f8637;
        if (c0298M4560.m1035(i13)) {
            setBoxStrokeErrorColor(C2852.m7594(context2, c0298M4560, i13));
        }
        if (c0298M4560.m1030(i8, -1) != -1) {
            r2 = 0;
            setHintTextAppearance(c0298M4560.m1030(i8, 0));
        } else {
            r2 = 0;
        }
        int iM1030 = c0298M4560.m1030(i6, r2);
        CharSequence charSequenceM1032 = c0298M4560.m1032(C2805.f8653);
        boolean zM1017 = c0298M4560.m1017(C2805.f8654, r2);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i14 = C2802.f8285;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i14, linearLayout2, (boolean) r2);
        this.f4138 = checkableImageButton;
        checkableImageButton.setId(C2800.f8263);
        checkableImageButton.setVisibility(8);
        if (C2852.m7599(context2)) {
            C2495.m6601((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), r2);
        }
        int i15 = C2805.f8655;
        if (c0298M4560.m1035(i15)) {
            setErrorIconDrawable(c0298M4560.m1023(i15));
        }
        int i16 = C2805.f8656;
        if (c0298M4560.m1035(i16)) {
            setErrorIconTintList(C2852.m7594(context2, c0298M4560, i16));
        }
        int i17 = C2805.f8657;
        if (c0298M4560.m1035(i17)) {
            setErrorIconTintMode(C1172.m4568(c0298M4560.m1027(i17, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(C2803.f8306));
        C2377.m6326(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iM10302 = c0298M4560.m1030(i7, 0);
        boolean zM10172 = c0298M4560.m1017(C2805.f8662, false);
        CharSequence charSequenceM10322 = c0298M4560.m1032(C2805.f8661);
        int iM10303 = c0298M4560.m1030(C2805.f8677, 0);
        CharSequence charSequenceM10323 = c0298M4560.m1032(C2805.f8675);
        int iM10304 = c0298M4560.m1030(C2805.f8680, 0);
        CharSequence charSequenceM10324 = c0298M4560.m1032(C2805.f8679);
        int iM10305 = c0298M4560.m1030(C2805.f8688, 0);
        CharSequence charSequenceM10325 = c0298M4560.m1032(C2805.f8687);
        boolean zM10173 = c0298M4560.m1017(C2805.f8640, false);
        setCounterMaxLength(c0298M4560.m1027(C2805.f8641, -1));
        this.f4186 = c0298M4560.m1030(i4, 0);
        this.f4184 = c0298M4560.m1030(i5, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C2802.f8286, (ViewGroup) linearLayout, false);
        this.f4199 = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (C2852.m7599(context2)) {
            C2495.m6600((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        int i18 = C2805.f8684;
        if (c0298M4560.m1035(i18)) {
            setStartIconDrawable(c0298M4560.m1023(i18));
            int i19 = C2805.f8683;
            if (c0298M4560.m1035(i19)) {
                setStartIconContentDescription(c0298M4560.m1032(i19));
            }
            setStartIconCheckable(c0298M4560.m1017(C2805.f8682, true));
        }
        int i20 = C2805.f8685;
        if (c0298M4560.m1035(i20)) {
            setStartIconTintList(C2852.m7594(context2, c0298M4560, i20));
        }
        int i21 = C2805.f8686;
        if (c0298M4560.m1035(i21)) {
            setStartIconTintMode(C1172.m4568(c0298M4560.m1027(i21, -1), null));
        }
        setBoxBackgroundMode(c0298M4560.m1027(C2805.f8629, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i14, (ViewGroup) frameLayout2, false);
        this.f4127 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (C2852.m7599(context2)) {
            C2495.m6601((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams(), 0);
        }
        sparseArray.append(-1, new C1212(this));
        sparseArray.append(0, new C1236(this));
        sparseArray.append(1, new C1237(this));
        sparseArray.append(2, new C1201(this));
        sparseArray.append(3, new C1216(this));
        int i22 = C2805.f8649;
        if (c0298M4560.m1035(i22)) {
            setEndIconMode(c0298M4560.m1027(i22, 0));
            int i23 = C2805.f8648;
            if (c0298M4560.m1035(i23)) {
                setEndIconDrawable(c0298M4560.m1023(i23));
            }
            int i24 = C2805.f8647;
            if (c0298M4560.m1035(i24)) {
                setEndIconContentDescription(c0298M4560.m1032(i24));
            }
            setEndIconCheckable(c0298M4560.m1017(C2805.f8646, true));
        } else {
            int i25 = C2805.f8672;
            if (c0298M4560.m1035(i25)) {
                setEndIconMode(c0298M4560.m1017(i25, false) ? 1 : 0);
                setEndIconDrawable(c0298M4560.m1023(C2805.f8671));
                setEndIconContentDescription(c0298M4560.m1032(C2805.f8670));
                int i26 = C2805.f8673;
                if (c0298M4560.m1035(i26)) {
                    setEndIconTintList(C2852.m7594(context2, c0298M4560, i26));
                }
                int i27 = C2805.f8674;
                if (c0298M4560.m1035(i27)) {
                    setEndIconTintMode(C1172.m4568(c0298M4560.m1027(i27, -1), null));
                }
            }
        }
        if (!c0298M4560.m1035(C2805.f8672)) {
            int i28 = C2805.f8651;
            if (c0298M4560.m1035(i28)) {
                setEndIconTintList(C2852.m7594(context2, c0298M4560, i28));
            }
            int i29 = C2805.f8652;
            if (c0298M4560.m1035(i29)) {
                setEndIconTintMode(C1172.m4568(c0298M4560.m1027(i29, -1), null));
            }
        }
        C0194 c0194 = new C0194(context2);
        this.f4204 = c0194;
        c0194.setId(C2800.f8254);
        c0194.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        C2377.m6317(c0194, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(c0194);
        C0194 c01942 = new C0194(context2);
        this.f4189 = c01942;
        c01942.setId(C2800.f8259);
        c01942.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        C2377.m6317(c01942, 1);
        linearLayout2.addView(c01942);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zM10172);
        setHelperText(charSequenceM10322);
        setHelperTextTextAppearance(iM10302);
        setErrorEnabled(zM1017);
        setErrorTextAppearance(iM1030);
        setErrorContentDescription(charSequenceM1032);
        setCounterTextAppearance(this.f4186);
        setCounterOverflowTextAppearance(this.f4184);
        setPlaceholderText(charSequenceM10323);
        setPlaceholderTextAppearance(iM10303);
        setPrefixText(charSequenceM10324);
        setPrefixTextAppearance(iM10304);
        setSuffixText(charSequenceM10325);
        setSuffixTextAppearance(iM10305);
        int i30 = C2805.f8659;
        if (c0298M4560.m1035(i30)) {
            setErrorTextColor(c0298M4560.m1019(i30));
        }
        int i31 = C2805.f8665;
        if (c0298M4560.m1035(i31)) {
            setHelperTextColor(c0298M4560.m1019(i31));
        }
        int i32 = C2805.f8669;
        if (c0298M4560.m1035(i32)) {
            setHintTextColor(c0298M4560.m1019(i32));
        }
        int i33 = C2805.f8645;
        if (c0298M4560.m1035(i33)) {
            setCounterTextColor(c0298M4560.m1019(i33));
        }
        int i34 = C2805.f8643;
        if (c0298M4560.m1035(i34)) {
            setCounterOverflowTextColor(c0298M4560.m1019(i34));
        }
        int i35 = C2805.f8678;
        if (c0298M4560.m1035(i35)) {
            setPlaceholderTextColor(c0298M4560.m1019(i35));
        }
        int i36 = C2805.f8681;
        if (c0298M4560.m1035(i36)) {
            setPrefixTextColor(c0298M4560.m1019(i36));
        }
        int i37 = C2805.f8689;
        if (c0298M4560.m1035(i37)) {
            setSuffixTextColor(c0298M4560.m1019(i37));
        }
        setCounterEnabled(zM10173);
        setEnabled(c0298M4560.m1017(C2805.f8622, true));
        c0298M4560.m1036();
        C2377.m6326(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            C2377.m6327(this, 1);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f4127.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f4127.setImageDrawable(drawable);
        m4680();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f4199.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f4199.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            m4665();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f4138.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f4174.m4779());
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f4127.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f4127.setImageDrawable(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
