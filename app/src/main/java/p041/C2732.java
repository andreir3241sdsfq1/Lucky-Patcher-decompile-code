package p041;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import p037.C2604;
import p085.C3069;

/* JADX INFO: renamed from: ʼـ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2732 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static String f7638 = "Packages";

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static Context f7639 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static boolean f7640 = false;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static boolean f7641 = false;

    public C2732(Context context, String str, boolean z) {
        super(context, "BillingListPurchases", (SQLiteDatabase.CursorFactory) null, 48);
        f7639 = context;
        f7638 = "'" + str + "'";
        try {
            if (C3069.f9317 == null) {
                C3069.f9317 = getWritableDatabase();
            } else {
                C3069.f9317 = getWritableDatabase();
            }
            if (z) {
                onCreate(C3069.f9317);
            }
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
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + f7638 + " ( itemID TEXT PRIMARY KEY, purchaseType TEXT, TryBuy INTEGER, reserv1 INTEGER, reserv2 TEXT, reserv3 TEXT, reserv4 INTEGER );");
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7435() {
        if (C3069.f9317.isOpen()) {
            onCreate(C3069.f9317);
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        C3069.f9317 = writableDatabase;
        onCreate(writableDatabase);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7436() {
        try {
            m7439().execSQL("DROP TABLE IF EXISTS " + f7638 + ";");
        } catch (Exception e) {
            e.printStackTrace();
            C3069.m8102("LuckyPatcher-Error: deletePackage " + e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m7437(String str) {
        try {
            m7439().delete(f7638, "itemID = '" + str + "'", null);
        } catch (Exception e) {
            e.printStackTrace();
            C3069.m8102("LuckyPatcher-Error: deletePackage " + e);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public ArrayList<C2734> m7438() {
        String string;
        boolean z;
        boolean z2;
        ArrayList<C2734> arrayList = new ArrayList<>();
        m7435();
        arrayList.clear();
        try {
            try {
                Cursor cursorQuery = m7439().query(f7638, new String[]{"itemID", "purchaseType", "TryBuy", "reserv1", "reserv2", "reserv3", "reserv4"}, null, null, null, null, "itemID ASC");
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.moveToFirst();
                    while (true) {
                        try {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("itemID"));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (string == null) {
                            m7437(string);
                        } else {
                            try {
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("purchaseType"));
                                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("TryBuy"));
                                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("reserv1"));
                                boolean z3 = i == 1;
                                if (i == 2) {
                                    z = false;
                                    z2 = true;
                                } else {
                                    z = z3;
                                    z2 = false;
                                }
                                arrayList.add(new C2734(string, string2, j, z, z2));
                            } catch (IllegalArgumentException unused) {
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                            } catch (Exception unused2) {
                                cursorQuery.close();
                            }
                        }
                    }
                    cursorQuery.close();
                }
                f7640 = false;
            } catch (Throwable th) {
                th.printStackTrace();
                f7640 = false;
                C3069.m8102("LuckyPatcher-Error: getPackage " + th);
            }
        } catch (CursorIndexOutOfBoundsException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public SQLiteDatabase m7439() {
        if (C3069.f9317.isOpen()) {
            return C3069.f9317;
        }
        try {
            C3069.f9317 = getWritableDatabase();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return C3069.f9317;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m7440() {
        try {
            Cursor cursorRawQuery = m7439().rawQuery("select DISTINCT tbl_name from sqlite_master where tbl_name = " + f7638, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.close();
                        return true;
                    }
                } finally {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m7441(C2734 c2734) throws SQLiteException {
        try {
            if (c2734.f7647 != null) {
                int i = 1;
                f7641 = true;
                m7435();
                ContentValues contentValues = new ContentValues();
                contentValues.put("itemID", c2734.f7647);
                contentValues.put("purchaseType", c2734.f7648);
                contentValues.put("TryBuy", Long.valueOf(c2734.f7649));
                int i2 = c2734.f7652 ? 2 : 0;
                if (!c2734.f7651) {
                    i = i2;
                }
                contentValues.put("reserv1", Integer.valueOf(i));
                contentValues.put("reserv2", "");
                contentValues.put("reserv3", "");
                contentValues.put("reserv4", (Integer) 0);
                try {
                    m7439().insertOrThrow(f7638, "itemID", contentValues);
                } catch (Exception unused) {
                    m7439().replace(f7638, null, contentValues);
                }
                f7641 = false;
            }
        } catch (Throwable th) {
            f7641 = false;
            th.printStackTrace();
            C3069.m8102("LuckyPatcher-Error: savePackage " + th);
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m7442(String str, long j) throws SQLiteException {
        try {
            f7641 = true;
            ContentValues contentValues = new ContentValues();
            contentValues.put("TryBuy", Long.valueOf(j));
            try {
                m7439().update(f7638, contentValues, "itemID='" + str + "'", null);
            } catch (Exception unused) {
                m7439().replace(f7638, null, contentValues);
            }
            f7641 = false;
        } catch (Throwable th) {
            f7641 = false;
            th.printStackTrace();
            C3069.m8102("LuckyPatcher-Error: savePackage " + th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
