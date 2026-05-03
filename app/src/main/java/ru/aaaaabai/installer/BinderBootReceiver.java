package ru.aaaaabai.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.widgets.Widget3;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import p037.C2604;
import p085.C3069;

/* JADX INFO: loaded from: classes.dex */
public class BinderBootReceiver extends BroadcastReceiver {
    public static Context contextB;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        C3069.m8102("LuckyPatcher Intent: " + intent.toString());
        contextB = context;
        C3069.m8098(context);
        if (!C3069.f9268) {
            return;
        }
        if (intent.getAction().equals("android.intent.action.MEDIA_SCANNER_FINISHED") || intent.getAction().equals("android.intent.action.MEDIA_MOUNTED")) {
            new Thread(new Runnable() { // from class: ru.aaaaabai.installer.BinderBootReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    FileInputStream fileInputStream;
                    BufferedReader bufferedReader;
                    File file = new File(context.getDir("binder", 0) + "/bind.txt");
                    if (!file.exists() || file.length() <= 0) {
                        return;
                    }
                    C3069.m8102("LuckyPatcher binder start!");
                    try {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        fileInputStream = new FileInputStream(file);
                        bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                    } catch (FileNotFoundException unused) {
                        C3069.m8102("Not found bind.txt");
                    } catch (IOException e) {
                        C3069.m8102("" + e);
                    }
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split(";");
                        if (strArrSplit.length == 2) {
                            C2604.m7314("mount", "-o bind '" + strArrSplit[0] + "' '" + strArrSplit[1] + "'", strArrSplit[0], strArrSplit[1]);
                        }
                        C3069.f9278 = false;
                    }
                    Intent intent2 = new Intent(context, (Class<?>) Widget3.class);
                    intent2.setAction(Widget3.f4829);
                    context.sendBroadcast(intent2);
                    fileInputStream.close();
                    C3069.f9278 = false;
                }
            }).start();
            C3069.f9278 = true;
        }
        if (!intent.getAction().equals("android.intent.action.BOOT_COMPLETED")) {
            return;
        }
        File file = new File(context.getDir("binder", 0) + "/bind.txt");
        if (!file.exists() || file.length() <= 0) {
            return;
        }
        C3069.m8102("LuckyPatcher binder start!");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    Intent intent2 = new Intent(context, (Class<?>) Widget3.class);
                    intent2.setAction(Widget3.f4829);
                    context.sendBroadcast(intent2);
                    fileInputStream.close();
                    return;
                }
                String[] strArrSplit = line.split(";");
                if (strArrSplit.length == 2) {
                    C2604.m7314("mount", "-o bind '" + strArrSplit[0] + "' '" + strArrSplit[1] + "'", strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (FileNotFoundException unused) {
            C3069.m8102("Not found bind.txt");
        } catch (IOException e) {
            C3069.m8102("" + e);
        }
    }
}
