package p086;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.xposed.XposedUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import javaroot.utils.C1643;
import javaroot.utils.C1734;
import net.lingala.zip4j.util.InternalZipConstants;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.json.JSONException;
import org.json.JSONObject;
import p037.C2604;
import p038.C2692;
import p042.C2735;
import p085.C3006;
import p085.C3025;
import p085.C3028;
import p085.C3029;
import p085.C3030;
import p085.C3033;
import p085.C3069;
import p085.C3590;
import p085.C3591;
import p085.C3592;
import ru.aaaaabai.installer.MainActivity;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʾˉ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3619 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int f10162 = 255;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public ArrayAdapter f10163 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Dialog f10164 = null;

    /* JADX INFO: renamed from: ʾˉ.ʼ$ʻ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3620 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10165;

        /* JADX INFO: renamed from: ʾˉ.ʼ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC3621 implements Runnable {
            RunnableC3621() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String str = null;
                try {
                    str = C2604.m7015("/data/system/packages.xml") ? "/data/system/packages.xml" : null;
                } catch (Exception e) {
                    C3069.m8102("LuckyPatcher (Get packages.xml Error): " + e);
                }
                try {
                    str = C2604.m7015("/dbdata/system/packages.xml") ? "/dbdata/system/packages.xml" : str;
                } catch (Exception e2) {
                    C3069.m8102("LuckyPatcher (Get packages.xml Error): " + e2);
                }
                try {
                    C2604.m7103(str).equals("");
                } catch (Exception unused) {
                }
                C2604.m6988(C3069.f9230.mo1909().getDir("packages", 0).getAbsolutePath() + "/packages.xml", str, false, false);
                C2604.m7242("chmod 777 " + str);
                C2604.m7242("chown 1000.1000 " + str);
                C2604.m7242("chown 1000:1000 " + str);
                C3069.f9237.m8278(DialogInterfaceOnClickListenerC3620.this.f10165.f10070).f10084 = true;
                C3069.m8088().edit().putBoolean(C3069.f9237.m8278(DialogInterfaceOnClickListenerC3620.this.f10165.f10070).f10070, true).commit();
                C2604.m7220();
                C2604.m7242("killall -9 zygote");
            }
        }

        DialogInterfaceOnClickListenerC3620(C3591 c3591) {
            this.f10165 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String str = C3069.f9219;
            C3069.m8116(new RunnableC3621());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ʼ, reason: contains not printable characters */
    class C3622 implements AdapterView.OnItemClickListener {
        C3622() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            String str = C3069.f9219;
            C3069.m8111(26);
            C3069.f9230.m8208(C3069.f9238, ((C3033) C3069.f9248.getItem(i)).f9141);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ʽ, reason: contains not printable characters */
    class C3623 implements AdapterView.OnItemClickListener {
        C3623() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3069.f9230.m8209((C3033) C3069.f9248.getItem(i));
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ʾ, reason: contains not printable characters */
    class RunnableC3624 implements Runnable {
        RunnableC3624() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (String str : C2604.m7131()) {
                try {
                    C2604.m7026(str + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9344);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ʿ, reason: contains not printable characters */
    class C3625 implements AdapterView.OnItemClickListener {
        C3625() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3030 c3030 = (C3030) C3619.this.f10163.getItem(i);
            C3069.m8102("" + c3030.f9130);
            if (c3030.f9130) {
                c3030.f9130 = false;
            } else {
                c3030.f9130 = true;
            }
            C3069.m8102("" + ((C3030) C3619.this.f10163.getItem(i)).f9130);
            C3619.this.f10163.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˆ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3626 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f10172;

        /* JADX INFO: renamed from: ʾˉ.ʼ$ˆ$ʻ, reason: contains not printable characters */
        class RunnableC3627 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ʼ$ˆ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3628 implements Runnable {

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                final /* synthetic */ JSONObject f10175;

                RunnableC3628(JSONObject jSONObject) {
                    this.f10175 = jSONObject;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.m8102("write:" + this.f10175.toString());
                    String strM7449 = C2735.m7449(this.f10175.toString().getBytes());
                    if (C3069.f9268) {
                        new C2604("").m7366(C3069.f9269 + C1734.class.getName() + " " + strM7449);
                    }
                    if (C3069.f9334.booleanValue()) {
                        C1734.main(new String[]{strM7449});
                    }
                }
            }

            RunnableC3627() {
            }

            @Override // java.lang.Runnable
            public void run() {
                long length;
                int count = C3619.this.f10163.getCount();
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < count; i++) {
                    C3030 c3030 = (C3030) C3619.this.f10163.getItem(i);
                    C3069.m8102("" + c3030.f9130);
                    if (i == 0) {
                        try {
                            jSONObject.put("patch1", c3030.f9130);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    if (i == 1) {
                        try {
                            jSONObject.put("patch2", c3030.f9130);
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (i == 2) {
                        try {
                            jSONObject.put("patch3", c3030.f9130);
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (i == 3) {
                        try {
                            PackageInfo packageInfoM7106 = C2604.m7106("com.android.vending", 0);
                            if (packageInfoM7106 != null) {
                                try {
                                    length = new File(C2604.m7108(packageInfoM7106.applicationInfo.sourceDir, false)).length();
                                } catch (Exception unused) {
                                    length = 0;
                                }
                                if (length <= 1048576 && length != 0) {
                                    try {
                                        new C2604("").m7366(C3069.f9269 + C1643.class.getName() + " " + packageInfoM7106.applicationInfo.sourceDir + " " + C3069.f9235 + " " + String.valueOf(packageInfoM7106.applicationInfo.uid) + " recovery");
                                        C2604.m7201(true);
                                        C2604.m7203(true);
                                        C2604.m7198("com.android.vending");
                                    } catch (Exception e4) {
                                        e4.printStackTrace();
                                    }
                                }
                            }
                            jSONObject.put("patch4", c3030.f9130);
                        } catch (JSONException e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (i == 4) {
                        try {
                            jSONObject.put("hide", c3030.f9130);
                        } catch (JSONException e6) {
                            e6.printStackTrace();
                        }
                    }
                }
                try {
                    jSONObject.put("module_on", DialogInterfaceOnClickListenerC3626.this.f10172.isChecked());
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
                C3069.m8116(new RunnableC3628(jSONObject));
            }
        }

        DialogInterfaceOnClickListenerC3626(CheckBox checkBox) {
            this.f10172 = checkBox;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C3069.m8116(new RunnableC3627());
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˈ, reason: contains not printable characters */
    class C3629 implements CompoundButton.OnCheckedChangeListener {
        C3629() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                C2604.m7303(C3069.f9351);
            } else {
                C2604.m7301(C3069.f9351);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˉ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3630 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ CheckBox f10178;

        DialogInterfaceOnClickListenerC3630(CheckBox checkBox) {
            this.f10178 = checkBox;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.f10178.isChecked()) {
                C2604.m7303(C3069.f9351);
            } else {
                C2604.m7301(C3069.f9351);
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˊ, reason: contains not printable characters */
    class C3631 implements AdapterView.OnItemClickListener {
        C3631() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3591 c3591 = (C3591) C3069.f9252.getItem(i);
            if (c3591.f10070.equals(C2604.m7144(R.string.android_patches_for_bootlist))) {
                C2604.m7302();
            } else {
                try {
                    C3069.m8092().getPackageInfo(c3591.f10070, ItemType.CLASS_DATA_ITEM);
                    int i2 = 0;
                    while (true) {
                        C3591[] c3591Arr = C3069.f9237.f10103;
                        if (i2 >= c3591Arr.length) {
                            break;
                        }
                        if (c3591Arr[i2].f10070.equals(c3591.f10070)) {
                            C3591 c35912 = C3069.f9237.f10103[i2];
                            c35912.f10076 = false;
                            c35912.f10077 = false;
                            if (c35912.f10078) {
                                if (new File(C3069.f9230.mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9237.f10103[i2].f10070).exists()) {
                                    new File(C3069.f9230.mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + C3069.f9237.f10103[i2].f10070).delete();
                                }
                                C3069.f9237.f10103[i2].f10078 = false;
                            }
                            C3592 c3592 = C3069.f9237;
                            C3591 c35913 = c3592.f10103[i2];
                            c35913.f10079 = false;
                            c3592.m8280(c35913);
                        }
                        i2++;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    if (new File(C3069.f9230.mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + c3591.f10070).exists()) {
                        new File(C3069.f9230.mo1909().getDir("bootlist", 0) + InternalZipConstants.ZIP_FILE_SEPARATOR + c3591.f10070).delete();
                    }
                }
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (true) {
                    C3591[] c3591Arr2 = C3069.f9237.f10103;
                    if (i3 >= c3591Arr2.length) {
                        break;
                    }
                    C3591 c35914 = c3591Arr2[i3];
                    if (c35914.f10076 || c35914.f10078 || c35914.f10077 || c35914.f10079) {
                        sb.append(c35914.f10070);
                        if (C3069.f9237.f10103[i3].f10076) {
                            sb.append("%ads");
                        }
                        if (C3069.f9237.f10103[i3].f10077) {
                            sb.append("%lvl");
                        }
                        if (C3069.f9237.f10103[i3].f10078) {
                            sb.append("%custom");
                        }
                        if (C3069.f9237.f10103[i3].f10079) {
                            sb.append("%object");
                        }
                        sb.append(",");
                    }
                    i3++;
                }
                sb.append("\n");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(C3069.f9230.mo1909().getDir("bootlist", 0) + "/bootlist"));
                    fileOutputStream.write(sb.toString().getBytes());
                    fileOutputStream.close();
                } catch (FileNotFoundException | Exception unused2) {
                }
            }
            C3069.f9237.notifyDataSetChanged();
            C3069.m8102("asd1");
            C3069.m8120(3);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˎ, reason: contains not printable characters */
    class C3633 implements AdapterView.OnItemClickListener {
        C3633() {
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

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˏ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3634 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʾˉ.ʼ$ˏ$ʻ, reason: contains not printable characters */
        class AsyncTaskC3635 extends AsyncTask<Void, Void, Boolean> {
            AsyncTaskC3635() {
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                String str = C3069.f9219;
                C3069.m8120(3255);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Boolean doInBackground(Void... voidArr) {
                return Boolean.valueOf(C3069.f9272.m8057(C3069.f9230.mo1909(), true));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                String str = C3069.f9219;
                C3069.m8111(3255);
                if (!bool.booleanValue()) {
                    C3069.m8120(3535122);
                    return;
                }
                C3069.f9272.m8058(C3069.f9230.mo1909(), "lp.chelpus@gmail.com", "Error Log " + C3069.f9258, "Lucky Patcher " + C2604.m7107(C3069.f9230.mo1909().getPackageName()));
            }
        }

        DialogInterfaceOnClickListenerC3634() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            new AsyncTaskC3635().execute(new Void[0]);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˑ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3636 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3636() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<String> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < C3069.f9250.getCount(); i2++) {
                C3590 item = C3069.f9250.getItem(i2);
                if (!item.f10069 && !item.f10068.contains("chelpus_")) {
                    arrayList.add(item.f10068);
                }
                if (item.f10069 && item.f10068.startsWith("chelpa_per_")) {
                    arrayList.add(item.f10068.replace("chelpa_per_", ""));
                    C3069.m8102(item.f10068.replace("chelpa_per_", ""));
                }
                if (!item.f10069 && item.f10068.contains("chelpus_") && !item.f10068.contains("disabled_")) {
                    arrayList2.add(item.f10068.replace("chelpus_", ""));
                    C3069.m8102("" + item.f10068.replace("chelpus_", ""));
                }
                if (item.f10069 && item.f10068.contains("chelpus_disabled_")) {
                    arrayList2.add(item.f10068.replace("chelpus_", ""));
                    C3069.m8102("" + item.f10068.replace("chelpus_", ""));
                }
            }
            C2692 c2692 = new C2692();
            c2692.f7275 = arrayList;
            c2692.f7276 = arrayList2;
            c2692.f7309 = true;
            c2692.f7338 = true;
            if (!C3069.f9267.equals("")) {
                c2692.f7323 = new File(C3069.f9267);
            }
            C3069.m8113(C3069.f9238, c2692);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$י, reason: contains not printable characters */
    class C3637 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10186;

        C3637(C3591 c3591) {
            this.f10186 = c3591;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3590 item = C3069.f9250.getItem(i);
            if (item.f10069) {
                new C2604("").m7366("pm disable '" + this.f10186.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + item.f10068 + "'");
            } else {
                new C2604("").m7366("pm enable '" + this.f10186.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + item.f10068 + "'");
            }
            if (C3069.m8092().getComponentEnabledSetting(new ComponentName(this.f10186.f10070, item.f10068)) == 2) {
                item.f10069 = false;
            } else {
                item.f10069 = true;
            }
            C3069.f9250.notifyDataSetChanged();
            this.f10186.f10084 = true;
            C3069.f9237.m8280(C3069.f9238);
            C3069.m8088().edit().putBoolean(this.f10186.f10070, true).commit();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ـ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3638 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10188;

        /* JADX INFO: renamed from: ʾˉ.ʼ$ـ$ʻ, reason: contains not printable characters */
        class RunnableC3639 implements Runnable {
            RunnableC3639() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2604.m7198(C3069.m8089().getPackageManager().getPackageInfo(DialogInterfaceOnClickListenerC3638.this.f10188.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.processName);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                C2604.m7289(DialogInterfaceOnClickListenerC3638.this.f10188.f10070);
            }
        }

        DialogInterfaceOnClickListenerC3638(C3591 c3591) {
            this.f10188 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(this.f10188.f10070);
                if (C3069.f9268) {
                    new Thread(new RunnableC3639()).start();
                } else {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(launchIntentForPackage);
                    }
                }
            } catch (Exception unused) {
                Toast.makeText(C3069.f9230.mo1909(), C2604.m7144(R.string.error_launch), 1).show();
            }
            C3069.m8111(29);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ٴ, reason: contains not printable characters */
    class C3640 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10191;

        C3640(ArrayList arrayList) {
            this.f10191 = arrayList;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C3029 item = C3069.f9251.getItem(i);
            if (!item.f9128) {
                if (item.f9122) {
                    item.f9122 = false;
                } else {
                    item.f9122 = true;
                }
            }
            this.f10191.add(item);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ᐧ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3641 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ ArrayList f10193;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10194;

        /* JADX INFO: renamed from: ʾˉ.ʼ$ᐧ$ʻ, reason: contains not printable characters */
        class RunnableC3642 implements Runnable {

            /* JADX INFO: renamed from: ʾˉ.ʼ$ᐧ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3643 implements Runnable {
                RunnableC3643() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C3069.f9251.notifyDataSetChanged();
                    DialogInterfaceOnClickListenerC3641.this.f10194.f10084 = true;
                    C3069.f9237.m8280(C3069.f9238);
                    C3069.m8088().edit().putBoolean(DialogInterfaceOnClickListenerC3641.this.f10194.f10070, true).commit();
                }
            }

            RunnableC3642() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = DialogInterfaceOnClickListenerC3641.this.f10193;
                if (arrayList != null && arrayList.size() > 0) {
                    for (C3029 c3029 : DialogInterfaceOnClickListenerC3641.this.f10193) {
                        boolean z = c3029.f9128;
                        if (!z && c3029.f9122) {
                            new C2604("").m7366("pm enable '" + DialogInterfaceOnClickListenerC3641.this.f10194.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + c3029.f9121 + "'");
                        } else if (!z) {
                            new C2604("").m7366("pm disable '" + DialogInterfaceOnClickListenerC3641.this.f10194.f10070 + InternalZipConstants.ZIP_FILE_SEPARATOR + c3029.f9121 + "'");
                        }
                    }
                }
                C3069.m8114(new RunnableC3643());
            }
        }

        DialogInterfaceOnClickListenerC3641(ArrayList arrayList, C3591 c3591) {
            this.f10193 = arrayList;
            this.f10194 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                C3069.m8116(new RunnableC3642());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ᴵ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3644 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3644() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                dialogInterface.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ᵎ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3645 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ C3591 f10199;

        /* JADX INFO: renamed from: ʾˉ.ʼ$ᵎ$ʻ, reason: contains not printable characters */
        class RunnableC3646 implements Runnable {
            RunnableC3646() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2604.m7198(C3069.m8089().getPackageManager().getPackageInfo(DialogInterfaceOnClickListenerC3645.this.f10199.f10070, ItemType.CLASS_DATA_ITEM).applicationInfo.processName);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                C2604.m7289(DialogInterfaceOnClickListenerC3645.this.f10199.f10070);
            }
        }

        DialogInterfaceOnClickListenerC3645(C3591 c3591) {
            this.f10199 = c3591;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                Intent launchIntentForPackage = C3069.m8092().getLaunchIntentForPackage(this.f10199.f10070);
                if (C3069.f9268) {
                    new Thread(new RunnableC3646()).start();
                } else {
                    MainActivity mainActivity = C3069.f9244;
                    if (mainActivity != null) {
                        mainActivity.startActivity(launchIntentForPackage);
                    }
                }
            } catch (Exception unused) {
                Toast.makeText(C3069.f9230.mo1909(), C2604.m7144(R.string.error_launch), 1).show();
            }
            try {
                dialogInterface.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            String str = C3069.f9219;
            C3069.m8111(31);
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ᵔ, reason: contains not printable characters */
    class C3647 implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: ʾˉ.ʼ$ᵔ$ʻ, reason: contains not printable characters */
        class RunnableC3648 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ int f10203;

            /* JADX INFO: renamed from: ʾˉ.ʼ$ᵔ$ʻ$ʻ, reason: contains not printable characters */
            class RunnableC3649 implements Runnable {
                RunnableC3649() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str = C3069.f9219;
                    C3069.m8111(10);
                    C3069.m8120(10);
                }
            }

            RunnableC3648(int i) {
                this.f10203 = i;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                C3069.f9230.m8169(C3069.f9238, C3069.f9250.getItem(this.f10203));
                C3069.f9230.m8157();
                C3069.m8114(new RunnableC3649());
            }
        }

        C3647() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            String str = C3069.f9219;
            C3069.m8116(new RunnableC3648(i));
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ᵢ, reason: contains not printable characters */
    public class C3650 implements Comparator<C3591> {
        public C3650() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(C3591 c3591, C3591 c35912) {
            if (c3591 == null || c35912 == null) {
                throw new ClassCastException();
            }
            boolean z = c3591.f10073;
            if (!z && !c35912.f10073) {
                return c3591.toString().compareToIgnoreCase(c35912.toString());
            }
            int iCompareTo = Boolean.valueOf(z).compareTo(Boolean.valueOf(c35912.f10073));
            return iCompareTo == 0 ? c3591.toString().compareToIgnoreCase(c35912.toString()) : iCompareTo;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8307() {
        Dialog dialog = this.f10164;
        if (dialog != null) {
            dialog.dismiss();
            this.f10164 = null;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean m8308() {
        Dialog dialog = this.f10164;
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v81, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Dialog m8309() {
        String strM7144;
        int i;
        String strM71442;
        int i2;
        String strM71443;
        int i3;
        C3069.m8102("Create dialog");
        this.f10162 = C3069.f9229;
        C3591 c3591 = C3069.f9238;
        C3069 c3069 = C3069.f9230;
        if (c3069 == null || c3069.mo1909() == null) {
            m8307();
        }
        try {
            C3069.m8102("All Dialog create.");
            ?? r10 = 0;
            switch (C3069.f9229) {
                case 3:
                    C3006 c3006 = new C3006(C3069.f9230.mo1909());
                    C3069.f9230.m8202();
                    C3028 c3028 = new C3028(C3069.f9230.mo1909(), R.layout.bootlistitemview, C3069.m8088().getInt("viewsize", 0), C3069.f9245);
                    C3069.f9252 = c3028;
                    c3028.f9115 = new C3650();
                    try {
                        C3069.f9237.notifyDataSetChanged();
                        break;
                    } catch (Exception e) {
                        C3069.m8102("LuckyPatcher(Bootlist dialog): " + e);
                    }
                    C3069.f9252.notifyDataSetChanged();
                    c3006.m8021(C2604.m7144(R.string.delboot));
                    c3006.m8023(C3069.f9252, new C3631());
                    C3069.m8102("asd2");
                    return c3006.m8006();
                case 10:
                    C3069.f9352 = new ArrayList<>();
                    C3006 c30062 = new C3006(C3069.f9230.mo1909());
                    C3025<C3590> c3025 = C3069.f9250;
                    if (c3025 != null) {
                        c3025.setNotifyOnChange(true);
                        c30062.m8024(true);
                        c30062.m8025(C3069.f9250, new C3647());
                        c30062.m8009(C2604.m7144(R.string.perm_ok), new DialogInterfaceOnClickListenerC3620(c3591));
                    }
                    return c30062.m8006();
                case 21:
                    C3006 c30063 = new C3006(C3069.f9230.mo1909());
                    C3025<C3590> c30252 = C3069.f9250;
                    if (c30252 != null) {
                        c30252.setNotifyOnChange(true);
                        c30063.m8024(true);
                        c30063.m8025(C3069.f9250, new C3633());
                        c30063.m8009(C2604.m7144(R.string.create_perm_ok), new DialogInterfaceOnClickListenerC3636());
                    }
                    return c30063.m8006();
                case 26:
                    C3006 c30064 = new C3006(C3069.f9230.mo1909());
                    ArrayAdapter arrayAdapter = C3069.f9248;
                    if (arrayAdapter != null) {
                        arrayAdapter.setNotifyOnChange(true);
                        c30064.m8023(C3069.f9248, new C3622());
                    }
                    return c30064.m8006();
                case 29:
                    C3006 c30065 = new C3006(C3069.f9230.mo1909());
                    C3025<C3590> c30253 = C3069.f9250;
                    if (c30253 != null) {
                        c30253.setNotifyOnChange(true);
                        c30065.m8024(true);
                        c30065.m8025(C3069.f9250, new C3637(c3591));
                        c30065.m8009(C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3638(c3591));
                    }
                    return c30065.m8006();
                case 31:
                    ArrayList arrayList = new ArrayList();
                    C3006 c30066 = new C3006(C3069.f9230.mo1909());
                    C3025<C3029> c30254 = C3069.f9251;
                    if (c30254 != null) {
                        c30254.setNotifyOnChange(true);
                        c30066.m8024(true);
                        c30066.m8025(C3069.f9251, new C3640(arrayList));
                        c30066.f9067 = true;
                        c30066.m8040(C2604.m7144(R.string.usepatch), new DialogInterfaceOnClickListenerC3641(arrayList, c3591));
                        c30066.m8042(C2604.m7144(R.string.close), new DialogInterfaceOnClickListenerC3644());
                        c30066.m8009(C2604.m7144(R.string.launchbutton), new DialogInterfaceOnClickListenerC3645(c3591));
                    }
                    return c30066.m8006();
                case 37:
                    LinearLayout linearLayout = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.core_patch_result, null);
                    TextView textView = (TextView) linearLayout.findViewById(R.id.textResults);
                    CheckBox checkBox = (CheckBox) linearLayout.findViewById(R.id.CheckBox1);
                    textView.setText(C2604.m7144(R.string.core_only_dalvik_cache_finished));
                    if (C3069.f9351.contains("_patch1")) {
                        if (C3069.f9233.contains("Core patched!") || C3069.f9233.contains("Core 2 patched!")) {
                            String strM71444 = C2604.m7144(R.string.core_patch_apply);
                            ?? Contains = C3069.f9233.contains("Core patched!");
                            ?? r0 = Contains;
                            if (C3069.f9233.contains("Core 2 patched!")) {
                                r0 = Contains + 1;
                            }
                            r10 = r0;
                            strM71443 = strM71444;
                            i3 = -16711936;
                        } else {
                            strM71443 = C2604.m7144(R.string.core_patch_nopatch);
                            i3 = -65536;
                        }
                        textView.append(C2604.m7144(R.string.contextcorepatch1) + " " + r10 + "/2 ");
                        StringBuilder sb = new StringBuilder();
                        sb.append(strM71443);
                        sb.append("\n");
                        textView.append(C2604.m7053(sb.toString(), i3, ""));
                    }
                    if (C3069.f9351.contains("_patch2")) {
                        if (C3069.f9233.contains("Core unsigned install patched!")) {
                            strM71442 = C2604.m7144(R.string.core_patch_apply);
                            i2 = -16711936;
                        } else {
                            strM71442 = C2604.m7144(R.string.core_patch_nopatch);
                            i2 = -65536;
                        }
                        textView.append(C2604.m7144(R.string.contextcorepatch2) + " ");
                        textView.append(C2604.m7053(strM71442 + "\n", i2, ""));
                    }
                    if (C3069.f9351.contains("_patch3")) {
                        if (C3069.f9233.contains("Core4 patched!")) {
                            strM7144 = C2604.m7144(R.string.core_patch_apply);
                            i = -16711936;
                        } else {
                            strM7144 = C2604.m7144(R.string.core_patch_apply);
                            i = -65536;
                        }
                        textView.append(C2604.m7144(R.string.contextcorepatch3) + " ");
                        textView.append(C2604.m7053(strM7144 + "\n", i, ""));
                    }
                    if (C3069.f9351.contains("restore")) {
                        checkBox.setChecked(false);
                        checkBox.setEnabled(false);
                        C2604.m7302();
                        if (C3069.f9233.contains("Core restored!") || C3069.f9233.contains("Core 2 restored!")) {
                            String strM71445 = C2604.m7144(R.string.restored);
                            textView.append(C2604.m7144(R.string.contextcorepatch1) + " ");
                            textView.append(C2604.m7053(strM71445 + "\n", -16711936, ""));
                        }
                        if (C3069.f9233.contains("Core unsigned install restored!")) {
                            String strM71446 = C2604.m7144(R.string.restored);
                            textView.append(C2604.m7144(R.string.contextcorepatch2) + " ");
                            textView.append(C2604.m7053(strM71446 + "\n", -16711936, ""));
                        }
                        if (C3069.f9233.contains("Core4 restored!")) {
                            String strM71447 = C2604.m7144(R.string.restored);
                            textView.append(C2604.m7144(R.string.contextcorepatch3) + " ");
                            textView.append(C2604.m7053(strM71447 + "\n", -16711936, ""));
                        }
                    }
                    textView.append("\n" + C2604.m7144(R.string.core_only_dalvik_cache_end));
                    checkBox.setChecked(false);
                    checkBox.setText(C2604.m7144(R.string.core_result_checkbox));
                    if (checkBox.isChecked()) {
                        C2604.m7303(C3069.f9351);
                    } else {
                        C2604.m7301(C3069.f9351);
                    }
                    checkBox.setOnCheckedChangeListener(new C3629());
                    C3006 c30067 = new C3006(C3069.f9230.mo1909());
                    c30067.m8019(linearLayout);
                    c30067.m8009(C2604.m7144(R.string.ok), new DialogInterfaceOnClickListenerC3630(checkBox)).m8017(R.string.information);
                    return c30067.m8006();
                case 39:
                    LinearLayout linearLayout2 = (LinearLayout) View.inflate(C3069.f9230.mo1909(), R.layout.corepatch_layout, null);
                    CheckBox checkBox2 = (CheckBox) linearLayout2.findViewById(R.id.checkBoxDalvik);
                    JSONObject jSONObjectM7217 = C2604.m7217();
                    if (jSONObjectM7217 == null) {
                        new Thread(new RunnableC3624()).start();
                    }
                    if (jSONObjectM7217 != null) {
                        checkBox2.setChecked(jSONObjectM7217.getBoolean("module_on"));
                    } else {
                        checkBox2.setChecked(true);
                    }
                    if (XposedUtils.isXposedEnabled()) {
                        checkBox2.setEnabled(true);
                        checkBox2.setText(C2604.m7144(R.string.xposed_module_option));
                    } else {
                        checkBox2.setEnabled(false);
                        checkBox2.setChecked(false);
                        checkBox2.setText(C2604.m7144(R.string.xposed_option_off));
                    }
                    checkBox2.setMaxLines(2);
                    C3006 c30068 = new C3006(C3069.f9230.mo1909());
                    ArrayAdapter arrayAdapter2 = this.f10163;
                    if (arrayAdapter2 != null) {
                        arrayAdapter2.setNotifyOnChange(true);
                        ListView listView = (ListView) linearLayout2.findViewById(R.id.coreListView);
                        listView.setAdapter((ListAdapter) this.f10163);
                        listView.setDivider(new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{-1715492012, -4215980, -1715492012}));
                        listView.setDividerHeight(1);
                        if (XposedUtils.isXposedEnabled()) {
                            listView.setOnItemClickListener(new C3625());
                        }
                        c30068.m8019(linearLayout2);
                        if (XposedUtils.isXposedEnabled()) {
                            c30068.m8009(C2604.m7144(R.string.usepatch), new DialogInterfaceOnClickListenerC3626(checkBox2));
                        } else {
                            c30068.m8009(C2604.m7144(R.string.ok), null);
                        }
                    }
                    return c30068.m8006();
                case 42:
                    C3006 c30069 = new C3006(C3069.f9230.mo1909());
                    ArrayAdapter arrayAdapter3 = C3069.f9248;
                    if (arrayAdapter3 != null) {
                        arrayAdapter3.setNotifyOnChange(true);
                        c30069.m8023(C3069.f9248, new C3623());
                    }
                    return c30069.m8006();
                case 3255:
                    ProgressDialog progressDialog = new ProgressDialog(C3069.f9230.mo1909());
                    progressDialog.setTitle("Progress");
                    progressDialog.setMessage(C2604.m7144(R.string.collect_logs));
                    progressDialog.setIndeterminate(true);
                    return progressDialog;
                case 345350:
                case MainActivity.DIALOG_REPORT_FORCE_CLOSE /* 3535788 */:
                    C3006 c300610 = new C3006(C3069.f9230.mo1909());
                    c300610.m8021(C2604.m7144(R.string.warning)).m8036(R.drawable.ic_bolen).m8038(C3069.f9229 == 345350 ? C2604.m7144(R.string.send_logs) : C2604.m7144(R.string.error_detect)).m8009(C2604.m7144(R.string.Yes), new DialogInterfaceOnClickListenerC3634()).m8040(C2604.m7144(R.string.no), new DialogInterfaceOnClickListenerC3632());
                    return c300610.m8006();
                case 3535122:
                    C3006 c300611 = new C3006(C3069.f9230.mo1909());
                    c300611.m8021("Error").m8038(C2604.m7144(R.string.error_collect_logs)).m8040("OK", null);
                    return c300611.m8006();
                default:
                    return null;
            }
        } catch (Exception e2) {
            C3069.m8102("LuckyPatcher (Create Dialog): " + e2);
            e2.printStackTrace();
            C3006 c300612 = new C3006(C3069.f9230.mo1909());
            c300612.m8021("Error").m8038("Sorry...\nShow Dialog - Error...").m8040("OK", null);
            return c300612.m8006();
        }
        C3069.m8102("LuckyPatcher (Create Dialog): " + e2);
        e2.printStackTrace();
        C3006 c3006122 = new C3006(C3069.f9230.mo1909());
        c3006122.m8021("Error").m8038("Sorry...\nShow Dialog - Error...").m8040("OK", null);
        return c3006122.m8006();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8310() {
        if (this.f10164 == null) {
            this.f10164 = m8309();
        }
        Dialog dialog = this.f10164;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* JADX INFO: renamed from: ʾˉ.ʼ$ˋ, reason: contains not printable characters */
    class DialogInterfaceOnClickListenerC3632 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC3632() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }
}
