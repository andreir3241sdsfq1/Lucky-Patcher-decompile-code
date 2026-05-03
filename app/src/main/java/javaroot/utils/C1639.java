package javaroot.utils;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import java.io.File;
import java.io.PrintStream;
import p037.C2604;

/* JADX INFO: renamed from: javaroot.utils.ʻˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1639 {

    /* JADX INFO: renamed from: javaroot.utils.ʻˋ$ʻ, reason: contains not printable characters */
    class C1640 {
        C1640() {
        }
    }

    public static void main(String[] strArr) {
        String strM7346;
        String string;
        String str;
        String str2 = "/mnt/sdcard";
        String str3 = "path";
        C2604.m7291(new C1640());
        String str4 = strArr[0];
        String str5 = strArr[1];
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            strM7346 = new C2604("asd").m7346(new File("/data/data/com.maxmpz.audioplayer/"), "folders.db");
        } catch (Exception e) {
            sQLiteDatabaseOpenDatabase.close();
            e.printStackTrace();
        }
        if (strM7346.equals("")) {
            System.out.println("SU Java-Code Running!\nYou must run Poweramp before patch!\nRun Poweramp and apply custom patch again!\n\nGood Luck!\nSaNX@forpda.ru");
        } else {
            C2604.m7243("chmod", "777", strM7346);
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(strM7346, null, 0);
            Cursor cursorQuery = sQLiteDatabaseOpenDatabase.query("storages", new String[]{"_id", "path", "path_hash", "updated_at"}, null, null, null, null, null);
            cursorQuery.moveToFirst();
            while (true) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex(str3));
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    try {
                        if (string.length() < 4) {
                            string = Environment.getExternalStorageDirectory().getAbsolutePath();
                        }
                        System.out.println("2 " + string);
                    } catch (Exception unused) {
                        string = Environment.getExternalStorageDirectory().getAbsolutePath();
                        System.out.println("3 " + string);
                    }
                    if (string == null) {
                        string = str2;
                    }
                    sQLiteDatabaseOpenDatabase.execSQL("UPDATE storages SET path='" + string + "',path_hash='" + str4 + "',updated_at='" + System.currentTimeMillis() + "'");
                    System.out.println("Add info");
                    str2 = str2;
                    str3 = str3;
                } catch (Exception unused2) {
                    str = str2;
                    cursorQuery.close();
                }
                sQLiteDatabaseOpenDatabase.close();
                e.printStackTrace();
                C2604.m7016();
            }
            cursorQuery.close();
            str = str2;
            String str6 = string == null ? str : string;
            PrintStream printStream = System.out;
            printStream.println("4 " + str6);
            sQLiteDatabaseOpenDatabase.execSQL("UPDATE storages SET path='" + str6 + "',path_hash='" + str4 + "',updated_at='" + System.currentTimeMillis() + "'");
            printStream.println("Add info");
        }
        sQLiteDatabaseOpenDatabase.close();
        C2604.m7243("chmod", "644", strM7346);
        C2604.m7016();
    }
}
