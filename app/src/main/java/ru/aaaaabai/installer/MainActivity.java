package ru.aaaaabai.installer;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.ActivityC0060;
import androidx.appcompat.app.C0043;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AbstractC0695;
import com.xposed.XposedUtils;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import p037.C2604;
import p085.C3033;
import p085.C3034;
import p085.C3036;
import p085.C3037;
import p085.C3069;
import p085.C3592;
import p086.C3651;
import p086.C3812;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends ActivityC0060 {
    public static final int APP_DIALOG = 6;
    public static final int CONTEXT_DIALOG = 7;
    public static final int CREATE_APK = 0;
    public static final int CUSTOM2_DIALOG = 15;
    public static final int CUSTOM_PATCH = 1;
    public static final int DIALOG_REPORT_FORCE_CLOSE = 3535788;
    public static final int MARKET_INSTALL_DIALOG = 30;
    public static final int PROGRESS_DIALOG2 = 11;
    public static final int RESTORE_FROM_BACKUP = 28;
    private static final int SETTINGS_ORIENT_LANDSCAPE = 1;
    private static final int SETTINGS_ORIENT_PORTRET = 2;
    public static final int SETTINGS_VIEWSIZE_DEFAULT = 0;
    private static final int SETTINGS_VIEWSIZE_SMALL = 0;
    public static C3069 frag;
    public DrawerLayout mDrawerLayout = null;
    boolean mIsRestoredToTop = false;

    /* JADX INFO: renamed from: ru.aaaaabai.installer.MainActivity$3, reason: invalid class name */
    class AnonymousClass3 implements DialogInterface.OnClickListener {
        AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            new AsyncTask<Void, Void, Boolean>() { // from class: ru.aaaaabai.installer.MainActivity.3.1
                @Override // android.os.AsyncTask
                protected void onPreExecute() {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Boolean doInBackground(Void... voidArr) {
                    return Boolean.valueOf(new File(C3069.f9236 + "/Log/error_log.txt").exists());
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public void onPostExecute(Boolean bool) {
                    if (!bool.booleanValue()) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                        builder.setTitle("Error").setMessage(C2604.m7144(R.string.error_collect_logs)).setNegativeButton("OK", new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.MainActivity.3.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface2, int i2) {
                                MainActivity.this.finish();
                                if (C3069.f9268) {
                                    C3069.m8086();
                                }
                                System.exit(0);
                            }
                        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.aaaaabai.installer.MainActivity.3.1.1
                            @Override // android.content.DialogInterface.OnCancelListener
                            public void onCancel(DialogInterface dialogInterface2) {
                                MainActivity.this.finish();
                                if (C3069.f9268) {
                                    C3069.m8086();
                                }
                                System.exit(0);
                            }
                        });
                        builder.create().show();
                        return;
                    }
                    C3069.f9272.m8058(MainActivity.this, "lp.chelpus@gmail.com", "Error Log " + C3069.f9258, "Lucky Patcher " + C2604.m7107(MainActivity.this.getPackageName()));
                    MainActivity.this.finish();
                    if (C3069.f9268) {
                        C3069.m8086();
                    }
                    System.exit(0);
                }
            }.execute(new Void[0]);
        }
    }

    final class byNameApkFile implements Comparator<C3033> {
        byNameApkFile() {
        }

        @Override // java.util.Comparator
        public int compare(C3033 c3033, C3033 c30332) {
            if (c3033 == null || c30332 == null) {
                throw new ClassCastException();
            }
            if (c3033.f9136.equals(c30332.f9136)) {
                int i = c3033.f9140;
                int i2 = c30332.f9140;
                if (i > i2) {
                    return 1;
                }
                if (i < i2) {
                    return -1;
                }
                if (i == i2) {
                    return 0;
                }
            }
            return c3033.f9137.compareToIgnoreCase(c30332.f9137);
        }
    }

    private void showMessage(int i, boolean z) {
        C2604.m7257(this);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(C2604.m7144(R.string.warning)).setIcon(android.R.drawable.ic_dialog_alert).setMessage(C2604.m7144(i)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.aaaaabai.installer.MainActivity.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                MainActivity.this.finish();
                if (C3069.f9268) {
                    C3069.m8086();
                }
                System.exit(0);
            }
        });
        if (z) {
            C3069.f9272 = new C3034();
            builder.setPositiveButton(C2604.m7144(R.string.Yes), new AnonymousClass3()).setNegativeButton(C2604.m7144(R.string.no), new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.MainActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    MainActivity.this.finish();
                    if (C3069.f9268) {
                        C3069.m8086();
                    }
                    System.exit(0);
                }
            });
        } else {
            builder.setNegativeButton(C2604.m7144(R.string.ok), new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.MainActivity.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    MainActivity.this.finish();
                    if (C3069.f9268) {
                        C3069.m8086();
                    }
                    System.exit(0);
                }
            });
        }
        builder.create().show();
    }

    @Override // androidx.appcompat.app.ActivityC0060, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        System.out.println("attachBaseContext");
        Context contextM7257 = C2604.m7257(context);
        if (contextM7257 != null) {
            super.attachBaseContext(contextM7257);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // androidx.appcompat.app.ActivityC0060, androidx.core.app.ActivityC0495, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 82) {
            return super.dispatchKeyEvent(keyEvent);
        }
        DrawerLayout drawerLayout = this.mDrawerLayout;
        if (drawerLayout == null || !drawerLayout.m1738(8388611)) {
            this.mDrawerLayout.m1749(8388611);
            return true;
        }
        this.mDrawerLayout.m1750();
        return true;
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    public void finish() {
        if (C3069.f9268) {
            new Thread(new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    String strM7128 = C2604.m7128();
                    System.out.println("EnfFinish: " + strM7128);
                    if (strM7128.equals("enforce")) {
                        try {
                            new C2604("").m7366("setenforce 1");
                        } catch (Exception unused) {
                        }
                    }
                    if (C3069.f9268) {
                        C3069.m8086();
                    }
                    System.exit(0);
                }
            }).start();
            super.finish();
        } else {
            super.finish();
            if (C3069.f9268) {
                C3069.m8086();
            }
            System.exit(0);
        }
        if (Build.VERSION.SDK_INT < 19 || isTaskRoot() || !this.mIsRestoredToTop) {
            return;
        }
        ((ActivityManager) getSystemService("activity")).moveTaskToFront(getTaskId(), 2);
    }

    public void mod_market_check(View view) {
        C3069.f9230.m8143();
    }

    @Override // androidx.fragment.app.ActivityC0618, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C3069.m8104(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        System.out.println("backPressed");
        try {
            if (C3069.f9320) {
                C3069.f9230.m8183();
                return;
            }
            if (C3069.f9312) {
                C3069.m8112();
                return;
            }
            DrawerLayout drawerLayout = this.mDrawerLayout;
            if (drawerLayout != null && drawerLayout.m1738(8388611)) {
                this.mDrawerLayout.m1750();
            } else if (!C3069.m8088().getBoolean("confirm_exit", true)) {
                super.onBackPressed();
            } else {
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ru.aaaaabai.installer.MainActivity.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (i != -1) {
                            return;
                        }
                        MainActivity.this.finish();
                    }
                };
                C2604.m7276(C2604.m7144(R.string.app_name), C2604.m7144(R.string.message_exit), onClickListener, onClickListener, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.ActivityC0060, androidx.fragment.app.ActivityC0618, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C3069.m8102("onConfigurationChanged");
        C2604.m7257(App.getInstance());
    }

    @Override // androidx.fragment.app.ActivityC0618, androidx.activity.ComponentActivity, androidx.core.app.ActivityC0495, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PrintStream printStream = System.out;
        printStream.println("LuckyPatcher: create activity");
        App.MainActivity = this;
        C3069.f9244 = this;
        String string = getSharedPreferences("config", 4).getString("force_close_info", "");
        if (getSharedPreferences("config", 4).getBoolean("force_close", false) && string.equals("")) {
            printStream.println("LP FC detected!");
            try {
                getSharedPreferences("config", 4).edit().putBoolean("force_close", false).commit();
                C3069.m8098(this);
                if (C3069.f9273 >= C3069.m8088().getInt("http_versionCode", 0)) {
                    showMessage(R.string.error_detect, true);
                } else {
                    showMessage(R.string.warning_force_close_please_update_lp, false);
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                getSharedPreferences("config", 4).edit().putBoolean("force_close", false).commit();
                finish();
                if (C3069.f9268) {
                    C3069.m8086();
                }
                System.exit(0);
                return;
            }
        }
        C3069.f9279 = true;
        C3069.f9244 = this;
        C3069.f9255 = this;
        C3069.m8098(this);
        try {
            if (!string.equals("")) {
                if (string.equals("No space left on device") && !C2604.m7288(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_for_no_free_space_on_device))) {
                    showMessage(R.string.warning_for_no_free_space_on_device, false);
                }
                if (string.equals("OutOfMemoryError") && !C2604.m7288(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_for_out_of_memory_on_device))) {
                    showMessage(R.string.warning_for_out_of_memory_on_device, false);
                }
                if (string.equals("resources_error") && !C2604.m7288(C2604.m7144(R.string.warning), C2604.m7144(R.string.warning_for_resources_error))) {
                    showMessage(R.string.warning_for_resources_error, true);
                }
                getSharedPreferences("config", 4).edit().putString("force_close_info", "").commit();
                getSharedPreferences("config", 4).edit().putBoolean("force_close", false).commit();
                if (string.equals("resources_error")) {
                    return;
                }
            }
        } catch (Exception unused) {
            getSharedPreferences("config", 4).edit().putString("force_close_info", "").commit();
            getSharedPreferences("config", 4).edit().putBoolean("force_close", false).commit();
        }
        C2604.m7257(this);
        setContentView(R.layout.activity_main);
        if (!C3069.m8089().getPackageName().contains("installer") || C3069.f9330.booleanValue()) {
            this.mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
            Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_top);
            toolbar.setTitle("LP");
            setSupportActionBar(toolbar);
            C0043 c0043 = new C0043(C3069.f9244, this.mDrawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
            this.mDrawerLayout.m1737(c0043);
            c0043.m114();
            C3069.m8118(this);
        }
        getSupportFragmentManager().m2176().m2315(R.id.main_content, new C3069()).mo1941();
        try {
            if (C2604.m7144(R.string.busybox_not_found) == null) {
                finish();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            finish();
        }
        if (C3069.m8088().getInt("orientstion", 3) == 1) {
            setRequestedOrientation(0);
        }
        if (C3069.m8088().getInt("orientstion", 3) == 2) {
            setRequestedOrientation(1);
        }
        if (C3069.m8088().getInt("orientstion", 3) == 3) {
            setRequestedOrientation(-1);
        }
        getWindow().addFlags(Opcode.VOLATILE_FIELD_ACCESSOR);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public void onMemoryLow() {
        C3069.f9259 = false;
        System.out.println("LuckyPatcher (onMemoryLow): started!");
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        System.out.println("Lucky Patcher: on new intent activity.");
        C3069.f9244 = this;
        C3069.f9297 = new Handler();
        C3069.f9246 = true;
        C3069 c3069 = C3069.f9230;
        if (c3069 != null) {
            c3069.m8139(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_help) {
            C3651.m8315();
        } else if (itemId == R.id.action_info) {
            C3069 c3069 = C3069.f9230;
            if (c3069 != null) {
                c3069.m8226();
            }
        } else if (itemId == R.id.action_search) {
            toolbar_refresh_click(null);
        }
        menuItem.getItemId();
        menuItem.getItemId();
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    public void onPause() {
        try {
            super.onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        System.out.println("Lucky Patcher: activity pause.");
        C3069.f9244 = this;
        C3069.f9297 = new Handler();
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        C3069.m8102("onRestoreInstanceState");
    }

    @Override // androidx.fragment.app.ActivityC0618, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C2604.m7257(this);
        System.out.println("Lucky Patcher: activity resume.");
        C3069.f9244 = this;
        App.MainActivity = this;
        C3069.f9297 = new Handler();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ActivityC0495, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("WORKAROUND_FOR_BUG_19917_KEY", "WORKAROUND_FOR_BUG_19917_VALUE");
        super.onSaveInstanceState(bundle);
        System.out.println("onSaveInstanceState");
    }

    @Override // androidx.appcompat.app.ActivityC0060, androidx.fragment.app.ActivityC0618, android.app.Activity
    public void onStart() {
        super.onStart();
        System.out.println("Lucky Patcher: start activity.");
        C3069.f9244 = this;
        App.MainActivity = this;
        C3069.f9297 = new Handler();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        PrintStream printStream = System.out;
        printStream.println("onWindowFocusChanged");
        C3069.f9244 = this;
        C3069.f9297 = new Handler();
        if (z) {
            C2604.m7257(App.getInstance());
        }
        if (C3069.f9274 && z) {
            C3069.m8085();
            C3069.f9274 = false;
            if (C3069.f9238 != null) {
                C3069.m8088().edit().remove(C3069.f9238.f10070).commit();
            }
            C3592 c3592 = C3069.f9237;
            if (c3592 != null) {
                c3592.notifyDataSetChanged();
            }
            C3069.m8111(6);
            new Thread(new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    int i = C3069.m8088().getInt("Install_location", 3);
                    if (i != 3) {
                        if (C3069.f9268) {
                            new C2604("").m7366("pm setInstallLocation " + i, "skipOut");
                            new C2604("").m7366("pm set-install-location " + i, "skipOut");
                            return;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 < 19) {
                            C2604.m7258("pm setInstallLocation " + i, "skipOut");
                        }
                        if (i2 < 19) {
                            C2604.m7258("pm set-install-location " + i, "skipOut");
                        }
                    }
                }
            }).start();
        }
        C3592 c35922 = C3069.f9237;
        if (c35922 != null) {
            c35922.notifyDataSetChanged();
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) C3069.m8089().getSystemService("activity")).getMemoryInfo(memoryInfo);
        printStream.println("LuckyPatcher " + C3069.f9258 + " (FreeMemory): " + (memoryInfo.availMem / 1048576) + " lowMemory:" + memoryInfo.lowMemory + " TrashOld:" + (memoryInfo.threshold / 1048576));
        Boolean bool = C3069.f9275;
        if ((bool == null || bool.booleanValue()) && C3069.f9237 != null && z) {
            if (!C3069.f9266) {
                C3069.m8109(true);
            }
            C3069.f9275 = Boolean.FALSE;
        }
    }

    public void toolbar_backups_click(View view) {
        C3651.m8358();
    }

    public void toolbar_market_install_click(View view) {
        C3069.m8111(30);
        C3069.m8120(30);
    }

    public void toolbar_menu_click(View view) {
        frag.m1895().openOptionsMenu();
    }

    public void toolbar_options_show(View view) {
        try {
            C3069 c3069 = frag;
            if (c3069 != null) {
                c3069.m8197();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void toolbar_rebuild_click(View view) {
        try {
            C3069.f9237.m8281();
            C3069.f9238 = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        C3651.m8363("");
    }

    public void toolbar_refresh_click(View view) {
        try {
            AbstractC0695 abstractC0695M2176 = getSupportFragmentManager().m2176();
            C3812 c3812 = C3069.f9299;
            if (c3812 == null) {
                C3812 c38122 = new C3812();
                C3069.f9299 = c38122;
                abstractC0695M2176.m2310(R.id.fragment_filter, c38122);
                abstractC0695M2176.mo1941();
            } else {
                abstractC0695M2176.mo1946(c3812);
                abstractC0695M2176.mo1941();
                C3069.f9299.mo1817();
                C3069.f9299 = null;
                C3069.f9237.m8275().filter("");
                C3069.f9237.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void toolbar_settings_click() {
        if (C3069.f9320) {
            C3069.f9230.m8183();
            return;
        }
        ArrayList<C3036> arrayList = new ArrayList<>();
        arrayList.add(new C3036(R.string.back, new ArrayList(), true));
        arrayList.add(new C3036(R.string.viewmenu, new ArrayList(), 1, true));
        arrayList.add(new C3036(R.string.text_size, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.13
            {
                add(1);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.orientmenu, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.14
            {
                add(2);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.sortmenu, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.15
            {
                add(3);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.filter, R.string.filterdescr, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.16
            {
                add(4);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.others, new ArrayList(), 1, true));
        arrayList.add(new C3036(R.string.langmenu, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.settings_force_root, R.string.settings_force_root_description, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.17
            {
                add(5);
            }
        }, 2, true));
        if (C3069.f9284 >= 21) {
            arrayList.add(new C3036(R.string.settings_force_java_root_method, R.string.settings_force_java_root_method_description, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.18
                {
                    add(8);
                }
            }, 2, true));
        }
        if (C3069.f9268) {
            arrayList.add(new C3036(R.string.settings_mode_apks_installer, R.string.settings_mode_apks_installer_description, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.19
                {
                    add(10);
                }
            }, 2, true));
        } else {
            arrayList.add(new C3036(R.string.settings_mode_apk_installer, R.string.settings_mode_apk_installer_description, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.20
                {
                    add(11);
                }
            }, 2, true));
        }
        arrayList.add(new C3036(R.string.dir_change, R.string.dir_change_descr, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.change_lp_name, R.string.change_lp_name_descr, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.days_on_up, R.string.days_on_up_descr, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.setting_confirm_exit, R.string.setting_confirm_exit_descr, new ArrayList(), 3, true, "confirm_exit", true, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.21
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("confirm_exit", true)) {
                    C3069.m8088().edit().putBoolean("confirm_exit", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("confirm_exit", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
            }
        }));
        arrayList.add(new C3036(R.string.fast_start, R.string.fast_start_descr, new ArrayList(), 3, true, "fast_start", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.22
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("fast_start", true)) {
                    C3069.m8088().edit().putBoolean("fast_start", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("fast_start", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.no_icon, R.string.no_icon_descr, new ArrayList(), 3, true, "no_icon", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.23
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("no_icon", false)) {
                    C3069.m8088().edit().putBoolean("no_icon", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("no_icon", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.apk_create_option, R.string.apkdescr, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.24
            {
                add(6);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.change_icon_lp, R.string.change_icon_lp_descr, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.25
            {
                add(7);
            }
        }, 2, true));
        arrayList.add(new C3036(R.string.hide_notify, R.string.hide_notify_descr, new ArrayList(), 3, true, "hide_notify", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.26
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("hide_notify", false)) {
                    C3069.m8088().edit().putBoolean("hide_notify", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("hide_notify", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.disable_autoupdate, R.string.disable_autoupdate_descr, new ArrayList(), 3, true, "disable_autoupdate", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.27
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("disable_autoupdate", false)) {
                    C3069.m8088().edit().putBoolean("disable_autoupdate", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("disable_autoupdate", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_autoupdate_custom_patches, R.string.disable_autoupdate_descr, new ArrayList(), 3, true, "disable_autoupdate_custom_patches", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.28
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("disable_autoupdate_custom_patches", false)) {
                    C3069.m8088().edit().putBoolean("disable_autoupdate_custom_patches", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("disable_autoupdate_custom_patches", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.vibration, R.string.vibration_descr, new ArrayList(), 3, true, "vibration", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.29
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("vibration", false)) {
                    C3069.m8088().edit().putBoolean("vibration", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("vibration", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_remove_ads, R.string.option_remove_ads_descr, new ArrayList(), 3, true, "remove_ads", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.30
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("remove_ads", false)) {
                    C3069.m8088().edit().putBoolean("remove_ads", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("remove_ads", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_analytic, R.string.option_analytic_descr, new ArrayList(), 3, true, "analytics", true, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.31
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("analytics", true)) {
                    C3069.m8088().edit().putBoolean("analytics", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("analytics", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_disable_removing_magisk_module_after_change_firmware, R.string.option_disable_removing_magisk_module_after_change_firmware_descr, new ArrayList(), 3, true, "disable_removing_magisk_module_after_change_firmware", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.32
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("disable_removing_magisk_module_after_change_firmware", false)) {
                    C3069.m8088().edit().putBoolean("disable_removing_magisk_module_after_change_firmware", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("disable_removing_magisk_module_after_change_firmware", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_force_turn_off_magisk, R.string.option_force_turn_off_magisk_descr, new ArrayList(), 3, true, "option_force_turn_off_magisk", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.33
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("option_force_turn_off_magisk", false)) {
                    C3069.m8088().edit().putBoolean("option_force_turn_off_magisk", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("option_force_turn_off_magisk", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_SELinux_permissive, R.string.option_SELinux_permissive_descr, new ArrayList(), 3, true, "selinux_set_to_permissive", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.34
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("selinux_set_to_permissive", false)) {
                    C3069.m8088().edit().putBoolean("selinux_set_to_permissive", false).commit();
                } else {
                    C3069.m8088().edit().putBoolean("selinux_set_to_permissive", true).commit();
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.option_detailed_logs, R.string.option_detailed_logs_descr, new ArrayList(), 3, true, "showLog", false, new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.35
            @Override // java.lang.Runnable
            public void run() {
                if (C3069.m8088().getBoolean("showLog", false)) {
                    C3069.m8088().edit().putBoolean("showLog", false).commit();
                    C3069.f9333 = Boolean.FALSE;
                } else {
                    C3069.m8088().edit().putBoolean("showLog", true).commit();
                    C3069.f9333 = Boolean.TRUE;
                }
                C3069.f9321.notifyDataSetChanged();
                C3069.f9228 = true;
            }
        }));
        arrayList.add(new C3036(R.string.reset_dialog_settings, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.import_settings, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.export_settings, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.help, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.update_lp, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.sendlog, new ArrayList(), 2, true));
        arrayList.add(new C3036(R.string.aboutmenu, new ArrayList(), 2, true));
        try {
            if (C3069.f9321 == null) {
                C3069.f9321 = new C3037(this, C3069.m8088().getInt("viewsize", 0), new ArrayList());
            }
            C3037 c3037 = C3069.f9321;
            if (c3037 != null) {
                c3037.m8060(arrayList);
                C3069.f9230.m8227();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void toolbar_switchers_click(View view) {
        Thread thread = new Thread(new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.8
            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageInfo;
                try {
                    packageInfo = C3069.m8092().getPackageInfo("com.android.vending", ItemType.CLASS_DATA_ITEM);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    packageInfo = null;
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                    packageInfo = null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(R.string.billing_hack_menu));
                arrayList.add(Integer.valueOf(R.string.billing_proxy_server_for_support_patch_inapp));
                if (C3069.f9268 && packageInfo != null) {
                    arrayList.add(Integer.valueOf(R.string.proxyGP));
                }
                if (C3069.f9268 && packageInfo != null) {
                    arrayList.add(Integer.valueOf(R.string.disable_license_services_google));
                }
                if (C3069.f9268 && packageInfo != null) {
                    arrayList.add(Integer.valueOf(R.string.disable_inapp_services_google));
                }
                Boolean bool = C3069.f9334;
                if (bool == null || !bool.booleanValue()) {
                    arrayList.add(Integer.valueOf(R.string.switcher_auto_backup));
                    arrayList.add(Integer.valueOf(R.string.switcher_auto_backup_only_gp));
                }
                if (C3069.f9268) {
                    arrayList.add(Integer.valueOf(R.string.switcher_auto_integrate_update));
                    arrayList.add(Integer.valueOf(R.string.switcher_auto_move_to_sd));
                    arrayList.add(Integer.valueOf(R.string.switcher_auto_move_to_internal));
                }
                if (arrayList.size() == 0) {
                    MainActivity.this.runOnUiThread(new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.8.3
                        @Override // java.lang.Runnable
                        public void run() {
                            int i = MainActivity.APP_DIALOG;
                            C3069.m8122(C2604.m7144(R.string.warning), C2604.m7144(R.string.unknown_error));
                        }
                    });
                } else {
                    C3069.f9249 = new ArrayAdapter<Integer>(MainActivity.this, R.layout.switchers_context_menu, arrayList) { // from class: ru.aaaaabai.installer.MainActivity.8.1
                        ArrayAdapter<Integer> mAdapter = this;

                        /* JADX WARN: Removed duplicated region for block: B:149:0x047e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:167:0x04a0 A[SYNTHETIC] */
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public android.view.View getView(int r19, android.view.View r20, android.view.ViewGroup r21) throws android.content.pm.PackageManager.NameNotFoundException {
                            /*
                                Method dump skipped, instruction units count: 1544
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: ru.aaaaabai.installer.MainActivity.AnonymousClass8.AnonymousClass1.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
                        }
                    };
                    MainActivity.this.runOnUiThread(new Runnable() { // from class: ru.aaaaabai.installer.MainActivity.8.2
                        @Override // java.lang.Runnable
                        public void run() {
                            int i = MainActivity.APP_DIALOG;
                            C3069.m8111(38);
                            C3069.m8120(38);
                        }
                    });
                }
            }
        });
        thread.setPriority(10);
        thread.start();
    }

    public void toolbar_system_utils_click(View view) {
        if (C3069.f9320) {
            C3069.f9230.m8183();
            return;
        }
        ArrayList<C3036> arrayList = new ArrayList<>();
        arrayList.add(new C3036(R.string.back, new ArrayList(), true));
        if (C3069.f9268) {
            arrayList.add(new C3036(R.string.bootview, new ArrayList(), true));
        }
        arrayList.add(new C3036(R.string.context_batch_operations, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.9
            {
                add(Integer.valueOf(R.string.context_backup_apk_selected_apps));
                if (C3069.f9268) {
                    add(Integer.valueOf(R.string.context_backup_settings_selected_apps));
                    add(Integer.valueOf(R.string.context_move_selected_apps_to_sdcard));
                    add(Integer.valueOf(R.string.context_move_selected_apps_to_internal));
                    add(Integer.valueOf(R.string.context_uninstall_selected_apps));
                    add(Integer.valueOf(R.string.context_disable_package_for_selected_apps));
                    add(Integer.valueOf(R.string.context_enable_package_for_selected_apps));
                    add(Integer.valueOf(R.string.context_integrate_update_selected_apps));
                }
            }
        }, true));
        if (C3069.f9268) {
            List<ResolveInfo> listQueryIntentServices = C3069.m8092().queryIntentServices(new Intent("com.google.android.gms.ads.identifier.service.START"), 0);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                arrayList.add(new C3036(R.string.toolbar_adfree, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.11
                    {
                        add(Integer.valueOf(R.string.context_enable_google_ads));
                        add(Integer.valueOf(R.string.context_blockads));
                        add(Integer.valueOf(R.string.context_unblockads));
                        add(Integer.valueOf(R.string.context_clearhosts));
                    }
                }, true));
            } else {
                arrayList.add(new C3036(R.string.toolbar_adfree, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.10
                    {
                        add(Integer.valueOf(R.string.context_disable_google_ads));
                        add(Integer.valueOf(R.string.context_blockads));
                        add(Integer.valueOf(R.string.context_unblockads));
                        add(Integer.valueOf(R.string.context_clearhosts));
                    }
                }, true));
            }
        }
        arrayList.add(new C3036(R.string.remove_all_saved_purchases, new ArrayList(), true));
        if (C3069.f9268) {
            arrayList.add(new C3036(R.string.dirbinder, new ArrayList(), true));
            arrayList.add(new C3036(R.string.corepatches, new ArrayList(), true));
            if (XposedUtils.isXposedEnabled()) {
                arrayList.add(new C3036(R.string.xposed_settings, new ArrayList(), true));
            }
            arrayList.add(new C3036(R.string.manage_magisk_module_apps, new ArrayList(), true));
            arrayList.add(new C3036(R.string.mod_market_check, new ArrayList(), true));
            arrayList.add(new C3036(R.string.market_install, new ArrayList(), true));
            arrayList.add(new C3036(R.string.odex_all_system_app, new ArrayList(), true));
            arrayList.add(new C3036(R.string.removefixes, new ArrayList(), true));
            arrayList.add(new C3036(R.string.cleardalvik, new ArrayList(), true));
        }
        if (C3069.f9334.booleanValue() && XposedUtils.isXposedEnabled()) {
            arrayList.add(new C3036(R.string.xposed_settings, new ArrayList(), true));
        }
        if (C3069.f9284 < 19 || C3069.f9268) {
            arrayList.add(new C3036(R.string.set_default_to_install, new ArrayList<Integer>() { // from class: ru.aaaaabai.installer.MainActivity.12
                {
                    add(Integer.valueOf(R.string.set_default_to_install_auto));
                    add(Integer.valueOf(R.string.set_default_to_install_internal_memory));
                    add(Integer.valueOf(R.string.set_default_to_install_sdcard));
                }
            }, true));
        }
        if (C3069.f9268) {
            arrayList.add(new C3036(R.string.reboot_to_bootloader, new ArrayList(), true));
            arrayList.add(new C3036(R.string.reboot_to_recovery, new ArrayList(), true));
            arrayList.add(new C3036(R.string.reboot, new ArrayList(), true));
        }
        try {
            if (C3069.f9321 == null) {
                C3069.f9321 = new C3037(this, C3069.m8088().getInt("viewsize", 0), new ArrayList());
            }
            C3037 c3037 = C3069.f9321;
            if (c3037 != null) {
                c3037.m8060(arrayList);
                C3069.f9230.m8227();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
