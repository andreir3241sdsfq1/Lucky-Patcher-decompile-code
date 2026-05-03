package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import p037.C2604;
import p085.C3006;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3614 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Dialog f10157 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    C3614 f10156 = this;

    /* JADX INFO: renamed from: ʾˉ.ʻ$ʻ, reason: contains not printable characters */
    class C3615 implements RadioGroup.OnCheckedChangeListener {
        C3615() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.nofilter) {
                C3069.f9302 = 0;
            } else {
                C3069.f9302 = i;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʻ$ʼ, reason: contains not printable characters */
    class ViewOnClickListenerC3616 implements View.OnClickListener {
        ViewOnClickListenerC3616() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C3069.f9237 != null) {
                C3069.m8117(true);
            }
            C3614.this.f10156.m8304();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʻ$ʽ, reason: contains not printable characters */
    class ViewOnClickListenerC3617 implements View.OnClickListener {
        ViewOnClickListenerC3617() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3614.this.f10156.m8304();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8304() {
        Dialog dialog = this.f10157;
        if (dialog != null) {
            dialog.dismiss();
            this.f10157 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public Dialog m8305() {
        C3069.m8102("Market install Dialog create.");
        C3069 c3069 = C3069.f9230;
        if (c3069 == null || c3069.mo1909() == null) {
            m8304();
        }
        LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.advanced_filter, null);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.filterbodyscroll).findViewById(R.id.appdialogbody);
        ((TextView) linearLayout2.findViewById(R.id.app_textView2)).setText(C2604.m7144(R.string.select_filter));
        RadioGroup radioGroup = (RadioGroup) linearLayout2.findViewById(R.id.radioGroup1);
        radioGroup.getCheckedRadioButtonId();
        RadioButton radioButton = (RadioButton) radioGroup.findViewById(R.id.nofilter);
        radioButton.setText(C2604.m7144(R.string.nofilter));
        int i = C3069.f9302;
        if (i == 0 || i == R.id.nofilter) {
            radioButton.setChecked(true);
        }
        RadioButton radioButton2 = (RadioButton) radioGroup.findViewById(R.id.filter0);
        radioButton2.setText(C2604.m7144(R.string.filter0));
        if (C3069.f9302 == R.id.filter0) {
            radioButton2.setChecked(true);
        }
        RadioButton radioButton3 = (RadioButton) radioGroup.findViewById(R.id.filter1);
        radioButton3.setText(C2604.m7144(R.string.filter1));
        if (C3069.f9302 == R.id.filter1) {
            radioButton3.setChecked(true);
        }
        RadioButton radioButton4 = (RadioButton) radioGroup.findViewById(R.id.filter2);
        radioButton4.setText(C2604.m7144(R.string.filter2));
        if (C3069.f9302 == R.id.filter2) {
            radioButton4.setChecked(true);
        }
        RadioButton radioButton5 = (RadioButton) radioGroup.findViewById(R.id.filter11);
        radioButton5.setText(C2604.m7144(R.string.filter11));
        if (C3069.f9302 == R.id.filter11) {
            radioButton5.setChecked(true);
        }
        RadioButton radioButton6 = (RadioButton) radioGroup.findViewById(R.id.filter12);
        radioButton6.setText(C2604.m7144(R.string.filter12));
        if (C3069.f9302 == R.id.filter12) {
            radioButton6.setChecked(true);
        }
        RadioButton radioButton7 = (RadioButton) radioGroup.findViewById(R.id.filter13);
        radioButton7.setText(C2604.m7144(R.string.filter13));
        if (C3069.f9302 == R.id.filter13) {
            radioButton7.setChecked(true);
        }
        RadioButton radioButton8 = (RadioButton) radioGroup.findViewById(R.id.filter4);
        radioButton8.setText(C2604.m7144(R.string.filter4));
        if (C3069.f9302 == R.id.filter4) {
            radioButton8.setChecked(true);
        }
        RadioButton radioButton9 = (RadioButton) radioGroup.findViewById(R.id.filter5);
        radioButton9.setText(C2604.m7144(R.string.filter5));
        if (C3069.f9302 == R.id.filter5) {
            radioButton9.setChecked(true);
        }
        RadioButton radioButton10 = (RadioButton) radioGroup.findViewById(R.id.filter6);
        radioButton10.setText(C2604.m7144(R.string.filter6));
        if (C3069.f9302 == R.id.filter6) {
            radioButton10.setChecked(true);
        }
        RadioButton radioButton11 = (RadioButton) radioGroup.findViewById(R.id.filter7);
        radioButton11.setText(C2604.m7144(R.string.filter7));
        if (C3069.f9302 == R.id.filter7) {
            radioButton11.setChecked(true);
        }
        RadioButton radioButton12 = (RadioButton) radioGroup.findViewById(R.id.filter8);
        radioButton12.setText(C2604.m7144(R.string.filter8));
        if (C3069.f9302 == R.id.filter8) {
            radioButton12.setChecked(true);
        }
        RadioButton radioButton13 = (RadioButton) radioGroup.findViewById(R.id.filterSplittedApps);
        radioButton13.setText(C2604.m7144(R.string.filterSplittedApps));
        if (C3069.f9302 == R.id.filterSplittedApps) {
            radioButton13.setChecked(true);
        }
        RadioButton radioButton14 = (RadioButton) radioGroup.findViewById(R.id.filter9);
        radioButton14.setText(C2604.m7144(R.string.filter9));
        if (C3069.f9302 == R.id.filter9) {
            radioButton14.setChecked(true);
        }
        RadioButton radioButton15 = (RadioButton) radioGroup.findViewById(R.id.filter10);
        radioButton15.setText(C2604.m7144(R.string.filter10));
        if (C3069.f9302 == R.id.filter10) {
            radioButton15.setChecked(true);
        }
        radioGroup.setOnCheckedChangeListener(new C3615());
        Button button = (Button) linearLayout.findViewById(R.id.ok_button);
        button.setText(C2604.m7144(R.string.usepatch));
        button.setOnClickListener(new ViewOnClickListenerC3616());
        Button button2 = (Button) linearLayout.findViewById(R.id.cancel_button);
        button2.setText(C2604.m7144(R.string.dontusepatch));
        button2.setOnClickListener(new ViewOnClickListenerC3617());
        Dialog dialogM8006 = new C3006(C3069.f9230.mo1909(), true).m8019(linearLayout).m8006();
        dialogM8006.setCancelable(true);
        dialogM8006.setOnCancelListener(new DialogInterfaceOnCancelListenerC3618());
        return dialogM8006;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8306() {
        if (this.f10157 == null) {
            this.f10157 = m8305();
        }
        Dialog dialog = this.f10157;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʻ$ʾ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3618 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3618() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }
    }
}
