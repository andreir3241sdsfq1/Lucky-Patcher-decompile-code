package p085;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.provider.Settings;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import p037.C2604;
import ru.aaaaabai.installer.App;
import ru.aaaaabai.installer.PkgName;

/* JADX INFO: renamed from: ʾˈ.ˏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3034 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f9146;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Pattern f9147;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private SharedPreferences f9148;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private ArrayList<String> f9149;

    public C3034() {
        String packageName = C3069.m8089().getPackageName();
        this.f9146 = packageName;
        this.f9147 = Pattern.compile(String.format("(.*)E\\/AndroidRuntime\\(\\s*\\d+\\)\\:\\s*at\\s%s.*", packageName.replace(".", "\\.")));
        C3069.m8089();
        this.f9148 = C3069.m8089().getSharedPreferences("LogCollector", 0);
        this.f9149 = new ArrayList<>();
        this.f9148.edit().clear().commit();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m8055(List<String> list, String str, String str2, String[] strArr, boolean z) {
        list.clear();
        ArrayList arrayList = new ArrayList();
        String str3 = str == null ? "time" : str;
        arrayList.add("-v");
        arrayList.add(str3);
        if (str2 != null) {
            arrayList.add("-b");
            arrayList.add(str2);
        }
        if (strArr != null) {
            Collections.addAll(arrayList, strArr);
        }
        try {
            if (!C3069.f9268 || z) {
                C3069.m8102("Collect logs no root.");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("logcat");
                arrayList2.add("-d");
                arrayList2.addAll(arrayList);
                String[] strArr2 = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                if (C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath())) {
                    strArr2 = new String[]{"logcat", "-d", "System.out:*", "*:S"};
                }
                Process processExec = Runtime.getRuntime().exec(strArr2);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        list.add(line);
                    }
                }
                processExec.destroy();
                bufferedReader.close();
            } else {
                Process processExec2 = Runtime.getRuntime().exec("su");
                DataOutputStream dataOutputStream = new DataOutputStream(processExec2.getOutputStream());
                DataInputStream dataInputStream = new DataInputStream(processExec2.getErrorStream());
                byte[] bArr = new byte[dataInputStream.available()];
                dataInputStream.read(bArr);
                C3069.m8102(new String(bArr));
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec2.getInputStream()));
                if (C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath())) {
                    dataOutputStream.writeBytes("logcat -d System.out:* *:S\n");
                } else {
                    dataOutputStream.writeBytes("logcat -d -v time\n");
                }
                dataOutputStream.flush();
                dataOutputStream.close();
                while (true) {
                    try {
                        try {
                            String line2 = bufferedReader2.readLine();
                            if (line2 == null) {
                                break;
                            } else {
                                list.add(line2);
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                bufferedReader2.close();
                processExec2.destroy();
                C3069.m8102("Collect logs no root.");
                list.add("\n\n\n*********************************** NO ROOT *******************************************************\n\n\n");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("logcat");
                arrayList3.add("-d");
                arrayList3.addAll(arrayList);
                String[] strArr3 = (String[]) arrayList3.toArray(new String[arrayList3.size()]);
                if (C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath())) {
                    strArr3 = new String[]{"logcat", "-d", "System.out:*", "*:S"};
                }
                Process processExec3 = Runtime.getRuntime().exec(strArr3);
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(processExec3.getInputStream()));
                while (true) {
                    String line3 = bufferedReader3.readLine();
                    if (line3 == null) {
                        break;
                    } else {
                        list.add(line3);
                    }
                }
                processExec3.destroy();
                bufferedReader3.close();
            }
            if (list.size() != 0) {
                return;
            }
            Process processExec4 = Runtime.getRuntime().exec("su");
            DataOutputStream dataOutputStream2 = new DataOutputStream(processExec4.getOutputStream());
            DataInputStream dataInputStream2 = new DataInputStream(processExec4.getErrorStream());
            byte[] bArr2 = new byte[dataInputStream2.available()];
            dataInputStream2.read(bArr2);
            C3069.m8102(new String(bArr2));
            BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(processExec4.getInputStream()));
            if (C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath())) {
                dataOutputStream2.writeBytes("logcat -d System.out:* *:S\n");
            } else {
                dataOutputStream2.writeBytes("logcat -d\n");
            }
            dataOutputStream2.flush();
            dataOutputStream2.close();
            while (true) {
                String line4 = bufferedReader4.readLine();
                if (line4 == null) {
                    processExec4.destroy();
                    bufferedReader4.close();
                    return;
                }
                list.add(line4);
            }
            e.printStackTrace();
        } catch (IOException unused) {
            Process processExec5 = Runtime.getRuntime().exec("su");
            DataOutputStream dataOutputStream3 = new DataOutputStream(processExec5.getOutputStream());
            DataInputStream dataInputStream3 = new DataInputStream(processExec5.getErrorStream());
            byte[] bArr3 = new byte[dataInputStream3.available()];
            dataInputStream3.read(bArr3);
            C3069.m8102(new String(bArr3));
            BufferedReader bufferedReader5 = new BufferedReader(new InputStreamReader(processExec5.getInputStream()));
            if (C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath())) {
                dataOutputStream3.writeBytes("logcat -d System.out:* *:S\n");
            } else {
                dataOutputStream3.writeBytes("logcat -d\n");
            }
            dataOutputStream3.flush();
            dataOutputStream3.close();
            while (true) {
                String line5 = bufferedReader5.readLine();
                if (line5 == null) {
                    processExec5.destroy();
                    return;
                }
                list.add(line5);
            }
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String m8056() {
        return String.format("Carrier:%s\nModel:%s\nFirmware:%s\n", Build.BRAND, Build.MODEL, Build.VERSION.RELEASE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m8057(android.content.Context r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p085.C3034.m8057(android.content.Context, boolean):boolean");
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m8058(Context context, String str, String str2, String str3) {
        if (C2604.m7156() == 32) {
            File file = new File(C3069.f9236 + "/Log/error_log.txt");
            Uri uriM1547 = Uri.parse("file://");
            try {
                ZipFile zipFile = new ZipFile(C3069.f9236 + "/Log/error_log.zip");
                ZipParameters zipParameters = new ZipParameters();
                zipParameters.setCompressionMethod(8);
                zipParameters.setCompressionLevel(5);
                zipFile.addFile(file, zipParameters);
                uriM1547 = Uri.parse("file://" + C3069.f9236 + "/Log/error_log.zip");
                if (C3069.f9284 >= 24) {
                    uriM1547 = FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", new File(C3069.f9236 + "/Log/error_log.zip"));
                }
            } catch (ZipException e) {
                e.printStackTrace();
            } catch (Exception unused) {
            }
            String str4 = C2604.m7015("/system/bin/dalvikvm") ? "/system/bin/dalvikvm" : "not found";
            if (C2604.m7015("/system/bin/dalvikvm32")) {
                str4 = "/system/bin/dalvikvm32";
            }
            String str5 = C3069.f9236.startsWith(C3069.f9244.getDir("sdcard", 0).getAbsolutePath()) ? "Email contain error_log.txt with bugs by Lucky Patcher! Please describe the Problem and tap to send email.\n\n\n" + C2604.m7034() + "\nRoot:" + C3069.f9268 + "\nRuntime: " + C2604.m7055() + "\nDeviceID: " + Settings.Secure.getString(C3069.m8089().getContentResolver(), "android_id") + "\n" + Build.BOARD + "\n" + Build.BRAND + "\n" + Build.CPU_ABI + "\n" + Build.DEVICE + "\n" + Build.DISPLAY + "\n" + Build.FINGERPRINT + "\nLucky Patcher ver: " + C3069.f9258 + "\nLP files directory: " + C3069.f9236 + "\ndalvikvm file:" + str4 + "\n\n" : "Email contain error_log.txt with bugs by Lucky Patcher! Please describe the Problem and tap to send email.\n\n\n" + C2604.m7034() + "\nRoot:" + C3069.f9268 + "\nRuntime: " + C2604.m7055() + "\nDeviceID: " + Settings.Secure.getString(C3069.m8089().getContentResolver(), "android_id") + "\n" + Build.BOARD + "\n" + Build.BRAND + "\n" + Build.CPU_ABI + "\n" + Build.DEVICE + "\n" + Build.DISPLAY + "\n" + Build.FINGERPRINT + "\nLucky Patcher ver: " + C3069.f9258 + "\nLP files directory: " + C3069.f9236 + "\ndalvikvm file:" + str4 + "\n\n";
            try {
                for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
                    str5 = str5 + "\n" + entry.getKey() + ":" + entry.getValue();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            intent.putExtra("android.intent.extra.TEXT", str5);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.add(uriM1547);
            File file2 = new File(App.instance.getDir("error_log", 0).getAbsolutePath() + "/Log/Exception." + C3069.f9258 + ".txt");
            File file3 = new File(C3069.f9236 + "/Log/Exception." + C3069.f9258 + ".txt");
            if (file2.exists()) {
                C2604.m6986(file2, file3);
                file2.delete();
            }
            if (file3.exists()) {
                if (C3069.f9284 >= 24) {
                    arrayList.add(FileProvider.m1547(C3069.f9244, PkgName.getPkgName() + ".provider", file3));
                } else {
                    arrayList.add(Uri.fromFile(file3));
                }
            }
            intent.addFlags(1);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            try {
                C3069.f9244.startActivity(Intent.createChooser(intent, "Send mail"));
            } catch (RuntimeException e3) {
                e3.printStackTrace();
            }
        }
    }
}
