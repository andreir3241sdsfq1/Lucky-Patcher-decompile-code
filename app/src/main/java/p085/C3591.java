package p085;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.android.apksig.apk.ApkFormatException;
import java.io.File;
import java.io.IOException;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.tukaani.xz.LZMA2Options;
import p037.C2604;
import p040.C2720;

/* JADX INFO: renamed from: ʾˈ.ᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3591 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f10070;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f10071;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Drawable f10072;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean f10073;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean f10074;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public String f10075;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f10076;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f10077;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f10078;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f10079;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean f10080;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean f10081;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean f10082;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean f10083;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean f10084;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean f10085;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public boolean f10086;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public int f10087;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public boolean f10088;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public boolean f10089;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public boolean f10090;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public String f10091;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public boolean f10092;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public boolean f10093;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public int f10094;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public int f10095;

    public C3591(Context context, C3591 c3591) {
        this.f10073 = false;
        this.f10074 = false;
        this.f10075 = "";
        this.f10076 = false;
        this.f10077 = false;
        this.f10078 = false;
        this.f10079 = false;
        this.f10080 = false;
        this.f10081 = false;
        this.f10082 = false;
        this.f10083 = false;
        this.f10084 = false;
        this.f10085 = false;
        this.f10086 = false;
        this.f10087 = 0;
        this.f10088 = false;
        this.f10089 = false;
        this.f10090 = false;
        this.f10091 = "";
        this.f10092 = false;
        this.f10093 = false;
        this.f10094 = -1;
        this.f10095 = -1;
        String str = c3591.f10070;
        this.f10070 = str;
        this.f10071 = c3591.f10071;
        this.f10073 = c3591.f10073;
        this.f10074 = c3591.f10074;
        this.f10075 = c3591.f10075;
        this.f10076 = c3591.f10076;
        this.f10077 = c3591.f10077;
        this.f10078 = c3591.f10078;
        this.f10079 = c3591.f10079;
        this.f10080 = c3591.f10080;
        this.f10081 = c3591.f10081;
        this.f10082 = c3591.f10082;
        this.f10084 = c3591.f10084;
        this.f10090 = C2604.m7183(str);
        this.f10085 = c3591.f10085;
        this.f10086 = c3591.f10086;
        this.f10072 = c3591.f10072;
        this.f10088 = c3591.f10088;
        this.f10092 = c3591.f10092;
        this.f10093 = c3591.f10093;
        this.f10087 = c3591.f10087;
        this.f10094 = c3591.f10094;
        this.f10095 = c3591.f10095;
    }

    public String toString() {
        return this.f10071;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m8270(C3591 c3591) {
        try {
            if (this.f10070.equals(c3591.f10070) && this.f10071.equals(c3591.f10071) && this.f10073 == c3591.f10073 && this.f10074 == c3591.f10074 && this.f10076 == c3591.f10076 && this.f10077 == c3591.f10077 && this.f10078 == c3591.f10078 && this.f10079 == c3591.f10079 && this.f10080 == c3591.f10080 && this.f10081 == c3591.f10081 && this.f10082 == c3591.f10082 && this.f10084 == c3591.f10084 && this.f10090 == c3591.f10090 && this.f10085 == c3591.f10085 && this.f10086 == c3591.f10086 && this.f10088 == c3591.f10088 && this.f10083 == c3591.f10083 && this.f10092 == c3591.f10092 && this.f10091.equals(c3591.f10091) && this.f10093 == c3591.f10093 && this.f10094 == c3591.f10094 && this.f10095 == c3591.f10095) {
                if (this.f10087 == c3591.f10087) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            C3069.m8102("LuckyPacther: " + c3591.f10070);
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8271() {
        if (C3069.f9234 == null) {
            C3069.f9234 = new C3032(C3069.m8089());
        }
        C3069.f9234.m8054(this);
    }

    public C3591(Context context, String str, String str2, boolean z, int i, String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Bitmap bitmap, int i12, int i13, String str4, boolean z2, boolean z3, boolean z4, int i14, int i15, boolean z5) {
        Bitmap bitmapM7014;
        this.f10074 = false;
        this.f10075 = "";
        this.f10076 = false;
        this.f10077 = false;
        this.f10078 = false;
        this.f10079 = false;
        this.f10080 = false;
        this.f10081 = false;
        this.f10082 = false;
        this.f10083 = false;
        this.f10084 = false;
        this.f10085 = false;
        this.f10086 = false;
        this.f10087 = 0;
        this.f10089 = false;
        this.f10090 = false;
        this.f10091 = "";
        this.f10092 = false;
        this.f10094 = -1;
        this.f10095 = -1;
        this.f10070 = str;
        this.f10071 = str2;
        this.f10073 = z;
        this.f10088 = z2;
        this.f10093 = z3;
        if (i == 0) {
            this.f10074 = false;
        } else {
            this.f10074 = true;
        }
        this.f10075 = str3;
        if (i2 == 0) {
            this.f10076 = false;
        } else {
            this.f10076 = true;
        }
        if (i3 == 0) {
            this.f10077 = false;
        } else {
            this.f10077 = true;
        }
        if (i4 == 0) {
            this.f10078 = false;
        } else {
            this.f10078 = true;
        }
        if (i5 == 0) {
            this.f10079 = false;
        } else {
            this.f10079 = true;
        }
        if (i6 == 0) {
            this.f10080 = false;
        } else {
            this.f10080 = true;
        }
        if (i7 == 0) {
            this.f10081 = false;
        } else {
            this.f10081 = true;
        }
        if (i8 == 0) {
            this.f10082 = false;
        } else {
            this.f10082 = true;
        }
        if (i9 == 0) {
            this.f10084 = false;
        } else {
            this.f10084 = true;
        }
        this.f10090 = z4;
        if (i10 == 0) {
            this.f10085 = false;
        } else {
            this.f10085 = true;
        }
        if (i11 == 0) {
            this.f10086 = false;
        } else {
            this.f10086 = true;
        }
        if (i13 == 0) {
            this.f10083 = false;
        } else {
            this.f10083 = true;
        }
        this.f10092 = C2604.m7189(str);
        this.f10091 = str4;
        this.f10087 = i12;
        this.f10095 = i14;
        this.f10094 = i15;
        if (z5) {
            return;
        }
        if (bitmap != null) {
            this.f10087 = i12;
            this.f10072 = new BitmapDrawable(bitmap);
            return;
        }
        C2604.m7075();
        PackageManager packageManager = context.getPackageManager();
        int i16 = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
        try {
            try {
                bitmapM7014 = C2604.m7014(packageManager.getApplicationIcon(this.f10070));
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            } catch (OutOfMemoryError unused) {
                return;
            }
        } catch (Throwable unused2) {
            bitmapM7014 = C2604.m7014(packageManager.getApplicationIcon(packageManager.getApplicationInfo(this.f10070, ItemType.CLASS_DATA_ITEM)));
        }
        int width = bitmapM7014.getWidth();
        int height = bitmapM7014.getHeight();
        float f = i16;
        Matrix matrix = new Matrix();
        matrix.postScale(f / width, f / height);
        this.f10072 = new BitmapDrawable(Bitmap.createBitmap(bitmapM7014, 0, 0, width, height, matrix, true));
    }

    public C3591(String str, int i, boolean z) throws PackageManager.NameNotFoundException {
        Bitmap bitmapM7014;
        int i2 = 0;
        this.f10073 = false;
        this.f10074 = false;
        this.f10075 = "";
        this.f10076 = false;
        this.f10077 = false;
        this.f10078 = false;
        this.f10079 = false;
        this.f10080 = false;
        this.f10081 = false;
        this.f10082 = false;
        this.f10083 = false;
        this.f10084 = false;
        this.f10085 = false;
        this.f10086 = false;
        this.f10087 = 0;
        this.f10088 = false;
        this.f10089 = false;
        this.f10090 = false;
        this.f10091 = "";
        this.f10092 = false;
        this.f10093 = false;
        this.f10094 = -1;
        this.f10095 = -1;
        PackageManager packageManagerM8092 = C3069.m8092();
        if (z) {
            try {
                C2604.m7075();
                int i3 = (int) ((C3069.m8093().getDisplayMetrics().density * 35.0f) + 0.5f);
                try {
                    bitmapM7014 = C2604.m7014(packageManagerM8092.getApplicationIcon(str));
                } catch (Throwable unused) {
                    bitmapM7014 = C2604.m7014(packageManagerM8092.getApplicationIcon(packageManagerM8092.getApplicationInfo(str, ItemType.CLASS_DATA_ITEM)));
                }
                Bitmap bitmap = bitmapM7014;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                float f = i3;
                Matrix matrix = new Matrix();
                matrix.postScale(f / width, f / height);
                this.f10072 = new BitmapDrawable(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
            } catch (Throwable unused2) {
            }
        }
        this.f10070 = str;
        this.f10092 = C2604.m7189(str);
        this.f10090 = C2604.m7183(this.f10070);
        this.f10076 = false;
        this.f10077 = false;
        this.f10078 = false;
        this.f10079 = false;
        this.f10080 = false;
        this.f10081 = false;
        this.f10082 = false;
        this.f10084 = false;
        this.f10085 = false;
        if (str != null && str != "") {
            PackageManager packageManagerM80922 = C3069.m8092();
            PackageInfo packageInfo = null;
            try {
                this.f10070 = str;
                try {
                    packageInfo = packageManagerM80922.getPackageInfo(str, 12289);
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    this.f10088 = applicationInfo.enabled;
                    try {
                        try {
                            this.f10095 = applicationInfo.minSdkVersion;
                            this.f10094 = applicationInfo.targetSdkVersion;
                        } catch (ApkFormatException e) {
                            throw new RuntimeException(e);
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (Throwable unused3) {
                        C2720 c2720M7130 = C2604.m7130(new File(applicationInfo.publicSourceDir));
                        this.f10095 = c2720M7130.f7509;
                        this.f10094 = c2720M7130.f7507;
                    }
                    this.f10071 = packageManagerM80922.getPackageInfo(str, ItemType.CLASS_DATA_ITEM).applicationInfo.loadLabel(packageManagerM80922).toString();
                    this.f10091 = packageManagerM80922.getApplicationInfo(this.f10070, ItemType.CLASS_DATA_ITEM).sourceDir;
                    this.f10087 = (int) (C2604.m7158(this.f10070, false) / 1000);
                    if (C2604.m7188(this.f10091)) {
                        this.f10086 = true;
                    } else {
                        this.f10086 = false;
                    }
                    this.f10084 = C2604.m7186(this.f10070);
                    this.f10078 = C2604.m7172(this.f10070);
                    C3069.m8093();
                    try {
                        int i4 = applicationInfo.flags;
                        if ((i4 & 1) != 0) {
                            this.f10085 = true;
                        }
                        if ((i4 & LZMA2Options.DICT_SIZE_DEFAULT) == 0) {
                            if (C3069.f9284 >= 17) {
                                this.f10093 = true;
                            } else {
                                this.f10093 = false;
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        C3069.m8102("LuckyPatcher (PkgListItem): " + e3);
                    }
                    if (packageInfo != null) {
                        try {
                            if (packageInfo.activities != null) {
                                int i5 = 0;
                                while (true) {
                                    ActivityInfo[] activityInfoArr = packageInfo.activities;
                                    if (i5 >= activityInfoArr.length) {
                                        break;
                                    }
                                    if (C2604.m7166(activityInfoArr[i5].name)) {
                                        this.f10082 = true;
                                    }
                                    i5++;
                                }
                            }
                            String[] strArr = packageInfo.requestedPermissions;
                            if (strArr != null && strArr.length != 0) {
                                int i6 = 0;
                                while (true) {
                                    String[] strArr2 = packageInfo.requestedPermissions;
                                    if (i6 < strArr2.length) {
                                        if (strArr2[i6].toUpperCase().contains("BILLING") && !this.f10070.equals(C3069.m8089().getPackageName())) {
                                            this.f10083 = true;
                                        }
                                        if (packageInfo.requestedPermissions[i6].contains("CHECK_LICENSE") && !this.f10070.equals(C3069.m8089().getPackageName())) {
                                            if (!this.f10082) {
                                                this.f10081 = true;
                                                if (this.f10083) {
                                                    break;
                                                }
                                            } else {
                                                this.f10081 = true;
                                                if (!this.f10083) {
                                                }
                                            }
                                        }
                                        i6++;
                                    }
                                }
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    try {
                        if (C2604.m7175(this.f10070)) {
                            this.f10080 = true;
                        }
                        if (Math.abs(((int) (System.currentTimeMillis() / 1000)) - this.f10087) < i * 86400) {
                            this.f10073 = true;
                            return;
                        }
                        return;
                    } catch (Exception e5) {
                        C3069.m8102("LuckyPatcher (PkgListItem): Custom patches not found! " + e5);
                        e5.printStackTrace();
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused4) {
                    C3069.m8102(this.f10070);
                    throw new PackageManager.NameNotFoundException("package scan error");
                }
            } catch (NullPointerException e6) {
                e6.printStackTrace();
                C3069.m8093();
                if (packageInfo != null) {
                    int i7 = 0;
                    while (true) {
                        try {
                            ActivityInfo[] activityInfoArr2 = packageInfo.activities;
                            if (i7 >= activityInfoArr2.length) {
                                break;
                            }
                            if (C2604.m7166(activityInfoArr2[i7].name)) {
                                this.f10082 = true;
                            }
                            i7++;
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    String[] strArr3 = packageInfo.requestedPermissions;
                    if (strArr3 != null && strArr3.length != 0) {
                        while (true) {
                            String[] strArr4 = packageInfo.requestedPermissions;
                            if (i2 < strArr4.length) {
                                if (strArr4[i2].toUpperCase().contains("BILLING") && !this.f10070.equals(C3069.m8089().getPackageName())) {
                                    this.f10083 = true;
                                }
                                if (packageInfo.requestedPermissions[i2].contains("CHECK_LICENSE") && !this.f10070.equals(C3069.m8089().getPackageName())) {
                                    if (!this.f10082) {
                                        this.f10081 = true;
                                        if (this.f10083) {
                                            break;
                                        }
                                    } else {
                                        this.f10081 = true;
                                        if (!this.f10083) {
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                }
                try {
                    if (C2604.m7175(this.f10070)) {
                        this.f10080 = true;
                    }
                    if (Math.abs(((int) (System.currentTimeMillis() / 1000)) - this.f10087) < 86400 * i) {
                        this.f10073 = true;
                        return;
                    }
                    return;
                } catch (Exception e8) {
                    C3069.m8102("LuckyPatcher (PkgListItem): Custom patches not found! " + e8);
                    e8.printStackTrace();
                    return;
                }
            }
        }
        throw new IllegalArgumentException("package scan error");
    }
}
