package p086;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: ʾˉ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3841 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f10523;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f10524;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int f10525;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f10526;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public String f10527;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean f10528;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f10529;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public Drawable f10530;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f10531;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f10532;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public File f10533;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int f10534;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public View.OnClickListener f10535;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public String f10536;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean f10537;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public TextWatcher f10538;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public InputFilter f10539;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public int f10540;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public Callable<Boolean> f10541;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    Future<Boolean> f10542;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public ArrayAdapter<C3841> f10543;

    public C3841(int i, int i2, String str) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8379(Callable<Boolean> callable) {
        this.f10541 = callable;
    }

    public C3841(int i, int i2, String str, int i3) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
        try {
            this.f10530 = C3069.m8093().getDrawable(i3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public C3841(int i, int i2, String str, int i3, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
        this.f10528 = z;
        try {
            this.f10530 = C3069.m8093().getDrawable(i3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public C3841(int i, String str, int i2, String str2, String str3, int i3) {
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = str;
        this.f10525 = i2;
        this.f10526 = str2;
        this.f10527 = str3;
        try {
            this.f10530 = C3069.m8093().getDrawable(i3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public C3841(int i, int i2, String str, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
        this.f10528 = z;
    }

    public C3841(int i, String str, String str2, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10526 = str;
        this.f10527 = str2;
        this.f10528 = z;
    }

    public C3841(int i, int i2, int i3, View.OnClickListener onClickListener, String str, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
        this.f10528 = z;
        this.f10534 = i3;
        this.f10535 = onClickListener;
    }

    public C3841(int i, int i2, String str, InputFilter inputFilter, String str2, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str2;
        this.f10528 = z;
        this.f10536 = str;
        this.f10539 = inputFilter;
        this.f10538 = new C3842();
    }

    public C3841(int i, int i2, String str, InputFilter inputFilter, int i3, String str2, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str2;
        this.f10528 = z;
        this.f10536 = str;
        this.f10539 = inputFilter;
        this.f10540 = i3;
        this.f10538 = new C3843();
    }

    public C3841(int i, String str, int i2, String str2, boolean z) {
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = str;
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str2;
        this.f10528 = z;
    }

    public C3841(int i, boolean z) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        int i2 = this.f10525;
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = this.f10527;
        this.f10528 = this.f10528;
        this.f10529 = z;
    }

    public C3841(int i, String str, boolean z) {
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = str;
        this.f10525 = 0;
        this.f10527 = this.f10527;
        this.f10528 = this.f10528;
        this.f10529 = z;
    }

    /* JADX INFO: renamed from: ʾˉ.ˉ$ʻ, reason: contains not printable characters */
    class C3842 implements TextWatcher {
        C3842() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                C3841.this.f10536 = editable.toString();
                C3841.this.f10537 = true;
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                C3841.this.f10536 = charSequence.toString();
                C3841.this.f10537 = true;
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˉ$ʼ, reason: contains not printable characters */
    class C3843 implements TextWatcher {
        C3843() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                C3841.this.f10536 = editable.toString();
                C3841.this.f10537 = true;
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            try {
                C3841.this.f10536 = charSequence.toString();
                C3841.this.f10537 = true;
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public C3841(int i, int i2, String str, boolean z, int i3) {
        this.f10524 = "";
        this.f10525 = 0;
        this.f10526 = "";
        this.f10527 = "";
        this.f10529 = false;
        this.f10530 = null;
        this.f10531 = false;
        this.f10532 = false;
        this.f10533 = null;
        this.f10534 = 0;
        this.f10535 = null;
        this.f10536 = "";
        this.f10537 = false;
        this.f10538 = null;
        this.f10539 = null;
        this.f10540 = -1;
        this.f10541 = null;
        this.f10542 = null;
        this.f10543 = null;
        this.f10523 = i;
        this.f10524 = C2604.m7144(i);
        this.f10525 = i2;
        if (i2 != 0) {
            this.f10526 = C2604.m7144(i2);
        }
        this.f10527 = str;
        this.f10528 = z;
        try {
            this.f10530 = C3069.m8093().getDrawable(i3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
