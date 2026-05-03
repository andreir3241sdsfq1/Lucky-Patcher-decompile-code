package p086;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.Zygisk;
import com.android.apksig.apk.ApkFormatException;
import com.ui.EditTextFix;
import com.xposed.XposedUtils;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javaroot.utils.C1647;
import javaroot.utils.C1649;
import javaroot.utils.C1666;
import javaroot.utils.C1688;
import javaroot.utils.C1729;
import javaroot.utils.C1752;
import javaroot.utils.C1760;
import javaroot.utils.C1765;
import net.lingala.zip4j.util.InternalZipConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p037.C2604;
import p038.C2692;
import p040.C2705;
import p040.C2721;
import p040.C2724;
import p041.C2731;
import p041.C2732;
import p041.C2733;
import p041.C2734;
import p085.C3006;
import p085.C3025;
import p085.C3033;
import p085.C3036;
import p085.C3037;
import p085.C3069;
import p085.C3590;
import ru.aaaaabai.installer.MainActivity;
import ru.aaaaabai.installer.PkgName;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3651 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean f10207 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static String f10208;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static TextView f10209;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static ListView f10210;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static String f10211;

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻ, reason: contains not printable characters */
    class C3652 implements InputFilter {
        C3652() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʻ, reason: contains not printable characters */
    class C3653 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10212;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10213;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10214;

        C3653(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10212 = c3006;
            this.f10213 = zArr;
            this.f10214 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10214[0] = false;
                return;
            }
            this.f10212.m8010().setChecked(false);
            this.f10213[0] = false;
            this.f10214[0] = true;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʼ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3654 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2732 f10215;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C2731 f10216;

        DialogInterfaceOnClickListenerC3654(C2732 c2732, C2731 c2731) {
            this.f10215 = c2732;
            this.f10216 = c2731;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2732 c2732 = this.f10215;
            if (c2732 != null) {
                c2732.close();
            }
            C2731 c2731 = this.f10216;
            if (c2731 != null) {
                c2731.close();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʽ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3655 implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2732 f10217;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C2731 f10218;

        DialogInterfaceOnCancelListenerC3655(C2732 c2732, C2731 c2731) {
            this.f10217 = c2732;
            this.f10218 = c2731;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C2732 c2732 = this.f10217;
            if (c2732 != null) {
                c2732.close();
            }
            C2731 c2731 = this.f10218;
            if (c2731 != null) {
                c2731.close();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ, reason: contains not printable characters */
    class RunnableC3656 implements Runnable {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ, reason: contains not printable characters */
        class RunnableC3657 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ, reason: contains not printable characters */
            class C3658 extends ArrayAdapter<C3841> {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                TextView f10220;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                TextView f10221;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                TextView f10222;

                /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
                ArrayAdapter<C3841> f10223;

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                class ViewOnClickListenerC3659 implements View.OnClickListener {

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                    class C3660 implements AdapterView.OnItemClickListener {

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        final /* synthetic */ ArrayAdapter f10226;

                        C3660(ArrayAdapter arrayAdapter) {
                            this.f10226 = arrayAdapter;
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                            C3841 c3841 = (C3841) this.f10226.getItem(i);
                            C3841 c38412 = null;
                            C3841 c38413 = null;
                            for (int i2 = 0; i2 < this.f10226.getCount(); i2++) {
                                C3841 c38414 = (C3841) this.f10226.getItem(i2);
                                int i3 = c38414.f10523;
                                if (i3 == R.string.disable_for_all_apps) {
                                    c38413 = c38414;
                                } else if (i3 == R.string.enable_for_all_apps) {
                                    c38412 = c38414;
                                }
                            }
                            int i4 = c3841.f10523;
                            if (i4 == R.string.disable_for_all_apps) {
                                c38412.f10528 = false;
                            } else if (i4 == R.string.enable_for_all_apps) {
                                c38413.f10528 = false;
                            }
                            if (c3841.f10528) {
                                c3841.f10528 = false;
                            } else {
                                c3841.f10528 = true;
                            }
                            this.f10226.notifyDataSetChanged();
                        }
                    }

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                    class DialogInterfaceOnClickListenerC3661 implements DialogInterface.OnClickListener {

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        final /* synthetic */ ArrayAdapter f10228;

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                        class RunnableC3662 implements Runnable {
                            RunnableC3662() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C3069.m8088().edit().putBoolean("zygisk_inapp_apply_all", true).commit();
                                C3069.f9336 = Boolean.TRUE;
                                File file = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages");
                                File file2 = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages/" + PkgName.getPkgName());
                                StringBuilder sb = new StringBuilder();
                                sb.append(C3069.f9235);
                                sb.append("/inapp_zygisk_exclude/packages/.all");
                                File file3 = new File(sb.toString());
                                file.mkdirs();
                                try {
                                    file3.createNewFile();
                                    file2.delete();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                C2604.m7241(C1666.class, C3069.f9235 + "/inapp_zygisk_exclude/packages", C2604.m7100() + "/packages");
                            }
                        }

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʻ$ʼ$ʼ, reason: contains not printable characters */
                        class RunnableC3663 implements Runnable {
                            RunnableC3663() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C3069.m8088().edit().putBoolean("zygisk_inapp_apply_all", false).commit();
                                C3069.f9336 = Boolean.FALSE;
                                File file = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected");
                                File file2 = new File(C3069.f9235 + "/inapp_zygisk_exclude/packages_selected/" + PkgName.getPkgName());
                                StringBuilder sb = new StringBuilder();
                                sb.append(C3069.f9235);
                                sb.append("/inapp_zygisk_exclude/packages_selected/.all");
                                File file3 = new File(sb.toString());
                                file.mkdirs();
                                try {
                                    file3.delete();
                                    file2.createNewFile();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                C2604.m7241(C1666.class, C3069.f9235 + "/inapp_zygisk_exclude/packages_selected", C2604.m7100() + "/packages");
                            }
                        }

                        DialogInterfaceOnClickListenerC3661(ArrayAdapter arrayAdapter) {
                            this.f10228 = arrayAdapter;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            int count = this.f10228.getCount();
                            for (int i2 = 0; i2 < count; i2++) {
                                C3841 c3841 = (C3841) this.f10228.getItem(i2);
                                if (c3841.f10528) {
                                    int i3 = c3841.f10523;
                                    if (i3 == R.string.disable_for_all_apps) {
                                        C3069.m8116(new RunnableC3663());
                                    } else if (i3 == R.string.enable_for_all_apps) {
                                        C3069.m8116(new RunnableC3662());
                                    }
                                }
                            }
                        }
                    }

                    ViewOnClickListenerC3659() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (C3069.f9230 != null) {
                            ArrayList arrayList = new ArrayList();
                            if (C2604.m7167()) {
                                arrayList.add(new C3841(R.string.enable_for_all_apps, 0, "#cccccc", R.drawable.menu, true));
                                arrayList.add(new C3841(R.string.disable_for_all_apps, 0, "#cccccc", R.drawable.context_permissions, false));
                            } else {
                                arrayList.add(new C3841(R.string.enable_for_all_apps, 0, "#cccccc", R.drawable.menu, false));
                                arrayList.add(new C3841(R.string.disable_for_all_apps, 0, "#cccccc", R.drawable.context_permissions, true));
                            }
                            C3006 c3006 = new C3006(C3069.f9230.mo1909());
                            c3006.m8017(R.string.settings);
                            ArrayAdapter arrayAdapterM8344 = C3651.m8344(arrayList, true);
                            if (arrayAdapterM8344 != null) {
                                arrayAdapterM8344.setNotifyOnChange(true);
                                c3006.m8024(true);
                                c3006.m8023(arrayAdapterM8344, new C3660(arrayAdapterM8344));
                                c3006.m8011(R.string.usepatch, new DialogInterfaceOnClickListenerC3661(arrayAdapterM8344)).m8039(R.string.cancel, null);
                                c3006.m8006().show();
                            }
                        }
                    }
                }

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʼ, reason: contains not printable characters */
                class ViewOnClickListenerC3664 implements View.OnClickListener {

                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                    final /* synthetic */ C3841 f10232;

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                    class RunnableC3665 implements Runnable {

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʻ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                        class RunnableC3666 implements Runnable {
                            RunnableC3666() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                if (C3069.f9365) {
                                    C3841 c3841 = ViewOnClickListenerC3664.this.f10232;
                                    if (c3841.f10531) {
                                        c3841.f10531 = false;
                                        C2604.m7283(C3069.f9230.mo1909(), C2604.m7144(R.string.information), C2604.m7144(R.string.message_test_patch_unlocked));
                                    }
                                }
                                C3658.this.f10223.notifyDataSetChanged();
                            }
                        }

                        RunnableC3665() {
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            String str;
                            int i;
                            String str2;
                            String[] strArr;
                            String str3 = "appver2";
                            String[] strArr2 = {"appver1", "appver2", "appnewsig", "apptargetsdk30", "shareduserapp1", "shareduserapp2"};
                            int i2 = 0;
                            for (int i3 = 6; i2 < i3; i3 = 6) {
                                String str4 = strArr2[i2];
                                File file = new File(C3069.f9235 + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + ".apk");
                                str4.hashCode();
                                byte b = -1;
                                switch (str4.hashCode()) {
                                    case -2035823470:
                                        if (str4.equals("appnewsig")) {
                                            b = 0;
                                        }
                                        break;
                                    case -807645216:
                                        if (str4.equals("shareduserapp1")) {
                                            b = 1;
                                        }
                                        break;
                                    case -807645215:
                                        if (str4.equals("shareduserapp2")) {
                                            b = 2;
                                        }
                                        break;
                                    case -792940913:
                                        if (str4.equals("appver1")) {
                                            b = 3;
                                        }
                                        break;
                                    case -792940912:
                                        if (str4.equals(str3)) {
                                            b = 4;
                                        }
                                        break;
                                    case -790162331:
                                        if (str4.equals("apptargetsdk30")) {
                                            b = 5;
                                        }
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                        i = R.raw.appnewsig;
                                        str2 = str3;
                                        break;
                                    case 1:
                                        i = R.raw.shareduserapp1;
                                        str2 = str3;
                                        break;
                                    case 2:
                                        i = R.raw.shareduserapp2;
                                        str2 = str3;
                                        break;
                                    case 3:
                                        i = R.raw.appver1;
                                        str2 = str3;
                                        break;
                                    case 4:
                                        i = R.raw.appver2;
                                        str2 = str3;
                                        break;
                                    case 5:
                                        i = R.raw.apptargetsdk30;
                                        str2 = str3;
                                        break;
                                    default:
                                        str2 = str3;
                                        i = 0;
                                        break;
                                }
                                long jM7118 = C2604.m7118(i);
                                if (file.exists() && file.length() == jM7118) {
                                    strArr = strArr2;
                                } else {
                                    if (file.length() != jM7118) {
                                        StringBuilder sb = new StringBuilder();
                                        strArr = strArr2;
                                        sb.append(C3069.f9235);
                                        sb.append(InternalZipConstants.ZIP_FILE_SEPARATOR);
                                        sb.append(str4);
                                        sb.append(".apk");
                                        File file2 = new File(sb.toString());
                                        if (file2.exists()) {
                                            file2.delete();
                                        }
                                        C3069.m8102("LuckyPatcher: " + str4 + " version updated. " + jM7118 + " " + file.length());
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    } else {
                                        strArr = strArr2;
                                    }
                                    try {
                                        C2604.m7120(i, new File(C3069.f9235 + InternalZipConstants.ZIP_FILE_SEPARATOR + str4 + ".apk"));
                                    } catch (Exception unused) {
                                    }
                                    C2604.m7242("chmod 06777 " + file.getAbsolutePath());
                                    C2604.m7242("chown 0.0 " + file.getAbsolutePath());
                                    C2604.m7242("chown 0:0 " + file.getAbsolutePath());
                                }
                                i2++;
                                str3 = str2;
                                strArr2 = strArr;
                            }
                            File file3 = new File(C3069.f9235 + "/appver1.apk");
                            File file4 = new File(C3069.f9235 + "/appver2.apk");
                            File file5 = new File(C3069.f9235 + "/appnewsig.apk");
                            File file6 = new File(C3069.f9235 + "/apptargetsdk30.apk");
                            File file7 = new File(C3069.f9235 + "/shareduserapp1.apk");
                            File file8 = new File(C3069.f9235 + "/shareduserapp2.apk");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (file3.exists() && file4.exists()) {
                                String strM7164 = C2604.m7164(file4.getAbsolutePath(), null, true, false);
                                if (strM7164.length() < 5) {
                                    strM7164 = strM7164 + C3069.f9283;
                                }
                                spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_pm_utility) + ": ", "#DDDDDD", ""));
                                String str5 = strM7164;
                                if (strM7164.toLowerCase().contains("success")) {
                                    str = "pm uninstall ru.test.app.lp2";
                                    spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(C2604.m7144(R.string.message_test_patch_downgrade));
                                    sb2.append(": ");
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(sb2.toString(), "#DDDDDD", ""));
                                    String strM71642 = C2604.m7164(file3.getAbsolutePath(), null, true, false);
                                    if (strM71642.length() < 5) {
                                        strM71642 = strM71642 + C3069.f9283;
                                    }
                                    if (strM71642.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71642.replaceAll("\n", "") + ")\n\n", "#F44336", ""));
                                    }
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_signatures) + ": ", "#DDDDDD", ""));
                                    String strM71643 = C2604.m7164(file5.getAbsolutePath(), null, true, false);
                                    if (strM71643.length() < 5) {
                                        strM71643 = strM71643 + C3069.f9283;
                                    }
                                    if (strM71643.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71643.replaceAll("\n", "") + ")\n\n", "#F44336", ""));
                                    }
                                    new C2604("").m7366("pm uninstall ru.test.app.lp");
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_signatures_shareduser) + ": ", "#DDDDDD", ""));
                                    C2604.m7164(file7.getAbsolutePath(), null, true, false);
                                    C2604.m7210(1000);
                                    String strM71644 = C2604.m7164(file8.getAbsolutePath(), null, true, false);
                                    if (strM71644.length() < 5) {
                                        strM71644 = strM71644 + C3069.f9283;
                                    }
                                    if (strM71644.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71644.replaceAll("\n", "") + ")\n\n", "#F44336", ""));
                                    }
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(C2604.m7144(R.string.message_test_patch_terget_sdk_30_installing) + ": ", "#DDDDDD", ""));
                                    new C2604("").m7366("pm uninstall ru.test.app.lp");
                                    new C2604("").m7366(str);
                                    String strM71645 = C2604.m7164(file6.getAbsolutePath(), null, true, false);
                                    if (strM71645.length() < 5) {
                                        strM71645 = strM71645 + C3069.f9283;
                                    }
                                    if (strM71645.toLowerCase().contains("success")) {
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.success) + "\n", "#8BC34A", ""));
                                    } else {
                                        C3069.f9365 = true;
                                        spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + strM71645.replaceAll("\n", "") + ")\n", "#F44336", ""));
                                    }
                                } else {
                                    str = "pm uninstall ru.test.app.lp2";
                                    C3069.f9365 = true;
                                    spannableStringBuilder.append((CharSequence) C2604.m7054("\n" + C2604.m7144(R.string.failed) + "\n(" + str5.replaceAll("\n", "") + ")\n", "#F44336", ""));
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("\n");
                                    sb3.append(C2604.m7144(R.string.message_test_pm_utility_fail));
                                    spannableStringBuilder.append((CharSequence) C2604.m7054(sb3.toString(), "#F44336", ""));
                                }
                                new C2604("").m7366("pm uninstall ru.test.app.lp");
                                new C2604("").m7366(str);
                            }
                            C2604.m7282(C3069.f9230.mo1909(), C2604.m7144(R.string.PatchResult) + " SDK_API=" + C3069.f9284 + " Zygisk=" + C2604.m7318(Zygisk.isZygiskModuleEnabled()) + " Xposed=" + C2604.m7318(XposedUtils.isXposedEnabled()), spannableStringBuilder);
                            C3069.m8114(new RunnableC3666());
                        }
                    }

                    ViewOnClickListenerC3664(C3841 c3841) {
                        this.f10232 = c3841;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C3069.m8116(new RunnableC3665());
                    }
                }

                C3658(Context context, int i, List list) {
                    super(context, i, list);
                    this.f10223 = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v40, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r8v42 */
                /* JADX WARN: Type inference failed for: r8v50 */
                /* JADX WARN: Type inference failed for: r8v51 */
                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    boolean z;
                    C3841 c3841 = (C3841) getItem(i);
                    View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.corepatch, viewGroup, false);
                    this.f10220 = (TextView) viewInflate.findViewById(R.id.txtTitle);
                    this.f10221 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                    this.f10222 = (TextView) viewInflate.findViewById(R.id.txtStatusPatch);
                    this.f10220.setTextAppearance(getContext(), C3069.m8094());
                    this.f10221.setTextAppearance(getContext(), C3069.m8094());
                    this.f10222.setTextAppearance(getContext(), C3069.m8094());
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBox1);
                    if (((C3841) getItem(i)).f10529) {
                        this.f10220.setTextAppearance(getContext(), C3069.m8094());
                        this.f10220.setText(C2604.m7054(c3841.f10524, c3841.f10527, "bold"));
                        this.f10220.setTypeface(null, 1);
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10220.getLayoutParams();
                        layoutParams.setMargins(10, 5, 0, 5);
                        this.f10220.setLayoutParams(layoutParams);
                        viewInflate.setBackgroundColor(-12303292);
                        checkBox.setVisibility(8);
                        this.f10221.setVisibility(8);
                        this.f10222.setVisibility(8);
                        z = false;
                    } else {
                        checkBox.setChecked(c3841.f10528);
                        checkBox.setClickable(false);
                        this.f10221.setTextAppearance(getContext(), android.R.style.TextAppearance.Small);
                        this.f10221.setTextColor(-7829368);
                        this.f10220.setTextColor(-1);
                        if (c3841.f10532) {
                            this.f10220.setTextColor(Color.parseColor("#AAAAAAAA"));
                        } else {
                            this.f10220.setTextColor(Color.parseColor(c3841.f10527));
                        }
                        if (c3841.f10532) {
                            this.f10220.setText(C2604.m7054(C2604.m7144(c3841.f10523), "#AAAAAAAA", "bold"));
                        } else {
                            this.f10220.setText(C2604.m7054(C2604.m7144(c3841.f10523), c3841.f10527, "bold"));
                        }
                        this.f10220.setTypeface(null, 1);
                        if (c3841.f10525 != 0 || !c3841.f10526.equals("")) {
                            this.f10221.append(C2604.m7054(c3841.f10526, "#ff888888", "italic"));
                            this.f10221.setVisibility(0);
                        }
                        checkBox.setChecked(c3841.f10528);
                        if (c3841.f10523 == R.string.contextcorepatch1) {
                            ?? r8 = C3069.f9361;
                            if (r8 != 0) {
                                ?? r82 = r8;
                                if (C3069.f9362) {
                                    r82 = r8 + 1;
                                }
                                if (r82 == 2) {
                                    checkBox.setEnabled(false);
                                    if (!C3069.f9305) {
                                        c3841.f10531 = true;
                                    }
                                    this.f10222.setText("2/2 " + C2604.m7144(R.string.core_patch_apply));
                                }
                                if (r82 == 1) {
                                    if (C3069.f9284 >= 29) {
                                        this.f10222.setText(C2604.m7144(R.string.core_patch_apply));
                                    } else {
                                        this.f10222.setText("1/2 " + C2604.m7144(R.string.core_patch_apply));
                                    }
                                }
                                this.f10222.setVisibility(0);
                            } else if (C3069.f9358) {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch_no_space1));
                            } else if (c3841.f10532) {
                                this.f10222.setText(C2604.m7054(C2604.m7144(R.string.core_patch_nopatch) + "\n", "#AAAAAAAA", ""));
                                this.f10222.append(C2604.m7054(C2604.m7144(R.string.android_patches_xposed_need_message), "#DDfcff00", ""));
                                z = true;
                                this.f10222.setVisibility(0);
                            } else {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch));
                            }
                            z = false;
                            this.f10222.setVisibility(0);
                        } else {
                            z = false;
                        }
                        if (c3841.f10523 == R.string.contextcorepatch2) {
                            if (C3069.f9363) {
                                checkBox.setEnabled(false);
                                if (!C3069.f9305) {
                                    c3841.f10531 = true;
                                }
                                this.f10222.setText(C2604.m7144(R.string.core_patch_apply));
                            } else if (C3069.f9358) {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch_no_space1));
                            } else if (c3841.f10532) {
                                this.f10222.setText(C2604.m7054(C2604.m7144(R.string.core_patch_nopatch) + "\n", "#AAAAAAAA", ""));
                                this.f10222.append(C2604.m7054(C2604.m7144(R.string.android_patches_xposed_need_message), "#DDfcff00", ""));
                                z = true;
                            } else {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch));
                            }
                            this.f10222.setVisibility(0);
                        }
                        if (c3841.f10523 == R.string.contextcorepatch4) {
                            if (Zygisk.isZygiskModuleInappEnabled()) {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_apply));
                                Button button = (Button) viewInflate.findViewById(R.id.button_test);
                                button.getBackground().setColorFilter(Color.parseColor("#DCFFEB3B"), PorterDuff.Mode.MULTIPLY);
                                button.setTextAppearance(getContext(), C3069.m8094());
                                button.setVisibility(0);
                                button.setText(" " + C2604.m7144(R.string.settings));
                                button.setOnClickListener(new ViewOnClickListenerC3659());
                            } else {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch));
                            }
                        }
                        if (c3841.f10523 == R.string.contextcorepatch3) {
                            if (C3069.f9284 >= 28) {
                                this.f10222.setVisibility(8);
                            } else {
                                this.f10222.setVisibility(0);
                            }
                            Button button2 = (Button) viewInflate.findViewById(R.id.button_test);
                            button2.getBackground().setColorFilter(Color.parseColor("#DCFFEB3B"), PorterDuff.Mode.MULTIPLY);
                            button2.setTextAppearance(getContext(), C3069.m8094());
                            button2.setVisibility(0);
                            button2.setText(" " + C2604.m7144(R.string.option_test_patch));
                            button2.setOnClickListener(new ViewOnClickListenerC3664(c3841));
                            if (C3069.f9359 || C3069.f9364) {
                                checkBox.setEnabled(false);
                                if (!C3069.f9365 && !C3069.f9305) {
                                    c3841.f10531 = true;
                                }
                                this.f10222.setText(C2604.m7144(R.string.core_patch_apply));
                            } else if (C3069.f9358) {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch_no_space1));
                            } else {
                                this.f10222.setText(C2604.m7144(R.string.core_patch_nopatch));
                            }
                        }
                        if (c3841.f10523 == R.string.android_patches_dialog_remove_patches_1_and_2) {
                            this.f10220.setText(C2604.m7147(R.string.android_patches_dialog_remove_patches_1_and_2, C2604.m7144(R.string.contextcorepatch1), C2604.m7144(R.string.contextcorepatch2)));
                            this.f10222.setText(C2604.m7054(C2604.m7144(R.string.contextcorepatchrestore_descr), "#ff888888", "italic"));
                        }
                        if (c3841.f10523 == R.string.android_patches_dialog_remove_patch_3) {
                            this.f10220.setText(C2604.m7147(R.string.android_patches_dialog_remove_patch_3, C2604.m7144(R.string.contextcorepatch3)));
                            this.f10222.setText(C2604.m7054(C2604.m7144(R.string.contextcorepatchrestore2_descr), "#ff888888", "italic"));
                        }
                    }
                    if (c3841.f10532) {
                        checkBox.setEnabled(false);
                        c3841.f10528 = false;
                        this.f10220.setTextColor(Color.parseColor("#AAAAAAAA"));
                        if (!z) {
                            this.f10222.setTextColor(Color.parseColor("#AAAAAAAA"));
                        }
                    }
                    return viewInflate;
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3667 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                class RunnableC3668 implements Runnable {

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                    class DialogInterfaceOnClickListenerC3669 implements DialogInterface.OnClickListener {

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                        class RunnableC3670 implements Runnable {
                            RunnableC3670() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C2604.m7241(C1647.class, "");
                                C2604.m7220();
                            }
                        }

                        DialogInterfaceOnClickListenerC3669() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            C3069.m8116(new RunnableC3670());
                        }
                    }

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ$ʻ$ʼ, reason: contains not printable characters */
                    class DialogInterfaceOnClickListenerC3671 implements DialogInterface.OnClickListener {

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʼ$ʻ$ʼ$ʻ, reason: contains not printable characters */
                        class RunnableC3672 implements Runnable {
                            RunnableC3672() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C2604.m7241(C1649.class, "");
                                C2604.m7220();
                            }
                        }

                        DialogInterfaceOnClickListenerC3671() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            C3069.m8116(new RunnableC3672());
                        }
                    }

                    RunnableC3668() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3069.f9304) {
                            if (C2604.m7241(C1752.class, "").contains("magisk module found")) {
                                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.button_remove_magisk_module_message_warning), new DialogInterfaceOnClickListenerC3669(), null, null);
                            } else {
                                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.button_remove_magisk_module_message_not_found));
                            }
                        }
                        C3069.m8102(Boolean.valueOf(C3069.f9305));
                        if (C3069.f9305) {
                            if (C2604.m7241(C1760.class, "").contains("magisk module found")) {
                                C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.button_remove_magisk_module_message_warning), new DialogInterfaceOnClickListenerC3671(), null, null);
                            } else {
                                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.button_remove_magisk_module_message_not_found));
                            }
                        }
                    }
                }

                DialogInterfaceOnClickListenerC3667() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C3069.m8116(new RunnableC3668());
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʽ, reason: contains not printable characters */
            class C3673 implements CompoundButton.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ ArrayAdapter f10242;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10243;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10244;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10245;

                C3673(ArrayAdapter arrayAdapter, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3) {
                    this.f10242 = arrayAdapter;
                    this.f10243 = checkBox;
                    this.f10244 = checkBox2;
                    this.f10245 = checkBox3;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C3069.m8102("only dalvik chkbox changed " + z);
                    C3841 c3841 = null;
                    C3841 c38412 = null;
                    C3841 c38413 = null;
                    for (int i = 0; i < this.f10242.getCount(); i++) {
                        C3841 c38414 = (C3841) this.f10242.getItem(i);
                        int i2 = c38414.f10523;
                        if (i2 == R.string.contextcorepatch1) {
                            c3841 = c38414;
                        } else if (i2 == R.string.contextcorepatch2) {
                            c38412 = c38414;
                        } else if (i2 == R.string.contextcorepatch3) {
                            c38413 = c38414;
                        }
                    }
                    if (z) {
                        C3069.f9304 = false;
                        this.f10243.setChecked(false);
                        C3069.f9305 = false;
                        this.f10244.setChecked(false);
                    } else {
                        C3069.f9303 = false;
                    }
                    if (!C2604.m7055().equals("ART")) {
                        C3069.f9303 = z;
                    } else if (C3069.f9284 >= 20 && C2604.m7055().equals("ART") && (C3069.f9375 || C3069.f9377)) {
                        if ((c3841.f10528 || c38412.f10528) && !C3069.f9375) {
                            c3841.f10528 = false;
                            c38412.f10528 = false;
                            this.f10242.notifyDataSetChanged();
                        }
                        if (c38413.f10528 && !C3069.f9377) {
                            c38413.f10528 = false;
                            this.f10242.notifyDataSetChanged();
                        }
                        C3069.f9303 = z;
                    } else {
                        this.f10245.setChecked(false);
                        this.f10245.setEnabled(false);
                        C3069.f9303 = false;
                    }
                    C3651.m8357(this.f10242);
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʾ, reason: contains not printable characters */
            class C3674 implements CompoundButton.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10247;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10248;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ Button f10249;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                final /* synthetic */ ArrayAdapter f10250;

                C3674(CheckBox checkBox, CheckBox checkBox2, Button button, ArrayAdapter arrayAdapter) {
                    this.f10247 = checkBox;
                    this.f10248 = checkBox2;
                    this.f10249 = button;
                    this.f10250 = arrayAdapter;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C3069.m8102("magisk chkbox changed " + z);
                    C3069.f9304 = z;
                    if (z) {
                        C3069.f9303 = false;
                        this.f10247.setChecked(false);
                        C3069.f9305 = false;
                        this.f10248.setChecked(false);
                        this.f10249.setVisibility(0);
                        if (C3069.f9367) {
                            this.f10249.setEnabled(true);
                        } else {
                            this.f10249.setEnabled(false);
                        }
                    } else {
                        this.f10249.setVisibility(8);
                        C3069.f9304 = false;
                    }
                    C3651.m8357(this.f10250);
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ʿ, reason: contains not printable characters */
            class C3675 implements CompoundButton.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10252;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10253;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ Button f10254;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                final /* synthetic */ ArrayAdapter f10255;

                C3675(CheckBox checkBox, CheckBox checkBox2, Button button, ArrayAdapter arrayAdapter) {
                    this.f10252 = checkBox;
                    this.f10253 = checkBox2;
                    this.f10254 = button;
                    this.f10255 = arrayAdapter;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C3069.m8102("magisk chkbox changed " + z);
                    C3069.f9305 = z;
                    if (z) {
                        C3069.f9303 = false;
                        C3069.f9304 = false;
                        this.f10252.setChecked(false);
                        this.f10253.setChecked(false);
                        this.f10254.setVisibility(0);
                        if (C3069.f9368) {
                            this.f10254.setEnabled(true);
                        } else {
                            this.f10254.setEnabled(false);
                        }
                    } else {
                        this.f10254.setVisibility(8);
                        C3069.f9305 = false;
                    }
                    C3651.m8357(this.f10255);
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ˆ, reason: contains not printable characters */
            class C3676 implements AdapterView.OnItemClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ ArrayAdapter f10257;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10258;

                /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
                final /* synthetic */ CheckBox f10259;

                C3676(ArrayAdapter arrayAdapter, CheckBox checkBox, CheckBox checkBox2) {
                    this.f10257 = arrayAdapter;
                    this.f10258 = checkBox;
                    this.f10259 = checkBox2;
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    C3841 c3841 = (C3841) this.f10257.getItem(i);
                    C3841 c38412 = new C3841(R.string.android_patches_dialog_remove_patches_1_and_2, 0, "", false);
                    C3841 c38413 = null;
                    C3841 c38414 = null;
                    C3841 c38415 = new C3841(R.string.android_patches_dialog_remove_patch_3, 0, "", false);
                    C3841 c38416 = null;
                    for (int i2 = 0; i2 < this.f10257.getCount(); i2++) {
                        C3841 c38417 = (C3841) this.f10257.getItem(i2);
                        switch (c38417.f10523) {
                            case R.string.android_patches_dialog_remove_patch_3 /* 2131820591 */:
                                c38415 = c38417;
                                break;
                            case R.string.android_patches_dialog_remove_patches_1_and_2 /* 2131820592 */:
                                c38412 = c38417;
                                break;
                            case R.string.contextcorepatch1 /* 2131820785 */:
                                c38416 = c38417;
                                break;
                            case R.string.contextcorepatch2 /* 2131820787 */:
                                c38414 = c38417;
                                break;
                            case R.string.contextcorepatch3 /* 2131820789 */:
                                c38413 = c38417;
                                break;
                        }
                    }
                    if (c3841.f10528) {
                        c3841.f10528 = false;
                    } else if (!c38412.f10528 && !c38415.f10528 && !c3841.f10531 && !c3841.f10532) {
                        c3841.f10528 = true;
                    }
                    int i3 = c3841.f10523;
                    if ((i3 == R.string.contextcorepatch1 || i3 == R.string.contextcorepatch2) && !C3069.f9304 && !C3069.f9305 && c3841.f10528 && ((c38413.f10528 || c38412.f10528) && (!C3069.f9369 || C2604.m7055().contains("ART")))) {
                        c38413.f10528 = false;
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_At_once));
                    }
                    if (c3841.f10523 == R.string.contextcorepatch3 && !C3069.f9304 && !C3069.f9305 && c3841.f10528 && ((!C3069.f9369 || C2604.m7055().contains("ART")) && (c38416.f10528 || c38414.f10528))) {
                        c38416.f10528 = false;
                        c38414.f10528 = false;
                        C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_At_once));
                    }
                    if (!c38412.f10528 && !c38415.f10528 && C3069.f9284 >= 20 && C3069.f9303 && C2604.m7055().equals("ART")) {
                        if (c3841.f10523 == R.string.contextcorepatch3 && !C3069.f9377) {
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_only_dalvik_cahce_services_disable));
                            c38416.f10528 = false;
                            c38414.f10528 = false;
                            C3069.f9303 = false;
                            this.f10258.setChecked(false);
                        }
                        int i4 = c3841.f10523;
                        if ((i4 == R.string.contextcorepatch1 || i4 == R.string.contextcorepatch2) && !C3069.f9375) {
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_only_dalvik_cahce_core_disable));
                            c38413.f10528 = false;
                            C3069.f9303 = false;
                            this.f10258.setChecked(false);
                        }
                    }
                    if (c3841.f10523 == R.string.android_patches_dialog_remove_patches_1_and_2 && c3841.f10528) {
                        if (!C3069.f9375 && C3069.f9303) {
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_only_dalvik_cahce_core_disable));
                            C3069.f9303 = false;
                            this.f10258.setChecked(false);
                        }
                        C3069.f9304 = false;
                        C3069.f9305 = false;
                        this.f10259.setChecked(false);
                        c38416.f10528 = false;
                        c38414.f10528 = false;
                        c38413.f10528 = false;
                    }
                    if (c3841.f10523 == R.string.android_patches_dialog_remove_patch_3 && c3841.f10528) {
                        if (!C3069.f9377 && C3069.f9303) {
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.patch_to_Android_only_dalvik_cahce_services_disable));
                            C3069.f9303 = false;
                            this.f10258.setChecked(false);
                        }
                        C3069.f9304 = false;
                        C3069.f9305 = false;
                        this.f10259.setChecked(false);
                        c38416.f10528 = false;
                        c38414.f10528 = false;
                        c38413.f10528 = false;
                    }
                    this.f10257.notifyDataSetChanged();
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʾ$ʻ$ˈ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3677 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ ArrayAdapter f10261;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                final /* synthetic */ C3006 f10262;

                DialogInterfaceOnClickListenerC3677(ArrayAdapter arrayAdapter, C3006 c3006) {
                    this.f10261 = arrayAdapter;
                    this.f10262 = c3006;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    int count = this.f10261.getCount();
                    String str = "patch";
                    boolean z = false;
                    for (int i2 = 0; i2 < count; i2++) {
                        C3841 c3841 = (C3841) this.f10261.getItem(i2);
                        if (c3841.f10528) {
                            switch (c3841.f10523) {
                                case R.string.android_patches_dialog_remove_patch_3 /* 2131820591 */:
                                    str = str.contains("restoreCore") ? str + "_restoreServices" : "restoreServices";
                                    break;
                                case R.string.android_patches_dialog_remove_patches_1_and_2 /* 2131820592 */:
                                    str = str + "restoreCore";
                                    break;
                                case R.string.contextcorepatch1 /* 2131820785 */:
                                    str = str + "_patch1";
                                    break;
                                case R.string.contextcorepatch2 /* 2131820787 */:
                                    str = str + "_patch2";
                                    break;
                                case R.string.contextcorepatch3 /* 2131820789 */:
                                    str = str + "_patch3";
                                    break;
                                case R.string.contextcorepatch4 /* 2131820792 */:
                                    str = str + "_inAppPatch";
                                    break;
                            }
                            z = true;
                        }
                    }
                    if (z) {
                        C3069.m8102("start funk corepatch");
                        C3069.f9230.m8163(str);
                        this.f10262.f9063.dismiss();
                    }
                }
            }

            RunnableC3657() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i;
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C3841(R.string.android_patches_dialog_header1, C2604.m7144(R.string.android_patches_dialog_header1) + " SDK_API=" + C3069.f9284 + " Zygisk=" + C2604.m7318(Zygisk.isZygiskModuleEnabled()) + " Xposed=" + C2604.m7318(XposedUtils.isXposedEnabled()), true));
                arrayList.add(new C3841(R.string.contextcorepatch1, R.string.contextcorepatch1_descr, "#ff00ff00", false));
                arrayList.add(new C3841(R.string.contextcorepatch2, R.string.contextcorepatch2_descr, "#ff00ff00", false));
                StringBuilder sb = new StringBuilder();
                sb.append(C2604.m7144(R.string.contextcorepatch3_descr));
                sb.append("\n");
                sb.append(C2604.m7144(R.string.contextcorepatch3_descr_plus));
                sb.append("\n");
                arrayList.add(new C3841(R.string.contextcorepatch3, sb.toString(), "#ff00ff00", false));
                arrayList.add(new C3841(R.string.android_patches_dialog_header2, true));
                arrayList.add(new C3841(R.string.android_patches_dialog_remove_patches_1_and_2, 0, "#ffFF0000", false));
                arrayList.add(new C3841(R.string.android_patches_dialog_remove_patch_3, 0, "#ffFF0000", false));
                C3658 c3658 = new C3658(C3069.f9230.mo1909(), R.layout.contextmenu, arrayList);
                CheckBox checkBoxM8010 = c3006.m8010();
                CheckBox checkBoxM8012 = c3006.m8012();
                CheckBox checkBoxM8014 = c3006.m8014();
                c3006.m8040(C2604.m7144(R.string.button_remove_magisk_module), new DialogInterfaceOnClickListenerC3667());
                Button buttonM8022 = c3006.m8022();
                buttonM8022.setVisibility(8);
                c3006.m8027(C2604.m7144(R.string.core_option), new C3673(c3658, checkBoxM8012, checkBoxM8014, checkBoxM8010), false);
                if (C2604.m7205() && (C3069.f9369 || C3069.f9370 || C3069.f9371 || C3069.f9372 || C3069.f9373 || C3069.f9374)) {
                    c3006.m8028(C2604.m7144(R.string.android_patches_dialog_use_magisk_module_for_patches), new C3674(checkBoxM8010, checkBoxM8014, buttonM8022, c3658), C3069.f9304);
                }
                if (C2604.m7205() && (i = C3069.f9284) >= 26) {
                    if ((i >= 26 && !C3069.m8088().getBoolean("option_force_turn_off_magisk", false)) || C2604.m7187()) {
                        C3069.f9305 = true;
                    }
                    c3006.m8030(C2604.m7144(R.string.android_patches_dialog_use_magisk_module_zygisk_for_patches), new C3675(checkBoxM8012, checkBoxM8010, buttonM8022, c3658), C3069.f9305);
                }
                checkBoxM8010.setText(C2604.m7144(R.string.core_option));
                boolean z = true;
                checkBoxM8010.setMaxLines(1);
                if (C2604.m7069("/system/framework/core.jar") != null && !C2604.m7055().equals("ART")) {
                    checkBoxM8010.setChecked(true);
                    C3069.f9303 = true;
                } else if (C3069.f9284 >= 20 && C2604.m7055().equals("ART") && (C3069.f9375 || C3069.f9377)) {
                    z = true;
                    checkBoxM8010.setChecked(true);
                    C3069.f9303 = true;
                } else {
                    z = true;
                    C3069.f9303 = false;
                    checkBoxM8010.setChecked(false);
                    checkBoxM8010.setEnabled(false);
                }
                c3658.setNotifyOnChange(z);
                c3006.m8024(z);
                c3006.f9067 = z;
                c3006.m8023(c3658, new C3676(c3658, checkBoxM8010, checkBoxM8012));
                c3006.m8009(C2604.m7144(R.string.patch_ok), new DialogInterfaceOnClickListenerC3677(c3658, c3006));
                c3006.m8006().show();
                C3651.m8357(c3658);
            }
        }

        RunnableC3656() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String absolutePath;
            String absolutePath2;
            String absolutePath3;
            C3069.f9360 = true;
            C3069.f9361 = C2604.m7341();
            C3069.f9362 = C2604.m7343();
            C3069.f9363 = C2604.m7344();
            C3069.f9364 = C2604.m7329();
            if (C2604.m7097().equals("")) {
                C3069.m8102("magisk folder not found:" + C2604.m7097());
                C3069.f9366 = false;
            } else {
                C3069.m8102("magisk folder found:" + C2604.m7097());
                C3069.f9366 = true;
                if (C2604.m7015(C2604.m7097())) {
                    C3069.f9367 = true;
                } else {
                    C3069.f9367 = false;
                }
                if (C2604.m7015(C2604.m7101()) || C2604.m7015(C2604.m7100())) {
                    C3069.f9368 = true;
                } else {
                    C3069.f9368 = false;
                }
            }
            if (!C2604.m7055().equals("ART") || C3069.f9284 < 20) {
                if (new File("/system/framework/core.jar").exists() || new File("/system/framework/core-libart.jar").exists() || new File("/system/framework/core-oj.jar").exists()) {
                    C3069.f9372 = true;
                    C3069.f9373 = true;
                }
                if (new File("/system/framework/services.jar").exists() || new File("/system/framework/framework.jar").exists()) {
                    C3069.f9374 = true;
                }
                if (new File(C2604.m7108("/system/framework/core.jar", false)).length() != 0) {
                    C3069.f9369 = true;
                    C3069.f9370 = true;
                }
                if (new File(C2604.m7108("/system/framework/core-libart.jar", false)).length() != 0) {
                    C3069.f9369 = true;
                    C3069.f9370 = true;
                }
                if (new File(C2604.m7108("/system/framework/services.jar", false)).length() != 0) {
                    C3069.f9371 = true;
                }
                if (C3069.f9284 < 20 || !C2604.m7055().equals("ART")) {
                    try {
                        absolutePath = C2604.m7069("/system/framework/core.jar").getAbsolutePath();
                    } catch (Exception e) {
                        e.printStackTrace();
                        absolutePath = "";
                    }
                    if (absolutePath != null && !absolutePath.equals("")) {
                        C3069.f9375 = true;
                        C3069.f9376 = true;
                    }
                    try {
                        absolutePath2 = C2604.m7069("/system/framework/core-libart.jar").getAbsolutePath();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        absolutePath2 = "";
                    }
                    if (absolutePath2 != null && !absolutePath2.equals("")) {
                        C3069.f9375 = true;
                        C3069.f9376 = true;
                    }
                    try {
                        absolutePath3 = C2604.m7069("/system/framework/services.jar").getAbsolutePath();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        absolutePath3 = "";
                    }
                    if (absolutePath3 != null && !absolutePath3.equals("")) {
                        C3069.f9377 = true;
                    }
                }
            } else {
                C2705 c2705 = new C2705();
                c2705.f7403 = true;
                c2705.f7408 = true;
                c2705.f7405 = true;
                ArrayList<File> arrayListM7079 = C2604.m7079(c2705);
                if (arrayListM7079.size() > 0) {
                    C3069.m8102("found system files");
                    Iterator<File> it = arrayListM7079.iterator();
                    while (it.hasNext()) {
                        C3069.m8102(it.next().getAbsolutePath());
                    }
                    C3069.f9369 = true;
                    C3069.f9370 = true;
                } else {
                    C3069.f9369 = false;
                    C3069.f9369 = false;
                }
                C2705 c27052 = new C2705();
                c27052.f7411 = true;
                c27052.f7417 = true;
                ArrayList<File> arrayListM70792 = C2604.m7079(c27052);
                if (arrayListM70792.size() > 0) {
                    C3069.m8102("found system files");
                    Iterator<File> it2 = arrayListM70792.iterator();
                    while (it2.hasNext()) {
                        C3069.m8102(it2.next().getAbsolutePath());
                    }
                    C3069.f9371 = true;
                } else {
                    C3069.f9371 = false;
                }
                C2705 c27053 = new C2705();
                c27053.f7404 = true;
                c27053.f7409 = true;
                c27053.f7406 = true;
                if (C2604.m7079(c27053).size() > 0) {
                    C3069.f9375 = true;
                    C3069.f9376 = true;
                } else {
                    C3069.f9375 = false;
                    C3069.f9376 = false;
                }
                C2705 c27054 = new C2705();
                c27054.f7412 = true;
                c27054.f7418 = true;
                if (C2604.m7079(c27054).size() > 0) {
                    C3069.f9377 = true;
                } else {
                    C3069.f9377 = false;
                }
                C2705 c27055 = new C2705();
                c27055.f7407 = true;
                if (C2604.m7079(c27055).size() > 0) {
                    C3069.f9372 = true;
                }
                C2705 c27056 = new C2705();
                c27056.f7410 = true;
                if (C2604.m7079(c27056).size() > 0) {
                    C3069.f9372 = true;
                    C3069.f9373 = true;
                }
                if (new File("/system/framework/services.jar").exists() || new File("/system/framework/framework.jar").exists()) {
                    C3069.f9374 = true;
                }
            }
            if (!(C3069.f9361 && C3069.f9362) && (C2604.m7015("/system/framework/core.jar.jex") || C2604.m7015("/system/framework/core-libart.jar.jex") || C2604.m7015("/system/framework/services.jar.jex"))) {
                C2604.m7280(C3069.f9230.mo1909(), C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_jex_optimised_firmware));
                return;
            }
            try {
                C3069.f9358 = C2604.m7015("/system/framework/not.space");
                C3069.f9359 = C2604.m7015("/system/framework/patch3.done");
                C3069.m8114(new RunnableC3657());
            } catch (Exception unused) {
                C3069.m8102("LuckyPatcher: handler Null.");
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻʿ, reason: contains not printable characters */
    class C3678 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10264;

        C3678(ArrayAdapter arrayAdapter) {
            this.f10264 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10264.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            if (c3841.f10523 == R.string.contextfulloffline && c3841.f10528) {
                C3651.m8346(R.string.contextpattads6, this.f10264).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattads6 && c3841.f10528) {
                C3651.m8346(R.string.contextfulloffline, this.f10264).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl4 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10264).f10528 = true;
                C3651.m8346(R.string.contextpattlvl6, this.f10264).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl6 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10264).f10528 = true;
                C3651.m8346(R.string.contextpattlvl4, this.f10264).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_dex_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_signature_verification_kill_option, this.f10264).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_signature_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_dex_verification_kill_option, this.f10264).f10528 = false;
            }
            this.f10264.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˆ, reason: contains not printable characters */
    class RunnableC3679 implements Runnable {
        RunnableC3679() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3651.f10210 != null) {
                if (C3069.f9355 == 0) {
                    ((ArrayAdapter) C3651.f10210.getAdapter()).sort(new C3069.C3481());
                }
                if (C3069.f9355 == 1) {
                    ((ArrayAdapter) C3651.f10210.getAdapter()).sort(new C3069.C3485());
                }
                ((ArrayAdapter) C3651.f10210.getAdapter()).notifyDataSetChanged();
                ((ArrayAdapter) C3651.f10210.getAdapter()).setNotifyOnChange(true);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˈ, reason: contains not printable characters */
    class ViewOnClickListenerC3680 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˈ$ʻ, reason: contains not printable characters */
        class C3681 implements CompoundButton.OnCheckedChangeListener {
            C3681() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C3069.m8088().edit().putBoolean("file_browser_only_used_files", z).commit();
                C3069.f9354 = z;
                C3651.m8348();
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˈ$ʼ, reason: contains not printable characters */
        class C3682 implements CompoundButton.OnCheckedChangeListener {
            C3682() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C3069.m8088().edit().putBoolean("file_browser_folders_first", z).commit();
                C3069.f9353 = z;
                C3651.m8350();
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˈ$ʽ, reason: contains not printable characters */
        class C3683 implements RadioGroup.OnCheckedChangeListener {
            C3683() {
            }

            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.radioButtonName /* 2131296732 */:
                        C3069.m8088().edit().putInt("file_browser_file_sorting", 0).commit();
                        C3069.f9355 = 0;
                        break;
                    case R.id.radioButtonTime /* 2131296733 */:
                        C3069.m8088().edit().putInt("file_browser_file_sorting", 1).commit();
                        C3069.f9355 = 1;
                        break;
                }
                C3651.m8350();
            }
        }

        ViewOnClickListenerC3680() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LinearLayout linearLayout = (LinearLayout) View.inflate(view.getContext(), R.layout.file_browser_settings, null);
            TextView textView = (TextView) linearLayout.findViewById(R.id.zagolovok);
            textView.setText(C2604.m7144(R.string.settings));
            textView.setTextAppearance(view.getContext(), C3069.m8094());
            textView.setTextColor(Color.parseColor("#FFFFFFFF"));
            textView.setTypeface(null, 1);
            TextView textView2 = (TextView) linearLayout.findViewById(R.id.sort_setting_text);
            textView2.setText(C2604.m7144(R.string.settings_sort_order_of_files));
            textView2.setTextAppearance(view.getContext(), C3069.m8094());
            textView2.setTextColor(Color.parseColor("#feeb9c"));
            textView2.setTypeface(null, 1);
            Dialog dialogM8006 = new C3006(view.getContext(), true).m8019(linearLayout).m8040(C2604.m7144(R.string.exit), null).m8006();
            CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.showOnlyUsedFiles);
            checkBox.setText(C2604.m7144(R.string.settings_show_only_used_files));
            checkBox.setTextAppearance(view.getContext(), C3069.m8094());
            checkBox.setTextColor(Color.parseColor("#FFFFFFFF"));
            if (C3069.m8088().getBoolean("file_browser_only_used_files", true)) {
                checkBox.setChecked(true);
            }
            checkBox.setOnCheckedChangeListener(new C3681());
            CheckBox checkBox2 = (CheckBox) linearLayout.findViewById(R.id.showFolderFirst);
            checkBox2.setText(C2604.m7144(R.string.settings_show_folder_first));
            checkBox2.setTextAppearance(view.getContext(), C3069.m8094());
            checkBox2.setTextColor(Color.parseColor("#FFFFFFFF"));
            if (C3069.m8088().getBoolean("file_browser_folders_first", true)) {
                checkBox2.setChecked(true);
            }
            checkBox2.setOnCheckedChangeListener(new C3682());
            RadioGroup radioGroup = (RadioGroup) linearLayout.findViewById(R.id.radioGroup);
            RadioButton radioButton = (RadioButton) linearLayout.findViewById(R.id.radioButtonName);
            radioButton.setText(C2604.m7144(R.string.settings_sort_order_of_files_name));
            radioButton.setTextAppearance(view.getContext(), C3069.m8094());
            radioButton.setTextColor(Color.parseColor("#FFFFFFFF"));
            RadioButton radioButton2 = (RadioButton) linearLayout.findViewById(R.id.radioButtonTime);
            radioButton2.setText(C2604.m7144(R.string.settings_sort_order_of_files_time));
            radioButton2.setTextAppearance(view.getContext(), C3069.m8094());
            radioButton2.setTextColor(Color.parseColor("#FFFFFFFF"));
            int i = C3069.m8088().getInt("file_browser_file_sorting", 0);
            if (i == 0) {
                radioGroup.check(R.id.radioButtonName);
            } else if (i == 1) {
                radioGroup.check(R.id.radioButtonTime);
            }
            radioGroup.setOnCheckedChangeListener(new C3683());
            dialogM8006.setCancelable(true);
            dialogM8006.show();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˉ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3684 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3684() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3651.m8342(C3651.f10208, C3651.f10210, C3651.f10207, false, "");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˊ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3685 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3685() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˋ, reason: contains not printable characters */
    class DialogInterfaceOnKeyListenerC3686 implements DialogInterface.OnKeyListener {
        DialogInterfaceOnKeyListenerC3686() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            System.out.println(keyEvent);
            if (i == 4 && keyEvent.getAction() == 1) {
                try {
                    if (((C2721) C3651.f10210.getAdapter().getItem(0)).f7511.equals("../")) {
                        C3651.m8342(((C2721) C3651.f10210.getAdapter().getItem(0)).f7510, C3651.f10210, C3651.f10207, false, "");
                    } else {
                        C3069.f9267 = "";
                        dialogInterface.dismiss();
                    }
                } catch (IndexOutOfBoundsException unused) {
                    dialogInterface.dismiss();
                } catch (Exception unused2) {
                    dialogInterface.dismiss();
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˎ, reason: contains not printable characters */
    class C3687 implements AdapterView.OnItemClickListener {
        C3687() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C2721 c2721 = (C2721) adapterView.getAdapter().getItem(i);
            File file = new File(c2721.f7512);
            if (!file.isDirectory()) {
                C3069.f9356 = c2721;
                C3651.m8347(new File(C3069.f9356.f7512));
                return;
            }
            if (file.canRead() && file.listFiles() != null) {
                ListView listView = (ListView) adapterView;
                C3651.f10210 = listView;
                C3651.m8342(new File(c2721.f7512).getPath(), listView, C3651.f10207, false, "");
                return;
            }
            C2604.m7268(new C3006(C3069.f9230.mo1909()).m8036(android.R.drawable.ic_dialog_info).m8021("[" + file.getName() + "] " + C2604.m7144(R.string.error_read_folder)).m8009("OK", null).m8006());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˏ, reason: contains not printable characters */
    class C3688 extends ArrayAdapter<C2721> {
        C3688(Context context, int i, List list) {
            super(context, i, list);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x006c A[Catch: OutOfMemoryError -> 0x0068, Exception -> 0x006a, TryCatch #2 {Exception -> 0x006a, OutOfMemoryError -> 0x0068, blocks: (B:17:0x006c, B:19:0x0079, B:20:0x0088, B:8:0x0043, B:10:0x0049, B:12:0x0059), top: B:26:0x0043 }] */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.view.View getView(int r4, android.view.View r5, android.view.ViewGroup r6) {
            /*
                r3 = this;
                java.lang.Object r0 = r3.getItem(r4)
                ʼי.ᴵ r0 = (p040.C2721) r0
                if (r5 != 0) goto L1c
                android.content.Context r5 = p085.C3069.m8089()
                java.lang.String r1 = "layout_inflater"
                java.lang.Object r5 = r5.getSystemService(r1)
                android.view.LayoutInflater r5 = (android.view.LayoutInflater) r5
                r1 = 2131492945(0x7f0c0051, float:1.8609356E38)
                r2 = 0
                android.view.View r5 = r5.inflate(r1, r6, r2)
            L1c:
                r6 = 2131296786(0x7f090212, float:1.8211499E38)
                android.view.View r6 = r5.findViewById(r6)
                android.widget.TextView r6 = (android.widget.TextView) r6
                android.content.Context r1 = r3.getContext()
                int r2 = p085.C3069.m8094()
                r6.setTextAppearance(r1, r2)
                java.lang.String r1 = r0.f7511
                r6.setText(r1)
                r6 = 2131296556(0x7f09012c, float:1.8211032E38)
                android.view.View r6 = r5.findViewById(r6)
                android.widget.ImageView r6 = (android.widget.ImageView) r6
                r1 = 1
                if (r4 == 0) goto L43
                if (r4 != r1) goto L6c
            L43:
                int r4 = r3.getCount()     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                if (r4 <= r1) goto L6c
                java.lang.Object r4 = r3.getItem(r1)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                ʼי.ᴵ r4 = (p040.C2721) r4     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                java.lang.String r4 = r4.f7511     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                java.lang.String r1 = "../"
                boolean r4 = r4.equals(r1)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                if (r4 == 0) goto L6c
                android.content.res.Resources r4 = p085.C3069.m8093()     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r0 = 2131230866(0x7f080092, float:1.8077797E38)
                android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                goto La1
            L68:
                r4 = move-exception
                goto L97
            L6a:
                r4 = move-exception
                goto L9e
            L6c:
                java.io.File r4 = new java.io.File     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                java.lang.String r0 = r0.f7512     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r4.<init>(r0)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                boolean r4 = r4.isDirectory()     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                if (r4 == 0) goto L88
                android.content.res.Resources r4 = p085.C3069.m8093()     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r0 = 2131230867(0x7f080093, float:1.8077799E38)
                android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                goto La1
            L88:
                android.content.res.Resources r4 = p085.C3069.m8093()     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r0 = 2131230868(0x7f080094, float:1.80778E38)
                android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                r6.setImageDrawable(r4)     // Catch: java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L6a
                goto La1
            L97:
                r4.printStackTrace()
                java.lang.System.gc()
                goto La1
            L9e:
                r4.printStackTrace()
            La1:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p086.C3651.C3688.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˑ, reason: contains not printable characters */
    class RunnableC3689 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f10268;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File f10269;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10270;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻˑ$ʻ, reason: contains not printable characters */
        class C3690 extends ArrayAdapter<Integer> {
            C3690(Context context, int i, List list) {
                super(context, i, list);
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View viewInflate = view == null ? ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.icon_context_menu, viewGroup, false) : view;
                TextView textView = (TextView) viewInflate.findViewById(R.id.conttext);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imgIcon);
                imageView.setImageDrawable(null);
                textView.setTextAppearance(getContext(), C3069.m8094());
                textView.setTextColor(-1);
                try {
                    switch (((Integer) getItem(i)).intValue()) {
                        case R.string.app_info /* 2131820606 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.info_app));
                            imageView.setColorFilter(Color.parseColor("#cccccc"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#cccccc"));
                            break;
                        case R.string.context_install /* 2131820740 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_custom_patch));
                            imageView.setColorFilter(Color.parseColor("#ffff99"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffff99"));
                            break;
                        case R.string.context_install_as_system /* 2131820741 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.move_to));
                            imageView.setColorFilter(Color.parseColor("#ffcc66"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffcc66"));
                            break;
                        case R.string.context_integrate_dalvik /* 2131820742 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_permissions));
                            imageView.setColorFilter(Color.parseColor("#9999cc"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#9999cc"));
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.mipmap.clone));
                            imageView.setColorFilter(Color.parseColor("#ffcc66"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffcc66"));
                            break;
                        case R.string.context_patch_framework /* 2131820748 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_permissions));
                            imageView.setColorFilter(Color.parseColor("#9999cc"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#9999cc"));
                            break;
                        case R.string.context_rebuild /* 2131820750 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_create_apk));
                            imageView.setColorFilter(Color.parseColor("#c2f055"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#c2f055"));
                            break;
                        case R.string.context_resign_app /* 2131820754 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.mipmap.clone));
                            imageView.setColorFilter(Color.parseColor("#ffcc66"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffcc66"));
                            break;
                        case R.string.context_uninstall_if_installed /* 2131820769 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_custom_patch));
                            imageView.setColorFilter(Color.parseColor("#ffff99"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffff99"));
                            break;
                        case R.string.delete_file /* 2131820914 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_recycle));
                            imageView.setColorFilter(Color.parseColor("#fe6c00"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#fe6c00"));
                            break;
                        case R.string.import_to_lucky_patcher /* 2131821206 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_custom_patch));
                            imageView.setColorFilter(Color.parseColor("#ffff99"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#ffff99"));
                            break;
                        case R.string.share_this_app /* 2131821656 */:
                            imageView.setImageDrawable(C3069.m8093().getDrawable(R.drawable.context_share));
                            imageView.setColorFilter(Color.parseColor("#cccccc"), PorterDuff.Mode.MULTIPLY);
                            textView.setTextColor(Color.parseColor("#cccccc"));
                            break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (OutOfMemoryError e2) {
                    e2.printStackTrace();
                    System.gc();
                }
                textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
                if (((Integer) getItem(i)).intValue() != R.string.context_original_resign_app) {
                    textView.setText(C2604.m7144(((Integer) getItem(i)).intValue()));
                } else {
                    textView.setText(C2604.m7147(((Integer) getItem(i)).intValue(), C2604.m7144(R.string.contextcorepatch2)));
                }
                textView.setTypeface(null, 1);
                return viewInflate;
            }
        }

        RunnableC3689(String str, File file, ArrayList arrayList) {
            this.f10268 = str;
            this.f10269 = file;
            this.f10270 = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10268.equals("core.jar") || this.f10268.equals("core.odex") || this.f10268.equals("core-libart.odex") || this.f10268.equals("services.jar") || this.f10268.equals("services.odex") || this.f10268.equals("core-libart.jar") || this.f10268.equals("core-oj.jar") || this.f10268.equals("conscrypt.jar") || this.f10268.equals("boot.oat") || this.f10268.endsWith("conscrypt.oat") || this.f10268.endsWith("core-oj.oat") || this.f10268.endsWith("framework.oat")) {
                if (!this.f10268.endsWith(".jar") || C2604.m7126(this.f10269)) {
                    this.f10270.add(Integer.valueOf(R.string.context_patch_framework));
                } else {
                    String str = C3069.f9219;
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_classes_not_found));
                }
            }
            if (this.f10268.toLowerCase().endsWith(".lpzip")) {
                this.f10270.add(Integer.valueOf(R.string.import_to_lucky_patcher));
            }
            if (this.f10268.endsWith(".apk") || C2604.m7168(this.f10268)) {
                System.out.println("integrate dalvik code...");
                boolean z = false;
                try {
                    String strM7042 = this.f10268.endsWith(".apk") ? C2604.m7039(this.f10269.getAbsolutePath(), 1).packageName : "";
                    if (C2604.m7168(this.f10268)) {
                        strM7042 = C2604.m7042(this.f10269);
                    }
                    if (C2604.m7106(strM7042, 0) != null) {
                        z = true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (C3069.f9268 && z) {
                    this.f10270.add(Integer.valueOf(R.string.context_integrate_dalvik));
                }
                this.f10270.add(Integer.valueOf(R.string.context_install));
                if (!C3069.f9268 && !C3069.f9334.booleanValue() && z) {
                    this.f10270.add(Integer.valueOf(R.string.context_uninstall_if_installed));
                }
                this.f10270.add(Integer.valueOf(R.string.context_rebuild));
                this.f10270.add(Integer.valueOf(R.string.app_info));
            }
            if (this.f10268.endsWith(".apk") && C3069.f9268) {
                this.f10270.add(Integer.valueOf(R.string.context_install_as_system));
            }
            this.f10270.add(Integer.valueOf(R.string.delete_file));
            if (C2604.m7168(this.f10268) || this.f10268.endsWith(".apk")) {
                this.f10270.add(Integer.valueOf(R.string.share_this_app));
            }
            if (this.f10270.size() != 0) {
                C3069.f9249 = new C3690(C3069.f9230.mo1909(), R.layout.icon_context_menu, this.f10270);
                C3069.m8111(7);
                C3069.m8120(7);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻי, reason: contains not printable characters */
    class ViewOnClickListenerC3691 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f10272;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ScrollView f10273;

        ViewOnClickListenerC3691(View view, ScrollView scrollView) {
            this.f10272 = view;
            this.f10273 = scrollView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LinearLayout linearLayout = (LinearLayout) this.f10272.findViewById(R.id.text);
            ScrollView scrollView = (ScrollView) linearLayout.findViewWithTag("custom_help_tag");
            if (scrollView != null) {
                scrollView.setVisibility(8);
            }
            if (linearLayout.findViewWithTag("common_help_tag") == null) {
                linearLayout.addView(this.f10273);
            } else {
                this.f10273.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻـ, reason: contains not printable characters */
    class ViewOnClickListenerC3692 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ View f10274;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ScrollView f10275;

        ViewOnClickListenerC3692(View view, ScrollView scrollView) {
            this.f10274 = view;
            this.f10275 = scrollView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LinearLayout linearLayout = (LinearLayout) this.f10274.findViewById(R.id.text);
            ScrollView scrollView = (ScrollView) linearLayout.findViewWithTag("common_help_tag");
            if (scrollView != null) {
                scrollView.setVisibility(8);
            }
            if (linearLayout.findViewWithTag("custom_help_tag") == null) {
                linearLayout.addView(this.f10275);
            } else {
                this.f10275.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻٴ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3693 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10276;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10277;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f10278;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ File f10279;

        DialogInterfaceOnClickListenerC3693(C2692 c2692, ArrayAdapter arrayAdapter, boolean z, File file) {
            this.f10276 = c2692;
            this.f10277 = arrayAdapter;
            this.f10278 = z;
            this.f10279 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            C2692 c26922 = this.f10276;
            if (c26922 != null) {
                c2692 = c26922;
            }
            int count = this.f10277.getCount();
            String str = "1";
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10277.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.context_dependencies /* 2131820723 */:
                            str = str + "dependencies_";
                            break;
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            c2692.f7294 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            break;
                        case R.string.contextblockfileads /* 2131820779 */:
                            str = str + "pattern0_";
                            break;
                        case R.string.contextfulloffline /* 2131820798 */:
                            str = str + "fulloffline_";
                            break;
                        case R.string.contextpattads3 /* 2131820817 */:
                            str = str + "pattern3_";
                            break;
                        case R.string.contextpattads4 /* 2131820819 */:
                            str = str + "pattern6_";
                            break;
                        case R.string.contextpattads6 /* 2131820821 */:
                            str = str + "pattern5_";
                            break;
                        case R.string.contextpattlvl4 /* 2131820832 */:
                            c2692.f7324 = true;
                            break;
                        case R.string.contextpattlvl5 /* 2131820834 */:
                            c2692.f7336 = true;
                            break;
                        case R.string.contextpattlvl6 /* 2131820836 */:
                            c2692.f7334 = true;
                            break;
                    }
                }
            }
            c2692.f7310 = str;
            c2692.f7295 = true;
            boolean z = this.f10278;
            c2692.f7338 = z;
            c2692.f7323 = this.f10279;
            if (this.f10276 == null) {
                C3069.m8113(C3069.f9238, c2692);
            } else {
                C3069.f9230.m8228(c2692, z);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3694 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᐧ$ʻ, reason: contains not printable characters */
        class RunnableC3695 implements Runnable {
            RunnableC3695() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3069.m8088().edit().putBoolean("warning_magisk", true).commit();
                C3069.m8088().edit().putBoolean("warning_new_support_patch_dex", true).commit();
                C3069.m8088().edit().putBoolean("warning_system_apps", true).commit();
                C3069.m8088().edit().putBoolean("warning_play_protect", true).commit();
                C3069.m8088().edit().putBoolean("warning_china_muiu_phone", true).commit();
                C3069.m8088().edit().putBoolean("warning_supersu", true).commit();
                C3069.m8122(C2604.m7144(R.string.information), C2604.m7144(R.string.message_reset_dialog_settings_done));
            }
        }

        DialogInterfaceOnClickListenerC3694() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3695());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᴵ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3696 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File[] f10281;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ Runnable f10282;

        DialogInterfaceOnClickListenerC3696(File[] fileArr, Runnable runnable) {
            this.f10281 = fileArr;
            this.f10282 = runnable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.f10281[0] = new File(C3651.f10211);
            this.f10282.run();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᵎ, reason: contains not printable characters */
    class DialogInterfaceOnKeyListenerC3697 implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Dialog f10283;

        DialogInterfaceOnKeyListenerC3697(Dialog dialog) {
            this.f10283 = dialog;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            System.out.println(keyEvent);
            if (i == 4 && keyEvent.getAction() == 1) {
                try {
                    if (((C2721) C3651.f10210.getAdapter().getItem(0)).f7511.equals("../")) {
                        C3651.m8342(((C2721) C3651.f10210.getAdapter().getItem(0)).f7510, C3651.f10210, C3651.f10207, true, "");
                        if (!((C2721) C3651.f10210.getAdapter().getItem(0)).f7511.equals("../")) {
                            ((Button) this.f10283.findViewById(R.id.button_settings)).setText(C2604.m7144(R.string.enter_manual_path));
                        }
                    } else {
                        dialogInterface.dismiss();
                    }
                } catch (IndexOutOfBoundsException unused) {
                    dialogInterface.dismiss();
                } catch (Exception unused2) {
                    dialogInterface.dismiss();
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᵔ, reason: contains not printable characters */
    class ViewOnClickListenerC3698 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Button f10284;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ListView f10285;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ View f10286;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᵔ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3699 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ EditTextFix f10287;

            DialogInterfaceOnClickListenerC3699(EditTextFix editTextFix) {
                this.f10287 = editTextFix;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Editable text = this.f10287.getText();
                if (!text.toString().contains(InternalZipConstants.ZIP_FILE_SEPARATOR) || text.toString().equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_path));
                    return;
                }
                String str = "";
                for (String str2 : text.toString().trim().replaceAll("\\s+", ".").split("\\/+")) {
                    if (!str2.equals("")) {
                        str = str + InternalZipConstants.ZIP_FILE_SEPARATOR + str2;
                    }
                }
                if (!new File(str).exists()) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_path));
                } else if (!C3069.f9230.m8232(true, str)) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.error_read_folder));
                } else {
                    ViewOnClickListenerC3698.this.f10284.setText(C2604.m7144(R.string.binder_browser_create_dir));
                    C3651.m8342(new File(str).getPath(), ViewOnClickListenerC3698.this.f10285, C3651.f10207, true, "");
                }
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᵔ$ʼ, reason: contains not printable characters */
        class ViewOnClickListenerC3700 implements View.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ EditTextFix f10289;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ Dialog f10290;

            ViewOnClickListenerC3700(EditTextFix editTextFix, Dialog dialog) {
                this.f10289 = editTextFix;
                this.f10290 = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                C3069.m8102(this.f10289.getText());
                String str2 = this.f10289.getText().toString().trim().replaceAll(InternalZipConstants.ZIP_FILE_SEPARATOR, "") + InternalZipConstants.ZIP_FILE_SEPARATOR;
                if (str2.replaceAll(" ", "").equals("")) {
                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error), 1).show();
                    return;
                }
                if (C3651.f10211.endsWith(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    str = C3651.f10211 + str2;
                } else {
                    str = C3651.f10211 + InternalZipConstants.ZIP_FILE_SEPARATOR + str2;
                }
                C3069.m8102(str);
                new File(str).mkdirs();
                if (!C2604.m7015(str) && !new File(str).exists()) {
                    Toast.makeText(C3069.m8089(), C2604.m7144(R.string.create_dir_error_2), 1).show();
                } else {
                    this.f10290.cancel();
                    C3651.m8342(C3651.f10211, (ListView) ViewOnClickListenerC3698.this.f10286.findViewById(R.id.list), C3651.f10207, true, "");
                }
            }
        }

        ViewOnClickListenerC3698(Button button, ListView listView, View view) {
            this.f10284 = button;
            this.f10285 = listView;
            this.f10286 = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f10284.getText().equals(C2604.m7144(R.string.enter_manual_path))) {
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8017(R.string.please_enter_path_to_open);
                LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.child_change_dir_pref_view, null);
                EditTextFix editTextFix = (EditTextFix) linearLayout.findViewById(R.id.editTextDir);
                editTextFix.setText(C3069.m8088().getString("basepath", InternalZipConstants.ZIP_FILE_SEPARATOR));
                c3006.m8019(linearLayout);
                c3006.m8039(R.string.cancel, null).m8011(R.string.ok, new DialogInterfaceOnClickListenerC3699(editTextFix)).m8006().show();
                return;
            }
            Dialog dialog = new Dialog(C3069.f9244);
            dialog.setTitle(C2604.m7144(R.string.enter_name_dir));
            RelativeLayout relativeLayout = (RelativeLayout) View.inflate(C3069.f9244, R.layout.binder_create_dir, null);
            dialog.setContentView(relativeLayout);
            ((Button) dialog.findViewById(R.id.buttonCreate)).setOnClickListener(new ViewOnClickListenerC3700((EditTextFix) relativeLayout.findViewById(R.id.new_dir), dialog));
            C2604.m7268(dialog);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻᵢ, reason: contains not printable characters */
    class C3701 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Button f10292;

        C3701(Button button) {
            this.f10292 = button;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            this.f10292.setText(C2604.m7144(R.string.binder_browser_create_dir));
            C2721 c2721 = (C2721) adapterView.getAdapter().getItem(i);
            File file = new File(c2721.f7512);
            if (file.isDirectory()) {
                if (file.canRead() && file.listFiles() != null) {
                    ListView listView = (ListView) adapterView;
                    C3651.f10210 = listView;
                    C3651.m8342(new File(c2721.f7512).getPath(), listView, C3651.f10207, true, "");
                    if (((C2721) C3651.f10210.getAdapter().getItem(0)).f7511.equals("../")) {
                        return;
                    }
                    this.f10292.setText(C2604.m7144(R.string.enter_manual_path));
                    return;
                }
                C2604.m7268(new C3006(C3069.f9230.mo1909()).m8036(android.R.drawable.ic_dialog_info).m8021("[" + file.getName() + "] " + C2604.m7144(R.string.error_read_folder)).m8009("OK", null).m8006());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻⁱ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3702 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3702() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﹳ, reason: contains not printable characters */
    class DialogInterfaceOnKeyListenerC3703 implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f10293;

        DialogInterfaceOnKeyListenerC3703(String str) {
            this.f10293 = str;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            System.out.println(keyEvent);
            if (i == 4 && keyEvent.getAction() == 1) {
                try {
                    if (((C2721) C3651.f10210.getAdapter().getItem(0)).f7511.equals("../")) {
                        C3651.m8342(((C2721) C3651.f10210.getAdapter().getItem(0)).f7510, C3651.f10210, C3651.f10207, false, this.f10293);
                    } else {
                        dialogInterface.dismiss();
                    }
                } catch (IndexOutOfBoundsException unused) {
                    dialogInterface.dismiss();
                } catch (Exception unused2) {
                    dialogInterface.dismiss();
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﹶ, reason: contains not printable characters */
    class C3704 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f10294;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File[] f10295;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ Runnable f10296;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ Dialog f10297;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﹶ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3705 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ File f10298;

            DialogInterfaceOnClickListenerC3705(File file) {
                this.f10298 = file;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C3704 c3704 = C3704.this;
                c3704.f10295[0] = this.f10298;
                c3704.f10296.run();
                C3704.this.f10297.dismiss();
            }
        }

        C3704(String str, File[] fileArr, Runnable runnable, Dialog dialog) {
            this.f10294 = str;
            this.f10295 = fileArr;
            this.f10296 = runnable;
            this.f10297 = dialog;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C2721 c2721 = (C2721) adapterView.getAdapter().getItem(i);
            File file = new File(c2721.f7512);
            if (file.isDirectory()) {
                if (!file.canRead() || file.listFiles() == null) {
                    C2604.m7268(new C3006(C3069.f9230.mo1909()).m8036(android.R.drawable.ic_dialog_info).m8021("[" + file.getName() + "] " + C2604.m7144(R.string.error_read_folder)).m8009("OK", null).m8006());
                } else {
                    ListView listView = (ListView) adapterView;
                    C3651.f10210 = listView;
                    C3651.m8342(new File(c2721.f7512).getPath(), listView, C3651.f10207, false, this.f10294);
                }
            }
            if (file.isFile()) {
                if (file.canRead() && (file.getName().toLowerCase().endsWith(".apk") || C2604.m7168(file.getName().toLowerCase()) || (!this.f10294.equals("") && file.getName().toLowerCase().endsWith(this.f10294)))) {
                    C2604.m7276(C2604.m7144(R.string.information), C2604.m7147(R.string.message_file_selector, file.getName()), new DialogInterfaceOnClickListenerC3705(file), null, null);
                    return;
                }
                C2604.m7268(new C3006(C3069.f9230.mo1909()).m8036(android.R.drawable.ic_dialog_info).m8021("[" + file.getName() + "] " + C2604.m7144(R.string.error_read_folder)).m8009("OK", null).m8006());
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ, reason: contains not printable characters */
    class RunnableC3706 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList[] f10300;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʻ, reason: contains not printable characters */
        class C3707 implements Comparator<C2724> {
            C3707() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C2724 c2724, C2724 c27242) {
                if (!c2724.f7523.equals("") && !c27242.f7523.equals("")) {
                    return c2724.f7523.compareTo(c27242.f7523);
                }
                if (!c2724.f7523.equals("")) {
                    return -1;
                }
                if (!c27242.f7523.equals("")) {
                    return 1;
                }
                if (c2724.f7523.equals("") && c27242.f7523.equals("")) {
                    if (!c2724.f7522.equals("") && !c27242.f7522.equals("")) {
                        return c2724.f7522.compareTo(c27242.f7522);
                    }
                    if (!c2724.f7522.equals("")) {
                        return -1;
                    }
                    if (!c27242.f7522.equals("")) {
                        return 1;
                    }
                    if (c2724.f7522.equals("") && c27242.f7522.equals("")) {
                        File file = c2724.f7530;
                        if (file != null && c27242.f7530 != null) {
                            boolean z = c2724.f7524;
                            boolean z2 = c27242.f7524;
                            if (z == z2) {
                                return file.getName().compareTo(c27242.f7530.getName());
                            }
                            if (z) {
                                return 1;
                            }
                            if (z2) {
                                return -1;
                            }
                            boolean z3 = c2724.f7526;
                            if (z3 != c27242.f7526) {
                                return Boolean.valueOf(z3).compareTo(Boolean.valueOf(c27242.f7526));
                            }
                            boolean z4 = c2724.f7525;
                            return z4 != c27242.f7525 ? Boolean.valueOf(z4).compareTo(Boolean.valueOf(c27242.f7525)) : file.getName().compareTo(c27242.f7530.getName());
                        }
                        if (file != null) {
                            return -1;
                        }
                        if (c27242.f7530 != null) {
                            return 1;
                        }
                    }
                }
                return 0;
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ, reason: contains not printable characters */
        class RunnableC3708 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʻ, reason: contains not printable characters */
            class C3709 extends C3025<C2724> {

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                class C3710 extends Filter {
                    C3710() {
                    }

                    @Override // android.widget.Filter
                    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                        Filter.FilterResults filterResults = new Filter.FilterResults();
                        ArrayList arrayList = new ArrayList();
                        C3709 c3709 = C3709.this;
                        if (c3709.f9109 == null) {
                            c3709.f9109 = c3709.f9107;
                        }
                        if (charSequence != null) {
                            List<Object> list = c3709.f9109;
                            if (list != 0 && list.size() > 0) {
                                for (Object object : C3709.this.f9109) {
                                    if (object.f7523.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                        arrayList.add(object);
                                    } else if (object.f7522.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                        arrayList.add(object);
                                    } else if (object.f7530.getName().toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                        arrayList.add(object);
                                    }
                                }
                            }
                            arrayList.toArray(new C2724[arrayList.size()]);
                            filterResults.values = arrayList;
                        }
                        return filterResults;
                    }

                    @Override // android.widget.Filter
                    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                        C3709 c3709 = C3709.this;
                        c3709.f9107 = (List) filterResults.values;
                        c3709.notifyDataSetChanged();
                    }
                }

                C3709(Context context, int i, List list) {
                    super(context, i, list);
                }

                @Override // p085.C3025, android.widget.ArrayAdapter, android.widget.Filterable
                public Filter getFilter() {
                    return new C3710();
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    String name;
                    View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.magiskitem, viewGroup, false);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.txtTitle);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.txtStatus);
                    textView.setTextAppearance(getContext(), C3069.m8094());
                    textView2.setTextAppearance(getContext(), C3069.m8094());
                    int i2 = (int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f);
                    textView.setCompoundDrawablePadding(i2);
                    textView2.setCompoundDrawablePadding(i2);
                    if (getItem(i).f7524) {
                        textView.setText(C2604.m7054(getItem(i).f7530.getName(), "#ffff0000", "bold"));
                        textView2.setText(C2604.m7054(C2604.m7144(R.string.magisk_module_apps_descr_deleted), "#AAAAAAAA", ""));
                    } else if (!getItem(i).f7526) {
                        textView.setText(C2604.m7054(getItem(i).f7530.getName(), "#ffffFF00", "bold"));
                        textView2.setText(C2604.m7054(C2604.m7144(R.string.magisk_module_apps_descr_not_mounted), "#AAAAAAAA", ""));
                    } else if (getItem(i).f7525) {
                        textView.setText(C2604.m7054(getItem(i).f7530.getName(), "#ffffFF00", "bold"));
                        textView2.setText(C2604.m7054(C2604.m7144(R.string.magisk_module_apps_descr_not_installed), "#AAAAAAAA", ""));
                    } else {
                        if (getItem(i).f7522.equals("")) {
                            name = getItem(i).f7530.getName();
                        } else {
                            name = getItem(i).f7522;
                            if (!getItem(i).f7523.equals("")) {
                                name = getItem(i).f7523;
                            }
                            textView2.setText(C2604.m7054(C2604.m7144(R.string.restore_version) + ":" + getItem(i).f7527 + " " + C2604.m7144(R.string.restore_build) + ":" + getItem(i).f7528, "#AAAAAAAA", ""));
                        }
                        textView.setText(C2604.m7054(name, "#ff00FF00", "bold"));
                    }
                    return viewInflate;
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʼ, reason: contains not printable characters */
            class C3711 implements AdapterView.OnItemClickListener {

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                final /* synthetic */ C3025 f10305;

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʼ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3712 implements DialogInterface.OnClickListener {

                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                    final /* synthetic */ C2724 f10307;

                    /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʼ$ʻ$ʻ, reason: contains not printable characters */
                    class RunnableC3713 implements Runnable {

                        /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʼ$ʻ$ʻ$ʻ, reason: contains not printable characters */
                        class RunnableC3714 implements Runnable {
                            RunnableC3714() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                DialogInterfaceOnClickListenerC3712 dialogInterfaceOnClickListenerC3712 = DialogInterfaceOnClickListenerC3712.this;
                                C3711.this.f10305.remove(dialogInterfaceOnClickListenerC3712.f10307);
                                C3711.this.f10305.notifyDataSetChanged();
                                C3711.this.f10305.getFilter().filter("");
                            }
                        }

                        RunnableC3713() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C2604.m7241(C1729.class, DialogInterfaceOnClickListenerC3712.this.f10307.f7530.getAbsolutePath());
                            C3069.m8114(new RunnableC3714());
                        }
                    }

                    DialogInterfaceOnClickListenerC3712(C2724 c2724) {
                        this.f10307 = c2724;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C3069.m8116(new RunnableC3713());
                    }
                }

                C3711(C3025 c3025) {
                    this.f10305 = c3025;
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    C2724 c2724 = (C2724) this.f10305.getItem(i);
                    C2604.m7272(C2604.m7144(R.string.warning), !c2724.f7523.equals("") ? C2604.m7147(R.string.message_magisk_module_apps_delete_folder_apps, c2724.f7530.getName(), c2724.f7523) : !c2724.f7522.equals("") ? C2604.m7147(R.string.message_magisk_module_apps_delete_folder_apps, c2724.f7530.getName(), c2724.f7522) : C2604.m7147(R.string.message_magisk_module_apps_delete_folder, c2724.f7530.getName()), C2604.m7144(R.string.binder_delete), new DialogInterfaceOnClickListenerC3712(c2724), null, null, false);
                }
            }

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʽ, reason: contains not printable characters */
            class DialogInterfaceOnClickListenerC3715 implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: ʾˉ.ʽ$ʻﾞ$ʼ$ʽ$ʻ, reason: contains not printable characters */
                class DialogInterfaceOnClickListenerC3716 implements DialogInterface.OnClickListener {
                    DialogInterfaceOnClickListenerC3716() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C2604.m7220();
                    }
                }

                DialogInterfaceOnClickListenerC3715() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.system_app_change), new DialogInterfaceOnClickListenerC3716(), null, null);
                }
            }

            RunnableC3708() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3709 c3709;
                if (RunnableC3706.this.f10300[0].size() <= 0) {
                    C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.message_manage_magisk_module_apps_empty));
                    c3709 = null;
                } else {
                    c3709 = new C3709(C3069.f9230.mo1909(), R.layout.magiskitem, RunnableC3706.this.f10300[0]);
                }
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                if (c3709 != null) {
                    c3709.setNotifyOnChange(true);
                    c3006.m8024(true);
                    c3006.m8025(c3709, new C3711(c3709));
                    c3006.m8009(C2604.m7144(R.string.reboot), new DialogInterfaceOnClickListenerC3715());
                    c3006.m8040(C2604.m7144(R.string.close), null);
                    c3006.m8006().show();
                }
            }
        }

        RunnableC3706(ArrayList[] arrayListArr) {
            this.f10300 = arrayListArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strReplaceAll = C2604.m7241(C1765.class, "all").replaceAll("\n", "");
            C3069.m8102("magisk:" + strReplaceAll);
            for (File file : C2604.m6980(strReplaceAll)) {
                C3069.m8102("add to magisk list:" + file.getAbsolutePath());
                File fileM7063 = C2604.m7063(file);
                Iterator it = this.f10300[0].iterator();
                while (true) {
                    if (it.hasNext()) {
                        C2724 c2724 = (C2724) it.next();
                        if (c2724.f7530.getAbsolutePath().equals(fileM7063.getAbsolutePath())) {
                            c2724.f7529.add(file);
                            if (file.getName().toLowerCase().endsWith(".replace")) {
                                c2724.f7524 = true;
                            }
                        }
                    } else {
                        C2724 c27242 = new C2724();
                        c27242.f7530 = fileM7063;
                        c27242.f7529.add(file);
                        if (file.getName().toLowerCase().endsWith(".replace")) {
                            c27242.f7524 = true;
                        }
                        this.f10300[0].add(c27242);
                    }
                }
            }
            for (C2724 c27243 : this.f10300[0]) {
                if (!c27243.f7524) {
                    for (File file2 : c27243.f7529) {
                        if (file2.getName().endsWith(".apk")) {
                            if (C2604.m6979(file2).exists()) {
                                try {
                                    c27243.f7522 = C2604.m7096(C2604.m6979(file2));
                                    c27243.f7527 = C2604.m7152(C2604.m6979(file2));
                                    c27243.f7528 = C2604.m7151(C2604.m6979(file2));
                                    break;
                                } catch (ApkFormatException e) {
                                    e.printStackTrace();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            } else {
                                c27243.f7526 = false;
                            }
                        }
                    }
                    if (!c27243.f7522.equals("")) {
                        try {
                            c27243.f7523 = C3069.m8092().getPackageInfo(c27243.f7522, 0).applicationInfo.loadLabel(C3069.m8092()).toString();
                        } catch (PackageManager.NameNotFoundException unused) {
                            c27243.f7525 = true;
                        }
                    }
                }
            }
            Collections.sort(this.f10300[0], new C3707());
            C3069.m8114(new RunnableC3708());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼ, reason: contains not printable characters */
    class C3717 implements InputFilter {
        C3717() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼʻ, reason: contains not printable characters */
    class ViewOnClickListenerC3718 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File f10313;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File[] f10314;

        ViewOnClickListenerC3718(File file, File[] fileArr) {
            this.f10313 = file;
            this.f10314 = fileArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                MainActivity mainActivity = C3069.f9244;
                if (mainActivity != null) {
                    if (this.f10313 == null) {
                        mainActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + C3069.f9238.f10070)));
                    } else {
                        PackageInfo packageArchiveInfo = C3069.m8092().getPackageArchiveInfo(this.f10314[0].getAbsolutePath(), 0);
                        if (packageArchiveInfo != null) {
                            C3069.f9244.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageArchiveInfo.packageName)));
                        } else {
                            try {
                                String strM7096 = C2604.m7096(this.f10314[0]);
                                C3069.f9244.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + strM7096)));
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
            } catch (ActivityNotFoundException unused) {
                MainActivity mainActivity2 = C3069.f9244;
                if (mainActivity2 != null) {
                    if (this.f10313 == null) {
                        mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + C3069.f9238.f10070)));
                        return;
                    }
                    mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + C3069.m8092().getPackageArchiveInfo(this.f10314[0].getAbsolutePath(), 0).packageName)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼʼ, reason: contains not printable characters */
    class C3719 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10315;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10316;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10317;

        C3719(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10315 = c3006;
            this.f10316 = zArr;
            this.f10317 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10317[0] = false;
                return;
            }
            this.f10315.m8010().setChecked(false);
            this.f10316[0] = false;
            this.f10317[0] = true;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼʽ, reason: contains not printable characters */
    class C3720 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10318;

        C3720(ArrayAdapter arrayAdapter) {
            this.f10318 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10318.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            if (c3841.f10523 == R.string.support_patch_billing_redirect_to_proxy && c3841.f10528) {
                C3651.m8346(R.string.support_patch_billing_rebuild_dex, this.f10318).f10528 = false;
            }
            if (c3841.f10523 == R.string.support_patch_billing_rebuild_dex && c3841.f10528) {
                C3651.m8346(R.string.support_patch_billing_redirect_to_proxy, this.f10318).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl4 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10318).f10528 = true;
                C3651.m8346(R.string.contextpattlvl6, this.f10318).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl6 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10318).f10528 = true;
                C3651.m8346(R.string.contextpattlvl4, this.f10318).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_dex_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_signature_verification_kill_option, this.f10318).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_signature_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_dex_verification_kill_option, this.f10318).f10528 = false;
            }
            this.f10318.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼʾ, reason: contains not printable characters */
    class ViewOnClickListenerC3721 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f10319;

        ViewOnClickListenerC3721(TextView textView) {
            this.f10319 = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((ClipboardManager) C3069.m8089().getSystemService("clipboard")).setText(this.f10319.getText());
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.clipboard_message_for_app_dilaog_app_additional_info), 0).show();
            } catch (NoClassDefFoundError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼʿ, reason: contains not printable characters */
    class ViewOnClickListenerC3722 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f10320;

        ViewOnClickListenerC3722(TextView textView) {
            this.f10320 = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((ClipboardManager) C3069.m8089().getSystemService("clipboard")).setText(this.f10320.getText());
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.clipboard_message_for_app_dilaog_app_info), 0).show();
            } catch (NoClassDefFoundError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˆ, reason: contains not printable characters */
    class ViewOnClickListenerC3723 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f10321;

        ViewOnClickListenerC3723(TextView textView) {
            this.f10321 = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((ClipboardManager) C3069.m8089().getSystemService("clipboard")).setText(this.f10321.getText());
                Toast.makeText(C3069.m8089(), C2604.m7144(R.string.clipboard_message_for_app_dilaog_app_permissions), 0).show();
            } catch (NoClassDefFoundError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˈ, reason: contains not printable characters */
    class RunnableC3724 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ TextView f10322;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ TextView f10323;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10324;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10325;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ TextView f10326;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10327;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ File[] f10328;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ TextView f10329;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ ProgressBar f10330;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˈ$ʻ, reason: contains not printable characters */
        class RunnableC3725 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ SpannableString f10331;

            RunnableC3725(SpannableString spannableString) {
                this.f10331 = spannableString;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3724.this.f10322.setText(this.f10331);
                RunnableC3724.this.f10323.setText("");
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˈ$ʼ, reason: contains not printable characters */
        class RunnableC3726 implements Runnable {
            RunnableC3726() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3724 runnableC3724 = RunnableC3724.this;
                runnableC3724.f10323.setText(runnableC3724.f10324, TextView.BufferType.SPANNABLE);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˈ$ʽ, reason: contains not printable characters */
        class RunnableC3727 implements Runnable {
            RunnableC3727() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3724 runnableC3724 = RunnableC3724.this;
                runnableC3724.f10326.setText(runnableC3724.f10325, TextView.BufferType.SPANNABLE);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˈ$ʾ, reason: contains not printable characters */
        class RunnableC3728 implements Runnable {
            RunnableC3728() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3724 runnableC3724 = RunnableC3724.this;
                runnableC3724.f10329.setText(runnableC3724.f10327, TextView.BufferType.SPANNABLE);
                RunnableC3724.this.f10330.setVisibility(8);
            }
        }

        RunnableC3724(TextView textView, TextView textView2, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, TextView textView3, SpannableStringBuilder spannableStringBuilder3, File[] fileArr, TextView textView4, ProgressBar progressBar) {
            this.f10322 = textView;
            this.f10323 = textView2;
            this.f10324 = spannableStringBuilder;
            this.f10325 = spannableStringBuilder2;
            this.f10326 = textView3;
            this.f10327 = spannableStringBuilder3;
            this.f10328 = fileArr;
            this.f10329 = textView4;
            this.f10330 = progressBar;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(52:0|2|191|3|4|(1:6)|9|10|(1:12)(1:13)|14|(1:16)|17|(1:19)|20|(1:22)|23|(1:25)|26|(1:34)|35|(1:37)(1:38)|39|(1:41)(1:42)|43|(1:45)(1:46)|47|(1:49)|50|192|51|(3:55|(7:58|186|59|(1:63)(1:66)|67|68|56)|199)|70|(2:178|71)|76|194|77|(2:81|(1:83)(1:86))|89|90|(9:169|91|182|92|96|174|97|102|(8:196|104|(2:106|109)|110|111|112|(3:114|(2:117|115)|200)|120)(0))|184|132|133|180|134|(2:167|135)|138|141|(11:170|143|176|144|145|172|146|147|189|148|159)|162|201|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x07fc, code lost:
        
            r3 = r17;
         */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0657  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0802 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 2223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p086.C3651.RunnableC3724.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ, reason: contains not printable characters */
    class RunnableC3729 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10336;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File f10337;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File[] f10338;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ImageView f10339;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ TextView f10340;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ TextView f10341;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10342;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ TextView f10343;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ SpannableStringBuilder f10344;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final /* synthetic */ TextView f10345;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ ProgressBar f10346;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ʻ, reason: contains not printable characters */
        class RunnableC3730 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Drawable f10347;

            RunnableC3730(Drawable drawable) {
                this.f10347 = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729.this.f10339.setImageDrawable(this.f10347);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ʼ, reason: contains not printable characters */
        class RunnableC3731 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ SpannableString f10349;

            RunnableC3731(SpannableString spannableString) {
                this.f10349 = spannableString;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729.this.f10340.setText(this.f10349);
                RunnableC3729.this.f10341.setText("");
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ʽ, reason: contains not printable characters */
        class RunnableC3732 implements Runnable {
            RunnableC3732() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729 runnableC3729 = RunnableC3729.this;
                runnableC3729.f10341.setText(runnableC3729.f10342, TextView.BufferType.SPANNABLE);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ʾ, reason: contains not printable characters */
        class RunnableC3733 implements Runnable {
            RunnableC3733() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729 runnableC3729 = RunnableC3729.this;
                runnableC3729.f10343.setText(runnableC3729.f10336, TextView.BufferType.SPANNABLE);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ʿ, reason: contains not printable characters */
        class RunnableC3734 implements Runnable {
            RunnableC3734() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729 runnableC3729 = RunnableC3729.this;
                runnableC3729.f10345.setText(runnableC3729.f10344, TextView.BufferType.SPANNABLE);
                RunnableC3729.this.f10346.setVisibility(8);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˉ$ˆ, reason: contains not printable characters */
        class RunnableC3735 implements Runnable {
            RunnableC3735() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3729 runnableC3729 = RunnableC3729.this;
                runnableC3729.f10345.setText(runnableC3729.f10344, TextView.BufferType.SPANNABLE);
                RunnableC3729.this.f10346.setVisibility(8);
            }
        }

        RunnableC3729(SpannableStringBuilder spannableStringBuilder, File file, File[] fileArr, ImageView imageView, TextView textView, TextView textView2, SpannableStringBuilder spannableStringBuilder2, TextView textView3, SpannableStringBuilder spannableStringBuilder3, TextView textView4, ProgressBar progressBar) {
            this.f10336 = spannableStringBuilder;
            this.f10337 = file;
            this.f10338 = fileArr;
            this.f10339 = imageView;
            this.f10340 = textView;
            this.f10341 = textView2;
            this.f10342 = spannableStringBuilder2;
            this.f10343 = textView3;
            this.f10344 = spannableStringBuilder3;
            this.f10345 = textView4;
            this.f10346 = progressBar;
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x035d A[PHI: r9
  0x035d: PHI (r9v14 java.lang.String) = (r9v15 java.lang.String), (r9v18 java.lang.String), (r9v18 java.lang.String) binds: [B:118:0x035a, B:108:0x0312, B:110:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0275 A[Catch: all -> 0x0357, TRY_ENTER, TryCatch #5 {all -> 0x0357, blocks: (B:79:0x0260, B:88:0x0275, B:92:0x027e), top: B:144:0x0260 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1232
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p086.C3651.RunnableC3729.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˋ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3737 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ File[] f10355;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10356;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˋ$ʻ, reason: contains not printable characters */
        class RunnableC3738 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˋ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3739 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ SpannableStringBuilder f10358;

                RunnableC3739(SpannableStringBuilder spannableStringBuilder) {
                    this.f10358 = spannableStringBuilder;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3006 c3006 = new C3006(C3069.f9244);
                    c3006.m8021(C2604.m7144(R.string._ertificate_information_res_0x7f1104f4));
                    c3006.m8037(this.f10358);
                    c3006.m8029(16);
                    c3006.m8033(true);
                    c3006.m8011(R.string.ok, null);
                    try {
                        C2604.m7268(c3006.m8006());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            RunnableC3738() {
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00a5 A[Catch: all -> 0x0045, LOOP:0: B:22:0x009f->B:24:0x00a5, LOOP_END, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x012b A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0150 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0168 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x017f A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x01a3 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01ba A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01d1 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01f5 A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x020c A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:92:0x023a A[Catch: all -> 0x0045, TryCatch #4 {all -> 0x0045, blocks: (B:3:0x001d, B:5:0x0026, B:7:0x002a, B:9:0x0034, B:13:0x0048, B:14:0x0051, B:16:0x0055, B:17:0x0073, B:21:0x007c, B:22:0x009f, B:24:0x00a5, B:25:0x00c6, B:27:0x00d1, B:29:0x00d7, B:31:0x00e1, B:32:0x00ef, B:34:0x00f5, B:36:0x00fd, B:38:0x0103, B:39:0x010c, B:41:0x0112, B:43:0x0125, B:45:0x012b, B:47:0x0131, B:49:0x013b, B:50:0x014a, B:52:0x0150, B:54:0x0158, B:55:0x0162, B:57:0x0168, B:58:0x0179, B:60:0x017f, B:62:0x0185, B:64:0x018f, B:65:0x019d, B:67:0x01a3, B:69:0x01ab, B:70:0x01b4, B:72:0x01ba, B:73:0x01cb, B:75:0x01d1, B:77:0x01d7, B:79:0x01e1, B:80:0x01ef, B:82:0x01f5, B:84:0x01fd, B:85:0x0206, B:87:0x020c, B:88:0x021d, B:90:0x0234, B:92:0x023a, B:94:0x026e, B:95:0x027f, B:97:0x02f4, B:98:0x02ff, B:149:0x040e, B:148:0x0409, B:143:0x03f7, B:137:0x03dd, B:132:0x03c6, B:127:0x03ad, B:122:0x0395, B:117:0x037f, B:112:0x0369, B:119:0x0384, B:129:0x03b4, B:139:0x03e2, B:145:0x03ff, B:134:0x03cb, B:124:0x039a, B:114:0x036e), top: B:165:0x001d, inners: #1, #3, #5, #6, #7, #8, #9 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 1923
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p086.C3651.DialogInterfaceOnClickListenerC3737.RunnableC3738.run():void");
            }
        }

        DialogInterfaceOnClickListenerC3737(File[] fileArr, File file) {
            this.f10355 = fileArr;
            this.f10356 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3738());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˏ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3741 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10360;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10361;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f10362;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ File f10363;

        DialogInterfaceOnClickListenerC3741(C2692 c2692, ArrayAdapter arrayAdapter, boolean z, File file) {
            this.f10360 = c2692;
            this.f10361 = arrayAdapter;
            this.f10362 = z;
            this.f10363 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            C2692 c26922 = this.f10360;
            if (c26922 != null) {
                c2692 = c26922;
            }
            int count = this.f10361.getCount();
            String str = "1";
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10361.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            c2692.f7294 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            break;
                        case R.string.contextpattlvl4 /* 2131820832 */:
                            c2692.f7324 = true;
                            break;
                        case R.string.contextpattlvl5 /* 2131820834 */:
                            c2692.f7336 = true;
                            break;
                        case R.string.contextpattlvl6 /* 2131820836 */:
                            c2692.f7334 = true;
                            break;
                        case R.string.support_patch_billing_rebuild_dex /* 2131821691 */:
                            str = str + "newInappPatch_";
                            break;
                        case R.string.support_patch_billing_redirect_to_proxy /* 2131821695 */:
                            str = str + "pattern1_";
                            break;
                        case R.string.support_patch_billing_repatch_patched_app /* 2131821697 */:
                            str = str + "updatePatch_";
                            break;
                        case R.string.support_patch_lvl_inapp /* 2131821704 */:
                            c2692.f7286 = true;
                            str = str + "use_emulation_integration_";
                            break;
                    }
                }
            }
            c2692.f7314 = str;
            c2692.f7303 = true;
            boolean z = this.f10362;
            c2692.f7338 = z;
            c2692.f7323 = this.f10363;
            if (this.f10360 == null) {
                C3069.m8113(C3069.f9238, c2692);
            } else {
                C3069.f9230.m8228(c2692, z);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˑ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3742 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˑ$ʻ, reason: contains not printable characters */
        class RunnableC3743 implements Runnable {
            RunnableC3743() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(C3069.f9238.f10070);
                    if (C3069.f9238.f10070 == null) {
                        C3069.m8102("Error LP: pkgname is null");
                    }
                    if (launchIntentForPackage == null) {
                        C3069.m8102("Error LP: launch intent is null");
                    }
                    if (launchIntentForPackage == null) {
                        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                        intent.addCategory("android.intent.category.LAUNCHER");
                        List<ResolveInfo> listQueryIntentActivities = C3069.m8092().queryIntentActivities(intent, 0);
                        if (listQueryIntentActivities != null) {
                            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ResolveInfo next = it.next();
                                if (next.activityInfo.packageName.equals(C3069.f9238.f10070)) {
                                    ActivityInfo activityInfo = next.activityInfo;
                                    ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
                                    launchIntentForPackage = new Intent("android.intent.action.MAIN");
                                    launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
                                    launchIntentForPackage.setComponent(componentName);
                                    break;
                                }
                            }
                        }
                    }
                    C3069.m8122(C2604.m7144(R.string.information), C2604.m7241(C1688.class, C2604.m7059(C3069.f9238.f10070), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9238.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR, C3069.f9238.f10070, C3069.f9238.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + launchIntentForPackage.getComponent().getClassName()));
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }

        DialogInterfaceOnClickListenerC3742() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3743());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʽ, reason: contains not printable characters */
    class C3744 implements InputFilter {
        C3744() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʽʽ, reason: contains not printable characters */
    class C3745 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10365;

        C3745(boolean[] zArr) {
            this.f10365 = zArr;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                this.f10365[0] = true;
            } else {
                this.f10365[0] = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʾ, reason: contains not printable characters */
    class C3746 implements InputFilter {
        C3746() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʾʾ, reason: contains not printable characters */
    class C3747 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10366;

        C3747(ArrayAdapter arrayAdapter) {
            this.f10366 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10366.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            this.f10366.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʿ, reason: contains not printable characters */
    class ViewOnClickListenerC3748 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3841[] f10367;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter[] f10368;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ʿ$ʻ, reason: contains not printable characters */
        class RunnableC3749 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File[] f10369;

            RunnableC3749(File[] fileArr) {
                this.f10369 = fileArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewOnClickListenerC3748 viewOnClickListenerC3748 = ViewOnClickListenerC3748.this;
                C3841 c3841 = viewOnClickListenerC3748.f10367[0];
                if (c3841 != null) {
                    c3841.f10533 = this.f10369[0];
                }
                ArrayAdapter arrayAdapter = viewOnClickListenerC3748.f10368[0];
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
            }
        }

        ViewOnClickListenerC3748(C3841[] c3841Arr, ArrayAdapter[] arrayAdapterArr) {
            this.f10367 = c3841Arr;
            this.f10368 = arrayAdapterArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10367[0].f10533 = null;
            File[] fileArr = {null};
            C3651.m8336(fileArr, new RunnableC3749(fileArr), "");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʿʿ, reason: contains not printable characters */
    class C3750 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10371;

        C3750(ArrayAdapter arrayAdapter) {
            this.f10371 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10371.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            if (c3841.f10523 == R.string.contextpatt5 && c3841.f10528) {
                C3651.m8346(R.string.contextpatt6, this.f10371).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpatt6 && c3841.f10528) {
                C3651.m8346(R.string.contextpatt5, this.f10371).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl4 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10371).f10528 = true;
                C3651.m8346(R.string.contextpattlvl6, this.f10371).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl6 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10371).f10528 = true;
                C3651.m8346(R.string.contextpattlvl4, this.f10371).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_dex_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_signature_verification_kill_option, this.f10371).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_signature_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_dex_verification_kill_option, this.f10371).f10528 = false;
            }
            this.f10371.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˆ, reason: contains not printable characters */
    class C3751 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10372;

        C3751(ArrayAdapter arrayAdapter) {
            this.f10372 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10372.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
                c3841.f10533 = null;
            }
            if (c3841.f10523 == R.string.context_dex_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_signature_verification_kill_option, this.f10372).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_signature_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_dex_verification_kill_option, this.f10372).f10528 = false;
            }
            this.f10372.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˆˆ, reason: contains not printable characters */
    class RunnableC3752 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10373;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10374;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ˆˆ$ʻ, reason: contains not printable characters */
        class C3753 implements AdapterView.OnItemClickListener {
            C3753() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                if (C3069.f9230 == null || ((C3841) RunnableC3752.this.f10373.get(i)).f10531) {
                    return;
                }
                C3069.f9230.m8210(((C3841) RunnableC3752.this.f10373.get(i)).f10523);
            }
        }

        RunnableC3752(ArrayList arrayList, boolean z) {
            this.f10373 = arrayList;
            this.f10374 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                C3006 c3006 = new C3006(c3069.mo1909());
                ArrayAdapter arrayAdapterM8344 = C3651.m8344(this.f10373, this.f10374);
                if (arrayAdapterM8344 != null) {
                    arrayAdapterM8344.setNotifyOnChange(true);
                    c3006.m8024(false);
                    c3006.m8023(arrayAdapterM8344, new C3753());
                }
                c3006.m8006().show();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˈ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3754 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10376;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10377;

        DialogInterfaceOnClickListenerC3754(ArrayAdapter arrayAdapter, File file) {
            this.f10376 = arrayAdapter;
            this.f10377 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            int count = this.f10376.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10376.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.change_compileSDK /* 2131820682 */:
                            if (c3841.f10537) {
                                c2692.f7272 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_minimumSDK /* 2131820690 */:
                            if (c3841.f10537) {
                                c2692.f7271 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_sharedUserId /* 2131820691 */:
                            c2692.f7274 = true;
                            break;
                        case R.string.change_targetSDK /* 2131820692 */:
                            if (c3841.f10537) {
                                c2692.f7273 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_version_code /* 2131820693 */:
                            if (c3841.f10537) {
                                try {
                                    c2692.f7344 = Integer.valueOf(c3841.f10536).intValue();
                                } catch (Throwable unused) {
                                }
                            }
                            break;
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            File file = c3841.f10533;
                            if (file != null) {
                                c2692.f7299 = file;
                            }
                            break;
                        case R.string.create_clone_new_app_name /* 2131820855 */:
                            if (c3841.f10537) {
                                c2692.f7328 = c3841.f10536;
                            }
                            break;
                    }
                }
            }
            c2692.f7315 = true;
            c2692.f7338 = true;
            c2692.f7323 = this.f10377;
            C3069.m8113(C3069.f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˈˈ, reason: contains not printable characters */
    class C3755 extends ArrayAdapter<C3841> {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ˈˈ$ʻ, reason: contains not printable characters */
        class ViewOnClickListenerC3756 implements View.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ EditText f10378;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ Integer f10379;

            ViewOnClickListenerC3756(EditText editText, Integer num) {
                this.f10378 = editText;
                this.f10379 = num;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10378.setText("" + this.f10379);
            }
        }

        C3755(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C3841 c3841 = (C3841) getItem(i);
            View viewInflate = ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.selectpatch, viewGroup, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.txtTitle);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.txtStatus);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.CheckBox1);
            Button button = (Button) viewInflate.findViewById(R.id.button_browse);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.file_name);
            EditText editText = (EditText) viewInflate.findViewById(R.id.text_editor);
            Button button2 = (Button) viewInflate.findViewById(R.id.button_max);
            if (((C3841) getItem(i)).f10529) {
                textView.setTextAppearance(getContext(), C3069.m8094());
                textView.setTextColor(-1);
                textView.setText(C2604.m7054(c3841.f10524, c3841.f10527, "bold"));
                textView.setTypeface(null, 1);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams.setMargins(10, 5, 0, 5);
                textView.setLayoutParams(layoutParams);
                viewInflate.setBackgroundColor(-12303292);
                checkBox.setVisibility(8);
                textView2.setVisibility(8);
            } else {
                textView.setTextAppearance(getContext(), C3069.m8094());
                textView2.setTextAppearance(getContext(), C3069.m8094());
                checkBox.setChecked(c3841.f10528);
                checkBox.setClickable(false);
                textView2.setTextAppearance(getContext(), android.R.style.TextAppearance.Small);
                textView2.setTextColor(-7829368);
                textView.setTextColor(-1);
                textView.setText(C2604.m7054(c3841.f10524, c3841.f10527, "bold"));
                textView.setTypeface(null, 1);
                if (c3841.f10525 != 0 || !c3841.f10526.equals("")) {
                    textView2.append(C2604.m7054(c3841.f10526, "#ff888888", "italic"));
                    textView2.setVisibility(0);
                }
                if (((C3841) getItem(i)).f10528 && !((C3841) getItem(i)).f10536.equals("")) {
                    if (((C3841) getItem(i)).f10539 != null) {
                        editText.setFilters(new InputFilter[]{((C3841) getItem(i)).f10539});
                    }
                    if (((C3841) getItem(i)).f10540 != -1) {
                        button2.setVisibility(0);
                        button2.setOnClickListener(new ViewOnClickListenerC3756(editText, Integer.valueOf(((C3841) getItem(i)).f10540)));
                    }
                    editText.setVisibility(0);
                    editText.setText(((C3841) getItem(i)).f10536);
                    editText.setSelection(editText.getText().length());
                    editText.requestFocus();
                    editText.addTextChangedListener(((C3841) getItem(i)).f10538);
                }
                if (!c3841.f10528 || c3841.f10534 == 0) {
                    button.setVisibility(8);
                } else {
                    File file = c3841.f10533;
                    if (file != null) {
                        textView3.setText(file.getName());
                        textView3.setVisibility(0);
                        button.setVisibility(8);
                    } else {
                        button.setVisibility(0);
                        button.setText(C2604.m7144(c3841.f10534));
                        button.setOnClickListener(c3841.f10535);
                    }
                }
            }
            return viewInflate;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˉ, reason: contains not printable characters */
    class ViewOnClickListenerC3757 implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3841[] f10381;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter[] f10382;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ˉ$ʻ, reason: contains not printable characters */
        class RunnableC3758 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ File[] f10383;

            RunnableC3758(File[] fileArr) {
                this.f10383 = fileArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewOnClickListenerC3757 viewOnClickListenerC3757 = ViewOnClickListenerC3757.this;
                C3841 c3841 = viewOnClickListenerC3757.f10381[0];
                if (c3841 != null) {
                    c3841.f10533 = this.f10383[0];
                }
                ArrayAdapter arrayAdapter = viewOnClickListenerC3757.f10382[0];
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
            }
        }

        ViewOnClickListenerC3757(C3841[] c3841Arr, ArrayAdapter[] arrayAdapterArr) {
            this.f10381 = c3841Arr;
            this.f10382 = arrayAdapterArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10381[0].f10533 = null;
            File[] fileArr = {null};
            C3651.m8336(fileArr, new RunnableC3758(fileArr), "");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˉˉ, reason: contains not printable characters */
    class RunnableC3759 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10385;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10386;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f10387;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ˉˉ$ʻ, reason: contains not printable characters */
        class C3760 implements AdapterView.OnItemClickListener {
            C3760() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m8210(((C3841) RunnableC3759.this.f10385.get(i)).f10523);
                }
            }
        }

        RunnableC3759(ArrayList arrayList, boolean z, String str) {
            this.f10385 = arrayList;
            this.f10386 = z;
            this.f10387 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                C3006 c3006 = new C3006(c3069.mo1909());
                ArrayAdapter arrayAdapterM8344 = C3651.m8344(this.f10385, this.f10386);
                if (arrayAdapterM8344 != null) {
                    arrayAdapterM8344.setNotifyOnChange(true);
                    c3006.m8021(this.f10387);
                    c3006.m8024(false);
                    c3006.m8023(arrayAdapterM8344, new C3760());
                }
                c3006.m8006().show();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˊ, reason: contains not printable characters */
    class C3761 implements InputFilter {
        C3761() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˊˊ, reason: contains not printable characters */
    class RunnableC3762 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean f10389;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f10390;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f10391;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f10392;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ String f10393;

        RunnableC3762(boolean z, String str, boolean z2, int i, String str2) {
            this.f10389 = z;
            this.f10390 = str;
            this.f10391 = z2;
            this.f10392 = i;
            this.f10393 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10389) {
                C3069.m8120(25);
            } else {
                C3069.m8120(23);
            }
            C3069.f9262.m8406(this.f10390);
            C3069.f9262.m8403(this.f10391);
            C3069.f9262.m8405(this.f10392);
            C3069.f9262.m8409(this.f10393);
            C3069.f9262.m8404(false, C3069.f9230.mo1909());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˋ, reason: contains not printable characters */
    class C3763 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10394;

        C3763(ArrayAdapter arrayAdapter) {
            this.f10394 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10394.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            if (c3841.f10523 == R.string.contextpattlvl1 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl2, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl2 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl1, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattamazon && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl1, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattlvl2, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattlvl3, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattsamsung, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattsamsung && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl1, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattlvl2, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattlvl3, this.f10394).f10528 = false;
                C3651.m8346(R.string.contextpattamazon, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl4 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10394).f10528 = true;
                C3651.m8346(R.string.contextpattlvl6, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.contextpattlvl6 && c3841.f10528) {
                C3651.m8346(R.string.contextpattlvl5, this.f10394).f10528 = true;
                C3651.m8346(R.string.contextpattlvl4, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_dex_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_signature_verification_kill_option, this.f10394).f10528 = false;
            }
            if (c3841.f10523 == R.string.context_signature_verification_kill_option && c3841.f10528) {
                C3651.m8346(R.string.context_dex_verification_kill_option, this.f10394).f10528 = false;
            }
            this.f10394.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˋˋ, reason: contains not printable characters */
    class C3764 extends ArrayAdapter<C3841> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10395;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3764(Context context, int i, List list, boolean z) {
            super(context, i, list);
            this.f10395 = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0194  */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.view.View getView(int r10, android.view.View r11, android.view.ViewGroup r12) {
            /*
                Method dump skipped, instruction units count: 440
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p086.C3651.C3764.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            if (((C3841) getItem(i)).f10531) {
                return true;
            }
            return super.isEnabled(i);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˎ, reason: contains not printable characters */
    class C3765 implements InputFilter {
        C3765() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˎˎ, reason: contains not printable characters */
    class RunnableC3766 implements Runnable {
        RunnableC3766() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(23);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˏ, reason: contains not printable characters */
    class C3767 implements InputFilter {
        C3767() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˏˏ, reason: contains not printable characters */
    class RunnableC3768 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f10396;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10397;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f10398;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f10399;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ String f10400;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ String f10401;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ˏˏ$ʻ, reason: contains not printable characters */
        class RunnableC3769 implements Runnable {
            RunnableC3769() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3857 c3857 = C3069.f9262;
                if (c3857 == null || !c3857.f10568) {
                    C3069.m8111(23);
                    C3069.m8120(23);
                } else {
                    C3069.m8111(23);
                    C3069.m8120(25);
                }
                C3857 c38572 = C3069.f9262;
                if (c38572 == null || !c38572.m8401()) {
                    return;
                }
                C3069.f9262.m8406(RunnableC3768.this.f10396);
                C3069.f9262.m8403(RunnableC3768.this.f10397);
                C3069.f9262.m8407(RunnableC3768.this.f10398);
                C3069.f9262.m8405(RunnableC3768.this.f10399);
                C3069.f9262.m8409(RunnableC3768.this.f10400);
                C3069.f9262.m8404(false, C3069.f9230.mo1909());
                C3069.f9262.m8408(RunnableC3768.this.f10401);
            }
        }

        RunnableC3768(String str, boolean z, int i, int i2, String str2, String str3) {
            this.f10396 = str;
            this.f10397 = z;
            this.f10398 = i;
            this.f10399 = i2;
            this.f10400 = str2;
            this.f10401 = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C3069.f9309.booleanValue()) {
                    C3857 c3857 = C3069.f9262;
                    if (c3857 == null || !c3857.m8401()) {
                        C3069.m8114(new RunnableC3769());
                    } else {
                        C3069.f9262.m8406(this.f10396);
                        C3069.f9262.m8403(this.f10397);
                        C3069.f9262.m8407(this.f10398);
                        C3069.f9262.m8405(this.f10399);
                        C3069.f9262.m8409(this.f10400);
                        C3069.f9262.m8404(false, C3069.f9230.mo1909());
                        C3069.f9262.m8408(this.f10401);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˑ, reason: contains not printable characters */
    class C3770 implements InputFilter {
        C3770() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Character.isDigit(charSequence.charAt(i))) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
                try {
                    Integer.valueOf(spanned.toString() + charSequence.toString());
                    i++;
                } catch (Throwable unused) {
                    Toast.makeText(C3069.m8089(), "Invalid Input", 0).show();
                    return "";
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ˑˑ, reason: contains not printable characters */
    class RunnableC3771 implements Runnable {
        RunnableC3771() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8120(11);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$י, reason: contains not printable characters */
    class C3772 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10403;

        C3772(ArrayAdapter arrayAdapter) {
            this.f10403 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10403.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                int i2 = c3841.f10523;
                if (i2 == R.string.context_use_installed_apk_for_original_signature) {
                    c3841.f10528 = true;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= this.f10403.getCount()) {
                            break;
                        }
                        if (((C3841) this.f10403.getItem(i3)).f10523 == R.string.context_use_apk_for_original_signature) {
                            ((C3841) this.f10403.getItem(i3)).f10528 = false;
                            break;
                        }
                        i3++;
                    }
                } else if (i2 == R.string.context_use_apk_for_original_signature) {
                    c3841.f10528 = true;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= this.f10403.getCount()) {
                            break;
                        }
                        if (((C3841) this.f10403.getItem(i4)).f10523 == R.string.context_use_installed_apk_for_original_signature) {
                            ((C3841) this.f10403.getItem(i4)).f10528 = false;
                            ((C3841) this.f10403.getItem(i4)).f10533 = null;
                            break;
                        }
                        i4++;
                    }
                } else {
                    c3841.f10528 = true;
                }
            }
            this.f10403.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$יי, reason: contains not printable characters */
    class RunnableC3773 implements Runnable {
        RunnableC3773() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3069.m8111(11);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ـ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3774 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10404;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10405;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ File f10406;

        DialogInterfaceOnClickListenerC3774(ArrayAdapter arrayAdapter, File file, File file2) {
            this.f10404 = arrayAdapter;
            this.f10405 = file;
            this.f10406 = file2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            int count = this.f10404.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10404.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.change_compileSDK /* 2131820682 */:
                            if (c3841.f10537) {
                                c2692.f7272 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_minimumSDK /* 2131820690 */:
                            if (c3841.f10537) {
                                c2692.f7271 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_targetSDK /* 2131820692 */:
                            if (c3841.f10537) {
                                c2692.f7273 = Integer.valueOf(c3841.f10536).intValue();
                            }
                            break;
                        case R.string.change_version_code /* 2131820693 */:
                            if (c3841.f10537) {
                                try {
                                    c2692.f7344 = Integer.valueOf(c3841.f10536).intValue();
                                } catch (Throwable unused) {
                                }
                            }
                            break;
                        case R.string.context_use_apk_for_original_signature /* 2131820771 */:
                            c2692.f7298 = true;
                            File file = c3841.f10533;
                            if (file != null) {
                                c2692.f7296 = file;
                            }
                            break;
                        case R.string.context_use_installed_apk_for_original_signature /* 2131820773 */:
                            c2692.f7298 = true;
                            File file2 = this.f10405;
                            if (file2 != null) {
                                c2692.f7296 = file2;
                            }
                            break;
                        case R.string.create_clone_new_app_name /* 2131820855 */:
                            if (c3841.f10537) {
                                c2692.f7328 = c3841.f10536;
                            }
                            break;
                    }
                }
            }
            c2692.f7294 = true;
            c2692.f7315 = true;
            c2692.f7338 = true;
            c2692.f7323 = this.f10406;
            C3069.m8113(C3069.f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ــ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3775 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10407;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10408;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10409;

        DialogInterfaceOnClickListenerC3775(boolean z, File file, ArrayAdapter arrayAdapter) {
            this.f10407 = z;
            this.f10408 = file;
            this.f10409 = arrayAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            c2692.f7338 = this.f10407;
            c2692.f7323 = this.f10408;
            int count = this.f10409.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10409.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.context_crt_apk_permission /* 2131820722 */:
                            c2692.f7309 = true;
                            c2692.f7317 = true;
                            break;
                        case R.string.context_support_patch /* 2131820763 */:
                            c2692.f7303 = true;
                            c2692.f7317 = true;
                            break;
                        case R.string.contextads /* 2131820777 */:
                            c2692.f7295 = true;
                            c2692.f7317 = true;
                            break;
                        case R.string.contextcustompatch /* 2131820796 */:
                            c2692.f7305 = true;
                            c2692.f7317 = true;
                            break;
                        case R.string.contextignore /* 2131820800 */:
                            c2692.f7301 = true;
                            c2692.f7317 = true;
                            break;
                    }
                }
            }
            c2692.f7323 = this.f10408;
            C3069.f9230.m8228(c2692, this.f10407);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ٴ, reason: contains not printable characters */
    class C3776 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10410;

        C3776(ArrayAdapter arrayAdapter) {
            this.f10410 = arrayAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3841 c3841 = (C3841) this.f10410.getItem(i);
            if (c3841.f10528) {
                c3841.f10528 = false;
            } else {
                c3841.f10528 = true;
            }
            if (c3841.f10523 == R.string.create_clone_option2 && c3841.f10528) {
                C3651.m8346(R.string.create_clone_option1, this.f10410).f10528 = false;
            }
            if (c3841.f10523 == R.string.create_clone_option1 && c3841.f10528) {
                C3651.m8346(R.string.create_clone_option2, this.f10410).f10528 = false;
            }
            this.f10410.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ٴٴ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3777 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2732 f10411;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10412;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ٴٴ$ʻ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3778 implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC3778() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C2732 c2732 = DialogInterfaceOnClickListenerC3777.this.f10411;
                if (c2732 != null) {
                    c2732.m7436();
                    DialogInterfaceOnClickListenerC3777.this.f10412.m8008();
                }
            }
        }

        DialogInterfaceOnClickListenerC3777(C2732 c2732, C3006 c3006) {
            this.f10411 = c2732;
            this.f10412 = c3006;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2604.m7276(C2604.m7144(R.string.warning), C2604.m7144(R.string.purchases_sorter_reset_warning_message), new DialogInterfaceOnClickListenerC3778(), null, null);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3779 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10414;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10415;

        DialogInterfaceOnClickListenerC3779(ArrayAdapter arrayAdapter, File file) {
            this.f10414 = arrayAdapter;
            this.f10415 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            int count = this.f10414.getCount();
            String str = "1";
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10414.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.change_sharedUserId /* 2131820691 */:
                            str = str + "ChangeSharedUserId_";
                            break;
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            c2692.f7294 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            break;
                        case R.string.create_clone_new_app_name /* 2131820855 */:
                            if (c3841.f10537) {
                                c2692.f7328 = c3841.f10536;
                            }
                            break;
                        case R.string.create_clone_option1 /* 2131820856 */:
                            str = str + "onlyManifest_";
                            break;
                        case R.string.create_clone_option2 /* 2131820858 */:
                            str = str + "DeepWork_";
                            break;
                    }
                }
            }
            c2692.f7320 = str;
            c2692.f7307 = true;
            c2692.f7338 = true;
            c2692.f7323 = this.f10415;
            C3069.m8113(C3069.f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᐧᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3780 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10416;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ int f10417;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10418;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10419;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10420;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10421;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ boolean f10422;

        DialogInterfaceOnClickListenerC3780(C2692 c2692, int i, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, boolean[] zArr4, boolean z) {
            this.f10416 = c2692;
            this.f10417 = i;
            this.f10418 = zArr;
            this.f10419 = zArr2;
            this.f10420 = zArr3;
            this.f10421 = zArr4;
            this.f10422 = z;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<String> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < C3069.f9250.f9109.size(); i2++) {
                C3590 c3590 = C3069.f9250.f9109.get(i2);
                if (!c3590.f10069 && !c3590.f10068.contains("chelpus_")) {
                    arrayList.add(c3590.f10068);
                }
                if (c3590.f10069 && c3590.f10068.startsWith("chelpa_per_")) {
                    arrayList.add(c3590.f10068.replace("chelpa_per_", ""));
                    C3069.m8102(c3590.f10068.replace("chelpa_per_", ""));
                }
                if (!c3590.f10069 && c3590.f10068.contains("chelpus_") && !c3590.f10068.contains("disabled_")) {
                    C3069.m8102("add activity to list:" + c3590.f10068);
                    arrayList2.add(c3590.f10068.replace("chelpus_", ""));
                    C3069.m8102("" + c3590.f10068.replace("chelpus_", ""));
                }
                if (c3590.f10069 && c3590.f10068.contains("chelpus_disabled_")) {
                    arrayList2.add(c3590.f10068.replace("chelpus_", ""));
                    C3069.m8102("" + c3590.f10068.replace("chelpus_", ""));
                }
            }
            C2692 c2692 = new C2692();
            C2692 c26922 = this.f10416;
            if (c26922 != null) {
                c2692 = c26922;
            }
            c2692.f7275 = arrayList;
            c2692.f7276 = arrayList2;
            int i3 = this.f10417;
            if (i3 == R.string.context_crt_apk_permission) {
                c2692.f7309 = true;
                c2692.f7338 = true;
            }
            if (i3 == R.string.context_safe_sign_apk_permission) {
                c2692.f7311 = true;
                c2692.f7338 = true;
            }
            if (!C3069.f9267.equals("")) {
                c2692.f7323 = new File(C3069.f9267);
            }
            if (this.f10418[0]) {
                c2692.f7284 = true;
            }
            if (this.f10419[0]) {
                c2692.f7282 = true;
            }
            if (this.f10420[0]) {
                c2692.f7298 = true;
            }
            if (this.f10421[0]) {
                c2692.f7294 = true;
            }
            if (this.f10416 != null) {
                C3069.f9230.m8228(c2692, this.f10422);
            } else {
                C3069.m8113(C3069.f9238, c2692);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᴵ, reason: contains not printable characters */
    class C3781 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10423;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10424;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10425;

        C3781(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10423 = c3006;
            this.f10424 = zArr;
            this.f10425 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10424[0] = false;
                return;
            }
            this.f10423.m8012().setChecked(false);
            this.f10424[0] = true;
            this.f10425[0] = false;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᴵᴵ, reason: contains not printable characters */
    class C3782 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10426;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10427;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10428;

        C3782(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10426 = c3006;
            this.f10427 = zArr;
            this.f10428 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10427[0] = false;
                return;
            }
            this.f10426.m8012().setChecked(false);
            this.f10427[0] = true;
            this.f10428[0] = false;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵎ, reason: contains not printable characters */
    class C3783 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10429;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10430;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10431;

        C3783(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10429 = c3006;
            this.f10430 = zArr;
            this.f10431 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10431[0] = false;
                return;
            }
            this.f10429.m8010().setChecked(false);
            this.f10430[0] = false;
            this.f10431[0] = true;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵎᵎ, reason: contains not printable characters */
    class RunnableC3784 implements Runnable {
        RunnableC3784() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3069.f9230 != null) {
                C3069.m8122(C2604.m7144(R.string.error), C2604.m7144(R.string.warning_for_no_free_space_on_device_to_patch));
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵔ, reason: contains not printable characters */
    class C3785 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10432;

        C3785(boolean[] zArr) {
            this.f10432 = zArr;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                this.f10432[0] = true;
            } else {
                this.f10432[0] = false;
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵔᵔ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3786 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10433;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean f10434;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ File f10435;

        DialogInterfaceOnClickListenerC3786(ArrayAdapter arrayAdapter, boolean z, File file) {
            this.f10433 = arrayAdapter;
            this.f10434 = z;
            this.f10435 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            int count = this.f10433.getCount();
            String str = "1";
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10433.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            c2692.f7294 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            break;
                        case R.string.contextpatt1 /* 2131820805 */:
                            str = str + "pattern1_";
                            break;
                        case R.string.contextpatt2 /* 2131820807 */:
                            str = str + "pattern2_";
                            break;
                        case R.string.contextpatt3 /* 2131820809 */:
                            str = str + "pattern3_";
                            break;
                        case R.string.contextpatt4 /* 2131820811 */:
                            str = str + "pattern4_";
                            break;
                        case R.string.contextpatt5 /* 2131820813 */:
                            str = str + "pattern5_";
                            break;
                        case R.string.contextpatt6 /* 2131820815 */:
                            str = str + "pattern6_";
                            break;
                        case R.string.contextpattlvl4 /* 2131820832 */:
                            c2692.f7324 = true;
                            break;
                        case R.string.contextpattlvl5 /* 2131820834 */:
                            c2692.f7336 = true;
                            break;
                        case R.string.contextpattlvl6 /* 2131820836 */:
                            c2692.f7334 = true;
                            break;
                    }
                }
            }
            c2692.f7316 = str;
            c2692.f7301 = true;
            c2692.f7338 = this.f10434;
            c2692.f7323 = this.f10435;
            C3069.m8113(C3069.f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3787 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10436;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ ArrayAdapter f10437;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ boolean f10438;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ File f10439;

        DialogInterfaceOnClickListenerC3787(C2692 c2692, ArrayAdapter arrayAdapter, boolean z, File file) {
            this.f10436 = c2692;
            this.f10437 = arrayAdapter;
            this.f10438 = z;
            this.f10439 = file;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C2692 c2692 = new C2692();
            C2692 c26922 = this.f10436;
            if (c26922 != null) {
                c2692 = c26922;
            }
            int count = this.f10437.getCount();
            String str = "1";
            for (int i2 = 0; i2 < count; i2++) {
                C3841 c3841 = (C3841) this.f10437.getItem(i2);
                if (c3841.f10528) {
                    switch (c3841.f10523) {
                        case R.string.context_dependencies /* 2131820723 */:
                            str = str + "dependencies_";
                            break;
                        case R.string.context_dex_verification_kill_option /* 2131820724 */:
                            c2692.f7284 = true;
                            break;
                        case R.string.context_original_resign_app /* 2131820747 */:
                            c2692.f7294 = true;
                            break;
                        case R.string.context_signature_verification_kill_option /* 2131820761 */:
                            c2692.f7282 = true;
                            break;
                        case R.string.context_use_zip_crc_image /* 2131820775 */:
                            c2692.f7298 = true;
                            break;
                        case R.string.contextpattamazon /* 2131820823 */:
                            str = str + "amazon_";
                            break;
                        case R.string.contextpattlvl1 /* 2131820826 */:
                            str = "pattern1_pattern2_pattern3_pattern5_";
                            break;
                        case R.string.contextpattlvl2 /* 2131820828 */:
                            str = "pattern1_pattern2_pattern3_pattern6_";
                            break;
                        case R.string.contextpattlvl3 /* 2131820830 */:
                            str = str + "pattern4_";
                            break;
                        case R.string.contextpattlvl4 /* 2131820832 */:
                            c2692.f7324 = true;
                            break;
                        case R.string.contextpattlvl5 /* 2131820834 */:
                            c2692.f7336 = true;
                            break;
                        case R.string.contextpattlvl6 /* 2131820836 */:
                            c2692.f7334 = true;
                            break;
                        case R.string.contextpattlvl_dex /* 2131820838 */:
                            c2692.f7288 = true;
                            str = "use_lic_hack_integrate_";
                            break;
                        case R.string.contextpattsamsung /* 2131820840 */:
                            str = str + "samsung_";
                            break;
                    }
                }
            }
            c2692.f7316 = str;
            c2692.f7301 = true;
            boolean z = this.f10438;
            c2692.f7338 = z;
            c2692.f7323 = this.f10439;
            if (this.f10436 == null) {
                C3069.m8113(C3069.f9238, c2692);
            } else {
                C3069.f9230.m8228(c2692, z);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ, reason: contains not printable characters */
    class RunnableC3788 implements Runnable {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10440;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʻ, reason: contains not printable characters */
        class C3789 implements Comparator<C3033> {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f10441;

            C3789(int i) {
                this.f10441 = i;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C3033 c3033, C3033 c30332) {
                boolean z = c3033.f9143;
                if (z && c30332.f9143) {
                    return Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145));
                }
                if (c30332.f9143) {
                    return 1;
                }
                if (z) {
                    return -1;
                }
                return this.f10441 != 1 ? Integer.valueOf(c3033.f9140).compareTo(Integer.valueOf(c30332.f9140)) : Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145));
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʼ, reason: contains not printable characters */
        class C3790 implements Comparator<C3036> {
            C3790() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C3036 c3036, C3036 c30362) {
                return c3036.f9166.compareTo(c30362.f9166);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʽ, reason: contains not printable characters */
        class C3791 implements Comparator<C3036> {
            C3791() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(C3036 c3036, C3036 c30362) {
                return c30362.f9164.compareTo(c3036.f9164);
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʾ, reason: contains not printable characters */
        class RunnableC3792 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ C3037 f10445;

            RunnableC3792(C3037 c3037) {
                this.f10445 = c3037;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10445.notifyDataSetChanged();
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʿ, reason: contains not printable characters */
        class DialogInterfaceOnClickListenerC3793 implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ C3037 f10447;

            /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʿ$ʻ, reason: contains not printable characters */
            class C3794 implements RadioGroup.OnCheckedChangeListener {

                /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʿ$ʻ$ʻ, reason: contains not printable characters */
                class C3795 implements Comparator<C3036> {
                    C3795() {
                    }

                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public int compare(C3036 c3036, C3036 c30362) {
                        return c3036.f9166.compareTo(c30362.f9166);
                    }
                }

                /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʿ$ʻ$ʼ, reason: contains not printable characters */
                class C3796 implements Comparator<C3036> {
                    C3796() {
                    }

                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public int compare(C3036 c3036, C3036 c30362) {
                        return c30362.f9164.compareTo(c3036.f9164);
                    }
                }

                /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ʿ$ʻ$ʽ, reason: contains not printable characters */
                class C3797 implements Comparator<C3033> {

                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                    final /* synthetic */ int f10452;

                    C3797(int i) {
                        this.f10452 = i;
                    }

                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public int compare(C3033 c3033, C3033 c30332) {
                        boolean z = c3033.f9143;
                        if (z && c30332.f9143) {
                            return Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145));
                        }
                        if (c30332.f9143) {
                            return 1;
                        }
                        if (z) {
                            return -1;
                        }
                        return this.f10452 != 1 ? Integer.valueOf(c3033.f9140).compareTo(Integer.valueOf(c30332.f9140)) : Long.valueOf(c30332.f9145).compareTo(Long.valueOf(c3033.f9145));
                    }
                }

                C3794() {
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public void onCheckedChanged(RadioGroup radioGroup, int i) {
                    int i2;
                    switch (i) {
                        case R.id.radioSortName /* 2131296769 */:
                            C3069.m8088().edit().putInt("backups_sorting", 0).commit();
                            DialogInterfaceOnClickListenerC3793.this.f10447.m8065(new C3795());
                            i2 = 0;
                            break;
                        case R.id.radioSortTime /* 2131296770 */:
                            C3069.m8088().edit().putInt("backups_sorting", 1).commit();
                            DialogInterfaceOnClickListenerC3793.this.f10447.m8065(new C3796());
                            i2 = 1;
                            break;
                        default:
                            i2 = 99;
                            break;
                    }
                    for (C3036 c3036 : DialogInterfaceOnClickListenerC3793.this.f10447.f9168) {
                        List list = c3036.f9155;
                        if (list != null && list.size() > 1) {
                            Collections.sort(c3036.f9155, new C3797(i2));
                        }
                    }
                }
            }

            DialogInterfaceOnClickListenerC3793(C3037 c3037) {
                this.f10447 = c3037;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C3006 c3006 = new C3006(C3069.f9230.mo1909());
                c3006.m8021(C2604.m7144(R.string.settings));
                c3006.m8009(C2604.m7144(R.string.close), null);
                LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9244, R.layout.backups_settings, null);
                ((TextView) linearLayout.findViewById(R.id.titleSort)).setText(C2604.m7144(R.string.sortmenu));
                RadioButton radioButton = (RadioButton) linearLayout.findViewById(R.id.radioSortName);
                RadioButton radioButton2 = (RadioButton) linearLayout.findViewById(R.id.radioSortTime);
                radioButton.setText(C2604.m7144(R.string.sortbyname));
                radioButton2.setText(C2604.m7144(R.string.sortbydate));
                int i2 = C3069.m8088().getInt("backups_sorting", 0);
                if (i2 == 0) {
                    radioButton.setChecked(true);
                    radioButton2.setChecked(false);
                } else if (i2 == 1) {
                    radioButton.setChecked(false);
                    radioButton2.setChecked(true);
                }
                c3006.m8019(linearLayout);
                ((RadioGroup) linearLayout.findViewById(R.id.radioGroupSortBackups)).setOnCheckedChangeListener(new C3794());
                c3006.m8006().show();
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ᵢᵢ$ˆ, reason: contains not printable characters */
        class RunnableC3798 implements Runnable {
            RunnableC3798() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3788.this.f10440.m8006().show();
            }
        }

        RunnableC3788(C3006 c3006) {
            this.f10440 = c3006;
        }

        /* JADX WARN: Removed duplicated region for block: B:173:0x031d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0212  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0307  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x030d  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1318
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p086.C3651.RunnableC3788.run():void");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱ, reason: contains not printable characters */
    class C3799 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C3006 f10455;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10456;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10457;

        C3799(C3006 c3006, boolean[] zArr, boolean[] zArr2) {
            this.f10455 = c3006;
            this.f10456 = zArr;
            this.f10457 = zArr2;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!z) {
                this.f10457[0] = false;
                return;
            }
            this.f10455.m8010().setChecked(false);
            this.f10456[0] = false;
            this.f10457[0] = true;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱⁱ, reason: contains not printable characters */
    class C3800 extends ArrayAdapter<C2734> {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        ArrayAdapter<C2734> f10458;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ String f10459;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10460;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ C2731 f10461;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ C2732 f10462;

        /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱⁱ$ʻ, reason: contains not printable characters */
        class ViewOnClickListenerC3801 implements View.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ Button f10463;

            /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱⁱ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3802 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ View f10465;

                RunnableC3802(View view) {
                    this.f10465 = view;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2734 c2734 = (C2734) this.f10465.getTag();
                    if (c2734.f7653) {
                        C3800.this.f10461.m7429(c2734.f7647);
                        Iterator it = C3800.this.f10460.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C2733 c2733 = (C2733) it.next();
                            if (c2733.f7642.equals(c2734.f7647)) {
                                C3800.this.f10460.remove(c2733);
                                break;
                            }
                        }
                        ViewOnClickListenerC3801.this.f10463.getBackground().setColorFilter(null);
                        c2734.f7653 = false;
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("orderId", "GPA." + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(1000L, 9999L) + "-" + C2604.m7111(10000L, 99999L));
                        jSONObject.put("packageName", C3800.this.f10459);
                        jSONObject.put("productId", c2734.f7647);
                        jSONObject.put("purchaseTime", new Long(System.currentTimeMillis()));
                        jSONObject.put("purchaseState", new Integer(0));
                        if (c2734.f7648.equals("subs")) {
                            jSONObject.put("autoRenewing", true);
                            jSONObject.put("acknowledged", false);
                        }
                        jSONObject.put("purchaseToken", C2604.m7113(24) + ".AO-J1O" + C2604.m7115(41) + "-" + C2604.m7115(7) + "_" + C2604.m7115(63));
                        jSONObject.put("quantity", 1);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    String string = jSONObject.toString();
                    String strM7265 = C2604.m7265(string);
                    int i = c2734.f7648.equals("inapp") ? 1 : 2;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= C3800.this.f10460.size()) {
                            C2733 c27332 = new C2733(c2734.f7647, string, strM7265, i, 0);
                            C3800.this.f10461.m7434(c27332);
                            C3800.this.f10460.add(c27332);
                            break;
                        } else {
                            C2733 c27333 = (C2733) C3800.this.f10460.get(i2);
                            if (c27333.f7642.equals(c2734.f7647)) {
                                C2733 c27334 = new C2733(c27333.f7642, c27333.f7643, c27333.f7644, i, c27333.f7646);
                                C3800.this.f10460.set(i2, c27334);
                                C3800.this.f10461.m7434(c27334);
                                break;
                            }
                            i2++;
                        }
                    }
                    ViewOnClickListenerC3801.this.f10463.getBackground().setColorFilter(new LightingColorFilter(-1009, 0));
                    c2734.f7653 = true;
                }
            }

            ViewOnClickListenerC3801(Button button) {
                this.f10463 = button;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3069.m8116(new RunnableC3802(view));
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱⁱ$ʼ, reason: contains not printable characters */
        class ViewOnClickListenerC3803 implements View.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f10467;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f10468;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ C2734 f10469;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ TextView f10470;

            ViewOnClickListenerC3803(CheckBox checkBox, CheckBox checkBox2, C2734 c2734, TextView textView) {
                this.f10467 = checkBox;
                this.f10468 = checkBox2;
                this.f10469 = c2734;
                this.f10470 = textView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2733 c2733;
                C2734 c2734 = (C2734) view.getTag();
                c2734.f7651 = true;
                c2734.f7652 = false;
                c2734.f7648 = "inapp";
                C3800.this.f10462.m7441(new C2734("" + c2734.f7647, "inapp", c2734.f7649, true, false));
                if (c2734.f7653) {
                    Iterator it = C3800.this.f10460.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c2733 = null;
                            break;
                        }
                        c2733 = (C2733) it.next();
                        if (c2734.f7647.equals(c2733.f7642) && c2733.f7645 != 3) {
                            c2734.f7653 = true;
                            break;
                        }
                    }
                    if (c2733 != null) {
                        c2733.f7645 = 1;
                        C3800.this.f10461.m7434(c2733);
                    }
                }
                this.f10467.setChecked(true);
                this.f10468.setChecked(false);
                this.f10468.setTextColor(Color.parseColor("#AAFFFFFF"));
                this.f10467.setTextColor(-16711936);
                if (this.f10469.f7649 == 0) {
                    this.f10470.setText(C2604.m7053("" + this.f10469.f7647, -1, "bold"));
                }
            }
        }

        /* JADX INFO: renamed from: ʾˉ.ʽ$ⁱⁱ$ʽ, reason: contains not printable characters */
        class ViewOnClickListenerC3804 implements View.OnClickListener {

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f10472;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            final /* synthetic */ CheckBox f10473;

            /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
            final /* synthetic */ C2734 f10474;

            /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
            final /* synthetic */ TextView f10475;

            ViewOnClickListenerC3804(CheckBox checkBox, CheckBox checkBox2, C2734 c2734, TextView textView) {
                this.f10472 = checkBox;
                this.f10473 = checkBox2;
                this.f10474 = c2734;
                this.f10475 = textView;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2733 c2733;
                C2734 c2734 = (C2734) view.getTag();
                c2734.f7651 = true;
                c2734.f7652 = false;
                c2734.f7648 = "subs";
                C3800.this.f10462.m7441(new C2734("" + c2734.f7647, "subs", c2734.f7649, true, false));
                if (c2734.f7653) {
                    Iterator it = C3800.this.f10460.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c2733 = null;
                            break;
                        }
                        c2733 = (C2733) it.next();
                        if (c2734.f7647.equals(c2733.f7642) && c2733.f7645 != 3) {
                            c2734.f7653 = true;
                            break;
                        }
                    }
                    if (c2733 != null) {
                        c2733.f7645 = 2;
                        C3800.this.f10461.m7434(c2733);
                    }
                }
                this.f10472.setChecked(true);
                this.f10473.setChecked(false);
                this.f10473.setTextColor(Color.parseColor("#AAFFFFFF"));
                this.f10472.setTextColor(-16711936);
                if (this.f10474.f7649 == 0) {
                    this.f10475.setText(C2604.m7053("" + this.f10474.f7647, -1, "bold"));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3800(Context context, int i, List list, String str, ArrayList arrayList, C2731 c2731, C2732 c2732) {
            super(context, i, list);
            this.f10459 = str;
            this.f10460 = arrayList;
            this.f10461 = c2731;
            this.f10462 = c2732;
            this.f10458 = this;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int i2;
            C2734 c2734 = (C2734) getItem(i);
            View viewInflate = view == null ? ((LayoutInflater) C3069.m8089().getSystemService("layout_inflater")).inflate(R.layout.purchases_for_sort, viewGroup, false) : view;
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.label);
            TextView textView = (TextView) viewInflate.findViewById(R.id.context);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.zagolovok);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.describe);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.inapp);
            CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(R.id.subs);
            Button button = (Button) viewInflate.findViewById(R.id.buy);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView2.setTextAppearance(getContext(), C3069.m8094());
            textView3.setTextAppearance(getContext(), C3069.m8094());
            int i3 = (int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f);
            textView.setCompoundDrawablePadding(i3);
            textView2.setCompoundDrawablePadding(i3);
            textView3.setCompoundDrawablePadding(i3);
            String str = c2734.f7648;
            if (str == null || str.equals("")) {
                linearLayout.setVisibility(0);
                textView.setVisibility(8);
                textView2.setText(C2604.m7144(R.string.purchases_sorter_describe) + "\n");
                textView3.setText(C2604.m7053(C2604.m7144(R.string.purchases_sorter_type_inapp_purchase), -16711936, ""));
                textView3.append(" - " + C2604.m7144(R.string.purchases_sorter_type_inapp_describe) + "\n");
                textView3.append(C2604.m7053(C2604.m7144(R.string.purchases_sorter_type_subs_purchase), -16711936, ""));
                textView3.append(" - " + C2604.m7144(R.string.purchases_sorter_type_subs_describe));
                checkBox.setVisibility(8);
                checkBox2.setVisibility(8);
            } else {
                linearLayout.setVisibility(8);
                textView.setVisibility(0);
                checkBox.setVisibility(0);
                checkBox2.setVisibility(0);
                checkBox.setText(C2604.m7144(R.string.purchases_sorter_type_inapp_purchase));
                checkBox2.setText(C2604.m7144(R.string.purchases_sorter_type_subs_purchase));
                if (c2734.f7651) {
                    if (c2734.f7648.equals("inapp")) {
                        checkBox.setChecked(true);
                        checkBox2.setChecked(false);
                        i2 = -16711936;
                        checkBox.setTextColor(-16711936);
                        checkBox2.setTextColor(Color.parseColor("#AAFFFFFF"));
                    } else {
                        i2 = -16711936;
                    }
                    if (c2734.f7648.equals("subs")) {
                        checkBox2.setChecked(true);
                        checkBox.setChecked(false);
                        checkBox2.setTextColor(i2);
                        checkBox.setTextColor(Color.parseColor("#AAFFFFFF"));
                    }
                }
                if (c2734.f7652) {
                    if (c2734.f7648.equals("inapp")) {
                        checkBox.setChecked(true);
                        checkBox2.setChecked(false);
                    }
                    if (c2734.f7648.equals("subs")) {
                        checkBox2.setChecked(true);
                        checkBox.setChecked(false);
                    }
                    checkBox.setTextColor(Color.parseColor("#AAFFFFFF"));
                    checkBox2.setTextColor(Color.parseColor("#AAFFFFFF"));
                }
                checkBox.setTag(c2734);
                checkBox2.setTag(c2734);
                if (c2734.f7653) {
                    button.getBackground().setColorFilter(new LightingColorFilter(-1009, 0));
                } else {
                    button.getBackground().setColorFilter(null);
                }
                button.setTag(c2734);
                button.setOnClickListener(new ViewOnClickListenerC3801(button));
                checkBox.setOnClickListener(new ViewOnClickListenerC3803(checkBox, checkBox2, c2734, textView));
                checkBox2.setOnClickListener(new ViewOnClickListenerC3804(checkBox2, checkBox, c2734, textView));
                if (c2734.f7649 > 0) {
                    textView.setText(C2604.m7053("" + c2734.f7647, -256, "bold"));
                    textView.append(C2604.m7054("\n" + C2604.m7144(R.string.purchases_sorter_last_time_try_purchase) + ":\n" + c2734.f7650, "#AAAAAA", ""));
                } else {
                    textView.setText(C2604.m7053("" + c2734.f7647, -1, "bold"));
                    if (c2734.f7652) {
                        textView.append(C2604.m7054("\n" + C2604.m7144(R.string.purchases_sorter_not_defined_by_user), "#AAAAAA", ""));
                    }
                }
            }
            return viewInflate;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﹳ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3805 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3805() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C3069.f9267 = "";
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3807 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ boolean f10477;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ File f10478;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ C2692 f10479;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        final /* synthetic */ String f10480;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        final /* synthetic */ boolean f10481;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        final /* synthetic */ File f10482;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10483;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10484;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10485;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ boolean[] f10486;

        DialogInterfaceOnClickListenerC3807(boolean z, File file, C2692 c2692, String str, boolean z2, File file2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, boolean[] zArr4) {
            this.f10477 = z;
            this.f10478 = file;
            this.f10479 = c2692;
            this.f10480 = str;
            this.f10481 = z2;
            this.f10482 = file2;
            this.f10483 = zArr;
            this.f10484 = zArr2;
            this.f10485 = zArr3;
            this.f10486 = zArr4;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
            if (this.f10477) {
                C3069.f9240 = this.f10478;
                C3069.f9230.m8135(C3069.f9238, "custom");
                return;
            }
            C2692 c2692 = new C2692();
            C2692 c26922 = this.f10479;
            if (c26922 != null) {
                c2692 = c26922;
            }
            if (this.f10480.toLowerCase().contains("[integrate_inapp_lvl_emulation]")) {
                c2692.f7303 = true;
                c2692.f7286 = true;
            }
            c2692.f7305 = true;
            boolean z = this.f10481;
            c2692.f7338 = z;
            c2692.f7323 = this.f10482;
            File file = this.f10478;
            c2692.f7278 = file;
            if (this.f10483[0]) {
                c2692.f7284 = true;
            }
            if (this.f10484[0]) {
                c2692.f7282 = true;
            }
            if (this.f10485[0]) {
                c2692.f7298 = true;
            }
            if (this.f10486[0]) {
                c2692.f7294 = true;
            }
            if (this.f10479 == null) {
                C3069.m8113(C3069.f9238, c2692);
            } else {
                c2692.f7278 = file;
                C3069.f9230.m8228(c2692, z);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﹶﹶ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3808 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ String f10487;

        DialogInterfaceOnClickListenerC3808(String str) {
            this.f10487 = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                C2604.m7289(this.f10487);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﾞ, reason: contains not printable characters */
    class C3809 extends C3025<C3590> {

        /* JADX INFO: renamed from: ʾˉ.ʽ$ﾞ$ʻ, reason: contains not printable characters */
        class C3810 extends Filter {
            C3810() {
            }

            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence charSequence) {
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList arrayList = new ArrayList();
                C3809 c3809 = C3809.this;
                if (c3809.f9109 == null) {
                    c3809.f9109 = c3809.f9107;
                }
                if (charSequence != null) {
                    List<Object> list = c3809.f9109;
                    if (list != 0 && list.size() > 0) {
                        for (Object object : C3809.this.f9109) {
                            if (object.f10068.toLowerCase().contains(charSequence.toString().toLowerCase())) {
                                arrayList.add(object);
                            }
                        }
                    }
                    arrayList.toArray(new C3590[arrayList.size()]);
                    filterResults.values = arrayList;
                }
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                C3809 c3809 = C3809.this;
                c3809.f9107 = (List) filterResults.values;
                c3809.notifyDataSetChanged();
            }
        }

        C3809(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // p085.C3025, android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new C3810();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.conttext);
            textView.setTextAppearance(getContext(), C3069.m8094());
            textView.setCompoundDrawablePadding((int) ((C3069.m8093().getDisplayMetrics().density * 5.0f) + 0.5f));
            String str = getItem(i).f10068.replace("disabled_", "").replace("chelpa_per_", "").replace("chelpus_", "").replace("android.permission.", "").replace("com.android.vending.", "") + "\n";
            if (!getItem(i).f10069) {
                textView.setText(C2604.m7054(str, "#ffff0000", "bold"));
            } else if (getItem(i).f10069 && getItem(i).f10068.contains("chelpus_")) {
                textView.setText(C2604.m7054(str, "#ff00ffff", "bold"));
                if (C2604.m7166(getItem(i).f10068)) {
                    textView.setText(C2604.m7054(str, "#ffffff00", "bold"));
                }
            } else {
                textView.setText(C2604.m7054(str, "#ff00ff00", "bold"));
            }
            PackageManager packageManagerM8092 = C3069.m8092();
            try {
                String string = packageManagerM8092.getPermissionInfo(getItem(i).f10068.replace("chelpa_per_", "").replace("chelpus_", ""), 0).loadDescription(packageManagerM8092).toString();
                if (string == null) {
                    String strM7144 = C2604.m7144(R.string.permission_not_descr);
                    if (getItem(i).f10068.contains("chelpus_")) {
                        strM7144 = C2604.m7144(R.string.activity_descr);
                    }
                    if (getItem(i).f10068.contains("chelpus_") && C2604.m7166(getItem(i).f10068)) {
                        strM7144 = C2604.m7144(R.string.activity_ads_descr);
                    }
                    textView.append(C2604.m7054(strM7144, "#ff888888", "italic"));
                } else {
                    textView.append(C2604.m7054(string, "#ff888888", "italic"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                String strM71442 = C2604.m7144(R.string.permission_not_descr);
                if (getItem(i).f10068.contains("chelpus_")) {
                    strM71442 = C2604.m7144(R.string.activity_descr);
                }
                if (getItem(i).f10068.contains("chelpus_") && C2604.m7166(getItem(i).f10068)) {
                    strM71442 = C2604.m7144(R.string.activity_ads_descr);
                }
                textView.append(C2604.m7054(strM71442, "#ff888888", "italic"));
            } catch (NullPointerException unused2) {
                String strM71443 = C2604.m7144(R.string.permission_not_descr);
                if (getItem(i).f10068.contains("chelpus_")) {
                    strM71443 = C2604.m7144(R.string.activity_descr);
                }
                if (getItem(i).f10068.contains("chelpus_") && C2604.m7166(getItem(i).f10068)) {
                    strM71443 = C2604.m7144(R.string.activity_ads_descr);
                }
                textView.append(C2604.m7054(strM71443, "#ff888888", "italic"));
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﾞﾞ, reason: contains not printable characters */
    class C3811 implements AdapterView.OnItemClickListener {
        C3811() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3590 item = C3069.f9250.getItem(i);
            if (item.f10069) {
                item.f10069 = false;
            } else {
                item.f10069 = true;
            }
            C3069.f9250.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public static void m8315() {
        try {
            MainActivity mainActivity = C3069.f9244;
            if (mainActivity == null || mainActivity.isFinishing()) {
                return;
            }
            C3006 c3006 = new C3006(C3069.f9230.mo1909(), true);
            View viewInflate = View.inflate(C3069.f9244, R.layout.help, null);
            Dialog dialogM8006 = c3006.m8019(viewInflate).m8009(C2604.m7144(R.string.exit), null).m8006();
            Button button = (Button) viewInflate.findViewById(R.id.common_help);
            button.setText(C2604.m7144(R.string.help_common));
            Button button2 = (Button) dialogM8006.findViewById(R.id.custom_patch_help);
            button2.setText(C2604.m7144(R.string.help_custom));
            ScrollView scrollView = new ScrollView(C3069.f9244);
            scrollView.setTag("common_help_tag");
            scrollView.setBackgroundColor(255);
            LinearLayout linearLayout = new LinearLayout(C3069.f9244);
            linearLayout.setBackgroundColor(255);
            linearLayout.setGravity(1);
            linearLayout.setOrientation(1);
            m8322(linearLayout, R.string.help_root_warning, "#FF0000", "bold");
            m8334(linearLayout, R.string.help_title1, "bold");
            m8320(linearLayout, R.drawable.green, R.string.help_green_apps, "");
            m8320(linearLayout, R.drawable.yellow, R.string.help_yellow_apps, "");
            m8320(linearLayout, R.drawable.cyan, R.string.help_cyan_apps, "");
            m8320(linearLayout, R.drawable.magenta, R.string.help_magenta_apps, "");
            m8320(linearLayout, R.drawable.purple, R.string.help_purple_apps, "");
            m8320(linearLayout, R.drawable.red, R.string.help_red_apps, "");
            m8320(linearLayout, R.drawable.orange, R.string.help_orange_apps, "");
            m8318(linearLayout, R.drawable.klev_down, -3473664, R.string.help_klever, "");
            m8318(linearLayout, R.drawable.round_scatter_plot_white_36, -16728876, R.string.help_3dot, "");
            m8318(linearLayout, R.drawable.star, -7680, R.string.help_star, "");
            m8324(linearLayout, R.string.help_bootlist_describing, new int[]{R.string.bootview}, -1, "");
            m8334(linearLayout, R.string.help_title_for_inapp, "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_sub_title_for_inapp_root) + "\n", "#ff9c00", "bold");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_root_method1, "#36ff00", "italic");
            m8324(linearLayout, R.string.help_for_inapp_root_method1, new int[]{R.string.contextcorepatch1, R.string.billing_hack_menu, R.string.toolbar_system_utils, R.string.corepatches, R.string.market_install, R.string.mod_market_check}, -1, "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_root_method2, "#36ff00", "italic");
            m8324(linearLayout, R.string.help_for_inapp_root_method2, new int[]{R.string.proxyGP}, -1, "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_disadvantages_method, "#ff0000", "italic");
            m8322(linearLayout, R.string.help_for_inapp_root_method2_disadvantages, "#FFFFFFFF", "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_root_method3, "#36ff00", "italic");
            m8324(linearLayout, R.string.help_for_inapp_root_method3, new int[]{R.string.contextcorepatch4}, -1, "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_disadvantages_method, "#ff0000", "italic");
            m8322(linearLayout, R.string.help_for_inapp_root_method3_disadvantages, "#FFFFFFFF", "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_root_method4, "#36ff00", "italic");
            m8324(linearLayout, R.string.help_for_inapp_root_method4, new int[]{R.string.support_patch_billing_redirect_to_proxy, R.string.billing_proxy_server_for_support_patch_inapp, R.string.support_patch_billing_rebuild_dex}, -1, "");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_disadvantages_method, "#ff0000", "italic");
            m8322(linearLayout, R.string.help_for_inapp_root_method4_disadvantages, "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.help_sub_title_for_inapp_non_root) + "\n", "#ff9c00", "bold");
            m8322(linearLayout, R.string.help_sub_title_for_inapp_non_root_method1, "#36ff00", "italic");
            m8324(linearLayout, R.string.help_for_inapp_non_root_method1, new int[]{R.string.createapksupport, R.string.billing_proxy_server_for_support_patch_inapp}, -1, "");
            m8324(linearLayout, R.string.help_for_inapp_non_root_method1_note, new int[]{R.string.context_signature_verification_kill_option}, -1, "");
            m8328(linearLayout, C2604.m7144(R.string.help_sub_title_for_purchase_window) + "\n", "#ff9c00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.billing_hack_option2), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_sub_describe_for_inapp_buy_dialog_save_purchase) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.inapp_emulation_auto_repeat), "#36ff00", "bold");
            m8330(linearLayout, C2604.m7144(R.string.help_sub_describe_for_inapp_buy_dialog_auto_purchase) + "\n", new int[]{R.string.context_remove_saved_purchaces}, -1, "");
            m8334(linearLayout, R.string.help_title_for_context_menu, "bold");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl), "#36ff00", "bold");
            m8330(linearLayout, C2604.m7144(R.string.help_describe_for_lvl_remove) + "\n", new int[]{R.string.contextpattlvl1, R.string.contextpattlvl3, R.string.contextselpatt}, -1, "");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl) + "(" + C2604.m7144(R.string.contextpattlvl_dex).replaceAll("\n", "  ") + ")", "#36ff00", "bold");
            StringBuilder sb = new StringBuilder();
            sb.append(C2604.m7144(R.string.help_describe_for_lvl_auto_mode_dex));
            sb.append("\n");
            m8328(linearLayout, sb.toString(), "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl) + "(" + C2604.m7144(R.string.contextpattlvl1).replaceAll("\n", "  ") + ")", "#36ff00", "bold");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C2604.m7144(R.string.help_describe_for_lvl_auto_mode));
            sb2.append("\n");
            m8328(linearLayout, sb2.toString(), "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl) + "(" + C2604.m7144(R.string.contextpattlvl2).replaceAll("\n", "  ") + ")", "#36ff00", "bold");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C2604.m7144(R.string.help_describe_for_lvl_auto_mode_inverse));
            sb3.append("\n");
            m8330(linearLayout, sb3.toString(), new int[]{R.string.contextpattlvl1}, -1, "");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl) + "(" + C2604.m7144(R.string.contextpattlvl3).replaceAll("\n", "  ") + ")", "#36ff00", "bold");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(C2604.m7144(R.string.help_describe_for_lvl_other_patches_extreme_mode));
            sb4.append("\n");
            m8328(linearLayout, sb4.toString(), "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextbootlvl) + "(" + C2604.m7144(R.string.contextselpatt) + ")", "#36ff00", "bold");
            StringBuilder sb5 = new StringBuilder();
            sb5.append(C2604.m7144(R.string.help_describe_for_lvl_sellect_patterns));
            sb5.append("\n");
            m8328(linearLayout, sb5.toString(), "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_removeAds), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_remove_ads) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_disableActivity), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_remove_ad_activities) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_support_patch), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_support_patch_inapp) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_disableComponents).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_disable_components_pm_disable) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_hard_apk_permission).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_hard_apk_permission_disale) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_safe_sign_apk_permission).replaceAll("\n", " "), "#36ff00", "bold");
            m8330(linearLayout, C2604.m7144(R.string.help_describe_for_safe_apk_permission_disale) + "\n", new int[]{R.string.contextcorepatch2}, -1, "");
            m8328(linearLayout, C2604.m7144(R.string.context_safe_apk_permission).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_safe_apk_permission_disale_rebuild_and_install) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.createapk).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_create_mod_apk) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextdeodex).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_remove_odex) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_remove_saved_purchaces).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_remove_purchase_from_db) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_backup_apk).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_backup_app) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_backup_data).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_backup_settings_app) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_restore_apk).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_restore_app) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_restore_data).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_restore_app_data) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextboot).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_patch_on_reboot) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_dexopt_app).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_create_odex) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.make_app_a_sys).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_move_to_system) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.move_to_sys).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_move_to_system) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.share_this_app).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_share_this_app) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextpattlvl4).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_apply_changes_to_dalvik_cache) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextpattlvl5).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_create_backup_before_patch) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_signature_verification_kill_option).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_signature_verification_killer) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.context_dex_verification_kill_option).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_dex_verification_killer) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.contextpattlvl6).replaceAll("\n", " "), "#36ff00", "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_describe_for_remove_dalvik_cache_after_patch) + "\n", "#FFFFFFFF", "");
            m8334(linearLayout, R.string.help_title_for_instructions, "bold");
            m8328(linearLayout, C2604.m7144(R.string.help_title_instruction_for_remove_lvl).replaceAll("\n", " "), "#36ff00", "bold");
            m8330(linearLayout, C2604.m7144(R.string.help_instruction_for_remove_lvl) + "\n", new int[]{R.string.contextbootlvl, R.string.contextpattlvl1, R.string.contextpattlvl2, R.string.contextpattlvl3, R.string.contextdeodex, R.string.contextreinstall}, -1, "");
            m8328(linearLayout, C2604.m7144(R.string.help_title_instruction_for_remove_ads).replaceAll("\n", " "), "#36ff00", "bold");
            m8332(linearLayout, C2604.m7144(R.string.help_instruction_for_remove_ads) + "\n", new int[]{R.string.contextads, R.string.context_removeAds, R.string.context_disableActivity, R.string.contextdeodex, R.string.contextreinstall}, "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.help_title_instruction_for_custom_patch).replaceAll("\n", " "), "#36ff00", "bold");
            m8332(linearLayout, C2604.m7144(R.string.help_instruction_for_custom_patch) + "\n", new int[]{R.string.contextcustompatch, R.string.contextdeodex, R.string.contextreinstall}, "#FFFFFFFF", "");
            m8328(linearLayout, C2604.m7144(R.string.help_title_instruction_for_create_apk).replaceAll("\n", " "), "#36ff00", "bold");
            m8332(linearLayout, C2604.m7144(R.string.help_instruction_for_create_apk) + "\n", new int[]{R.string.createapk}, "#FFFFFFFF", "");
            m8334(linearLayout, R.string.help_PS, "bold");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, 1.0f);
            layoutParams.leftMargin = (int) C2604.m7214(5.0f);
            layoutParams.rightMargin = (int) C2604.m7214(5.0f);
            layoutParams.topMargin = (int) C2604.m7214(5.0f);
            scrollView.setLayoutParams(layoutParams);
            scrollView.addView(linearLayout);
            LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.text);
            if (linearLayout2.findViewWithTag("common_help_tag") == null) {
                linearLayout2.addView(scrollView);
            }
            ScrollView scrollView2 = new ScrollView(C3069.f9244);
            scrollView2.setTag("custom_help_tag");
            scrollView2.setBackgroundColor(255);
            LinearLayout linearLayout3 = new LinearLayout(C3069.f9244);
            linearLayout3.setBackgroundColor(255);
            linearLayout3.setGravity(1);
            linearLayout3.setOrientation(1);
            m8334(linearLayout3, R.string.help_custom_title_general, "bold");
            m8322(linearLayout3, R.string.help_custom_general_text1, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text2, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text3, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text4, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text5, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text6, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_general_text7, "#FFFFFFFF", "");
            m8322(linearLayout3, R.string.help_custom_warning_title, "#FF0000", "bold");
            m8322(linearLayout3, R.string.help_custom_warning_text, "#FFFFFFFF", "");
            m8334(linearLayout3, R.string.help_custom_title_syntax, "bold");
            m8322(linearLayout3, R.string.help_custom_syntax_text_start, "#FFFFFFFF", "");
            LinearLayout linearLayout4 = new LinearLayout(C3069.f9244);
            linearLayout4.setBackgroundColor(-13421773);
            linearLayout4.setGravity(1);
            linearLayout4.setOrientation(1);
            linearLayout4.setLayoutParams(layoutParams);
            linearLayout4.setPadding((int) C2604.m7214(5.0f), 0, 0, (int) C2604.m7214(5.0f));
            m8328(linearLayout4, "[BEGIN]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_begin_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "Patch for XYZ Pro 5.0.5\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[PACKAGE]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_package_tag) + ">\n", "#FFFF00", "");
            m8328(linearLayout4, "[CLASSES]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_classes_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "{\"search\":\"63 R0 R1 R2 38 00 04 00 12 10 0F 00\"}\n\n{\"group\":\"1\"}\n{\"original\":\"63 ?? ?? ?? 38 00 04 00 12 10 0F 00\"}\n{\"replaced\":\"12 00 6A W0 W1 W2 00 00 12 S0 0F 00\"}\n\n{\"group\":\"1\"}\n{\"original\":\"0F 00 00 00 1A 00 00 00 0F 00 00 00 59 00 00 00 2F\"}\n{\"replaced\":\"12 10 ?? ?? ?? ?? ?? ?? ?? ?? ?? ?? ?? ?? ?? ?? ??\"}\n\n{\"original\":\"0F 00 00 00 1A 00 00\"}\n{\"replaced\":\"?? ?? ?? ?? 12 10 ??\"}\n\n{\"apk_build\":604-}\n{\"original\":\"0F 00 00 00 1A 00 00\"}\n{\"replaced\":\"?? ?? ?? ?? 12 10 ??\"}\n\n{\"classes_name\":\"classes2.dex\"}\n{\"original\":\"63 ?? ?? ?? 38 00 04 00 12 10 0F 00\"}\n{\"replaced\":\"12 00 ?? ?? ?? ?? ?? ?? ?? ?? ?? ??\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[LIB]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_lib_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "{\"name\":\"libtitanium.so\"}\n{\"apk_build\":604+}\n{\"original\":\"00 ** 50 e2\"}\n{\"replaced\":\"00 00 50 e1\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[LIB]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_all_lib_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "{\"name\":\"*\"}\n{\"original\":\"00 ** 50 e2\"}\n{\"replaced\":\"00 00 50 e1\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[OTHER FILES]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_other_files_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "{\"name\":\"/files/shell.dex\"}\n{\"original\":\"0F 00 00 00 1A 00 00 00 0F 00 00 00 59 00 00 00 2F\"}\n{\"replaced\":\"0F 00 00 00 0F 00 00 00 0F 00 00 00 59 00 00 00 2F\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[OTHER FILES]", "#00FF00", "");
            m8328(linearLayout4, "{\"name\":\"/mnt/sdcard/Android/package-name/files/lives.xml\"}\n{\"original\":\"63 68 65 6C 70 61\"}\n{\"insert\":\"63 68 65 6c 70 61 61 61\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[OTHER FILES]", "#00FF00", "");
            m8328(linearLayout4, "{\"name\":\"/mnt/sdcard/Android/package-name/files/settings.bin\"}\n{\"offset\":\"6CF0\"}\n{\"replaced\":\"99 99 65 FF\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[FILE_IN_APK]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_file_in_apk_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "{\"name\":\"assets/bin/Data/Managed/O7SharpCompress.dll\"}\n{\"original\":\"0F 00 00 00 1A 00 00 00 0F 00 00 00 59 00 00 00 2F\"}\n{\"replaced\":\"0F 00 00 00 0F 00 00 00 0F 00 00 00 59 00 00 00 2F\"}\n", "#FFFFFFFF", "");
            m8328(linearLayout4, "[ADD-BOOT]", "#00FF00", "");
            m8332(linearLayout4, "<" + C2604.m7144(R.string.help_custom_add_boot_tag) + ">\n", new int[]{R.string.bootview}, "#FFFF00", "");
            m8328(linearLayout4, "[END]", "#00FF00", "");
            m8328(linearLayout4, "<" + C2604.m7144(R.string.help_custom_end_tag) + ">", "#FFFF00", "");
            m8328(linearLayout4, "Congratulations, the application has been cracked!\n", "#FFFFFFFF", "");
            linearLayout3.addView(linearLayout4);
            m8328(linearLayout3, "\n" + C2604.m7144(R.string.help_custom_end) + "\n", "#FFFFFFFF", "");
            m8334(linearLayout3, R.string.help_custom_title_detailed_description, "bold");
            m8328(linearLayout3, "[BEGIN]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_begin_tag_detail) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[PACKAGE]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_package_tag_detail) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[CLASSES]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_classes_tag_detail) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"search\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_search_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"search\":\"63 R0 R1 R2 38 00 04 00 12 10 0F 00\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_search_param_end) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"classes_name\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_classes_name_param) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"group\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_group_param) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"apk_build\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_apk_build_param), "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_apk_build_param2), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[LIB-ARMEABI-V7A]\n{\"name\":\"libvkmedia.so\"}\n{\"apk_build\":\"22+\"}\n{\"apk_build\":\"32-\"}\n{\"original\":\"10 b9 01 20 ?? f7\"}\n{\"replaced\":\"10 b1 01 20 ?? f7\"}\n[END]\nCongratulations!", "#FFFFFFFF", "");
            m8328(linearLayout3, "\n\"original\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_original_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"63 ?? ?? ?? 38 00 04 00 12 10 0F 00\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_original_param_end) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"offset\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_offset_param) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"replaced\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_replaced_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"replaced\":\"12 00 6A W0 W1 W2 00 00 12 00 0F 00\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_replaced_param_end) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"name\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_name_param) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "S0, S1, SQ", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_s0_s1_sq_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"12 ?? ?? ?? ?? ??\"}\n{\"replaced\":\"12 S1 ?? ?? ?? ??\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_s0_s1_sq_param_end), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"12 ?? ?? ?? ?? ??\"}\n{\"replaced\":\"12 S0 ?? ?? ?? ??\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "-# , +#", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_increment_decrement_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"12 ?? ?? ?? ?? ??\"}\n{\"replaced\":\"12 -1 ?? ?? ?? +3\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_increment_decrement_param_end), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"12 ?? ?? ?? ?? ??\"}\n{\"replaced\":\"12 -30 ?? +6 ?? ??\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"replace_from_file\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_replace_from_file_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"replace_from_file\":\"array.bin\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_replace_from_file_param_end) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"insert\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_insert_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "{\"original\":\"63 68 65 6C 70 61\"}\n{\"insert\":\"63 68 65 6c 70 61 61\"}", "#FFFFFFFF", "");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_insert_param_end) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"method name\",\"class name\",\"parameter types\",\"return type\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_method_name_patch_param), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[CLASSES]\n//" + C2604.m7144(R.string.help_custom_method_name_patch_example1) + "\n{\"method name\":\"loadAD\"}\n{\"return type\":\"V\"}\n{\"replaced\":\"0E 00\"}\n\n//" + C2604.m7144(R.string.help_custom_method_name_patch_example2) + "\n{\"class name\":\"Lcom/appsflyer/AFb1bSDK;\"}\n{\"method name\":\"loadAD\"}\n{\"return type\":\"Z\"}\n{\"replaced\":\"12 00 0F 00\"}\n\n//" + C2604.m7144(R.string.help_custom_method_name_patch_example3) + "\n{\"class name\":\"Lcom/appsflyer/AFb1bSDK;\"}\n{\"method name\":\"AFInAppEventType\"}\n{\"parameter types\":\"ILjava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;\"}\n{\"return type\":\"Lcom/appsflyer/AFc1tSDK;\"}\n{\"original\":\"22 00 ?? ?? 70 10 ?? ?? 00 00\"}\n{\"replaced\":\"00 00 00 00 ?? ?? ?? ?? ?? ??\"}\n\n[END]\nCongratulations!", "#FFFFFFFF", "");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(C2604.m7144(R.string.help_custom_replace_from_file_param_end));
            sb6.append("\n");
            m8328(linearLayout3, sb6.toString(), "#FFFFFFFF", "");
            m8328(linearLayout3, "[LIB]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_lib_tags) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[LIB-ARMEABI],[LIB-ARMEABI-V7A],[LIB-ARM64-V8A],[LIB-MIPS],[LIB-X86] or [LIB-X86_64]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_libs_tags) + "\n", "#FFFFFFFF", "");
            m8326(linearLayout3, C2604.m7054("[ODEX]", "#00FF00", "bold"), C2604.m7054(" (" + C2604.m7144(R.string.help_custom_deprecated_tag) + ")", "#FF0000", ""));
            StringBuilder sb7 = new StringBuilder();
            sb7.append(C2604.m7144(R.string.help_custom_odex_tags));
            sb7.append("\n");
            m8328(linearLayout3, sb7.toString(), "#FFFFFFFF", "");
            m8326(linearLayout3, C2604.m7054("[ODEX-PATCH]", "#00FF00", "bold"), C2604.m7054(" (" + C2604.m7144(R.string.help_custom_deprecated_tag) + ")", "#FF0000", ""));
            m8332(linearLayout3, C2604.m7144(R.string.help_custom_odex_patch_tag), new int[]{R.string.contextmultipatch}, "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[ODEX-PATCH]\n{\"original\":\"63 ?? ?? ?? 38 00 04 00 12 10 0F 00\"}\n{\"replaced\":\"12 00 6A ?? ?? ?? 00 00 12 00 0F 00\"}\n[END]\nCongratulations! ODEX modified!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8326(linearLayout3, C2604.m7054("[CLASSES] without [PACKAGE]", "#00FF00", "bold"), C2604.m7054(" (" + C2604.m7144(R.string.help_custom_deprecated_tag) + ")", "#FF0000", ""));
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_classes_bez_package_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[CLASSES]\n{\"original\":\"63 ?? ?? ?? 38 00 04 00 12 10 0F 00\"}\n{\"replaced\":\"12 00 6A ?? ?? ?? 00 00 12 00 0F 00\"}\n[ADD-BOOT]\n[END]\nCongratulations!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[COMPONENT]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_component_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[COMPONENT]\n{\"disable\":\"com.superApp.adsActivity\"}\n{\"enable\":\"com.superApp.fullVersion.Provider\"}\n{\"disable\":\"com.android.vending.CHECK_LICENSE\"}\n[END]\nCongratulations!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[SQLITE]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_sqlite_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nTrial Reset\n[SQLITE]\n{\"database\":\"/data/data/com.package.megaapp/databases/settings.db\"}\n{\"execute\":\"DELETE FROM table_settings WHERE name = 'SETTING__LIC'\"}\n{\"execute\":\"UPDATE table_settings SET UsedDays=0 WHERE name='Trial_set'\"}\n[END]\nCongratulations! Your Trial Period has been reset!", "#FFFFFFFF", "");
            m8328(linearLayout3, "\"database\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_database_param), "#FFFFFFFF", "");
            m8328(linearLayout3, "\"execute\"", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_execute_param) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[SET_PERMISSIONS]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_permission_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nTrial Reset\n[SET_PERMISSIONS]\n{\"file_name\":\"/files/stats\"}\n{\"permissions\":\"777\"}\n\n[OTHER FILES]\n{\"name\":\"/files/stats\"}\n\n{\"original\":\"4D 4D 46 31\"}\n{\"replaced\":\"00 4D 46 30\"}\n\n[SET_PERMISSIONS]\n{\"file_name\":\"/files/stats\"}\n{\"permissions\":\"444\"}\n\n[END]\nCongratulations! Your Trial Period has been reset!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[COPY_FILE]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_copy_file_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nCopy file with money\n[COPY_FILE]\n{\"file_name\":\"money_for_game.bin\"}\n{\"to\":\"/data/data/game_package/files/settings.xml\"}\n\n[END]\nCongratulations! Your File is copied and money is modified now!\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[SHARED-PREFERENCES]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_shared_preferences_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nSet more money\n[SHARED-PREFERENCES]\n\n{\"file_name\":\"hillclimbprefs.xml\"}\n{\"insert\":\"int\"}\n{\"pref_name\":\"coins\"}\n{\"value\":\"550000\"}\n\n{\"insert\":\"string\"}\n{\"pref_name\":\"license_status\"}\n{\"value\":\"licensed\"}\n\n{\"insert\":\"long\"}\n{\"pref_name\":\"time_for_license_verify\"}\n{\"value\":\"365000\"}\n\n{\"delete\":\"boolean\"}\n{\"pref_name\":\"unlicensed\"}\n\n{\"file_name\":\"hillclimbprefs_config.xml\"}\n{\"insert\":\"float\"}\n{\"pref_name\":\"result_table\"}\n{\"value\":\"123.4\"}\n\n[END]\nCongratulations! Your File is copied and money is modified now!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[PATCH ALL FILES]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_all_files_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nMod for files of app\n\n[PATCH ALL FILES]\n\n{\"dir\":\"/data/data/com.jakyl.aftermathxhd/files\"}\n{\"template\":\"*.txt\"}\n{\"original\":\"63 68 65 6C 70 75 73\"}\n{\"replaced\":\"63 68 65 6C 70 75 73\"}\n\n{\"dir\":\"/data/data/com.jakyl.aftermathxhd/files\"}\n{\"template\":\"*data*.bin\"}\n{\"original\":\"63 68 65 6C 70 75 73\"}\n{\"replaced\":\"63 68 65 6C 70 75 73\"}\n\n{\"dir\":\"/data/data/com.jakyl.aftermathxhd/files\"}\n{\"template\":\"settings*\"}\n{\"original\":\"63 68 65 6C 70 75 73\"}\n{\"replaced\":\"63 68 65 6C 70 75 73\"}\n\n[END]\nCongratulations!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[BLOCK HOSTS]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_block_hosts_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\nMod for files of app\n\n[BLOCK HOSTS]\n\n{\"host\":\"ya.ru\"}\n{\"host\":\"google.com\"}\n{\"host\":\"adobe.com\"}\n\n[END]\nCongratulations!", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[ADD_FILE_IN_APK]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_add_file_in_apk_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[ADD_FILE_IN_APK]\n\n{\"file_name\":\"file_for_add.bin\"}\n{\"to\":\"asset/start_money.xml\"}\n\n{\"file_name\":\"file_for_add_2.bin\"}\n{\"to\":\"armeabi-v7a/game.lib\"}\n\n[END]", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[RENAME_FILE_IN_APK]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_rename_file_in_apk_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[RENAME_FILE_IN_APK]\n\n{\"file_name\":\"lib/armeabi-v7a/libcr3engine-3-2-X.so\"}\n{\"new_file_name\":\"lib/armeabi-v7a/temp.so\"}\n\n{\"file_name\":\"res/raw/doc.css\"}\n{\"new_file_name\":\"res/raw/pro.css\"}\n\n[END]\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[DELETE_FILE_IN_APK]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_delete_file_in_apk_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[DELETE_FILE_IN_APK]\n\n{\"file_name\":\"res/raw/video_ads.css\"}\n\n{\"file_name\":\"res/raw/ads.css\"}\n\n[END]", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[DELETE_FOLDER_IN_APK]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_delete_folder_in_apk_tag), "#FFFFFFFF", "");
            m8316(linearLayout3, "[BEGIN]\n[DELETE_FOLDER_IN_APK]\n\n{\"name\":\"lib/armeabi-v7a\"}\n\n{\"name\":\"lib/x86\"}\n\n[END]", "#FFFFFFFF", "");
            m8328(linearLayout3, "", "#FFFFFFFF", "");
            m8328(linearLayout3, "[use_signature_verification_killer]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7147(R.string.help_custom_use_option_rebuild_tag, C2604.m7144(R.string.context_signature_verification_kill_option)) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[use_dex_and_signature_verification_killer]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7147(R.string.help_custom_use_option_rebuild_tag, C2604.m7144(R.string.context_dex_verification_kill_option)) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[use_fake_modified_apk_archive]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7147(R.string.help_custom_use_option_rebuild_tag, C2604.m7144(R.string.context_use_zip_crc_image)) + "\n", "#FFFFFFFF", "");
            m8328(linearLayout3, "[integrate_inapp_lvl_emulation]", "#00FF00", "bold");
            m8328(linearLayout3, C2604.m7144(R.string.help_custom_integrate_inapp_lvl_emulation_tag) + "\n", "#FFFFFFFF", "");
            scrollView2.setLayoutParams(layoutParams);
            scrollView2.addView(linearLayout3);
            button.setOnClickListener(new ViewOnClickListenerC3691(viewInflate, scrollView));
            button2.setOnClickListener(new ViewOnClickListenerC3692(viewInflate, scrollView2));
            C2604.m7268(dialogM8006);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static void m8316(LinearLayout linearLayout, String str, String str2, String str3) {
        LinearLayout linearLayout2 = new LinearLayout(C3069.f9244);
        linearLayout2.setBackgroundColor(-13421773);
        linearLayout2.setGravity(1);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, 1.0f);
        layoutParams.leftMargin = (int) C2604.m7214(5.0f);
        layoutParams.rightMargin = (int) C2604.m7214(5.0f);
        layoutParams.topMargin = (int) C2604.m7214(5.0f);
        linearLayout2.setLayoutParams(layoutParams);
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(str, str2, str3));
        textView.setPadding((int) C2604.m7214(5.0f), 0, 0, (int) C2604.m7214(5.0f));
        linearLayout2.addView(textView, layoutParams);
        linearLayout.addView(linearLayout2);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public static void m8317() {
        C3069.m8116(new RunnableC3706(new ArrayList[]{new ArrayList()}));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m8318(LinearLayout linearLayout, int i, int i2, int i3, String str) {
        LinearLayout linearLayout2 = new LinearLayout(C3069.f9244);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(C3069.f9244);
        imageView.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C2604.m7214(24.0f), (int) C2604.m7214(24.0f), 0.0f);
        layoutParams.leftMargin = (int) C2604.m7214(5.0f);
        layoutParams.topMargin = (int) C2604.m7214(4.0f);
        layoutParams.gravity = 51;
        imageView.setImageResource(i);
        linearLayout2.addView(imageView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2, 0.0f);
        layoutParams2.leftMargin = (int) C2604.m7214(10.0f);
        layoutParams2.topMargin = (int) C2604.m7214(0.0f);
        layoutParams2.gravity = 51;
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(C2604.m7144(i3), "#FFFFFF", str));
        linearLayout2.addView(textView, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2, 0.0f);
        layoutParams3.topMargin = (int) C2604.m7214(5.0f);
        layoutParams3.bottomMargin = (int) C2604.m7214(5.0f);
        layoutParams3.gravity = 51;
        linearLayout.addView(linearLayout2, layoutParams3);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public static void m8319(String str, String str2, int i, boolean z, boolean z2) {
        if (C3069.f9309.booleanValue()) {
            return;
        }
        C3857 c3857 = C3069.f9262;
        if (c3857 == null || !c3857.m8401()) {
            C3069.m8114(new RunnableC3762(z2, str2, z, i, str));
            return;
        }
        C3069.f9262.m8406(str2);
        C3069.f9262.m8403(z);
        C3069.f9262.m8405(i);
        C3069.f9262.m8409(str);
        C3069.f9262.m8404(false, C3069.f9230.mo1909());
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static void m8320(LinearLayout linearLayout, int i, int i2, String str) {
        LinearLayout linearLayout2 = new LinearLayout(C3069.f9244);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(C3069.f9244);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C2604.m7214(24.0f), (int) C2604.m7214(24.0f), 0.0f);
        layoutParams.leftMargin = (int) C2604.m7214(5.0f);
        layoutParams.topMargin = (int) C2604.m7214(4.0f);
        layoutParams.gravity = 51;
        imageView.setImageResource(i);
        linearLayout2.addView(imageView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2, 0.0f);
        layoutParams2.leftMargin = (int) C2604.m7214(10.0f);
        layoutParams2.topMargin = (int) C2604.m7214(0.0f);
        layoutParams2.gravity = 51;
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(C2604.m7144(i2), "#FFFFFF", str));
        linearLayout2.addView(textView, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2, 0.0f);
        layoutParams3.topMargin = (int) C2604.m7214(5.0f);
        layoutParams3.bottomMargin = (int) C2604.m7214(5.0f);
        layoutParams3.gravity = 51;
        linearLayout.addView(linearLayout2, layoutParams3);
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public static void m8321(ArrayList<C3841> arrayList, boolean z) {
        C3069.m8114(new RunnableC3752(arrayList, z));
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static void m8322(LinearLayout linearLayout, int i, String str, String str2) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(C2604.m7144(i), str, str2));
        linearLayout.addView(textView);
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public static void m8323(String str, ArrayList<C3841> arrayList, boolean z) {
        C3069.m8114(new RunnableC3759(arrayList, z, str));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static void m8324(LinearLayout linearLayout, int i, int[] iArr, int i2, String str) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setTextColor(i2);
        textView.setTypeface(null, 0);
        if (str.equals("bold")) {
            textView.setTypeface(null, 1);
        }
        if (str.equals("italic")) {
            textView.setTypeface(null, 2);
        }
        textView.setText(C2604.m7146(i, iArr));
        linearLayout.addView(textView);
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    public static void m8325(String str) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        c3006.m8021(C2604.m7144(R.string.purchases_sorter_title));
        C2732 c2732 = new C2732(C3069.m8089(), str, false);
        C2731 c2731 = new C2731(C3069.m8089(), str);
        ArrayList<C2733> arrayListM7431 = c2731.m7431();
        if (!c2732.m7440()) {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                C2604.m7280(c3069.mo1909(), C2604.m7144(R.string.information), C2604.m7144(R.string.purchases_sorter_message_not_need_sorter));
                return;
            }
            return;
        }
        ArrayList<C2734> arrayListM7438 = c2732.m7438();
        arrayListM7438.add(0, new C2734(C2604.m7144(R.string.empty), "", 0L, false, false));
        for (C2734 c2734 : arrayListM7438) {
            Iterator<C2733> it = arrayListM7431.iterator();
            while (true) {
                if (it.hasNext()) {
                    C2733 next = it.next();
                    if (c2734.f7647.equals(next.f7642) && next.f7645 != 3) {
                        c2734.f7653 = true;
                        break;
                    }
                }
            }
        }
        C3800 c3800 = new C3800(C3069.f9230.mo1909(), R.layout.contextmenu, arrayListM7438, str, arrayListM7431, c2731, c2732);
        c3800.setNotifyOnChange(true);
        c3006.m8024(true);
        c3006.m8023(c3800, new C3806());
        c3006.m8040(C2604.m7144(R.string.purchases_sorter_reset_button), new DialogInterfaceOnClickListenerC3777(c2732, c3006));
        c3006.m8042(C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3808(str));
        c3006.m8009(C2604.m7144(R.string.close), new DialogInterfaceOnClickListenerC3654(c2732, c2731));
        c3006.m8032(new DialogInterfaceOnCancelListenerC3655(c2732, c2731));
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static void m8326(LinearLayout linearLayout, SpannableString spannableString, SpannableString spannableString2) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(spannableString);
        textView.append(spannableString2);
        linearLayout.addView(textView);
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    public static void m8327() {
        C2604.m7276(C2604.m7144(R.string.information), C2604.m7144(R.string.message_reset_dialog_settings), new DialogInterfaceOnClickListenerC3694(), null, null);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static void m8328(LinearLayout linearLayout, String str, String str2, String str3) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(str, str2, str3));
        linearLayout.addView(textView);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public static void m8329(int i, boolean z, File file, C2692 c2692) {
        String[] strArr;
        int i2;
        int i3;
        String[] strArr2;
        int i4;
        ArrayList arrayList = new ArrayList();
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        boolean[] zArr3 = {false};
        boolean[] zArr4 = {false};
        if (c2692 != null) {
            if (c2692.f7284) {
                zArr[0] = true;
                c2692.f7282 = false;
            }
            if (c2692.f7282) {
                zArr2[0] = true;
            }
            if (c2692.f7294) {
                zArr3[0] = true;
            }
            if (c2692.f7298) {
                zArr4[0] = true;
            }
        }
        C3069.m8102("" + file);
        if (file == null) {
            PackageManager packageManagerM8092 = C3069.m8092();
            try {
                String[] strArr3 = packageManagerM8092.getPackageInfo(C3069.f9238.f10070, 12800).requestedPermissions;
                if (strArr3 != null) {
                    int length = strArr3.length;
                    int i5 = 0;
                    while (i5 < length) {
                        String str = strArr3[i5];
                        if (str.startsWith("disabled_")) {
                            strArr2 = strArr3;
                            arrayList.add(new C3590("chelpa_per_" + str.replace("disabled_", ""), false));
                            i4 = 1;
                        } else {
                            strArr2 = strArr3;
                            i4 = 1;
                            arrayList.add(new C3590(str, true));
                        }
                        i5 += i4;
                        strArr3 = strArr2;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            } catch (NullPointerException e2) {
                e2.printStackTrace();
            }
            try {
                PackageInfo packageInfo = packageManagerM8092.getPackageInfo(C3069.f9238.f10070, 8705);
                int i6 = 0;
                while (true) {
                    ActivityInfo[] activityInfoArr = packageInfo.activities;
                    if (i6 >= activityInfoArr.length) {
                        break;
                    }
                    if (!activityInfoArr[i6].name.startsWith("disabled_")) {
                        arrayList.add(new C3590("chelpus_" + packageInfo.activities[i6].name, true));
                    }
                    if (packageInfo.activities[i6].name.startsWith("disabled_")) {
                        arrayList.add(new C3590("chelpus_" + packageInfo.activities[i6].name, false));
                    }
                    i6++;
                }
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
            } catch (NullPointerException e4) {
                e4.printStackTrace();
            }
        } else {
            File fileM7047 = C2604.m7168(file.getName()) ? C2604.m7047(file) : file;
            PackageManager packageManagerM80922 = C3069.m8092();
            PackageInfo packageArchiveInfo = packageManagerM80922.getPackageArchiveInfo(fileM7047.getAbsolutePath(), 4608);
            if (packageArchiveInfo != null) {
                ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
                applicationInfo.sourceDir = fileM7047.getAbsolutePath();
                applicationInfo.publicSourceDir = fileM7047.getAbsolutePath();
            }
            arrayList.clear();
            try {
                String[] strArr4 = packageArchiveInfo.requestedPermissions;
                C3069.m8102(strArr4);
                if (strArr4 != null) {
                    int length2 = strArr4.length;
                    int i7 = 0;
                    while (i7 < length2) {
                        String str2 = strArr4[i7];
                        C3069.m8102(str2);
                        if (str2.startsWith("disabled_")) {
                            strArr = strArr4;
                            i2 = length2;
                            arrayList.add(new C3590("chelpa_per_" + str2.replace("disabled_", ""), false));
                            i3 = 1;
                        } else {
                            strArr = strArr4;
                            i2 = length2;
                            i3 = 1;
                            arrayList.add(new C3590(str2, true));
                        }
                        i7 += i3;
                        strArr4 = strArr;
                        length2 = i2;
                    }
                }
            } catch (NullPointerException unused) {
            }
            PackageInfo packageArchiveInfo2 = packageManagerM80922.getPackageArchiveInfo(fileM7047.getAbsolutePath(), 513);
            int i8 = 0;
            while (true) {
                try {
                    ActivityInfo[] activityInfoArr2 = packageArchiveInfo2.activities;
                    if (i8 >= activityInfoArr2.length) {
                        break;
                    }
                    if (!activityInfoArr2[i8].name.startsWith("disabled_")) {
                        arrayList.add(new C3590("chelpus_" + packageArchiveInfo2.activities[i8].name, true));
                    }
                    if (packageArchiveInfo2.activities[i8].name.startsWith("disabled_")) {
                        arrayList.add(new C3590("chelpus_" + packageArchiveInfo2.activities[i8].name, false));
                    }
                    i8++;
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        if (arrayList.size() <= 0) {
            arrayList.add(new C3590(C2604.m7144(R.string.permission_not_found), false));
        }
        C3025<C3590> c3025 = C3069.f9250;
        if (c3025 != null) {
            c3025.notifyDataSetChanged();
        }
        C3069.f9250 = new C3809(C3069.f9230.mo1909(), R.layout.contextmenu, arrayList);
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        C3025<C3590> c30252 = C3069.f9250;
        if (c30252 != null) {
            c30252.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8025(C3069.f9250, new C3811());
            c3006.m8009(C2604.m7144(R.string.create_perm_ok), new DialogInterfaceOnClickListenerC3780(c2692, i, zArr, zArr2, zArr4, zArr3, z));
            if (z || file != null) {
                c3006.m8027(C2604.m7144(R.string.context_signature_verification_kill_option), new C3782(c3006, zArr2, zArr), zArr2[0]);
                c3006.m8028(C2604.m7144(R.string.context_dex_verification_kill_option), new C3653(c3006, zArr2, zArr), zArr[0]);
                c3006.m8030(C2604.m7144(R.string.context_use_zip_crc_image), new C3745(zArr4), zArr4[0]);
                c3006.m8031(C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), new C3719(c3006, zArr2, zArr3), zArr3[0]);
            }
            c3006.m8006().show();
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m8330(LinearLayout linearLayout, String str, int[] iArr, int i, String str2) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setTextColor(i);
        textView.setTypeface(null, 0);
        if (str2.equals("bold")) {
            textView.setTypeface(null, 1);
        }
        if (str2.equals("italic")) {
            textView.setTypeface(null, 2);
        }
        textView.setText(C2604.m7148(str, iArr, true));
        linearLayout.addView(textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8331(boolean r18, java.io.File r19) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3651.m8331(boolean, java.io.File):void");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static void m8332(LinearLayout linearLayout, String str, int[] iArr, String str2, String str3) {
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setTextColor(Color.parseColor(str2));
        textView.setTypeface(null, 0);
        if (str3.equals("bold")) {
            textView.setTypeface(null, 1);
        }
        if (str3.equals("italic")) {
            textView.setTypeface(null, 2);
        }
        textView.setText(C2604.m7148(str, iArr, true));
        linearLayout.addView(textView);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    public static void m8333(boolean z, File file, C2692 c2692) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.contextblockfileads, R.string.contextblockfileads_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.contextpattads3, R.string.contextpattads3_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.contextpattads6, R.string.contextpattads6_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.contextpattads4, R.string.contextpattads4_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.context_dependencies, R.string.contextpattdependencies_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextfulloffline, R.string.contextfulloffline_descr, "#ff00ff00", false));
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl4, R.string.contextpattlvl4_descr, "#ffffff00", false));
        }
        if (file == null) {
            arrayList.add(new C3841(R.string.contextpattlvl5, R.string.contextpattlvl5_descr, "#ffffff00", false));
        }
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl6, R.string.contextpattlvl6_descr, "#ffff0000", false));
        }
        if (z) {
            if (c2692 != null) {
                if (c2692.f7284) {
                    c2692.f7282 = false;
                }
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", c2692.f7282));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", c2692.f7284));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", c2692.f7298));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", c2692.f7294));
            } else {
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", false));
            }
        }
        ArrayAdapter arrayAdapterM8340 = m8340(arrayList);
        if (arrayAdapterM8340 != null) {
            arrayAdapterM8340.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8023(arrayAdapterM8340, new C3678(arrayAdapterM8340));
            c3006.m8009(!z ? c2692 == null ? C2604.m7144(R.string.patch_ok) : C2604.m7144(R.string.multipatch_next_step) : c2692 == null ? C2604.m7144(R.string.create_perm_ok) : C2604.m7144(R.string.multipatch_next_step), new DialogInterfaceOnClickListenerC3693(c2692, arrayAdapterM8340, z, file));
        }
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m8334(LinearLayout linearLayout, int i, String str) {
        View linearLayout2 = new LinearLayout(C3069.f9244);
        linearLayout2.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) C2604.m7214(1.0f), 0.0f);
        layoutParams.topMargin = (int) C2604.m7214(14.0f);
        layoutParams.bottomMargin = (int) C2604.m7214(2.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        TextView textView = new TextView(C3069.f9244);
        textView.setTextAppearance(C3069.f9244, C3069.m8094());
        textView.setText(C2604.m7054(C2604.m7144(i), "#FFFFFF", str));
        linearLayout.addView(textView);
        View linearLayout3 = new LinearLayout(C3069.f9244);
        linearLayout3.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) C2604.m7214(1.0f), 0.0f);
        layoutParams2.topMargin = (int) C2604.m7214(4.0f);
        layoutParams2.bottomMargin = (int) C2604.m7214(14.0f);
        linearLayout.addView(linearLayout3, layoutParams2);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public static void m8335(boolean z, File file, C2692 c2692) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.contextpattlvl_dex, R.string.contextpattlvl_dex_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.contextpattlvl1, R.string.contextpattlvl1_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpattlvl2, R.string.contextpattlvl2_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpattlvl3, R.string.contextpattlvl3_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpattamazon, R.string.contextpattamazon_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpattsamsung, R.string.contextpattsamsung_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.context_dependencies, R.string.contextpattdependencies_descr, "#ff00ff00", false));
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl4, R.string.contextpattlvl4_descr, "#ffffff00", false));
        }
        if (file == null) {
            arrayList.add(new C3841(R.string.contextpattlvl5, R.string.contextpattlvl5_descr, "#ffffff00", false));
        }
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl6, R.string.contextpattlvl6_descr, "#ffff0000", false));
        }
        if (z) {
            if (c2692 != null) {
                if (c2692.f7284) {
                    c2692.f7282 = false;
                }
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", c2692.f7282));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", c2692.f7284));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", c2692.f7298));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", c2692.f7294));
            } else {
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", false));
            }
        }
        ArrayAdapter arrayAdapterM8340 = m8340(arrayList);
        if (arrayAdapterM8340 != null) {
            arrayAdapterM8340.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8023(arrayAdapterM8340, new C3763(arrayAdapterM8340));
            c3006.m8009(!z ? c2692 == null ? C2604.m7144(R.string.patch_ok) : C2604.m7144(R.string.multipatch_next_step) : c2692 == null ? C2604.m7144(R.string.create_perm_ok) : C2604.m7144(R.string.multipatch_next_step), new DialogInterfaceOnClickListenerC3787(c2692, arrayAdapterM8340, z, file));
        }
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m8336(File[] fileArr, Runnable runnable, String str) {
        f10207 = true;
        LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.file_browser, null);
        ((Button) linearLayout.findViewById(R.id.settings)).setVisibility(8);
        Dialog dialogM8006 = new C3006(C3069.f9230.mo1909(), true).m8019(linearLayout).m8015(C2604.m7144(R.string.exit), new DialogInterfaceOnClickListenerC3702()).m8006();
        dialogM8006.setCancelable(false);
        dialogM8006.setOnKeyListener(new DialogInterfaceOnKeyListenerC3703(str));
        dialogM8006.show();
        ListView listView = (ListView) linearLayout.findViewById(R.id.list);
        f10209 = (TextView) dialogM8006.findViewById(R.id.path);
        String parent = new File(C3069.f9277).getParent();
        while (new File(new File(parent).getParent()).getParent() != null) {
            try {
                parent = new File(parent).getParent();
                System.out.println("Parent directory:" + parent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        f10208 = parent;
        listView.setOnItemClickListener(new C3704(str, fileArr, runnable, dialogM8006));
        f10210 = (ListView) linearLayout.findViewById(R.id.list);
        try {
            try {
                PrintStream printStream = System.out;
                printStream.println(f10208);
                printStream.println("");
                m8342(f10208, (ListView) linearLayout.findViewById(R.id.list), f10207, false, str);
            } catch (Exception unused) {
                String parent2 = new File(C3069.f9236).getParent();
                f10208 = parent2;
                m8342(parent2, (ListView) linearLayout.findViewById(R.id.list), f10207, false, str);
            }
        } catch (Exception unused2) {
            String str2 = C3069.f9236;
            f10208 = str2;
            m8342(str2, (ListView) linearLayout.findViewById(R.id.list), f10207, false, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0438 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x049f  */
    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8337(java.io.File r20, boolean r21, java.io.File r22, boolean r23, p038.C2692 r24) {
        /*
            Method dump skipped, instruction units count: 1253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3651.m8337(java.io.File, boolean, java.io.File, boolean, ʼˏ.ʼ):void");
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static void m8338(File[] fileArr, Runnable runnable, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        f10207 = true;
        LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.file_browser, null);
        ((Button) linearLayout.findViewById(R.id.settings)).setVisibility(8);
        C3006 c3006M8009 = new C3006(C3069.f9230.mo1909(), true).m8019(linearLayout).m8015(C2604.m7144(R.string.binder_browser_create_dir), null).m8009(C2604.m7144(R.string.binder_browser_select), new DialogInterfaceOnClickListenerC3696(fileArr, runnable));
        if (onCheckedChangeListener != null) {
            c3006M8009.m8027(C2604.m7144(R.string.change_folder_checkbox), onCheckedChangeListener, true);
        }
        Dialog dialogM8006 = c3006M8009.m8006();
        dialogM8006.setCancelable(false);
        dialogM8006.setOnKeyListener(new DialogInterfaceOnKeyListenerC3697(dialogM8006));
        dialogM8006.show();
        ListView listView = (ListView) linearLayout.findViewById(R.id.list);
        Button button = (Button) dialogM8006.findViewById(R.id.button_settings);
        button.setOnClickListener(new ViewOnClickListenerC3698(button, listView, linearLayout));
        f10209 = (TextView) dialogM8006.findViewById(R.id.path);
        String parent = new File(C3069.f9277).getParent();
        while (new File(new File(parent).getParent()).getParent() != null) {
            try {
                parent = new File(parent).getParent();
                System.out.println("Parent directory:" + parent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        f10208 = parent;
        listView.setOnItemClickListener(new C3701(button));
        f10210 = (ListView) linearLayout.findViewById(R.id.list);
        try {
            try {
                PrintStream printStream = System.out;
                printStream.println(f10208);
                printStream.println("");
                m8342(f10208, (ListView) linearLayout.findViewById(R.id.list), f10207, true, "");
                button.setText(C2604.m7144(R.string.enter_manual_path));
            } catch (Exception unused) {
                String str = C3069.f9236;
                f10208 = str;
                m8342(str, (ListView) linearLayout.findViewById(R.id.list), f10207, true, "");
            }
        } catch (Exception unused2) {
            String parent2 = new File(C3069.f9236).getParent();
            f10208 = parent2;
            m8342(parent2, (ListView) linearLayout.findViewById(R.id.list), f10207, true, "");
        }
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    public static void m8339(boolean z, File file) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.contextpatt1, R.string.contextpatt1_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.contextpatt2, R.string.contextpatt2_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpatt3, R.string.contextpatt3_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpatt4, R.string.contextpatt4_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpatt5, R.string.contextpatt5_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.contextpatt6, R.string.contextpatt6_descr, "#ff00ff00", false));
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl4, R.string.contextpattlvl4_descr, "#ffffff00", false));
        }
        if (file == null) {
            arrayList.add(new C3841(R.string.contextpattlvl5, R.string.contextpattlvl5_descr, "#ffffff00", false));
        }
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl6, R.string.contextpattlvl6_descr, "#ffff0000", false));
        }
        if (z) {
            arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", false));
        }
        if (z) {
            arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", false));
        }
        if (z) {
            arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", false));
        }
        if (z) {
            arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", false));
        }
        ArrayAdapter arrayAdapterM8340 = m8340(arrayList);
        if (arrayAdapterM8340 != null) {
            arrayAdapterM8340.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8023(arrayAdapterM8340, new C3750(arrayAdapterM8340));
            c3006.m8009(!z ? C2604.m7144(R.string.patch_ok) : C2604.m7144(R.string.create_perm_ok), new DialogInterfaceOnClickListenerC3786(arrayAdapterM8340, z, file));
        }
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static ArrayAdapter m8340(ArrayList<C3841> arrayList) {
        return new C3755(C3069.f9230.mo1909(), R.layout.contextmenu, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8341(p085.C3591 r30, boolean r31, java.io.File r32) {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3651.m8341(ʾˈ.ᵎ, boolean, java.io.File):void");
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static void m8342(String str, ListView listView, boolean z, boolean z2, String str2) {
        boolean z3;
        C3069.m8102("dir get");
        f10211 = str;
        f10209.setText("Location: " + str);
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            C3069.m8102("null files for start dir list");
        }
        C3069.m8102("root " + f10208);
        C3069.m8102("current dir:'" + f10211 + "'");
        if ((str.equals("") || str.equals(InternalZipConstants.ZIP_FILE_SEPARATOR) || str.equals(f10208) || str.equals("/storage/emulated")) && z) {
            C3069.m8102("root " + f10208);
            if (!f10208.equals(C3069.f9236) && z) {
                new ArrayList().clear();
                ArrayList<File> arrayListM7138 = C2604.m7138();
                if (arrayListM7138 != null && arrayListM7138.size() > 0) {
                    for (File file2 : arrayListM7138) {
                        arrayList.add(new C2721(file2.getAbsolutePath()));
                        C3069.m8102("From var " + file2.getAbsolutePath());
                    }
                }
                File[] fileArrListFiles2 = new File(f10208).listFiles();
                if (fileArrListFiles2 != null) {
                    for (File file3 : fileArrListFiles2) {
                        C3069.m8102(file3.getAbsolutePath());
                        if (file3.canRead()) {
                            if (arrayListM7138 == null || arrayListM7138.size() <= 0) {
                                z3 = false;
                            } else {
                                Iterator<File> it = arrayListM7138.iterator();
                                z3 = false;
                                while (it.hasNext()) {
                                    if (it.next().getAbsolutePath().equals(file3.getAbsolutePath())) {
                                        z3 = true;
                                    }
                                }
                            }
                            if (!z3) {
                                if (!z2) {
                                    arrayList.add(new C2721(file3.getAbsolutePath()));
                                } else if (file3.isDirectory()) {
                                    arrayList.add(new C2721(file3.getAbsolutePath()));
                                }
                            }
                        }
                    }
                }
                arrayList.add(new C2721(C3069.f9236));
                if (C3069.f9334.booleanValue()) {
                    arrayList.add(new C2721(C3069.f9335));
                }
            }
        } else {
            if (file.getParent() != null) {
                arrayList.add(new C2721("../", file.getParent()));
            }
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file4 : fileArrListFiles) {
                    Iterator it2 = arrayList.iterator();
                    boolean z4 = false;
                    while (it2.hasNext()) {
                        if (((C2721) it2.next()).f7512.equals(file4.getAbsolutePath())) {
                            z4 = true;
                        }
                    }
                    if (file4.canRead() && !z4 && (file4.isDirectory() || (!z2 && (((file4.toString().toLowerCase().endsWith(".apk") || C2604.m7168(file4.toString()) || file4.toString().toLowerCase().endsWith(".odex") || file4.toString().toLowerCase().endsWith(".jar") || file4.toString().toLowerCase().endsWith(".oat") || file4.toString().toLowerCase().endsWith(".lpzip")) && str2.equals("") && C3069.f9354) || ((!C3069.f9354 && file4.isFile()) || (!str2.equals("") && file4.getName().toLowerCase().endsWith(str2))))))) {
                        arrayList.add(new C2721(file4.toString()));
                    }
                }
            }
        }
        C3688 c3688 = new C3688(C3069.f9230.mo1909(), R.layout.file_browser_row, arrayList);
        if (C3069.f9355 == 0 || z2) {
            c3688.sort(new C3069.C3481());
        }
        if (C3069.f9355 == 1 && !z2) {
            c3688.sort(new C3069.C3485());
        }
        listView.setAdapter((ListAdapter) c3688);
        c3688.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public static void m8343() {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC3771());
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static ArrayAdapter m8344(ArrayList<C3841> arrayList, boolean z) {
        return new C3764(C3069.f9230.mo1909(), R.layout.icon_context_menu, arrayList, z);
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public static void m8345(String str) {
        if (C3069.f9309.booleanValue()) {
            return;
        }
        try {
            C3857 c3857 = C3069.f9262;
            if (c3857 == null || !c3857.m8401()) {
                return;
            }
            C3069.f9262.m8406(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public static C3841 m8346(int i, ArrayAdapter<C3841> arrayAdapter) {
        for (int i2 = 0; i2 < arrayAdapter.getCount(); i2++) {
            if (arrayAdapter.getItem(i2).f10523 == i) {
                return arrayAdapter.getItem(i2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public static void m8347(File file) {
        C3069.f9267 = file.getAbsolutePath();
        C3069.m8116(new RunnableC3689(file.getName(), file, new ArrayList()));
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static void m8348() {
        ListView listView = f10210;
        if (listView != null) {
            m8342(f10211, listView, f10207, false, "");
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public static void m8349(boolean z, File file) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        c3006.m8021(C2604.m7144(R.string.title_files_observer));
        c3006.m8038(C2604.m7144(R.string.file_observer_describe));
        c3006.m8009(C2604.m7144(R.string.button_start), new DialogInterfaceOnClickListenerC3742());
        c3006.m8040(C2604.m7144(R.string.cancel), null);
        c3006.m8006().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static void m8350() {
        C3069.m8114(new RunnableC3679());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b4  */
    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8351(boolean r24, java.io.File r25) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3651.m8351(boolean, java.io.File):void");
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static void m8352() {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC3773());
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public static void m8353(boolean z, File file) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        ArrayList arrayList = new ArrayList();
        String str = "try_get_pkg_name";
        if (file != null) {
            try {
                if (file.exists() && file.canRead()) {
                    str = C2604.m7039(file.getAbsolutePath(), 1).packageName;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            str = C3069.f9238.f10070;
        }
        if (C2604.m7175(str)) {
            arrayList.add(new C3841(R.string.contextcustompatch, 0, "#ffff99", false, R.drawable.context_custom_patch));
        }
        arrayList.add(new C3841(R.string.contextignore, 0, "#ff00ff00", false, R.drawable.context_lvl));
        arrayList.add(new C3841(R.string.contextads, 0, "#99cccc", false, R.drawable.context_ads));
        arrayList.add(new C3841(R.string.context_support_patch, 0, "#ff00ff00", false, R.drawable.context_lvl));
        if (z) {
            arrayList.add(new C3841(R.string.context_crt_apk_permission, 0, "#cc99cc", false, R.drawable.context_permissions));
        }
        ArrayAdapter arrayAdapterM8344 = m8344(arrayList, true);
        if (arrayAdapterM8344 != null) {
            arrayAdapterM8344.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8023(arrayAdapterM8344, new C3747(arrayAdapterM8344));
            c3006.m8009(!z ? C2604.m7144(R.string.patch_ok) : C2604.m7144(R.string.create_perm_ok), new DialogInterfaceOnClickListenerC3775(z, file, arrayAdapterM8344));
        }
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public static void m8354() {
        if (C3069.f9230 != null) {
            C3069.m8114(new RunnableC3766());
        }
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public static void m8355(boolean z, File file, C2692 c2692) {
        C3006 c3006 = new C3006(C3069.f9230.mo1909());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3841(R.string.support_patch_header_lvl_inapp, true));
        arrayList.add(new C3841(R.string.support_patch_lvl_inapp, R.string.support_patch_lvl_and_inapp_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.support_patch_header_inapp, true));
        arrayList.add(new C3841(R.string.support_patch_billing_rebuild_dex, R.string.support_patch_billing_rebuild_dex_descr, "#ff00ff00", true));
        arrayList.add(new C3841(R.string.support_patch_billing_redirect_to_proxy, R.string.support_patch_billing_redirect_to_proxy_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.support_patch_header_additional, true));
        arrayList.add(new C3841(R.string.support_patch_billing_repatch_patched_app, R.string.support_patch_billing_repatch_patched_app_descr, "#ff00ff00", false));
        arrayList.add(new C3841(R.string.support_patch_header_options, true));
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl4, R.string.contextpattlvl4_descr, "#ffffff00", false));
        }
        if (file == null) {
            arrayList.add(new C3841(R.string.contextpattlvl5, R.string.contextpattlvl5_descr, "#ffffff00", false));
        }
        if (!z && C3069.f9284 < 23) {
            arrayList.add(new C3841(R.string.contextpattlvl6, R.string.contextpattlvl6_descr, "#ffff0000", false));
        }
        if (z) {
            if (c2692 != null) {
                if (c2692.f7284) {
                    c2692.f7282 = false;
                }
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", c2692.f7282));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", c2692.f7284));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", c2692.f7298));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", c2692.f7294));
            } else {
                arrayList.add(new C3841(R.string.context_signature_verification_kill_option, R.string.context_signature_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_dex_verification_kill_option, R.string.context_dex_verification_kill_option_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_use_zip_crc_image, R.string.context_use_zip_crc_image_describe, "#ffffff00", false));
                arrayList.add(new C3841(R.string.context_original_resign_app, C2604.m7147(R.string.context_original_resign_app, C2604.m7144(R.string.contextcorepatch2)), 0, "#ffffff00", false));
            }
        }
        ArrayAdapter arrayAdapterM8340 = m8340(arrayList);
        if (arrayAdapterM8340 != null) {
            arrayAdapterM8340.setNotifyOnChange(true);
            c3006.m8024(true);
            c3006.m8023(arrayAdapterM8340, new C3720(arrayAdapterM8340));
            c3006.m8009(!z ? c2692 == null ? C2604.m7144(R.string.patch_ok) : C2604.m7144(R.string.multipatch_next_step) : c2692 == null ? C2604.m7144(R.string.create_perm_ok) : C2604.m7144(R.string.multipatch_next_step), new DialogInterfaceOnClickListenerC3741(c2692, arrayAdapterM8340, z, file));
        }
        c3006.m8006().show();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public static void m8356(File file) {
        LinearLayout linearLayout;
        C3069.m8102("App Dialog create.");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        File[] fileArr = {null};
        LinearLayout linearLayout2 = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.applicationdialog, null);
        LinearLayout linearLayout3 = (LinearLayout) linearLayout2.findViewById(R.id.appbodyscroll).findViewById(R.id.appdialogbody);
        ImageView imageView = (ImageView) linearLayout3.findViewById(R.id.app_imageView);
        TextView textView = (TextView) linearLayout3.findViewById(R.id.app_textView);
        TextView textView2 = (TextView) linearLayout3.findViewById(R.id.app_textView2);
        TextView textView3 = (TextView) linearLayout3.findViewById(R.id.app_textView3);
        TextView textView4 = (TextView) linearLayout3.findViewById(R.id.app_textView31);
        ProgressBar progressBar = (ProgressBar) linearLayout3.findViewById(R.id.progressBar1);
        ((LinearLayout) linearLayout3.findViewById(R.id.google_play_button)).setOnClickListener(new ViewOnClickListenerC3718(file, fileArr));
        textView2.setOnClickListener(new ViewOnClickListenerC3721(textView2));
        textView3.setOnClickListener(new ViewOnClickListenerC3722(textView3));
        textView4.setOnClickListener(new ViewOnClickListenerC3723(textView4));
        if (file != null || C3069.f9238 == null) {
            linearLayout = linearLayout2;
            new Thread(new RunnableC3729(spannableStringBuilder3, file, fileArr, imageView, textView, textView2, spannableStringBuilder, textView4, spannableStringBuilder2, textView3, progressBar)).start();
        } else {
            try {
                try {
                    imageView.setImageDrawable(C3069.m8092().getApplicationIcon(C3069.f9238.f10070));
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (OutOfMemoryError e2) {
                    e2.printStackTrace();
                }
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
            }
            new Thread(new RunnableC3724(textView, textView2, spannableStringBuilder, spannableStringBuilder3, textView4, spannableStringBuilder2, fileArr, textView3, progressBar)).start();
            linearLayout = linearLayout2;
        }
        Dialog dialogM8006 = new C3006(C3069.f9230.mo1909(), true).m8019(linearLayout).m8040(C2604.m7144(R.string._ertificate_information_res_0x7f1104f4), new DialogInterfaceOnClickListenerC3737(fileArr, file)).m8009("OK", new DialogInterfaceOnClickListenerC3736()).m8006();
        dialogM8006.setCancelable(true);
        dialogM8006.setOnCancelListener(new DialogInterfaceOnCancelListenerC3740());
        dialogM8006.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8357(android.widget.ArrayAdapter<p086.C3841> r12) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086.C3651.m8357(android.widget.ArrayAdapter):void");
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static void m8358() {
        C3069.m8116(new RunnableC3788(new C3006(C3069.f9230.mo1909(), true)));
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public static void m8359(String str, String str2, String str3, int i, int i2, boolean z) {
        C3069.m8114(new RunnableC3768(str2, z, i, i2, str, str3));
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public static void m8360() {
        C3069.m8116(new RunnableC3656());
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    public static void m8361(Integer num) {
        C3857 c3857 = C3069.f9262;
        if (c3857 == null || !c3857.m8401() || C3069.f9309.booleanValue()) {
            return;
        }
        C3069.f9262.m8407(num.intValue());
        C3069.f9262.m8404(false, C3069.f9230.mo1909());
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public static void m8362(Throwable th, boolean z) {
        if (z || th.toString().contains("No space left on device") || th.toString().contains("ENOSPC")) {
            C3069.m8114(new RunnableC3784());
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public static void m8363(String str) {
        f10207 = false;
        if (str.equals("")) {
            f10207 = true;
        }
        C3069.f9353 = C3069.m8088().getBoolean("file_browser_folders_first", true);
        C3069.f9354 = C3069.m8088().getBoolean("file_browser_only_used_files", true);
        C3069.f9355 = C3069.m8088().getInt("file_browser_file_sorting", 0);
        LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.file_browser, null);
        ((Button) linearLayout.findViewById(R.id.settings)).setOnClickListener(new ViewOnClickListenerC3680());
        C3006 c3006M8019 = new C3006(C3069.f9230.mo1909(), true).m8009(C2604.m7144(R.string.exit), new DialogInterfaceOnClickListenerC3685()).m8040(C2604.m7144(R.string.home), new DialogInterfaceOnClickListenerC3684()).m8019(linearLayout);
        c3006M8019.f9067 = true;
        Dialog dialogM8006 = c3006M8019.m8006();
        dialogM8006.setCancelable(false);
        dialogM8006.setOnKeyListener(new DialogInterfaceOnKeyListenerC3686());
        dialogM8006.show();
        f10209 = (TextView) dialogM8006.findViewById(R.id.path);
        if (str.equals("")) {
            String parent = new File(C3069.f9277).getParent();
            while (new File(new File(parent).getParent()).getParent() != null) {
                try {
                    parent = new File(parent).getParent();
                    System.out.println("Parent directory:" + parent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            f10208 = parent;
        } else {
            f10208 = str;
        }
        ((ListView) linearLayout.findViewById(R.id.list)).setOnItemClickListener(new C3687());
        f10210 = (ListView) linearLayout.findViewById(R.id.list);
        try {
            try {
                PrintStream printStream = System.out;
                printStream.println(f10208);
                printStream.println(str);
                m8342(f10208, (ListView) linearLayout.findViewById(R.id.list), f10207, false, "");
            } catch (Exception unused) {
                String str2 = C3069.f9236;
                f10208 = str2;
                m8342(str2, (ListView) linearLayout.findViewById(R.id.list), f10207, false, "");
            }
        } catch (Exception unused2) {
            String parent2 = new File(C3069.f9236).getParent();
            f10208 = parent2;
            m8342(parent2, (ListView) linearLayout.findViewById(R.id.list), f10207, false, "");
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˎ, reason: contains not printable characters */
    class DialogInterfaceOnCancelListenerC3740 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC3740() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ʼˊ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3736 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3736() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʽ$ﹳﹳ, reason: contains not printable characters */
    class C3806 implements AdapterView.OnItemClickListener {
        C3806() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }
    }
}
