package p086;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import com.ui.EditTextFix;
import p085.C3069;
import p085.C3592;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3812 extends Fragment {

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    EditTextFix f10489 = null;

    /* JADX INFO: renamed from: ʾˉ.ʾ$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC3813 implements View.OnClickListener {
        ViewOnClickListenerC3813() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C3592 c3592 = C3069.f9237;
                if (c3592 != null) {
                    c3592.m8275().filter("");
                    C3069.f9237.notifyDataSetChanged();
                }
                C3812.this.f10489.setText("");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʾ$ʼ, reason: contains not printable characters */
    class ViewOnClickListenerC3814 implements View.OnClickListener {
        ViewOnClickListenerC3814() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                new C3614().m8306();
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻˏ */
    public void mo1812(Bundle bundle) {
        super.mo1812(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻٴ */
    public View mo1816(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo1816(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_filter, viewGroup, false);
        EditTextFix editTextFix = (EditTextFix) viewInflate.findViewById(R.id.editTextFilter);
        this.f10489 = editTextFix;
        editTextFix.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) m1895().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 1);
        }
        ((Button) viewInflate.findViewById(R.id.button_clear)).setOnClickListener(new ViewOnClickListenerC3813());
        ((Button) viewInflate.findViewById(R.id.button_adv)).setOnClickListener(new ViewOnClickListenerC3814());
        this.f10489.addTextChangedListener(new C3815());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ʻᐧ */
    public void mo1817() {
        EditTextFix editTextFix;
        InputMethodManager inputMethodManager = (InputMethodManager) C3069.m8089().getSystemService("input_method");
        if (inputMethodManager != null && (editTextFix = this.f10489) != null) {
            inputMethodManager.hideSoftInputFromWindow(editTextFix.getWindowToken(), 0);
        }
        super.mo1817();
    }

    /* JADX INFO: renamed from: ʾˉ.ʾ$ʽ, reason: contains not printable characters */
    class C3815 implements TextWatcher {
        C3815() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                C3592 c3592 = C3069.f9237;
                if (c3592 != null) {
                    c3592.m8275().filter(editable.toString());
                    C3069.f9237.notifyDataSetChanged();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
