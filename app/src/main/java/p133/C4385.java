package p133;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.app.C0452;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Set;
import p131.C4364;

/* JADX INFO: renamed from: ᵢ.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4385 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Context f11913;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    String f11914;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Intent[] f11915;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    ComponentName f11916;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    CharSequence f11917;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    CharSequence f11918;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    CharSequence f11919;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    IconCompat f11920;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean f11921;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    C0452[] f11922;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    Set<String> f11923;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    C4364 f11924;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    boolean f11925;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    int f11926;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    PersistableBundle f11927;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    boolean f11928 = true;

    /* JADX INFO: renamed from: ᵢ.ٴ$ʻ, reason: contains not printable characters */
    public static class C4386 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final C4385 f11929;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private boolean f11930;

        public C4386(Context context, String str) {
            C4385 c4385 = new C4385();
            this.f11929 = c4385;
            c4385.f11913 = context;
            c4385.f11914 = str;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public C4385 m9779() {
            if (TextUtils.isEmpty(this.f11929.f11917)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            C4385 c4385 = this.f11929;
            Intent[] intentArr = c4385.f11915;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.f11930) {
                if (c4385.f11924 == null) {
                    c4385.f11924 = new C4364(c4385.f11914);
                }
                this.f11929.f11925 = true;
            }
            return this.f11929;
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public C4386 m9780(IconCompat iconCompat) {
            this.f11929.f11920 = iconCompat;
            return this;
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public C4386 m9781(Intent intent) {
            return m9782(new Intent[]{intent});
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public C4386 m9782(Intent[] intentArr) {
            this.f11929.f11915 = intentArr;
            return this;
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public C4386 m9783(CharSequence charSequence) {
            this.f11929.f11917 = charSequence;
            return this;
        }
    }

    C4385() {
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private PersistableBundle m9776() {
        if (this.f11927 == null) {
            this.f11927 = new PersistableBundle();
        }
        C0452[] c0452Arr = this.f11922;
        if (c0452Arr != null && c0452Arr.length > 0) {
            this.f11927.putInt("extraPersonCount", c0452Arr.length);
            int i = 0;
            while (i < this.f11922.length) {
                PersistableBundle persistableBundle = this.f11927;
                StringBuilder sb = new StringBuilder();
                sb.append("extraPerson_");
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.f11922[i].m1445());
                i = i2;
            }
        }
        C4364 c4364 = this.f11924;
        if (c4364 != null) {
            this.f11927.putString("extraLocusId", c4364.m9756());
        }
        this.f11927.putBoolean("extraLongLived", this.f11925);
        return this.f11927;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    Intent m9777(Intent intent) {
        intent.putExtra("android.intent.extra.shortcut.INTENT", this.f11915[r0.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f11917.toString());
        if (this.f11920 != null) {
            Drawable activityIcon = null;
            if (this.f11921) {
                PackageManager packageManager = this.f11913.getPackageManager();
                ComponentName componentName = this.f11916;
                if (componentName != null) {
                    try {
                        activityIcon = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (activityIcon == null) {
                    activityIcon = this.f11913.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f11920.m1561(intent, activityIcon, this.f11913);
        }
        return intent;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public ShortcutInfo m9778() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f11913, this.f11914).setShortLabel(this.f11917).setIntents(this.f11915);
        IconCompat iconCompat = this.f11920;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m1570(this.f11913));
        }
        if (!TextUtils.isEmpty(this.f11918)) {
            intents.setLongLabel(this.f11918);
        }
        if (!TextUtils.isEmpty(this.f11919)) {
            intents.setDisabledMessage(this.f11919);
        }
        ComponentName componentName = this.f11916;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f11923;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f11926);
        PersistableBundle persistableBundle = this.f11927;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C0452[] c0452Arr = this.f11922;
            if (c0452Arr != null && c0452Arr.length > 0) {
                int length = c0452Arr.length;
                Person[] personArr = new Person[length];
                for (int i = 0; i < length; i++) {
                    personArr[i] = this.f11922[i].m1444();
                }
                intents.setPersons(personArr);
            }
            C4364 c4364 = this.f11924;
            if (c4364 != null) {
                intents.setLocusId(c4364.m9757());
            }
            intents.setLongLived(this.f11925);
        } else {
            intents.setExtras(m9776());
        }
        return intents.build();
    }
}
