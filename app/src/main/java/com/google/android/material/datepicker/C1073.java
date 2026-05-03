package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0695;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0611;
import com.google.android.material.datepicker.C1047;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p028.C2377;
import p053.C2796;
import p053.C2798;
import p053.C2799;
import p053.C2800;
import p053.C2802;
import p053.C2803;
import p053.C2804;
import p061.ViewOnTouchListenerC2842;
import p068.C2851;
import p071.C2872;
import p078.C2966;

/* JADX INFO: renamed from: com.google.android.material.datepicker.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1073<S> extends DialogInterfaceOnCancelListenerC0611 {

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    static final Object f3753 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    static final Object f3754 = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    static final Object f3755 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
    private final LinkedHashSet<InterfaceC1078<? super S>> f3756 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
    private final LinkedHashSet<View.OnClickListener> f3757 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f3758 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f3759 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
    private int f3760;

    /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
    private InterfaceC1053<S> f3761;

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private AbstractC1088<S> f3762;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private C1047 f3763;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private C1059<S> f3764;

    /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
    private int f3765;

    /* JADX INFO: renamed from: ʼˉ, reason: contains not printable characters */
    private CharSequence f3766;

    /* JADX INFO: renamed from: ʼˊ, reason: contains not printable characters */
    private boolean f3767;

    /* JADX INFO: renamed from: ʼˋ, reason: contains not printable characters */
    private int f3768;

    /* JADX INFO: renamed from: ʼˎ, reason: contains not printable characters */
    private TextView f3769;

    /* JADX INFO: renamed from: ʼˏ, reason: contains not printable characters */
    private CheckableImageButton f3770;

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    private C2872 f3771;

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    private Button f3772;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˎ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC1074 implements View.OnClickListener {
        ViewOnClickListenerC1074() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C1073.this.f3756.iterator();
            while (it.hasNext()) {
                ((InterfaceC1078) it.next()).m4209(C1073.this.m4207());
            }
            C1073.this.m1989();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˎ$ʼ, reason: contains not printable characters */
    class ViewOnClickListenerC1075 implements View.OnClickListener {
        ViewOnClickListenerC1075() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C1073.this.f3757.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C1073.this.m1989();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˎ$ʽ, reason: contains not printable characters */
    class C1076 extends AbstractC1087<S> {
        C1076() {
        }

        @Override // com.google.android.material.datepicker.AbstractC1087
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo4208(S s) {
            C1073.this.m4204();
            C1073.this.f3772.setEnabled(C1073.this.f3761.m4149());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.ˎ$ʾ, reason: contains not printable characters */
    class ViewOnClickListenerC1077 implements View.OnClickListener {
        ViewOnClickListenerC1077() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1073.this.f3772.setEnabled(C1073.this.f3761.m4149());
            C1073.this.f3770.toggle();
            C1073 c1073 = C1073.this;
            c1073.m4205(c1073.f3770);
            C1073.this.m4203();
        }
    }

    /* JADX INFO: renamed from: ʿי, reason: contains not printable characters */
    private static Drawable m4195(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C2966.m7943(context, C2799.f8231));
        stateListDrawable.addState(new int[0], C2966.m7943(context, C2799.f8232));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: ʿـ, reason: contains not printable characters */
    private static int m4196(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C2798.f8198) + resources.getDimensionPixelOffset(C2798.f8196) + resources.getDimensionPixelOffset(C2798.f8194);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C2798.f8186);
        int i = C1083.f3788;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C2798.f8184) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2798.f8212)) + resources.getDimensionPixelOffset(C2798.f8215);
    }

    /* JADX INFO: renamed from: ʿᐧ, reason: contains not printable characters */
    private static int m4197(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2798.f8217);
        int i = C1081.m4213().f3784;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C2798.f8188) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2798.f8190));
    }

    /* JADX INFO: renamed from: ʿᵎ, reason: contains not printable characters */
    private int m4198(Context context) {
        int i = this.f3760;
        return i != 0 ? i : this.f3761.m4147(context);
    }

    /* JADX INFO: renamed from: ʿᵔ, reason: contains not printable characters */
    private void m4199(Context context) {
        this.f3770.setTag(f3755);
        this.f3770.setImageDrawable(m4195(context));
        this.f3770.setChecked(this.f3768 != 0);
        C2377.m6315(this.f3770, null);
        m4205(this.f3770);
        this.f3770.setOnClickListener(new ViewOnClickListenerC1077());
    }

    /* JADX INFO: renamed from: ʿᵢ, reason: contains not printable characters */
    static boolean m4200(Context context) {
        return m4202(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: ʿⁱ, reason: contains not printable characters */
    static boolean m4201(Context context) {
        return m4202(context, C2796.f8172);
    }

    /* JADX INFO: renamed from: ʿﹳ, reason: contains not printable characters */
    static boolean m4202(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2851.m7591(context, C2796.f8167, C1059.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿﹶ, reason: contains not printable characters */
    public void m4203() {
        int iM4198 = m4198(m1869());
        this.f3764 = C1059.m4174(this.f3761, iM4198, this.f3763);
        this.f3762 = this.f3770.isChecked() ? C1079.m4210(this.f3761, iM4198, this.f3763) : this.f3764;
        m4204();
        AbstractC0695 abstractC0695M2176 = m1907().m2176();
        abstractC0695M2176.m2315(C2800.f8271, this.f3762);
        abstractC0695M2176.mo1943();
        this.f3762.mo4176(new C1076());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ʿﾞ, reason: contains not printable characters */
    public void m4204() {
        String strM4206 = m4206();
        this.f3769.setContentDescription(String.format(m1904(C2803.f8309), strM4206));
        this.f3769.setText(strM4206);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˆʻ, reason: contains not printable characters */
    public void m4205(CheckableImageButton checkableImageButton) {
        this.f3770.setContentDescription(this.f3770.isChecked() ? checkableImageButton.getContext().getString(C2803.f8312) : checkableImageButton.getContext().getString(C2803.f8314));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f3758.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f3759.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m1908();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public final void mo1812(Bundle bundle) {
        super.mo1812(bundle);
        if (bundle == null) {
            bundle = m1905();
        }
        this.f3760 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f3761 = (InterfaceC1053) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f3763 = (C1047) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f3765 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f3766 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f3768 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻٴ */
    public final View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f3767 ? C2802.f8300 : C2802.f8299, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f3767) {
            viewInflate.findViewById(C2800.f8271).setLayoutParams(new LinearLayout.LayoutParams(m4197(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(C2800.f8272);
            View viewFindViewById2 = viewInflate.findViewById(C2800.f8271);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(m4197(context), -1));
            viewFindViewById2.setMinimumHeight(m4196(m1869()));
        }
        TextView textView = (TextView) viewInflate.findViewById(C2800.f8266);
        this.f3769 = textView;
        C2377.m6317(textView, 1);
        this.f3770 = (CheckableImageButton) viewInflate.findViewById(C2800.f8268);
        TextView textView2 = (TextView) viewInflate.findViewById(C2800.f8238);
        CharSequence charSequence = this.f3766;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f3765);
        }
        m4199(context);
        this.f3772 = (Button) viewInflate.findViewById(C2800.f8241);
        if (this.f3761.m4149()) {
            this.f3772.setEnabled(true);
        } else {
            this.f3772.setEnabled(false);
        }
        this.f3772.setTag(f3753);
        this.f3772.setOnClickListener(new ViewOnClickListenerC1074());
        Button button = (Button) viewInflate.findViewById(C2800.f8237);
        button.setTag(f3754);
        button.setOnClickListener(new ViewOnClickListenerC1075());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˋ */
    public final void mo1836(Bundle bundle) {
        super.mo1836(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f3760);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f3761);
        C1047.C1049 c1049 = new C1047.C1049(this.f3763);
        if (this.f3764.m4179() != null) {
            c1049.m4140(this.f3764.m4179().f3786);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1049.m4139());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f3765);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f3766);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˎ */
    public void mo1837() {
        super.mo1837();
        Window window = m1995().getWindow();
        if (this.f3767) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f3771);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m1894().getDimensionPixelOffset(C2798.f8192);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f3771, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC2842(m1995(), rect));
        }
        m4203();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611, androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʼˏ */
    public void mo1838() {
        this.f3762.m4244();
        super.mo1838();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0611
    /* JADX INFO: renamed from: ʾﹶ */
    public final Dialog mo1992(Bundle bundle) {
        Dialog dialog = new Dialog(m1869(), m4198(m1869()));
        Context context = dialog.getContext();
        this.f3767 = m4200(context);
        int iM7591 = C2851.m7591(context, C2796.f8159, C1073.class.getCanonicalName());
        C2872 c2872 = new C2872(context, null, C2796.f8167, C2804.f8335);
        this.f3771 = c2872;
        c2872.m7667(context);
        this.f3771.m7673(ColorStateList.valueOf(iM7591));
        this.f3771.m7682(C2377.m6376(dialog.getWindow().getDecorView()));
        return dialog;
    }

    /* JADX INFO: renamed from: ʿٴ, reason: contains not printable characters */
    public String m4206() {
        return this.f3761.m4146(mo1909());
    }

    /* JADX INFO: renamed from: ʿᴵ, reason: contains not printable characters */
    public final S m4207() {
        return this.f3761.m4145();
    }
}
