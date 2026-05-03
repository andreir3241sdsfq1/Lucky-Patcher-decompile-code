package p041;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.util.ArrayList;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: ʼـ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2731 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static String f7634 = "Packages";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Context f7635 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean f7636 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f7637 = false;

    public C2731(Context context) {
        super(context, "BillingRestoreTransactions", (SQLiteDatabase.CursorFactory) null, 48);
        f7635 = context;
        try {
            if (C3069.f9316 == null) {
                C3069.f9316 = getWritableDatabase();
            }
            if (C3069.f9316.isOpen()) {
                onCreate(C3069.f9316);
                return;
            }
            SQLiteDatabase writableDatabase = getWritableDatabase();
            C3069.f9316 = writableDatabase;
            onCreate(writableDatabase);
        } catch (SQLiteException e) {
            e.printStackTrace();
            if ((e.toString().contains("Could not open the database") || e.toString().contains("readonly")) && C3069.f9268) {
                C3069.m8102("LP: Delete bad database.");
                new C2604("").m7366("rm -r /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
                new C2604("").m7366("rm /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + f7634 + " (itemID TEXT PRIMARY KEY, Data TEXT, Signature TEXT, savePurchase INTEGER, autobuy INTEGER);");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C3069.m8102("SQLite onUpgrade " + i + " " + i2);
        try {
            C3069.m8102("SQLite base version is " + sQLiteDatabase.getVersion());
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
            if (cursorRawQuery.moveToFirst()) {
                while (!cursorRawQuery.isAfterLast()) {
                    C3069.m8102("SQL recreate table for version 48.");
                    try {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS '" + cursorRawQuery.getString(0) + "';");
                    } catch (SQLiteException e) {
                        e.printStackTrace();
                    }
                    cursorRawQuery.moveToNext();
                }
            }
            onCreate(sQLiteDatabase);
        } catch (SQLiteException e2) {
            e2.printStackTrace();
            if (e2.toString().contains("Could not open the database") && C3069.f9268) {
                C3069.m8102("LP: Delete bad database.");
                new C2604("").m7366("rm -r /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
                new C2604("").m7366("rm /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C3069.m8102("SQLite onUpgrade " + i + " " + i2);
        try {
            C3069.m8102("SQLite base version is " + sQLiteDatabase.getVersion());
            if (i2 > i) {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
                if (cursorRawQuery.moveToFirst()) {
                    while (!cursorRawQuery.isAfterLast()) {
                        C3069.m8102("SQL add new column for version 48.");
                        try {
                            sQLiteDatabase.execSQL("ALTER TABLE '" + cursorRawQuery.getString(0) + "' ADD COLUMN savePurchase INTEGER;");
                            sQLiteDatabase.execSQL("UPDATE '" + cursorRawQuery.getString(0) + "' SET savePurchase= 1;");
                        } catch (SQLiteException e) {
                            e.printStackTrace();
                        }
                        try {
                            sQLiteDatabase.execSQL("ALTER TABLE '" + cursorRawQuery.getString(0) + "' ADD COLUMN autobuy INTEGER;");
                            sQLiteDatabase.execSQL("UPDATE '" + cursorRawQuery.getString(0) + "' SET autobuy= 0;");
                        } catch (SQLiteException e2) {
                            e2.printStackTrace();
                        }
                        cursorRawQuery.moveToNext();
                    }
                }
                onCreate(sQLiteDatabase);
            } else {
                Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
                if (cursorRawQuery2.moveToFirst()) {
                    while (!cursorRawQuery2.isAfterLast()) {
                        C3069.m8102("SQL recreate table for version 48.");
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS '" + cursorRawQuery2.getString(0) + "';");
                        } catch (SQLiteException e3) {
                            e3.printStackTrace();
                        }
                        cursorRawQuery2.moveToNext();
                    }
                }
            }
            onCreate(sQLiteDatabase);
        } catch (SQLiteException e4) {
            e4.printStackTrace();
            if (e4.toString().contains("Could not open the database") && C3069.f9268) {
                C3069.m8102("LP: Delete bad database.");
                new C2604("").m7366("rm -r /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
                new C2604("").m7366("rm /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7429(String str) {
        try {
            m7432().delete(f7634, "itemID = '" + str + "'", null);
        } catch (Exception e) {
            C3069.m8102("LuckyPatcher-Error: deletePackage " + e);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7430(C2733 c2733) {
        try {
            m7432().delete(f7634, "itemID = '" + c2733.f7642 + "'", null);
        } catch (Exception e) {
            C3069.m8102("LuckyPatcher-Error: deletePackage " + e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public ArrayList<C2733> m7431() {
        ArrayList<C2733> arrayList = new ArrayList<>();
        arrayList.clear();
        try {
            try {
                Cursor cursorQuery = m7432().query(f7634, new String[]{"itemID", "Data", "Signature", "savePurchase", "autobuy"}, null, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.moveToFirst();
                    do {
                        try {
                            try {
                                arrayList.add(new C2733(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("itemID")), cursorQuery.getString(cursorQuery.getColumnIndex("Data")), cursorQuery.getString(cursorQuery.getColumnIndex("Signature")), cursorQuery.getInt(cursorQuery.getColumnIndex("savePurchase")), cursorQuery.getInt(cursorQuery.getColumnIndex("autobuy"))));
                            } catch (IllegalArgumentException unused) {
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                        } catch (Exception unused2) {
                            cursorQuery.close();
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                }
                f7636 = false;
            } catch (Throwable th) {
                f7636 = false;
                C3069.m8102("LuckyPatcher-Error: getPackage " + th);
            }
        } catch (CursorIndexOutOfBoundsException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public SQLiteDatabase m7432() {
        if (C3069.f9316.isOpen()) {
            return C3069.f9316;
        }
        try {
            C3069.f9316 = getWritableDatabase();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return C3069.f9316;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m7433(File file) throws SQLiteException {
        String str;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Object obj;
        boolean z = false;
        z = false;
        C3069.m8102("start import purchases from: " + file.getAbsolutePath());
        Object obj2 = null;
        char c = 1;
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
        try {
            Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
            if (cursorRawQuery.moveToFirst()) {
                while (!cursorRawQuery.isAfterLast()) {
                    String string = cursorRawQuery.getString(z ? 1 : 0);
                    C3069.m8102("table name: " + string);
                    cursorRawQuery.moveToNext();
                    try {
                        m7432().execSQL("CREATE TABLE IF NOT EXISTS '" + string + "' (itemID TEXT PRIMARY KEY, Data TEXT, Signature TEXT, savePurchase INTEGER, autobuy INTEGER);");
                        StringBuilder sb = new StringBuilder();
                        sb.append("'");
                        sb.append(string);
                        sb.append("'");
                        String string2 = sb.toString();
                        String[] strArr = new String[5];
                        strArr[z ? 1 : 0] = "itemID";
                        strArr[c] = "Data";
                        strArr[2] = "Signature";
                        strArr[3] = "savePurchase";
                        strArr[4] = "autobuy";
                        str = string;
                        cursor = cursorRawQuery;
                        sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                        try {
                            Cursor cursorQuery = sQLiteDatabaseOpenDatabase.query(string2, strArr, null, null, null, null, null);
                            if (cursorQuery.getCount() > 0) {
                                cursorQuery.moveToFirst();
                                while (true) {
                                    try {
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("itemID"));
                                        try {
                                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("Data"));
                                            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("Signature"));
                                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("savePurchase"));
                                            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("autobuy"));
                                            try {
                                                C3069.m8102("read item:" + string3);
                                                try {
                                                    try {
                                                        f7637 = true;
                                                        ContentValues contentValues = new ContentValues();
                                                        contentValues.put("itemID", string3);
                                                        contentValues.put("Data", string4);
                                                        contentValues.put("Signature", string5);
                                                        contentValues.put("savePurchase", Integer.valueOf(i));
                                                        contentValues.put("autobuy", Integer.valueOf(i2));
                                                        try {
                                                            m7432().insertOrThrow("'" + str + "'", "itemID", contentValues);
                                                            obj = null;
                                                        } catch (Exception unused) {
                                                            obj = null;
                                                            try {
                                                                m7432().replace("'" + str + "'", null, contentValues);
                                                            } catch (Exception e) {
                                                                e = e;
                                                                try {
                                                                    f7637 = false;
                                                                    C3069.m8102("LuckyPatcher-Error: savePackage " + e);
                                                                } catch (IllegalArgumentException unused2) {
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    e.printStackTrace();
                                                                }
                                                            }
                                                        }
                                                        C3069.m8102("save item:" + string3);
                                                        f7637 = false;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        obj = null;
                                                        C3069.m8102("skip table " + str + " " + th.toString());
                                                        obj2 = obj;
                                                        cursorRawQuery = cursor;
                                                        sQLiteDatabaseOpenDatabase = sQLiteDatabase;
                                                        z = false;
                                                        c = 1;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    obj = null;
                                                }
                                            } catch (IllegalArgumentException unused3) {
                                                obj = null;
                                            } catch (Exception e4) {
                                                e = e4;
                                                obj = null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (IllegalArgumentException unused4) {
                                            obj = obj2;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        obj = obj2;
                                    }
                                    try {
                                        if (cursorQuery.moveToNext()) {
                                            obj2 = obj;
                                        } else {
                                            try {
                                                break;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                C3069.m8102("skip table " + str + " " + th.toString());
                                            }
                                        }
                                    } catch (Exception unused5) {
                                        cursorQuery.close();
                                    }
                                }
                                cursorQuery.close();
                            } else {
                                obj = obj2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            obj = obj2;
                            C3069.m8102("skip table " + str + " " + th.toString());
                            obj2 = obj;
                            cursorRawQuery = cursor;
                            sQLiteDatabaseOpenDatabase = sQLiteDatabase;
                            z = false;
                            c = 1;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = string;
                        cursor = cursorRawQuery;
                        sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                    }
                    obj2 = obj;
                    cursorRawQuery = cursor;
                    sQLiteDatabaseOpenDatabase = sQLiteDatabase;
                    z = false;
                    c = 1;
                }
            }
            f7636 = z;
        } catch (CursorIndexOutOfBoundsException e6) {
            e6.printStackTrace();
        } catch (Throwable th6) {
            f7636 = false;
            C3069.m8102("LuckyPatcher-Error: getPackage " + th6);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m7434(C2733 c2733) throws SQLiteException {
        try {
            f7637 = true;
            ContentValues contentValues = new ContentValues();
            contentValues.put("itemID", c2733.f7642);
            contentValues.put("Data", c2733.f7643);
            contentValues.put("Signature", c2733.f7644);
            contentValues.put("savePurchase", Integer.valueOf(c2733.f7645));
            contentValues.put("autobuy", Integer.valueOf(c2733.f7646));
            try {
                m7432().insertOrThrow(f7634, "itemID", contentValues);
            } catch (Exception unused) {
                m7432().replace(f7634, null, contentValues);
            }
            f7637 = false;
        } catch (Exception e) {
            f7637 = false;
            C3069.m8102("LuckyPatcher-Error: savePackage " + e);
        }
    }

    public C2731(Context context, String str) {
        super(context, "BillingRestoreTransactions", (SQLiteDatabase.CursorFactory) null, 48);
        f7635 = context;
        f7634 = "'" + str + "'";
        try {
            if (C3069.f9316 == null) {
                C3069.f9316 = getWritableDatabase();
            }
            if (C3069.f9316.isOpen()) {
                onCreate(C3069.f9316);
                return;
            }
            SQLiteDatabase writableDatabase = getWritableDatabase();
            C3069.f9316 = writableDatabase;
            onCreate(writableDatabase);
        } catch (SQLiteException e) {
            e.printStackTrace();
            if ((e.toString().contains("Could not open the database") || e.toString().contains("readonly")) && C3069.f9268) {
                C3069.m8102("LP: Delete bad database.");
                new C2604("").m7366("rm -r /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
                new C2604("").m7366("rm /data/data/" + C3069.m8089().getPackageName() + "/databases/" + getDatabaseName());
            }
        }
    }
}
