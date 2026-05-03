package p085;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import p037.C2604;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˈ.ᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3599 {

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static int f10126;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Dialog f10127;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Context f10129;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public View f10128 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f10130 = "%1d/%2d";

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f10131 = false;

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ʻ, reason: contains not printable characters */
    class RunnableC3600 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f10132;

        RunnableC3600(int i) {
            this.f10132 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressBar progressBar = (ProgressBar) C3599.this.f10127.findViewById(R.id.progressBarIncrement);
            progressBar.setVisibility(0);
            progressBar.setProgress(this.f10132);
            ((TextView) C3599.this.f10127.findViewById(R.id.increment_text_progress)).setText(String.format(C3599.this.f10130, Integer.valueOf(this.f10132), Integer.valueOf(C3599.f10126)));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ʼ, reason: contains not printable characters */
    class RunnableC3601 implements Runnable {
        RunnableC3601() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((TextView) C3599.this.f10127.findViewById(R.id.increment_text_progress)).setText(String.format(C3599.this.f10130, Integer.valueOf(((ProgressBar) C3599.this.f10127.findViewById(R.id.progressBarIncrement)).getProgress()), Integer.valueOf(C3599.f10126)));
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ʽ, reason: contains not printable characters */
    class ViewTreeObserverOnGlobalLayoutListenerC3602 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        int f10135 = 0;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        int f10136 = 0;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        int f10137 = 255;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        int f10138 = 0;

        ViewTreeObserverOnGlobalLayoutListenerC3602() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C3599 c3599 = C3599.this;
            if (c3599.f10131) {
                Window window = c3599.f10127.getWindow();
                this.f10138 = window.getDecorView().getWidth();
                int i = C3069.m8093().getDisplayMetrics().heightPixels;
                int i2 = C3069.m8093().getDisplayMetrics().widthPixels;
                if (i > i2) {
                    this.f10137 = 0;
                } else {
                    this.f10137 = 1;
                }
                int i3 = this.f10136;
                if (i3 == 0 || i3 != i2) {
                    this.f10135 = 0;
                    this.f10136 = i2;
                }
                int i4 = this.f10135;
                if (i4 == 0 || this.f10138 != i4) {
                    window.setGravity(17);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    float f = i2;
                    double dM8288 = C3599.this.m8288(f);
                    Double.isNaN(dM8288);
                    int i5 = (int) (dM8288 * 0.98d);
                    double dM82882 = C3599.this.m8288(f);
                    Double.isNaN(dM82882);
                    int i6 = (int) (dM82882 * 0.75d);
                    C3069.m8102("wight:" + this.f10138);
                    int i7 = this.f10137;
                    if (i7 == 0) {
                        int iM8290 = (int) C3599.this.m8290(i5);
                        attributes.width = iM8290;
                        this.f10135 = iM8290;
                    } else if (i7 == 1) {
                        int iM82902 = (int) C3599.this.m8290(i6);
                        attributes.width = iM82902;
                        this.f10135 = iM82902;
                    }
                    int i8 = attributes.width;
                    this.f10135 = i8;
                    if (C3599.this.m8288(i8) < 330.0f && C3599.this.m8288(this.f10136) >= 330.0f) {
                        int iM82903 = (int) C3599.this.m8290(330.0f);
                        attributes.width = iM82903;
                        this.f10135 = iM82903;
                    }
                    window.setAttributes(attributes);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ʾ, reason: contains not printable characters */
    class RunnableC3603 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f10140;

        RunnableC3603(int i) {
            this.f10140 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((LinearLayout) C3599.this.f10127.findViewById(R.id.title_layout)).setVisibility(0);
            ImageView imageView = (ImageView) C3599.this.f10127.findViewById(R.id.title_icon);
            imageView.setVisibility(0);
            imageView.setImageDrawable(C3599.this.f10129.getResources().getDrawable(this.f10140));
            ((TextView) C3599.this.f10127.findViewById(R.id.line0)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ʿ, reason: contains not printable characters */
    class RunnableC3604 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f10142;

        RunnableC3604(String str) {
            this.f10142 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((LinearLayout) C3599.this.f10127.findViewById(R.id.title_layout)).setVisibility(0);
            ((TextView) C3599.this.f10127.findViewById(R.id.title_text)).setText(this.f10142);
            ((TextView) C3599.this.f10127.findViewById(R.id.line0)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ˆ, reason: contains not printable characters */
    class RunnableC3605 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f10144;

        RunnableC3605(String str) {
            this.f10144 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((TextView) C3599.this.f10127.findViewById(R.id.dialog_message)).setText(this.f10144);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ˈ, reason: contains not printable characters */
    class RunnableC3606 implements Runnable {
        RunnableC3606() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ProgressBar) C3599.this.f10127.findViewById(R.id.progressBarIncrement)).setVisibility(0);
            ((LinearLayout) C3599.this.f10127.findViewById(R.id.increment_info_layout)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ˉ, reason: contains not printable characters */
    class RunnableC3607 implements Runnable {
        RunnableC3607() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ProgressBar) C3599.this.f10127.findViewById(R.id.progressBarIncrement)).setVisibility(8);
            ((LinearLayout) C3599.this.f10127.findViewById(R.id.increment_info_layout)).setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ᵢ$ˊ, reason: contains not printable characters */
    class RunnableC3608 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ int f10148;

        RunnableC3608(int i) {
            this.f10148 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((TextView) C3599.this.f10127.findViewById(R.id.increment_text_progress)).setText(String.format(C3599.this.f10130, Integer.valueOf(((ProgressBar) C3599.this.f10127.findViewById(R.id.progressBarIncrement)).getProgress()), Integer.valueOf(this.f10148)));
        }
    }

    public C3599(Context context, boolean z) {
        this.f10127 = null;
        this.f10129 = context;
        Dialog dialog = new Dialog(context);
        this.f10127 = dialog;
        dialog.setCanceledOnTouchOutside(false);
        this.f10127.requestWindowFeature(1);
        this.f10127.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f10127.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC3602());
        this.f10127.setContentView(R.layout.progress_dialog);
        this.f10127.setCancelable(false);
        ProgressBar progressBar = (ProgressBar) this.f10127.findViewById(R.id.progressBarIncrement);
        progressBar.setMax(0);
        progressBar.setProgress(0);
        progressBar.setSecondaryProgress(0);
        if (!z || C3069.f9284 < 19) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.f10127.getWindow().getDecorView().findViewById(R.id.adsView);
        linearLayout.setVisibility(0);
        C2604.m7196(linearLayout, null, null, null, true);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Dialog m8287() {
        return this.f10127;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public float m8288(float f) {
        return f / this.f10129.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean m8289() {
        return this.f10127.isShowing();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public float m8290(float f) {
        return f * this.f10129.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C3599 m8291(boolean z) {
        this.f10127.setCancelable(z);
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C3599 m8292() {
        this.f10131 = false;
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3607());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public C3599 m8293(int i) {
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3603(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public C3599 m8294() {
        this.f10131 = true;
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3606());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public C3599 m8295(int i) {
        try {
            f10126 = i;
            ProgressBar progressBar = (ProgressBar) this.f10127.findViewById(R.id.progressBarIncrement);
            progressBar.setVisibility(0);
            progressBar.setMax(f10126);
            ((Activity) this.f10129).runOnUiThread(new RunnableC3608(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public C3599 m8296(String str) {
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3605(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public C3599 m8297(DialogInterface.OnCancelListener onCancelListener) {
        this.f10127.setOnCancelListener(onCancelListener);
        return this;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public C3599 m8298(int i) {
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3600(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m8299(String str) {
        try {
            this.f10130 = str;
            ((Activity) this.f10129).runOnUiThread(new RunnableC3601());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public C3599 m8300(String str) {
        try {
            ((Activity) this.f10129).runOnUiThread(new RunnableC3604(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
}
