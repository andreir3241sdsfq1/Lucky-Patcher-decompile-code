package p085;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import p029.C2515;
import p031.C2522;
import p037.C2604;

/* JADX INFO: renamed from: ʾˈ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3033 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f9136;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f9137;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Drawable f9138;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String f9139;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int f9140;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public File f9141;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f9142;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f9143;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public String f9144;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public long f9145;

    public C3033(String str, String str2, File file) throws IllegalArgumentException {
        this.f9142 = false;
        this.f9143 = false;
        this.f9144 = null;
        this.f9145 = 0L;
        this.f9136 = str;
        this.f9137 = str2;
        this.f9141 = file;
    }

    public C3033(String str, File file) throws IllegalArgumentException {
        this.f9137 = "Bad file";
        this.f9142 = false;
        this.f9143 = false;
        this.f9144 = null;
        this.f9145 = 0L;
        this.f9136 = str;
        this.f9141 = file;
        this.f9144 = "" + new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date(file.lastModified()));
        this.f9145 = file.lastModified();
        this.f9143 = true;
    }

    public C3033(String str, File file, String str2, long j) throws IllegalArgumentException {
        this.f9137 = "Bad file";
        this.f9142 = false;
        this.f9136 = str;
        this.f9141 = file;
        this.f9145 = j;
        this.f9144 = str2;
        this.f9143 = true;
    }

    public C3033(Context context, File file, boolean z) throws IllegalArgumentException {
        PackageInfo packageInfoM7039;
        this.f9137 = "Bad file";
        this.f9142 = false;
        this.f9143 = false;
        Bitmap bitmapM7014 = null;
        this.f9144 = null;
        this.f9145 = 0L;
        C2604.m7075();
        this.f9141 = file;
        this.f9145 = file.lastModified();
        this.f9144 = "" + new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date(file.lastModified()));
        if (file.getName().toLowerCase().endsWith(".xapk")) {
            try {
                C2522 c2522 = new C2522(file);
                JSONObject jSONObject = new JSONObject(new String(C2515.m6641(c2522.m6716(c2522.m6715("manifest.json"))), "utf-8"));
                this.f9136 = jSONObject.getString("package_name");
                this.f9142 = true;
                this.f9137 = jSONObject.getString("name");
                this.f9139 = jSONObject.getString("version_name");
                this.f9140 = jSONObject.getInt("version_code");
                if (z) {
                    try {
                        this.f9138 = C2604.m7065(c2522, c2522.m6715(jSONObject.getString("icon")));
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                return;
            } catch (IOException | JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        if (!file.getName().toLowerCase().endsWith(".apks") && !file.getName().toLowerCase().endsWith(".apkm")) {
            PackageManager packageManagerM8092 = C3069.m8092();
            try {
                packageInfoM7039 = C2604.m7039(file.getAbsolutePath(), 1);
            } catch (Throwable unused) {
                packageInfoM7039 = null;
            }
            if (packageInfoM7039 != null) {
                ApplicationInfo applicationInfo = packageInfoM7039.applicationInfo;
                applicationInfo.sourceDir = file.toString();
                applicationInfo.publicSourceDir = file.toString();
                this.f9136 = packageInfoM7039.packageName;
                try {
                    if (applicationInfo != null) {
                        try {
                            this.f9137 = applicationInfo.loadLabel(packageManagerM8092).toString();
                        } catch (Throwable unused2) {
                            this.f9137 = C2604.m7038(file.getAbsolutePath());
                        }
                    } else {
                        this.f9137 = C2604.m7038(file.getAbsolutePath());
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    this.f9137 = this.f9136;
                }
                if (z) {
                    int i = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                    try {
                        bitmapM7014 = C2604.m7014(applicationInfo.loadIcon(packageManagerM8092));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    Bitmap bitmap = bitmapM7014;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    float f = i;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f / width, f / height);
                    this.f9138 = new BitmapDrawable(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                    applicationInfo.loadIcon(packageManagerM8092);
                }
                this.f9139 = "" + packageInfoM7039.versionName;
                this.f9140 = packageInfoM7039.versionCode;
                return;
            }
            throw new IllegalArgumentException("oblom");
        }
        this.f9142 = true;
        this.f9136 = C2604.m7042(file);
        this.f9137 = C2604.m7040(file);
        this.f9139 = C2604.m7044(file);
        this.f9140 = Integer.valueOf(C2604.m7043(file)).intValue();
        if (z) {
            try {
                this.f9138 = C2604.m7080(file);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }
}
