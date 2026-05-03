package ru.aaaaabai.installer;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import net.lingala.zip4j.util.InternalZipConstants;
import p037.C2604;
import p085.C3034;
import p085.C3069;
import p086.C3651;

/* JADX INFO: loaded from: classes.dex */
public class SetPrefs extends PreferenceActivity {
    public Context context;
    Preference.OnPreferenceChangeListener numberCheckListener = new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.28
        @Override // android.preference.Preference.OnPreferenceChangeListener
        public boolean onPreferenceChange(Preference preference, Object obj) {
            SharedPreferences sharedPreferences = C3069.m8089().getSharedPreferences("config", 4);
            if (preference != SetPrefs.this.findPreference("days_on_up") || !SetPrefs.this.numberCheck(obj)) {
                return false;
            }
            sharedPreferences.edit().putInt("days_on_up", Integer.valueOf(obj.toString()).intValue()).commit();
            preference.getEditor().putString("days_on_up", obj.toString());
            sharedPreferences.edit().putBoolean("settings_change", true).commit();
            sharedPreferences.edit().putBoolean("lang_change", true).commit();
            return true;
        }
    };

    /* JADX INFO: renamed from: ru.aaaaabai.installer.SetPrefs$21, reason: invalid class name */
    class AnonymousClass21 implements Preference.OnPreferenceChangeListener {
        ProgressDialog progress = null;

        AnonymousClass21() {
        }

        @Override // android.preference.Preference.OnPreferenceChangeListener
        public boolean onPreferenceChange(Preference preference, Object obj) {
            final SharedPreferences sharedPreferences = C3069.m8089().getSharedPreferences("config", 0);
            if (preference == SetPrefs.this.findPreference("path") && obj.toString().contains(InternalZipConstants.ZIP_FILE_SEPARATOR) && !obj.toString().equals(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                final String str = "";
                for (String str2 : obj.toString().trim().replaceAll("\\s+", ".").split("\\/+")) {
                    if (!str2.equals("")) {
                        str = str + InternalZipConstants.ZIP_FILE_SEPARATOR + str2;
                    }
                }
                if (new File(str).exists()) {
                    SetPrefs setPrefs = SetPrefs.this;
                    setPrefs.showMessage(setPrefs, C2604.m7144(R.string.warning), C2604.m7144(R.string.error_path_exists));
                } else if (SetPrefs.this.testPath(true, str) && !str.startsWith(SetPrefs.this.getDir("sdcard", 0).getAbsolutePath())) {
                    sharedPreferences.edit().putString("path", str).commit();
                    sharedPreferences.edit().putBoolean("manual_path", true).commit();
                    preference.getEditor().putString("path", str).commit();
                    sharedPreferences.edit().putBoolean("path_changed", true).commit();
                    final File file = new File(sharedPreferences.getString("basepath", "Noting"));
                    final File file2 = new File(str);
                    if (file.exists()) {
                        ProgressDialog progressDialog = new ProgressDialog(SetPrefs.this);
                        this.progress = progressDialog;
                        progressDialog.setCancelable(false);
                        this.progress.setMessage(SetPrefs.this.getString(R.string.wait));
                        this.progress.show();
                        final Handler handler = new Handler() { // from class: ru.aaaaabai.installer.SetPrefs.21.1
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                C3069.m8102("LuckyPatcher: message poluchil: !" + message);
                                try {
                                    if (AnonymousClass21.this.progress.isShowing()) {
                                        AnonymousClass21.this.progress.dismiss();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (message.what == 0) {
                                    sharedPreferences.edit().putString("basepath", str).commit();
                                    C3069.f9236 = str;
                                    SetPrefs setPrefs2 = SetPrefs.this;
                                    setPrefs2.showMessage(setPrefs2, C2604.m7144(R.string.warning), C2604.m7144(R.string.move_data) + str);
                                }
                                if (message.what == 1) {
                                    SetPrefs setPrefs3 = SetPrefs.this;
                                    setPrefs3.showMessage(setPrefs3, C2604.m7144(R.string.warning), C2604.m7144(R.string.no_space));
                                }
                            }
                        };
                        new Thread(new Runnable() { // from class: ru.aaaaabai.installer.SetPrefs.21.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    C2604.m6989(file, file2, null);
                                    new C2604("").m7345(file);
                                    handler.sendEmptyMessage(0);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    handler.sendEmptyMessage(1);
                                }
                            }
                        }).start();
                    } else {
                        C3069.m8102("Directory does not exist.");
                    }
                    return true;
                }
            } else {
                SetPrefs setPrefs2 = SetPrefs.this;
                setPrefs2.showMessage(setPrefs2, C2604.m7144(R.string.warning), C2604.m7144(R.string.error_path));
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ru.aaaaabai.installer.SetPrefs$26, reason: invalid class name */
    class AnonymousClass26 implements Preference.OnPreferenceClickListener {
        Dialog dialog6;

        AnonymousClass26() {
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference preference) {
            C3069.m8093();
            SetPrefs.this.getAssets().getLocales();
            ArrayList arrayList = new ArrayList();
            arrayList.add("en_US");
            arrayList.add("ar");
            arrayList.add("bg");
            arrayList.add("cs");
            arrayList.add("da");
            arrayList.add("de");
            arrayList.add("el");
            arrayList.add("es");
            arrayList.add("fa");
            arrayList.add("fi");
            arrayList.add("fr");
            arrayList.add("he");
            arrayList.add("hi");
            arrayList.add("hu");
            arrayList.add("id");
            arrayList.add("in");
            arrayList.add("it");
            arrayList.add("iw");
            arrayList.add("ja");
            arrayList.add("km");
            arrayList.add("km_KH");
            arrayList.add("ko");
            arrayList.add("lt");
            arrayList.add("ml");
            arrayList.add("my");
            arrayList.add("nl");
            arrayList.add("pl");
            arrayList.add("pt");
            arrayList.add("pt_BR");
            arrayList.add("ro");
            arrayList.add("ru");
            arrayList.add("sk");
            arrayList.add("tr");
            arrayList.add("ug");
            arrayList.add("uk");
            arrayList.add("vi");
            arrayList.add("zh_CN");
            arrayList.add("zh_HK");
            arrayList.add("zh_TW");
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(SetPrefs.this.context, R.layout.contextmenu, arrayList) { // from class: ru.aaaaabai.installer.SetPrefs.26.1
                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    View view2 = super.getView(i, view, viewGroup);
                    TextView textView = (TextView) view2.findViewById(R.id.conttext);
                    textView.setTextColor(-1);
                    String str = (String) getItem(i);
                    Locale locale = new Locale(str, str);
                    textView.setText(locale.getDisplayName(locale));
                    if (str.equals("my")) {
                        textView.setText("Malay translation");
                    }
                    textView.setTypeface(null, 1);
                    return view2;
                }
            };
            ListView listView = new ListView(SetPrefs.this.context);
            AlertDialog.Builder builder = new AlertDialog.Builder(SetPrefs.this.context);
            arrayAdapter.setNotifyOnChange(true);
            listView.setAdapter((ListAdapter) arrayAdapter);
            listView.invalidateViews();
            listView.setCacheColorHint(-16777216);
            listView.setBackgroundColor(-16777216);
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.26.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    if (AnonymousClass26.this.dialog6.isShowing()) {
                        AnonymousClass26.this.dialog6.dismiss();
                    }
                    SharedPreferences sharedPreferences = C3069.m8089().getSharedPreferences("config", 0);
                    String[] strArrSplit = ((String) adapterView.getItemAtPosition(i)).split("_");
                    Locale locale = strArrSplit.length == 1 ? new Locale(strArrSplit[0]) : null;
                    if (strArrSplit.length == 2) {
                        locale = new Locale(strArrSplit[0], strArrSplit[1], "");
                        if (strArrSplit[1].equals("rBR")) {
                            locale = new Locale(strArrSplit[0], "BR");
                        }
                    }
                    if (strArrSplit.length == 3) {
                        locale = new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
                    }
                    Locale.setDefault(locale);
                    Configuration configuration = new Configuration();
                    configuration.locale = locale;
                    C3069.m8093().updateConfiguration(configuration, C3069.m8093().getDisplayMetrics());
                    sharedPreferences.edit().putString("force_language", (String) adapterView.getItemAtPosition(i)).commit();
                    Intent intent = SetPrefs.this.getIntent();
                    intent.addFlags(131072);
                    SetPrefs.this.finish();
                    SetPrefs.this.startActivity(intent);
                    sharedPreferences.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences.edit().putBoolean("lang_change", true).commit();
                }
            });
            builder.setView(listView);
            AlertDialog alertDialogCreate = builder.create();
            this.dialog6 = alertDialogCreate;
            alertDialogCreate.show();
            return true;
        }
    }

    public static void copyFolder(File file, File file2) throws IOException {
        if (!file.isDirectory()) {
            file.renameTo(file2);
            return;
        }
        file.renameTo(file2);
        String[] list = file.list();
        if (list != null) {
            for (String str : list) {
                copyFolder(new File(file, str), new File(file2, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean numberCheck(Object obj) {
        if (!obj.toString().equals("") && obj.toString().matches("\\d*")) {
            return true;
        }
        showMessage(this, C2604.m7144(R.string.warning), C2604.m7144(R.string.is_an_invalid_number));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMessage(Context context, String str, String str2) {
        final Dialog dialog = new Dialog(context);
        dialog.setTitle(str);
        dialog.setContentView(R.layout.message);
        ((TextView) dialog.findViewById(R.id.messageText)).setText(str2);
        ((Button) dialog.findViewById(R.id.buttonOk)).setOnClickListener(new View.OnClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.27
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.context = this;
        SharedPreferences sharedPreferences = C3069.m8089().getSharedPreferences("config", 0);
        SharedPreferences sharedPreferences2 = C3069.m8089().getSharedPreferences("SetPrefs", 0);
        SharedPreferences.Editor editorEdit = C3069.m8089().getSharedPreferences("config", 0).edit();
        editorEdit.putBoolean("Update0", true);
        editorEdit.commit();
        C2604.m7257(App.getInstance());
        if (sharedPreferences.getInt("orientstion", 3) == 1) {
            setRequestedOrientation(0);
        }
        if (sharedPreferences.getInt("orientstion", 3) == 2) {
            setRequestedOrientation(1);
        }
        if (sharedPreferences.getInt("orientstion", 3) == 3) {
            setRequestedOrientation(-1);
        }
        PreferenceManager preferenceManager = getPreferenceManager();
        preferenceManager.setSharedPreferencesName("SetPrefs");
        preferenceManager.setSharedPreferencesMode(0);
        sharedPreferences2.edit().putString("viewsize", "" + sharedPreferences.getInt("viewsize", 0)).commit();
        sharedPreferences2.edit().putString("root_force", "" + sharedPreferences.getInt("root_force", 0)).commit();
        sharedPreferences2.edit().putBoolean("confirm_exit", sharedPreferences.getBoolean("confirm_exit", true)).commit();
        sharedPreferences2.edit().putString("orientstion", "" + sharedPreferences.getInt("orientstion", 3)).commit();
        sharedPreferences2.edit().putString("sortby", "" + sharedPreferences.getInt("sortby", 2)).commit();
        sharedPreferences2.edit().putString("language", "" + sharedPreferences.getInt("language", 1)).commit();
        sharedPreferences2.edit().putBoolean("systemapp", sharedPreferences.getBoolean("systemapp", true)).commit();
        sharedPreferences2.edit().putString("apkname", "" + sharedPreferences.getInt("apkname", 0)).commit();
        sharedPreferences2.edit().putBoolean("lvlapp", sharedPreferences.getBoolean("lvlapp", true)).commit();
        sharedPreferences2.edit().putBoolean("adsapp", sharedPreferences.getBoolean("adsapp", true)).commit();
        sharedPreferences2.edit().putBoolean("customapp", sharedPreferences.getBoolean("customapp", true)).commit();
        sharedPreferences2.edit().putBoolean("modifapp", sharedPreferences.getBoolean("modifapp", true)).commit();
        sharedPreferences2.edit().putBoolean("hide_notify", sharedPreferences.getBoolean("hide_notify", false)).commit();
        sharedPreferences2.edit().putBoolean("fixedapp", sharedPreferences.getBoolean("fixedapp", true)).commit();
        sharedPreferences2.edit().putBoolean("noneapp", sharedPreferences.getBoolean("noneapp", true)).commit();
        sharedPreferences2.edit().putString("path", sharedPreferences.getString("basepath", "Noting")).commit();
        sharedPreferences2.edit().putString("extStorageDirectory", sharedPreferences.getString("extStorageDirectory", "Noting")).commit();
        sharedPreferences2.edit().putBoolean("vibration", sharedPreferences.getBoolean("vibration", false)).commit();
        sharedPreferences2.edit().putBoolean("disable_autoupdate", sharedPreferences.getBoolean("disable_autoupdate", false)).commit();
        sharedPreferences2.edit().putBoolean("fast_start", sharedPreferences.getBoolean("fast_start", false)).commit();
        sharedPreferences2.edit().putBoolean("no_icon", sharedPreferences.getBoolean("no_icon", false)).commit();
        sharedPreferences2.edit().putBoolean("hide_title", sharedPreferences.getBoolean("hide_title", false)).commit();
        sharedPreferences2.edit().putString("days_on_up", "" + sharedPreferences.getInt("days_on_up", 1)).commit();
        addPreferencesFromResource(R.xml.preferences);
        getPreferenceScreen().findPreference("days_on_up").setOnPreferenceChangeListener(this.numberCheckListener);
        findPreference("viewsize").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.1
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("viewsize") && obj.equals("2")) {
                    sharedPreferences3.edit().putInt("viewsize", 2).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference == SetPrefs.this.findPreference("viewsize") && obj.equals("1")) {
                    sharedPreferences3.edit().putInt("viewsize", 1).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("viewsize") || !obj.equals("0")) {
                    return false;
                }
                sharedPreferences3.edit().putInt("viewsize", 0).commit();
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                return true;
            }
        });
        findPreference("root_force").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.2
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("root_force") && obj.equals("2")) {
                    C3069.f9268 = false;
                    sharedPreferences3.edit().putInt("root_force", 2).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference == SetPrefs.this.findPreference("root_force") && obj.equals("1")) {
                    C3069.f9268 = true;
                    sharedPreferences3.edit().putInt("root_force", 1).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("root_force") || !obj.equals("0")) {
                    return false;
                }
                sharedPreferences3.edit().putInt("root_force", 0).commit();
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                return true;
            }
        });
        findPreference("orientstion").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.3
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("orientstion") && obj.equals("2")) {
                    sharedPreferences3.edit().putInt("orientstion", 3).commit();
                    SetPrefs.this.setRequestedOrientation(1);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference == SetPrefs.this.findPreference("orientstion") && obj.equals("1")) {
                    sharedPreferences3.edit().putInt("orientstion", 1).commit();
                    SetPrefs.this.setRequestedOrientation(0);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("orientstion") || !obj.equals("3")) {
                    return false;
                }
                sharedPreferences3.edit().putInt("orientstion", 3).commit();
                SetPrefs.this.setRequestedOrientation(-1);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                return true;
            }
        });
        findPreference("sortby").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.4
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("sortby") && obj.equals("1")) {
                    sharedPreferences3.edit().putInt("sortby", 1).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference == SetPrefs.this.findPreference("sortby") && obj.equals("3")) {
                    sharedPreferences3.edit().putInt("sortby", 3).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("sortby") || !obj.equals("2")) {
                    return false;
                }
                sharedPreferences3.edit().putInt("sortby", 2).commit();
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                return true;
            }
        });
        findPreference("language").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.5
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("language") && obj.equals("1")) {
                    Locale locale = Resources.getSystem().getConfiguration().locale;
                    Locale.setDefault(Locale.getDefault());
                    Configuration configuration = new Configuration();
                    configuration.locale = locale;
                    C3069.m8093().updateConfiguration(configuration, C3069.m8093().getDisplayMetrics());
                    sharedPreferences3.edit().putInt("language", 1).commit();
                    Intent intent = SetPrefs.this.getIntent();
                    intent.addFlags(131072);
                    SetPrefs.this.finish();
                    SetPrefs.this.startActivity(intent);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("language") || !obj.equals("2")) {
                    return false;
                }
                Locale locale2 = new Locale("en");
                Locale.setDefault(locale2);
                Configuration configuration2 = new Configuration();
                configuration2.locale = locale2;
                C3069.m8093().updateConfiguration(configuration2, C3069.m8093().getDisplayMetrics());
                sharedPreferences3.edit().putInt("language", 2).commit();
                Intent intent2 = SetPrefs.this.getIntent();
                intent2.addFlags(131072);
                SetPrefs.this.finish();
                SetPrefs.this.startActivity(intent2);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("systemapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.6
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("systemapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("systemapp", true).commit();
                    preference.getEditor().putBoolean("systemapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("systemapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("systemapp", false).commit();
                preference.getEditor().putBoolean("systemapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("confirm_exit").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.7
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("confirm_exit") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("confirm_exit", true).commit();
                    preference.getEditor().putBoolean("confirm_exit", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("confirm_exit") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("confirm_exit", false).commit();
                preference.getEditor().putBoolean("confirm_exit", false);
                return true;
            }
        });
        findPreference("apkname").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.8
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("apkname") && obj.equals("0")) {
                    sharedPreferences3.edit().putInt("apkname", 0).commit();
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("apkname") || !obj.equals("1")) {
                    return false;
                }
                sharedPreferences3.edit().putInt("apkname", 1).commit();
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                return true;
            }
        });
        findPreference("lvlapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.9
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("lvlapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("lvlapp", true).commit();
                    preference.getEditor().putBoolean("lvlapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("lvlapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("lvlapp", false).commit();
                preference.getEditor().putBoolean("lvlapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("adsapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.10
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("adsapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("adsapp", true).commit();
                    preference.getEditor().putBoolean("adsapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("adsapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("adsapp", false).commit();
                preference.getEditor().putBoolean("adsapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("customapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.11
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("customapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("customapp", true).commit();
                    preference.getEditor().putBoolean("customapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("customapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("customapp", false).commit();
                preference.getEditor().putBoolean("customapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("modifapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.12
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("modifapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("modifapp", true).commit();
                    preference.getEditor().putBoolean("modifapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("modifapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("modifapp", false).commit();
                preference.getEditor().putBoolean("modifapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("fixedapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.13
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("fixedapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("fixedapp", true).commit();
                    preference.getEditor().putBoolean("fixedapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("fixedapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("fixedapp", false).commit();
                preference.getEditor().putBoolean("fixedapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("noneapp").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.14
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("noneapp") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("noneapp", true).commit();
                    preference.getEditor().putBoolean("noneapp", true);
                    sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                    sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("noneapp") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("noneapp", false).commit();
                preference.getEditor().putBoolean("noneapp", false);
                sharedPreferences3.edit().putBoolean("settings_change", true).commit();
                sharedPreferences3.edit().putBoolean("lang_change", true).commit();
                return true;
            }
        });
        findPreference("hide_notify").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.15
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("hide_notify") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("hide_notify", true).commit();
                    preference.getEditor().putBoolean("hide_notify", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("hide_notify") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("hide_notify", false).commit();
                preference.getEditor().putBoolean("hide_notify", false);
                return true;
            }
        });
        findPreference("vibration").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.16
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("vibration") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("vibration", true).commit();
                    preference.getEditor().putBoolean("vibration", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("vibration") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("vibration", false).commit();
                preference.getEditor().putBoolean("vibration", false);
                return true;
            }
        });
        findPreference("disable_autoupdate").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.17
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("disable_autoupdate") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("disable_autoupdate", true).commit();
                    preference.getEditor().putBoolean("disable_autoupdate", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("disable_autoupdate") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("disable_autoupdate", false).commit();
                preference.getEditor().putBoolean("disable_autoupdate", false);
                return true;
            }
        });
        findPreference("fast_start").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.18
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("fast_start") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("fast_start", true).commit();
                    preference.getEditor().putBoolean("fast_start", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("fast_start") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("fast_start", false).commit();
                preference.getEditor().putBoolean("fast_start", false);
                return true;
            }
        });
        findPreference("no_icon").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.19
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("no_icon") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("no_icon", true).commit();
                    preference.getEditor().putBoolean("no_icon", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("no_icon") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("no_icon", false).commit();
                preference.getEditor().putBoolean("no_icon", false);
                return true;
            }
        });
        findPreference("hide_title").setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: ru.aaaaabai.installer.SetPrefs.20
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SharedPreferences sharedPreferences3 = C3069.m8089().getSharedPreferences("config", 0);
                if (preference == SetPrefs.this.findPreference("hide_title") && ((Boolean) obj).booleanValue()) {
                    sharedPreferences3.edit().putBoolean("hide_title", true).commit();
                    preference.getEditor().putBoolean("hide_title", true);
                    return true;
                }
                if (preference != SetPrefs.this.findPreference("hide_title") || ((Boolean) obj).booleanValue()) {
                    return false;
                }
                sharedPreferences3.edit().putBoolean("hide_title", false).commit();
                preference.getEditor().putBoolean("hide_title", false);
                return true;
            }
        });
        findPreference("path").setOnPreferenceChangeListener(new AnonymousClass21());
        findPreference("help").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.22
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                C3651.m8315();
                return true;
            }
        });
        findPreference("upd").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.23
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                C3069 c3069 = C3069.f9230;
                if (c3069 != null) {
                    c3069.m8212();
                }
                SetPrefs.this.finish();
                return true;
            }
        });
        findPreference("sendlog").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.24
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                new AsyncTask<Void, Void, Boolean>() { // from class: ru.aaaaabai.installer.SetPrefs.24.1
                    ProgressDialog pd;

                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        ProgressDialog progressDialog = new ProgressDialog(SetPrefs.this.context);
                        this.pd = progressDialog;
                        progressDialog.setTitle("Progress");
                        this.pd.setMessage(C2604.m7144(R.string.collect_logs));
                        this.pd.setIndeterminate(true);
                        this.pd.show();
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public Boolean doInBackground(Void... voidArr) {
                        try {
                            if (C3069.f9272 == null) {
                                C3069.f9272 = new C3034();
                            }
                            return Boolean.valueOf(C3069.f9272.m8057(C3069.m8089(), true));
                        } catch (Exception e) {
                            e.printStackTrace();
                            return Boolean.FALSE;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public void onPostExecute(Boolean bool) {
                        try {
                            ProgressDialog progressDialog = this.pd;
                            if (progressDialog != null && progressDialog.isShowing()) {
                                this.pd.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (!bool.booleanValue()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(SetPrefs.this.context);
                            builder.setTitle("Error").setMessage(C2604.m7144(R.string.error_collect_logs)).setNegativeButton("OK", (DialogInterface.OnClickListener) null);
                            builder.create().show();
                            return;
                        }
                        C3069.f9272.m8058(C3069.m8089(), "lp.chelpus@gmail.com", "Error Log " + C3069.f9258, "Lucky Patcher " + C2604.m7107(C3069.f9230.mo1909().getPackageName()));
                    }
                }.execute(new Void[0]);
                return true;
            }
        });
        findPreference("about").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.25
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                LinearLayout linearLayout = (LinearLayout) View.inflate(SetPrefs.this.context, R.layout.aboutdialog, null);
                LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.dialogbodyscroll).findViewById(R.id.dialogbody);
                String str = C2604.m7144(R.string.vers) + C3069.f9258 + "\n";
                TextView textView = (TextView) linearLayout2.findViewById(R.id.intonlydesc);
                textView.append(C2604.m7054(str, "#ffffffff", "bold"));
                textView.append(C2604.m7054("----------------------------------\n\n", "#ffffffff", "bold"));
                textView.append(C2604.m7054(C2604.m7144(R.string.about_working_dir) + " " + C3069.f9236 + "\n\n", "#ffffffff", "bold"));
                StringBuilder sb = new StringBuilder();
                sb.append(C2604.m7144(R.string.punkt1));
                sb.append("\n\n");
                textView.append(C2604.m7054(sb.toString(), "#ffff0000", "bold"));
                textView.append(C2604.m7054(C2604.m7144(R.string.aboutlp) + "\n", "#ffffff00", "bold"));
                new AlertDialog.Builder(SetPrefs.this.context).setTitle(R.string.abouttitle).setCancelable(true).setIcon(android.R.drawable.ic_dialog_info).setPositiveButton(C2604.m7144(R.string.ok), (DialogInterface.OnClickListener) null).setNeutralButton("Changelog", new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.SetPrefs.25.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (!new File(C3069.f9236 + "/Changes/changelog.txt").exists()) {
                            SetPrefs setPrefs = SetPrefs.this;
                            setPrefs.showMessage(setPrefs.context, C2604.m7144(R.string.changelog), C2604.m7144(R.string.not_found_changelog));
                            return;
                        }
                        SetPrefs setPrefs2 = SetPrefs.this;
                        setPrefs2.showMessage(setPrefs2.context, C2604.m7144(R.string.changelog), C2604.m7219(new File(C3069.f9236 + "/Changes/changelog.txt")));
                    }
                }).setView(linearLayout).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.aaaaabai.installer.SetPrefs.25.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        dialogInterface.dismiss();
                    }
                }).create().show();
                return true;
            }
        });
        findPreference("language").setOnPreferenceClickListener(new AnonymousClass26());
    }

    public boolean testPath(boolean z, String str) {
        C3069.m8102("test path.");
        try {
            if (!new File(str).exists()) {
                new File(str).mkdirs();
            }
            if (!new File(str).exists()) {
                showMessage(this, C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
                return false;
            }
            if (!new File(str + "/tmp.txt").createNewFile()) {
                if (z) {
                    showMessage(this, C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
                }
                return false;
            }
            new File(str + "/tmp.txt").delete();
            return true;
        } catch (IOException unused) {
            if (z) {
                showMessage(this, C2604.m7144(R.string.warning), C2604.m7144(R.string.messagePath));
            }
            return false;
        }
    }
}
