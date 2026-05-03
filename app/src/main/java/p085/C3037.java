package p085;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p037.C2604;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˈ.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3037 extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f9167;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public C3036[] f9168;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Context f9169;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public ExpandableListView f9170;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f9171;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public ArrayList<View> f9172;

    /* JADX INFO: renamed from: ʾˈ.ـ$ʻ, reason: contains not printable characters */
    class C3038 implements CompoundButton.OnCheckedChangeListener {
        C3038() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("fixedapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ʼ, reason: contains not printable characters */
    class C3039 implements CompoundButton.OnCheckedChangeListener {
        C3039() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("noneapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ʽ, reason: contains not printable characters */
    class C3040 implements CompoundButton.OnCheckedChangeListener {
        C3040() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("systemapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ʾ, reason: contains not printable characters */
    class C3041 implements RadioGroup.OnCheckedChangeListener {
        C3041() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            switch (i) {
                case R.id.radioRootAuto /* 2131296763 */:
                    C3069.m8088().edit().putInt("root_force", 0).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
                case R.id.radioRootOff /* 2131296765 */:
                    C3069.m8088().edit().putInt("root_force", 2).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
                case R.id.radioRootOn /* 2131296766 */:
                    C3069.m8088().edit().putInt("root_force", 1).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ʿ, reason: contains not printable characters */
    class C3042 implements RadioGroup.OnCheckedChangeListener {
        C3042() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioNonRoot) {
                C3069.m8088().edit().putBoolean("use_root_apks_installer", false).commit();
            } else {
                if (i != R.id.radioRootMode) {
                    return;
                }
                C3069.m8088().edit().putBoolean("use_root_apks_installer", true).commit();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˆ, reason: contains not printable characters */
    class C3043 implements RadioGroup.OnCheckedChangeListener {
        C3043() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            switch (i) {
                case R.id.radioSplitInstaller /* 2131296771 */:
                    C3069.m8088().edit().putBoolean("use_splite_installer_for_apk_files", true).commit();
                    break;
                case R.id.radioStandartMode /* 2131296772 */:
                    C3069.m8088().edit().putBoolean("use_splite_installer_for_apk_files", false).commit();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˈ, reason: contains not printable characters */
    class C3044 implements RadioGroup.OnCheckedChangeListener {
        C3044() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioAppProcess) {
                C3069.m8088().edit().putBoolean("use_app_process", true).commit();
                C3069.m8088().edit().putBoolean("force_use_app_process", true).commit();
                C3069.f9269 = C2604.m7125();
                C3069.f9270 = C2604.m7127();
                return;
            }
            if (i != R.id.radioDalvikvm) {
                return;
            }
            C3069.m8088().edit().putBoolean("use_app_process", false).commit();
            C3069.m8088().edit().putBoolean("force_use_app_process", false).commit();
            C3069.f9269 = C2604.m7125();
            C3069.f9270 = C2604.m7127();
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˉ, reason: contains not printable characters */
    class C3045 implements RadioGroup.OnCheckedChangeListener {
        C3045() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioLabel) {
                C3069.m8088().edit().putInt("apkname", 0).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            } else {
                if (i != R.id.radioPkg) {
                    return;
                }
                C3069.m8088().edit().putInt("apkname", 1).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˊ, reason: contains not printable characters */
    class C3046 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ʻ, reason: contains not printable characters */
        class RunnableC3047 implements Runnable {
            RunnableC3047() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ʼ, reason: contains not printable characters */
        class RunnableC3048 implements Runnable {
            RunnableC3048() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ʽ, reason: contains not printable characters */
        class RunnableC3049 implements Runnable {
            RunnableC3049() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ʾ, reason: contains not printable characters */
        class RunnableC3050 implements Runnable {
            RunnableC3050() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ʿ, reason: contains not printable characters */
        class RunnableC3051 implements Runnable {
            RunnableC3051() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ˆ, reason: contains not printable characters */
        class RunnableC3052 implements Runnable {
            RunnableC3052() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ˈ, reason: contains not printable characters */
        class RunnableC3053 implements Runnable {
            RunnableC3053() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ˉ, reason: contains not printable characters */
        class RunnableC3054 implements Runnable {
            RunnableC3054() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = C3069.f9219;
                C3069.m8120(11);
                C3069.f9261.m8396(false);
                C3069.f9261.m8397(C2604.m7144(R.string.wait));
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˊ$ˊ, reason: contains not printable characters */
        class RunnableC3055 implements Runnable {
            RunnableC3055() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8111(11);
            }
        }

        C3046() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i != R.id.radioDefIcon) {
                switch (i) {
                    case R.id.radioIcon2 /* 2131296747 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 1).commit();
                        C3069.m8114(new RunnableC3048());
                        C2604.m7256(1);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon3 /* 2131296748 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 2).commit();
                        C3069.m8114(new RunnableC3049());
                        C2604.m7256(2);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon4 /* 2131296749 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 3).commit();
                        C3069.m8114(new RunnableC3050());
                        C2604.m7256(3);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon5 /* 2131296750 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 4).commit();
                        C3069.m8114(new RunnableC3051());
                        C2604.m7256(4);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon6 /* 2131296751 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 5).commit();
                        C3069.m8114(new RunnableC3052());
                        C2604.m7256(5);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon7 /* 2131296752 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 5).commit();
                        C3069.m8114(new RunnableC3053());
                        C2604.m7256(6);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                    case R.id.radioIcon8 /* 2131296753 */:
                        C3069.m8088().edit().putInt("default_icon_for_lp", 5).commit();
                        C3069.m8114(new RunnableC3054());
                        C2604.m7256(7);
                        C3069.m8088().edit().putBoolean("settings_change", true).commit();
                        C3069.f9228 = true;
                        break;
                }
            } else {
                C3069.m8088().edit().putInt("default_icon_for_lp", 0).commit();
                C3069.m8114(new RunnableC3047());
                C2604.m7256(0);
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            }
            String str = C3069.f9219;
            C3069.m8114(new RunnableC3055());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˋ, reason: contains not printable characters */
    class ViewOnClickListenerC3056 implements View.OnClickListener {
        ViewOnClickListenerC3056() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String absolutePath = ((C3033) view.getTag()).f9141.getAbsolutePath();
            C3069.f9267 = absolutePath;
            if (C2604.m7168(absolutePath) && C2604.m7047(new File(C3069.f9267)) == null) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.installer_error_bad_apks_file));
                return;
            }
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m8225();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˎ, reason: contains not printable characters */
    class ViewOnClickListenerC3057 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3036 f9192;

        /* JADX INFO: renamed from: ʾˈ.ـ$ˎ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3058 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ C3033 f9194;

            DialogInterfaceOnClickListenerC3058(C3033 c3033) {
                this.f9194 = c3033;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i != -1) {
                    return;
                }
                this.f9194.f9141.delete();
                ViewOnClickListenerC3057.this.f9192.f9155.remove(this.f9194);
                C3037.this.notifyDataSetChanged();
                if (ViewOnClickListenerC3057.this.f9192.f9155.size() == 0) {
                    ViewOnClickListenerC3057 viewOnClickListenerC3057 = ViewOnClickListenerC3057.this;
                    C3037.this.m8064(viewOnClickListenerC3057.f9192);
                }
            }
        }

        /* JADX INFO: renamed from: ʾˈ.ـ$ˎ$ʼ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3059 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ C3033 f9196;

            DialogInterfaceOnClickListenerC3059(C3033 c3033) {
                this.f9196 = c3033;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                File[] fileArrListFiles;
                if (i != -1) {
                    return;
                }
                try {
                    File file = new File(C3069.f9236 + "/Backup/Data/" + this.f9196.f9136);
                    if (file.getAbsolutePath().equals(this.f9196.f9141.getAbsolutePath()) && (fileArrListFiles = this.f9196.f9141.listFiles()) != null && fileArrListFiles.length > 0) {
                        int length = fileArrListFiles.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                new C2604("").m7345(this.f9196.f9141);
                                break;
                            }
                            if (fileArrListFiles[i2].isDirectory()) {
                                new File(this.f9196.f9141.getAbsolutePath() + "/data.lpbkp").delete();
                                new File(this.f9196.f9141.getAbsolutePath() + "/dbdata.lpbkp").delete();
                                new File(this.f9196.f9141.getAbsolutePath() + "/sddata.lpbkp").delete();
                                break;
                            }
                            i2++;
                        }
                    } else {
                        new C2604("").m7345(this.f9196.f9141);
                    }
                    if (file.exists()) {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 == null || fileArrListFiles2.length == 0) {
                            new C2604("").m7345(file);
                        } else {
                            for (File file2 : fileArrListFiles2) {
                                if (file2.isDirectory() || file2.getName().endsWith(".lpbkp")) {
                                    break;
                                }
                            }
                            new C2604("").m7345(file);
                        }
                    }
                    ViewOnClickListenerC3057.this.f9192.f9155.remove(this.f9196);
                    C3037.this.notifyDataSetChanged();
                    if (ViewOnClickListenerC3057.this.f9192.f9155.size() == 0) {
                        ViewOnClickListenerC3057 viewOnClickListenerC3057 = ViewOnClickListenerC3057.this;
                        C3037.this.m8064(viewOnClickListenerC3057.f9192);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        ViewOnClickListenerC3057(C3036 c3036) {
            this.f9192 = c3036;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3033 c3033 = (C3033) view.getTag();
            if (c3033.f9143) {
                DialogInterfaceOnClickListenerC3059 dialogInterfaceOnClickListenerC3059 = new DialogInterfaceOnClickListenerC3059(c3033);
                C2604.m7268(new C3006(C3069.f9230.mo1909()).m8021(C2604.m7144(R.string.warning)).m8038(C2604.m7144(R.string.backup_settings_delete_message) + " " + c3033.f9136 + "?").m8009(C2604.m7144(R.string.Yes), dialogInterfaceOnClickListenerC3059).m8040(C2604.m7144(R.string.no), dialogInterfaceOnClickListenerC3059).m8006());
                return;
            }
            DialogInterfaceOnClickListenerC3058 dialogInterfaceOnClickListenerC3058 = new DialogInterfaceOnClickListenerC3058(c3033);
            C2604.m7268(new C3006(C3069.f9230.mo1909()).m8021(C2604.m7144(R.string.warning)).m8038(C2604.m7144(R.string.backup_delete_message) + " " + c3033.f9137 + "?").m8009(C2604.m7144(R.string.Yes), dialogInterfaceOnClickListenerC3058).m8040(C2604.m7144(R.string.no), dialogInterfaceOnClickListenerC3058).m8006());
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˏ, reason: contains not printable characters */
    class C3060 implements RadioGroup.OnCheckedChangeListener {
        C3060() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            switch (i) {
                case R.id.radioLarge /* 2131296756 */:
                    C3069.m8088().edit().putInt("viewsize", 2).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
                case R.id.radioMedium /* 2131296757 */:
                    C3069.m8088().edit().putInt("viewsize", 1).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
                case R.id.radioSmall /* 2131296768 */:
                    C3069.m8088().edit().putInt("viewsize", 0).commit();
                    C3069.m8088().edit().putBoolean("settings_change", true).commit();
                    C3069.f9228 = true;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ˑ, reason: contains not printable characters */
    class C3061 implements RadioGroup.OnCheckedChangeListener {
        C3061() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioLandscape) {
                C3069.m8088().edit().putInt("orientstion", 1).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            } else if (i == R.id.radioPortret) {
                C3069.m8088().edit().putInt("orientstion", 2).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            } else {
                if (i != R.id.radioSensor) {
                    return;
                }
                C3069.m8088().edit().putInt("orientstion", 3).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$י, reason: contains not printable characters */
    class C3062 implements RadioGroup.OnCheckedChangeListener {
        C3062() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (i == R.id.radioName) {
                C3069.m8088().edit().putInt("sortby", 1).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            } else if (i == R.id.radioStatus) {
                C3069.m8088().edit().putInt("sortby", 2).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            } else {
                if (i != R.id.radioTime) {
                    return;
                }
                C3069.m8088().edit().putInt("sortby", 3).commit();
                C3069.m8088().edit().putBoolean("settings_change", true).commit();
                C3069.f9228 = true;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ـ, reason: contains not printable characters */
    class C3063 implements CompoundButton.OnCheckedChangeListener {
        C3063() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("lvlapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ٴ, reason: contains not printable characters */
    class C3064 implements CompoundButton.OnCheckedChangeListener {
        C3064() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("adsapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ᐧ, reason: contains not printable characters */
    class C3065 implements CompoundButton.OnCheckedChangeListener {
        C3065() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("customapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    /* JADX INFO: renamed from: ʾˈ.ـ$ᴵ, reason: contains not printable characters */
    class C3066 implements CompoundButton.OnCheckedChangeListener {
        C3066() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            C3069.m8088().edit().putBoolean("modifapp", z).commit();
            C3069.m8088().edit().putBoolean("settings_change", true).commit();
            C3069.m8088().edit().putBoolean("lang_change", true).commit();
            C3069.f9228 = true;
        }
    }

    public C3037(Context context, int i, List<C3036> list) {
        this.f9168 = new C3036[0];
        this.f9170 = null;
        this.f9171 = false;
        this.f9172 = null;
        this.f9169 = context;
        this.f9167 = i;
        this.f9168 = (C3036[]) list.toArray(new C3036[list.size()]);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int m8059(int i) {
        int color = Color.parseColor("#DDDDDD");
        switch (i) {
            case R.string.bootview /* 2131820653 */:
                return Color.parseColor("#99cccc");
            case R.string.cleardalvik /* 2131820701 */:
                return Color.parseColor("#c2f055");
            case R.string.context_batch_operations /* 2131820717 */:
                return Color.parseColor("#99cccc");
            case R.string.context_clearhosts /* 2131820721 */:
                return Color.parseColor("#c2f055");
            case R.string.corepatches /* 2131820852 */:
                return Color.parseColor("#cc99cc");
            case R.string.dirbinder /* 2131820927 */:
                return Color.parseColor("#c2f055");
            case R.string.manage_magisk_module_apps /* 2131821329 */:
                return Color.parseColor("#cc99cc");
            case R.string.market_install /* 2131821331 */:
                return Color.parseColor("#cc99cc");
            case R.string.mod_market_check /* 2131821401 */:
                return Color.parseColor("#cc99cc");
            case R.string.odex_all_system_app /* 2131821481 */:
                return Color.parseColor("#ffffbb");
            case R.string.proxyGP_install /* 2131821569 */:
                return Color.parseColor("#cc99cc");
            case R.string.reboot /* 2131821590 */:
                return Color.parseColor("#fe6c00");
            case R.string.reboot_to_bootloader /* 2131821593 */:
                return Color.parseColor("#fe6c00");
            case R.string.reboot_to_recovery /* 2131821594 */:
                return Color.parseColor("#fe6c00");
            case R.string.remove_all_saved_purchases /* 2131821598 */:
                return Color.parseColor("#c2f055");
            case R.string.removefixes /* 2131821602 */:
                return Color.parseColor("#c2f055");
            case R.string.root_needed /* 2131821612 */:
                return Color.parseColor("#fe6c00");
            case R.string.set_default_to_install /* 2131821623 */:
                return Color.parseColor("#ffffbb");
            case R.string.toolbar_adfree /* 2131821739 */:
                return Color.parseColor("#c2f055");
            case R.string.xposed_settings /* 2131821810 */:
                return Color.parseColor("#cc99cc");
            default:
                return color;
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        C3036[] c3036Arr = this.f9168;
        if (c3036Arr == null || c3036Arr.length == 0) {
            return null;
        }
        return c3036Arr[i].f9155.get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C3036 group = getGroup(i);
        Object child = getChild(i, i2);
        if (group.f9158 == 9) {
            C3033 c3033 = (C3033) child;
            View viewInflate = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.backup_context_menu, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.conttext);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imgIcon);
            Button button = (Button) viewInflate.findViewById(R.id.button_share);
            button.setTag(child);
            button.setOnClickListener(new ViewOnClickListenerC3056());
            Button button2 = (Button) viewInflate.findViewById(R.id.button_del);
            button2.setTag(child);
            button2.setOnClickListener(new ViewOnClickListenerC3057(group));
            textView.setTextAppearance(this.f9169, C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            textView.setTextColor(-1);
            textView.setText(C2604.m7054("", "#A1C2F3", "bold"));
            if (c3033.f9143) {
                textView.append(C2604.m7054(C2604.m7144(R.string.context_restore_data), "#dada00", ""));
                if (c3033.f9140 > 0) {
                    textView.append(C2604.m7054("\n" + C2604.m7144(R.string.restore_version) + ": " + c3033.f9139 + " " + C2604.m7144(R.string.restore_build) + ": " + c3033.f9140, "#a0a0a0", ""));
                }
                textView.append(C2604.m7054("\n" + c3033.f9144, "#a0a0a0", ""));
                button.setVisibility(8);
                return viewInflate;
            }
            textView.append(C2604.m7054(C2604.m7144(R.string.restore_version) + ": " + c3033.f9139 + "\n" + C2604.m7144(R.string.restore_build) + ": " + c3033.f9140, "#dFdFdF", "bold"));
            StringBuilder sb = new StringBuilder();
            sb.append("\n");
            sb.append(c3033.f9144);
            SpannableString spannableStringM7054 = C2604.m7054(sb.toString(), "#dFdFdF", "");
            spannableStringM7054.setSpan(new RelativeSizeSpan(0.8f), 0, spannableStringM7054.length(), 0);
            textView.append(spannableStringM7054);
            if (!c3033.f9142) {
                imageView.setImageDrawable(null);
                return viewInflate;
            }
            imageView.setPadding((int) C2604.m7214(8.0f), 0, 0, 0);
            imageView.setVisibility(0);
            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.round_scatter_plot_white_36));
            imageView.setColorFilter(Color.parseColor("#FF00BCD4"), PorterDuff.Mode.MULTIPLY);
            return viewInflate;
        }
        Integer num = (Integer) child;
        switch (num.intValue()) {
            case 1:
                View viewInflate2 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_text_size_pref_view, (ViewGroup) null);
                RadioGroup radioGroup = (RadioGroup) viewInflate2.findViewById(R.id.radioGroupView);
                int i3 = C3069.m8088().getInt("viewsize", 0);
                if (i3 == 0) {
                    ((RadioButton) radioGroup.findViewById(R.id.radioSmall)).setChecked(true);
                } else if (i3 == 1) {
                    ((RadioButton) radioGroup.findViewById(R.id.radioMedium)).setChecked(true);
                } else if (i3 == 2) {
                    ((RadioButton) radioGroup.findViewById(R.id.radioLarge)).setChecked(true);
                }
                radioGroup.setOnCheckedChangeListener(new C3060());
                return viewInflate2;
            case 2:
                View viewInflate3 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_orientation_pref_view, (ViewGroup) null);
                RadioGroup radioGroup2 = (RadioGroup) viewInflate3.findViewById(R.id.radioGroupOrient);
                int i4 = C3069.m8088().getInt("orientstion", 3);
                if (i4 == 1) {
                    ((RadioButton) radioGroup2.findViewById(R.id.radioLandscape)).setChecked(true);
                } else if (i4 == 2) {
                    ((RadioButton) radioGroup2.findViewById(R.id.radioPortret)).setChecked(true);
                } else if (i4 == 3) {
                    ((RadioButton) radioGroup2.findViewById(R.id.radioSensor)).setChecked(true);
                }
                radioGroup2.setOnCheckedChangeListener(new C3061());
                return viewInflate3;
            case 3:
                View viewInflate4 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_sort_pref_view, (ViewGroup) null);
                RadioGroup radioGroup3 = (RadioGroup) viewInflate4.findViewById(R.id.radioGroupSort);
                int i5 = C3069.m8088().getInt("sortby", 2);
                if (i5 == 1) {
                    ((RadioButton) radioGroup3.findViewById(R.id.radioName)).setChecked(true);
                } else if (i5 == 2) {
                    ((RadioButton) radioGroup3.findViewById(R.id.radioStatus)).setChecked(true);
                } else if (i5 == 3) {
                    ((RadioButton) radioGroup3.findViewById(R.id.radioTime)).setChecked(true);
                }
                radioGroup3.setOnCheckedChangeListener(new C3062());
                return viewInflate4;
            case 4:
                View viewInflate5 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_categoty_pref_view, (ViewGroup) null);
                CheckBox checkBox = (CheckBox) viewInflate5.findViewById(R.id.checkBoxLVL);
                checkBox.setChecked(C3069.m8088().getBoolean("lvlapp", true));
                checkBox.append(C2604.m7053("\n" + C2604.m7144(R.string.lvldescr), -7829368, ""));
                checkBox.setOnCheckedChangeListener(new C3063());
                CheckBox checkBox2 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxADS);
                checkBox2.setChecked(C3069.m8088().getBoolean("adsapp", true));
                checkBox2.append(C2604.m7053("\n" + C2604.m7144(R.string.adsdescr), -7829368, ""));
                checkBox2.setOnCheckedChangeListener(new C3064());
                CheckBox checkBox3 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxCUSTOM);
                checkBox3.setChecked(C3069.m8088().getBoolean("customapp", true));
                checkBox3.append(C2604.m7053("\n" + C2604.m7144(R.string.customdescr), -7829368, ""));
                checkBox3.setOnCheckedChangeListener(new C3065());
                CheckBox checkBox4 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxModify);
                checkBox4.setChecked(C3069.m8088().getBoolean("modifapp", true));
                checkBox4.append(C2604.m7053("\n" + C2604.m7144(R.string.modifdescr), -7829368, ""));
                checkBox4.setOnCheckedChangeListener(new C3066());
                CheckBox checkBox5 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxFIX);
                checkBox5.setChecked(C3069.m8088().getBoolean("fixedapp", true));
                checkBox5.append(C2604.m7053("\n" + C2604.m7144(R.string.fixeddescr), -7829368, ""));
                checkBox5.setOnCheckedChangeListener(new C3038());
                CheckBox checkBox6 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxNONE);
                checkBox6.setChecked(C3069.m8088().getBoolean("noneapp", true));
                checkBox6.append(C2604.m7053("\n" + C2604.m7144(R.string.nonedescr), -7829368, ""));
                checkBox6.setOnCheckedChangeListener(new C3039());
                CheckBox checkBox7 = (CheckBox) viewInflate5.findViewById(R.id.checkBoxSYS);
                checkBox7.setChecked(C3069.m8088().getBoolean("systemapp", true));
                checkBox7.append(C2604.m7053("\n" + C2604.m7144(R.string.sysdescr), -7829368, ""));
                checkBox7.setOnCheckedChangeListener(new C3040());
                return viewInflate5;
            case 5:
                View viewInflate6 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_root_pref_view, (ViewGroup) null);
                RadioGroup radioGroup4 = (RadioGroup) viewInflate6.findViewById(R.id.radioGroupRoot);
                int i6 = C3069.m8088().getInt("root_force", 0);
                if (i6 == 0) {
                    ((RadioButton) radioGroup4.findViewById(R.id.radioRootAuto)).setChecked(true);
                } else if (i6 == 1) {
                    ((RadioButton) radioGroup4.findViewById(R.id.radioRootOn)).setChecked(true);
                } else if (i6 == 2) {
                    ((RadioButton) radioGroup4.findViewById(R.id.radioRootOff)).setChecked(true);
                }
                radioGroup4.setOnCheckedChangeListener(new C3041());
                return viewInflate6;
            case 6:
                View viewInflate7 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_name_sheme_pref_view, (ViewGroup) null);
                RadioGroup radioGroup5 = (RadioGroup) viewInflate7.findViewById(R.id.radioGroupNameSheme);
                int i7 = C3069.m8088().getInt("apkname", 0);
                if (i7 == 0) {
                    ((RadioButton) radioGroup5.findViewById(R.id.radioLabel)).setChecked(true);
                } else if (i7 == 1) {
                    ((RadioButton) radioGroup5.findViewById(R.id.radioPkg)).setChecked(true);
                }
                radioGroup5.setOnCheckedChangeListener(new C3045());
                return viewInflate7;
            case 7:
                View viewInflate8 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_icon_change_pref_view, (ViewGroup) null);
                RadioGroup radioGroup6 = (RadioGroup) viewInflate8.findViewById(R.id.radioGroupIconChange);
                switch (C3069.m8088().getInt("default_icon_for_lp", 0)) {
                    case 0:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioDefIcon)).setChecked(true);
                        break;
                    case 1:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon2)).setChecked(true);
                        break;
                    case 2:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon3)).setChecked(true);
                        break;
                    case 3:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon4)).setChecked(true);
                        break;
                    case 4:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon5)).setChecked(true);
                        break;
                    case 5:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon6)).setChecked(true);
                        break;
                    case 6:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon7)).setChecked(true);
                        break;
                    case 7:
                        ((RadioButton) radioGroup6.findViewById(R.id.radioIcon8)).setChecked(true);
                        break;
                }
                radioGroup6.setOnCheckedChangeListener(new C3046());
                return viewInflate8;
            case 8:
                View viewInflate9 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_java_root_method_pref_view, (ViewGroup) null);
                RadioGroup radioGroup7 = (RadioGroup) viewInflate9.findViewById(R.id.radioGroupJavaRoot);
                if (C3069.m8088().getBoolean("use_app_process", false)) {
                    RadioButton radioButton = (RadioButton) radioGroup7.findViewById(R.id.radioAppProcess);
                    if (radioButton != null) {
                        radioButton.setChecked(true);
                    }
                } else {
                    RadioButton radioButton2 = (RadioButton) radioGroup7.findViewById(R.id.radioDalvikvm);
                    if (radioButton2 != null) {
                        radioButton2.setChecked(true);
                    }
                }
                radioGroup7.setOnCheckedChangeListener(new C3044());
                return viewInflate9;
            case 9:
            default:
                View viewInflate10 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_view, (ViewGroup) null);
                TextView textView2 = (TextView) viewInflate10.findViewById(R.id.textChild);
                textView2.setTextAppearance(this.f9169, C3069.m8094());
                textView2.setTextAppearance(this.f9169, C3069.m8094());
                textView2.setText(C2604.m7144(num.intValue()));
                ImageView imageView2 = (ImageView) viewInflate10.findViewById(R.id.child_image);
                imageView2.setImageDrawable(m8063(group.f9153));
                int iM8059 = m8059(getGroup(i).f9153);
                imageView2.setColorFilter(iM8059, PorterDuff.Mode.MULTIPLY);
                textView2.setTextColor(iM8059);
                return viewInflate10;
            case 10:
                View viewInflate11 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_method_apks_installer_pref_view, (ViewGroup) null);
                RadioGroup radioGroup8 = (RadioGroup) viewInflate11.findViewById(R.id.radioGroupInstallerMode);
                if (C3069.m8088().getBoolean("use_root_apks_installer", true)) {
                    RadioButton radioButton3 = (RadioButton) radioGroup8.findViewById(R.id.radioRootMode);
                    if (radioButton3 != null) {
                        radioButton3.setChecked(true);
                    }
                } else {
                    RadioButton radioButton4 = (RadioButton) radioGroup8.findViewById(R.id.radioNonRoot);
                    if (radioButton4 != null) {
                        radioButton4.setChecked(true);
                    }
                }
                radioGroup8.setOnCheckedChangeListener(new C3042());
                return viewInflate11;
            case 11:
                View viewInflate12 = ((LayoutInflater) this.f9169.getSystemService("layout_inflater")).inflate(R.layout.child_method_apk_installer_pref_view, (ViewGroup) null);
                RadioGroup radioGroup9 = (RadioGroup) viewInflate12.findViewById(R.id.radioGroupInstallerMode);
                if (C3069.m8088().getBoolean("use_splite_installer_for_apk_files", false)) {
                    RadioButton radioButton5 = (RadioButton) radioGroup9.findViewById(R.id.radioSplitInstaller);
                    if (radioButton5 != null) {
                        radioButton5.setChecked(true);
                    }
                } else {
                    RadioButton radioButton6 = (RadioButton) radioGroup9.findViewById(R.id.radioStandartMode);
                    if (radioButton6 != null) {
                        radioButton6.setChecked(true);
                    }
                }
                radioGroup9.setOnCheckedChangeListener(new C3043());
                return viewInflate12;
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        C3036[] c3036Arr = this.f9168;
        if (c3036Arr == null || c3036Arr.length == 0) {
            return 0;
        }
        return c3036Arr[i].f9155.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        C3036[] c3036Arr = this.f9168;
        if (c3036Arr == null || c3036Arr.length == 0) {
            return 0;
        }
        return c3036Arr.length;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        View viewInflate;
        C3036 group = getGroup(i);
        int i2 = group.f9153;
        ArrayList<View> arrayList = this.f9172;
        if (arrayList == null || arrayList.size() != this.f9168.length) {
            this.f9172 = new ArrayList<>(this.f9168.length);
            for (C3036 c3036 : this.f9168) {
                this.f9172.add(null);
            }
        }
        try {
            viewInflate = this.f9172.get(i);
        } catch (Exception unused) {
            viewInflate = null;
        }
        if (viewInflate == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f9169.getSystemService("layout_inflater");
            int i3 = group.f9157;
            if (i3 == 3) {
                viewInflate = layoutInflater.inflate(R.layout.group_check_view, (ViewGroup) null);
            } else {
                if (i3 == 4) {
                    View viewInflate2 = layoutInflater.inflate(R.layout.backup_context_menu, (ViewGroup) null);
                    TextView textView = (TextView) viewInflate2.findViewById(R.id.conttext);
                    ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.imgIcon);
                    Button button = (Button) viewInflate2.findViewById(R.id.button_share);
                    Button button2 = (Button) viewInflate2.findViewById(R.id.button_del);
                    ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.image_install);
                    if (group.f9163) {
                        imageView2.setVisibility(0);
                        imageView2.setImageDrawable(C3069.m8093().getDrawable(R.drawable.outline_save_white_24));
                        imageView2.setColorFilter(Color.parseColor("#00aF00"), PorterDuff.Mode.MULTIPLY);
                    }
                    button.setVisibility(8);
                    button2.setVisibility(8);
                    imageView.setImageDrawable(null);
                    textView.setTextAppearance(this.f9169, C3069.m8094());
                    textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
                    textView.setTextColor(-1);
                    textView.setText(C2604.m7054(group.f9166, "#A1C2F3", "bold"));
                    if (group.f9155.size() > 0) {
                        imageView.setImageDrawable(group.f9162);
                    }
                    this.f9172.set(i, viewInflate2);
                    return viewInflate2;
                }
                viewInflate = layoutInflater.inflate(R.layout.group_view, (ViewGroup) null);
            }
        }
        viewInflate.setClickable(false);
        int i4 = group.f9157;
        if (i4 != 4) {
            if (i4 == 0) {
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.textGroup);
                textView2.setTextAppearance(this.f9169, C3069.m8094());
                textView2.setTextAppearance(this.f9169, C3069.m8094());
                textView2.setText(C2604.m7144(i2));
                textView2.setTypeface(textView2.getTypeface(), 1);
                ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.group_image);
                imageView3.setImageDrawable(m8063(i2));
                imageView3.setVisibility(0);
                int iM8059 = m8059(i2);
                textView2.setTextColor(iM8059);
                imageView3.setColorFilter(iM8059, PorterDuff.Mode.MULTIPLY);
            } else if (i4 == 1) {
                ((LinearLayout) viewInflate.findViewById(R.id.parentViewGroup)).setPadding(10, 5, 50, 5);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.textGroup);
                textView3.setTextAppearance(this.f9169, C3069.m8094());
                textView3.setTextAppearance(this.f9169, C3069.m8094());
                textView3.setTextColor(Color.parseColor("#000000"));
                textView3.setTypeface(textView3.getTypeface(), 1);
                ((ImageView) viewInflate.findViewById(R.id.group_image)).setVisibility(8);
                viewInflate.setBackgroundColor(Color.parseColor("#9F9F9F"));
                textView3.setText(C2604.m7144(i2));
            } else if (i4 == 2) {
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.textGroup);
                textView4.setTextAppearance(this.f9169, C3069.m8094());
                textView4.setTextAppearance(this.f9169, C3069.m8094());
                textView4.setText(C2604.m7144(i2));
                textView4.setTypeface(textView4.getTypeface(), 1);
                textView4.setTextColor(Color.parseColor("#feeb9c"));
                ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.group_image);
                imageView4.setImageDrawable(m8063(i2));
                imageView4.setVisibility(0);
            } else if (i4 == 3) {
                TextView textView5 = (TextView) viewInflate.findViewById(R.id.textGroup);
                textView5.setTextAppearance(this.f9169, C3069.m8094());
                textView5.setTextAppearance(this.f9169, C3069.m8094());
                textView5.setText(C2604.m7144(i2));
                textView5.setTypeface(textView5.getTypeface(), 1);
                textView5.setTextColor(Color.parseColor("#feeb9c"));
                ImageView imageView5 = (ImageView) viewInflate.findViewById(R.id.group_image);
                CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.checkBoxPref);
                checkBox.setChecked(C3069.m8088().getBoolean(group.f9160, group.f9161));
                checkBox.setClickable(false);
                imageView5.setImageDrawable(m8063(i2));
                imageView5.setVisibility(0);
            }
            if (group.f9154 != 0) {
                TextView textView6 = (TextView) viewInflate.findViewById(R.id.textGroupDescr);
                textView6.setText(C2604.m7144(group.f9154));
                textView6.setTextColor(-3355444);
            } else {
                ((TextView) viewInflate.findViewById(R.id.textGroupDescr)).setVisibility(8);
            }
        }
        this.f9172.set(i, viewInflate);
        return viewInflate;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupCollapsed(int i) {
        super.onGroupCollapsed(i);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        super.onGroupExpanded(i);
        C3036[] c3036Arr = this.f9168;
        if (c3036Arr[i].f9157 != 4 || c3036Arr == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f9168.length; i2++) {
            if (i2 != i) {
                this.f9170.collapseGroup(i2);
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8060(ArrayList<C3036> arrayList) {
        this.f9168 = (C3036[]) arrayList.toArray(new C3036[arrayList.size()]);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8061() {
        this.f9168 = new C3036[0];
        this.f9172 = null;
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C3036 getGroup(int i) {
        return this.f9168[i];
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    Drawable m8063(int i) {
        switch (i) {
            case R.string.aboutmenu /* 2131820578 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.apk_create_option /* 2131820598 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.back /* 2131820615 */:
                return C3069.m8093().getDrawable(R.drawable.menu_back);
            case R.string.billing_hack_menu_disable /* 2131820633 */:
                Drawable drawable = C3069.m8093().getDrawable(R.drawable.android);
                drawable.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable;
            case R.string.billing_hack_menu_enable /* 2131820634 */:
                Drawable drawable2 = C3069.m8093().getDrawable(R.drawable.android);
                drawable2.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable2;
            case R.string.bootview /* 2131820653 */:
                Drawable drawable3 = C3069.m8093().getDrawable(R.drawable.auto);
                drawable3.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable3;
            case R.string.change_icon_lp /* 2131820686 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.change_lp_name /* 2131820688 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_editable);
            case R.string.cleardalvik /* 2131820701 */:
                return C3069.m8093().getDrawable(R.drawable.context_recycle);
            case R.string.context_batch_operations /* 2131820717 */:
                return C3069.m8093().getDrawable(R.drawable.auto);
            case R.string.context_move_selected_apps_to_sdcard /* 2131820746 */:
                return C3069.m8093().getDrawable(R.drawable.auto);
            case R.string.context_uninstall_selected_apps /* 2131820770 */:
                return C3069.m8093().getDrawable(R.drawable.context_recycle);
            case R.string.corepatches /* 2131820852 */:
                Drawable drawable4 = C3069.m8093().getDrawable(R.drawable.android);
                drawable4.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable4;
            case R.string.days_on_up /* 2131820910 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_editable);
            case R.string.dir_change /* 2131820925 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_editable);
            case R.string.dirbinder /* 2131820927 */:
                return C3069.m8093().getDrawable(R.drawable.context_permissions);
            case R.string.disable_autoupdate /* 2131820929 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.export_settings /* 2131820987 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.fast_start /* 2131820998 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.filter /* 2131821003 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_check_items);
            case R.string.help /* 2131821046 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.hide_notify /* 2131821195 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.hide_title_app /* 2131821197 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.import_settings /* 2131821205 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.langmenu /* 2131821308 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_check_items);
            case R.string.licensing_hack_menu_disable /* 2131821310 */:
                Drawable drawable5 = C3069.m8093().getDrawable(R.drawable.android);
                drawable5.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable5;
            case R.string.licensing_hack_menu_enable /* 2131821311 */:
                Drawable drawable6 = C3069.m8093().getDrawable(R.drawable.android);
                drawable6.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable6;
            case R.string.manage_magisk_module_apps /* 2131821329 */:
                Drawable drawable7 = C3069.m8093().getDrawable(R.drawable.android);
                drawable7.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable7;
            case R.string.market_install /* 2131821331 */:
                return C3069.m8093().getDrawable(R.drawable.context_restore);
            case R.string.mod_market_check /* 2131821401 */:
                return C3069.m8093().getDrawable(R.drawable.context_restore);
            case R.string.no_icon /* 2131821459 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.odex_all_system_app /* 2131821481 */:
                return C3069.m8093().getDrawable(R.drawable.context_deodex);
            case R.string.option_SELinux_permissive /* 2131821489 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_analytic /* 2131821491 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_autoupdate_custom_patches /* 2131821493 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_detailed_logs /* 2131821494 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_disable_removing_magisk_module_after_change_firmware /* 2131821496 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_force_turn_off_magisk /* 2131821498 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.option_remove_ads /* 2131821502 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.orientmenu /* 2131821505 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.proxyGP_install /* 2131821569 */:
                return C3069.m8093().getDrawable(R.drawable.context_restore);
            case R.string.reboot /* 2131821590 */:
                return C3069.m8093().getDrawable(R.drawable.context_patch_reboot);
            case R.string.reboot_to_bootloader /* 2131821593 */:
                return C3069.m8093().getDrawable(R.drawable.context_patch_reboot);
            case R.string.reboot_to_recovery /* 2131821594 */:
                return C3069.m8093().getDrawable(R.drawable.context_patch_reboot);
            case R.string.remove_all_saved_purchases /* 2131821598 */:
                Drawable drawable8 = C3069.m8093().getDrawable(R.drawable.android);
                drawable8.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable8;
            case R.string.removefixes /* 2131821602 */:
                return C3069.m8093().getDrawable(R.drawable.context_recycle);
            case R.string.reset_dialog_settings /* 2131821603 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.sendlog /* 2131821621 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.set_default_to_install /* 2131821623 */:
                Drawable drawable9 = C3069.m8093().getDrawable(R.drawable.auto);
                drawable9.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable9;
            case R.string.setting_confirm_exit /* 2131821628 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.settings_force_java_root_method /* 2131821631 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.settings_force_root /* 2131821635 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.settings_mode_apk_installer /* 2131821643 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.settings_mode_apks_installer /* 2131821645 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.sortmenu /* 2131821664 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.text_size /* 2131821723 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_selectable);
            case R.string.toolbar_adfree /* 2131821739 */:
                return C3069.m8093().getDrawable(R.drawable.context_ads);
            case R.string.update_lp /* 2131821763 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_run);
            case R.string.vibration /* 2131821772 */:
                return C3069.m8093().getDrawable(R.mipmap.ic_group_checkable);
            case R.string.xposed_settings /* 2131821810 */:
                Drawable drawable10 = C3069.m8093().getDrawable(R.drawable.android);
                drawable10.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
                return drawable10;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m8064(C3036 c3036) {
        List listAsList = Arrays.asList(this.f9168);
        if (listAsList.contains(c3036)) {
            ArrayList arrayList = new ArrayList(listAsList);
            ExpandableListView expandableListView = this.f9170;
            if (expandableListView != null) {
                expandableListView.collapseGroup(listAsList.indexOf(c3036));
            }
            arrayList.remove(c3036);
            this.f9168 = (C3036[]) arrayList.toArray(new C3036[arrayList.size()]);
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m8065(Comparator<C3036> comparator) {
        Arrays.sort(this.f9168, comparator);
        this.f9172 = null;
        notifyDataSetChanged();
    }

    public C3037(Context context, ExpandableListView expandableListView, int i, List<C3036> list) {
        this.f9168 = new C3036[0];
        this.f9171 = false;
        this.f9172 = null;
        this.f9169 = context;
        this.f9170 = expandableListView;
        this.f9167 = i;
        this.f9168 = (C3036[]) list.toArray(new C3036[list.size()]);
    }
}
