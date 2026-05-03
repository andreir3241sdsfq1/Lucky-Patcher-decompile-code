package p086;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import com.android.apksig.apk.ApkFormatException;
import java.io.File;
import java.io.IOException;
import p037.C2604;
import p085.C3033;
import p085.C3069;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3819 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Dialog f10497 = null;

    /* JADX INFO: renamed from: ʾˉ.ˆ$ʻ, reason: contains not printable characters */
    class C3820 implements RadioGroup.OnCheckedChangeListener {
        C3820() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioProxy) {
                C3069.f9219 = "p.apk";
                if (new File(C3069.f9235 + "/p.apk").exists() || C3069.f9230 == null) {
                    return;
                }
                C2604.m7212();
            }
            switch (i) {
                case R.id.radio10 /* 2131296702 */:
                    C3069.f9219 = "mod.market10.apk";
                    break;
                case R.id.radio10o /* 2131296703 */:
                    C3069.f9219 = "market10.apk";
                    break;
                case R.id.radio11 /* 2131296704 */:
                    C3069.f9219 = "mod.market11.apk";
                    break;
                case R.id.radio11o /* 2131296705 */:
                    C3069.f9219 = "market11.apk";
                    break;
                case R.id.radio12 /* 2131296706 */:
                    C3069.f9219 = "mod.market14.apk";
                    break;
                case R.id.radio12o /* 2131296707 */:
                    C3069.f9219 = "market14.apk";
                    break;
                case R.id.radio13 /* 2131296708 */:
                    C3069.f9219 = "mod.market20.apk";
                    break;
                case R.id.radio13o /* 2131296709 */:
                    C3069.f9219 = "market20.apk";
                    break;
                case R.id.radio23 /* 2131296710 */:
                    C3069.f9219 = "mod.market23.apk";
                    break;
                case R.id.radio23o /* 2131296711 */:
                    C3069.f9219 = "market23.apk";
                    break;
                case R.id.radio24 /* 2131296712 */:
                    C3069.f9219 = "mod.market24.apk";
                    break;
                case R.id.radio24o /* 2131296713 */:
                    C3069.f9219 = "market24.apk";
                    break;
                case R.id.radio27 /* 2131296714 */:
                    C3069.f9219 = "mod.market27.apk";
                    break;
                case R.id.radio27o /* 2131296715 */:
                    C3069.f9219 = "market27.apk";
                    break;
                case R.id.radio28 /* 2131296716 */:
                    C3069.f9219 = "mod.market29.apk";
                    break;
                case R.id.radio28o /* 2131296717 */:
                    C3069.f9219 = "market29.apk";
                    break;
                case R.id.radio33 /* 2131296718 */:
                    C3069.f9219 = "mod.market33.apk";
                    break;
                case R.id.radio33o /* 2131296719 */:
                    C3069.f9219 = "market33.apk";
                    break;
                case R.id.radio37 /* 2131296720 */:
                    C3069.f9219 = "mod.market37.apk";
                    break;
                case R.id.radio37max /* 2131296721 */:
                    C3069.f9219 = "mod.market37max.apk";
                    break;
                case R.id.radio37o /* 2131296722 */:
                    C3069.f9219 = "market37.apk";
                    break;
                case R.id.radio40 /* 2131296723 */:
                    C3069.f9219 = "mod.market40.apk";
                    break;
                case R.id.radio40max /* 2131296724 */:
                    C3069.f9219 = "mod.market40max.apk";
                    break;
                case R.id.radio40o /* 2131296725 */:
                    C3069.f9219 = "market40.apk";
                    break;
                case R.id.radio45 /* 2131296726 */:
                    C3069.f9219 = "mod.market45.apk";
                    break;
                case R.id.radio45max /* 2131296727 */:
                    C3069.f9219 = "mod.market45max.apk";
                    break;
                case R.id.radio45o /* 2131296728 */:
                    C3069.f9219 = "market45.apk";
                    break;
                case R.id.radio9 /* 2131296729 */:
                    C3069.f9219 = "mod.market9.apk";
                    break;
                case R.id.radio9o /* 2131296730 */:
                    C3069.f9219 = "market9.apk";
                    break;
                default:
                    switch (i) {
                        case R.id.radioTV /* 2131296774 */:
                            C3069.f9219 = "mod.market9tv.apk";
                            break;
                        case R.id.radioTVo /* 2131296775 */:
                            C3069.f9219 = "market9tv.apk";
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ʼ, reason: contains not printable characters */
    class RunnableC3821 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f10499;

        RunnableC3821(CheckBox checkBox) {
            this.f10499 = checkBox;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2604.m7205()) {
                return;
            }
            final CheckBox checkBox = this.f10499;
            C3069.m8114(new Runnable() { // from class: ʾˉ.ˈ
                @Override // java.lang.Runnable
                public final void run() {
                    checkBox.setVisibility(8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ʽ, reason: contains not printable characters */
    class C3822 implements CompoundButton.OnCheckedChangeListener {
        C3822() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.f9325 = z;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ʾ, reason: contains not printable characters */
    class ViewOnClickListenerC3823 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f10502;

        ViewOnClickListenerC3823(CheckBox checkBox) {
            this.f10502 = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CheckBox checkBox = (CheckBox) view;
            if (!C3069.f9221) {
                if (((!C3069.f9219.equals("p.apk") && !C3069.f9219.startsWith("mod.market")) || !C2604.m7341() || !C2604.m7344()) && !C3069.f9219.startsWith("market")) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.install_as_user_app_note));
                    checkBox.setChecked(false);
                    C3069.f9220 = false;
                    return;
                } else {
                    if (!checkBox.isChecked()) {
                        C3069.f9220 = false;
                        return;
                    }
                    this.f10502.setChecked(false);
                    C3069.f9392 = false;
                    C3069.f9220 = true;
                    return;
                }
            }
            if (checkBox.isChecked()) {
                this.f10502.setChecked(false);
                C3069.f9392 = false;
                C3069.f9220 = true;
            } else {
                if (!C3069.f9219.startsWith("mod.") || Integer.valueOf(C3069.f9219.replace("mod.market", "").replace(".apk", "").replace("max", "").replace("tv", "")).intValue() < 13) {
                    C3069.f9220 = false;
                    return;
                }
                C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_install_new_mod_market) + "\n" + C2604.m7147(R.string.warning_install_new_mod_market2, C2604.m7144(R.string.google_play_installer_clear_data_google_services)));
                C3069.f9220 = true;
                checkBox.setChecked(true);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ʿ, reason: contains not printable characters */
    class ViewOnClickListenerC3824 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f10504;

        ViewOnClickListenerC3824(CheckBox checkBox) {
            this.f10504 = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CheckBox checkBox = (CheckBox) view;
            if (!C3069.f9221) {
                if (((!C3069.f9219.equals("p.apk") && !C3069.f9219.startsWith("mod.market")) || !C2604.m7341() || !C2604.m7344()) && !C3069.f9219.startsWith("market")) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.install_as_user_app_note));
                    checkBox.setChecked(false);
                    C3069.f9392 = false;
                    return;
                } else {
                    if (!checkBox.isChecked()) {
                        C3069.f9392 = false;
                        return;
                    }
                    this.f10504.setChecked(false);
                    C3069.f9220 = false;
                    C3069.f9392 = true;
                    return;
                }
            }
            if (!checkBox.isChecked()) {
                C3069.f9392 = false;
                return;
            }
            this.f10504.setChecked(false);
            C3069.f9220 = false;
            if (!C3069.f9219.startsWith("mod.") || Integer.valueOf(C3069.f9219.replace("mod.market", "").replace(".apk", "").replace("max", "").replace("tv", "")).intValue() < 13) {
                C3069.f9392 = true;
                return;
            }
            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_install_new_mod_market) + "\n" + C2604.m7147(R.string.warning_install_new_mod_market2, C2604.m7144(R.string.google_play_installer_clear_data_google_services)));
            C3069.f9392 = false;
            checkBox.setChecked(false);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ, reason: contains not printable characters */
    class ViewOnClickListenerC3825 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʻ, reason: contains not printable characters */
        class RunnableC3826 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʻ$ʻ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3827 implements DialogInterface.OnClickListener {
                DialogInterfaceOnClickListenerC3827() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (C2604.m7069("/system/framework/core.jar") != null && !C2604.m7055().equals("ART")) {
                        C3069.f9303 = true;
                    } else if (C3069.f9284 >= 20 && C2604.m7055().equals("ART") && C2604.m7173()) {
                        C3069.f9303 = true;
                    } else {
                        C3069.f9303 = false;
                    }
                    C3069.f9306 = true;
                    C3069.f9230.m8163("_patch1_patch2");
                }
            }

            RunnableC3826() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.start_market_message), new DialogInterfaceOnClickListenerC3827(), null, null);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʼ, reason: contains not printable characters */
        class RunnableC3828 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʼ$ʻ, reason: contains not printable characters */
            class RunnableC3829 implements Runnable {
                RunnableC3829() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.proxyGP_install_error));
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʼ$ʼ, reason: contains not printable characters */
            class RunnableC3830 implements Runnable {

                /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʼ$ʼ$ʻ, reason: contains not printable characters */
                class RunnableC3831 implements Runnable {
                    RunnableC3831() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C3069.m8128(new C3033(C3069.m8089(), new File(C3069.f9235 + "/p.apk"), false), true);
                    }
                }

                RunnableC3830() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    new C2604("").m7366("pm uninstall com.android.vending");
                    C3069.m8114(new RunnableC3831());
                }
            }

            RunnableC3828() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C3069.f9220) {
                    C3069.m8116(new RunnableC3830());
                    return;
                }
                if (!new File(C3069.f9235 + "/p.apk").exists()) {
                    C3069.m8114(new RunnableC3829());
                    return;
                }
                C3033 c3033 = new C3033(C3069.m8089(), new File(C3069.f9235 + "/p.apk"), false);
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m8185(c3033, C3069.f9392);
                }
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ, reason: contains not printable characters */
        class RunnableC3832 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʻ, reason: contains not printable characters */
            class RunnableC3833 implements Runnable {

                /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʻ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3834 implements DialogInterface.OnClickListener {
                    DialogInterfaceOnClickListenerC3834() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (C2604.m7069("/system/framework/core.jar") != null && !C2604.m7055().equals("ART")) {
                            C3069.f9303 = true;
                        } else if (C3069.f9284 >= 20 && C2604.m7055().equals("ART") && C2604.m7173()) {
                            C3069.f9303 = true;
                        } else {
                            C3069.f9303 = false;
                        }
                        C3069.f9306 = true;
                        C3069.f9230.m8163("_patch1_patch2");
                    }
                }

                RunnableC3833() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.start_market_message), new DialogInterfaceOnClickListenerC3834(), null, null);
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʼ, reason: contains not printable characters */
            class RunnableC3835 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ C3033 f10516;

                /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʼ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3836 implements DialogInterface.OnClickListener {

                    /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3837 implements Runnable {
                        RunnableC3837() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C3069.m8120(11);
                            if (new File(C3069.f9236 + "/Download/" + C3069.f9219.replace("mod.", "")).exists()) {
                                C3033 c3033 = new C3033(C3069.m8089(), new File(C3069.f9236 + "/Download/" + C3069.f9219.replace("mod.", "")), false);
                                C3069.f9392 = true;
                                C3069.f9230.m8185(c3033, true);
                                C3069.m8111(11);
                            }
                        }
                    }

                    DialogInterfaceOnClickListenerC3836() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        RunnableC3837 runnableC3837 = new RunnableC3837();
                        C2604.m7011(C3069.f9219.replace("mod.", ""), runnableC3837, runnableC3837);
                    }
                }

                /* JADX INFO: renamed from: ʾˉ.ˆ$ˆ$ʽ$ʼ$ʼ, reason: contains not printable characters */
                class RunnableC3838 implements Runnable {
                    RunnableC3838() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String str = C3069.f9219;
                        C3069.m8128(RunnableC3835.this.f10516, true);
                    }
                }

                RunnableC3835(C3033 c3033) {
                    this.f10516 = c3033;
                }

                @Override // java.lang.Runnable
                public void run() {
                    new C2604("").m7366("pm uninstall com.android.vending");
                    try {
                        if (C3069.f9219.startsWith("mod.")) {
                            if (C3069.m8092().getPackageInfo("com.android.vending", 0).versionCode > C2604.m7151(new File(C3069.f9236 + "/Download/" + C3069.f9219))) {
                                C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.downgrade_version_googlepaly_in_system_partition), new DialogInterfaceOnClickListenerC3836(), null, null);
                                return;
                            }
                        }
                        C3069.m8114(new RunnableC3838());
                    } catch (PackageManager.NameNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (ApkFormatException e2) {
                        throw new RuntimeException(e2);
                    } catch (IOException e3) {
                        throw new RuntimeException(e3);
                    }
                }
            }

            RunnableC3832() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (new File(C3069.f9236 + "/Download/" + C3069.f9219).exists()) {
                    try {
                        C3033 c3033 = new C3033(C3069.m8089(), new File(C3069.f9236 + "/Download/" + C3069.f9219), false);
                        if (C3069.f9220) {
                            C3069.m8116(new RunnableC3835(c3033));
                            return;
                        }
                        if (C2604.m7183(C3069.m8089().getPackageName())) {
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_app_installed_on_sdcard_block));
                            return;
                        }
                        if (C3069.f9219.contains("mod.") && (!C2604.m7341() || !C2604.m7344())) {
                            C3069.m8114(new RunnableC3833());
                            return;
                        }
                        if (!C3069.f9219.startsWith("mod.") || Integer.valueOf(C3069.f9219.replace("mod.market", "").replace(".apk", "").replace("max", "").replace("tv", "")).intValue() < 13) {
                            C3069.f9230.m8185(c3033, C3069.f9392);
                            return;
                        }
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_install_new_mod_market) + "\n" + C2604.m7147(R.string.warning_install_new_mod_market2, C2604.m7144(R.string.google_play_installer_clear_data_google_services)));
                    } catch (Exception e) {
                        e.printStackTrace();
                        String str = C3069.f9219;
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.corrupt_download));
                    }
                }
            }
        }

        ViewOnClickListenerC3825() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!C3069.f9219.equals("p.apk")) {
                RunnableC3832 runnableC3832 = new RunnableC3832();
                C2604.m7011(C3069.f9219, runnableC3832, runnableC3832);
            } else if (C2604.m7341()) {
                new Thread(new RunnableC3828()).start();
            } else {
                C3069.m8114(new RunnableC3826());
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8374() {
        Dialog dialog = this.f10497;
        if (dialog != null) {
            dialog.dismiss();
            this.f10497 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0583 A[Catch: Exception -> 0x057f, NameNotFoundException -> 0x0581, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x057f, blocks: (B:15:0x0556, B:17:0x0568, B:19:0x056e, B:22:0x0574, B:27:0x0583, B:29:0x0588, B:30:0x058b), top: B:38:0x0556 }] */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Dialog m8375() {
        /*
            Method dump skipped, instruction units count: 1555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3819.m8375():android.app.Dialog");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m8376() {
        if (this.f10497 == null) {
            this.f10497 = m8375();
        }
        Dialog dialog = this.f10497;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ˆ$ˈ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3839 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3839() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }
    }
}
