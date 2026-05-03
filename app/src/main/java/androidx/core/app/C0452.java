package androidx.core.app;

import android.app.Person;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: androidx.core.app.ʼˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0452 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    CharSequence f1864;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    IconCompat f1865;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    String f1866;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    String f1867;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    boolean f1868;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    boolean f1869;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public IconCompat m1437() {
        return this.f1865;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String m1438() {
        return this.f1867;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public CharSequence m1439() {
        return this.f1864;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public String m1440() {
        return this.f1866;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m1441() {
        return this.f1868;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean m1442() {
        return this.f1869;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public String m1443() {
        String str = this.f1866;
        if (str != null) {
            return str;
        }
        if (this.f1864 == null) {
            return "";
        }
        return "name:" + ((Object) this.f1864);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public Person m1444() {
        return new Person.Builder().setName(m1439()).setIcon(m1437() != null ? m1437().m1569() : null).setUri(m1440()).setKey(m1438()).setBot(m1441()).setImportant(m1442()).build();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public PersistableBundle m1445() {
        PersistableBundle persistableBundle = new PersistableBundle();
        CharSequence charSequence = this.f1864;
        persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
        persistableBundle.putString("uri", this.f1866);
        persistableBundle.putString("key", this.f1867);
        persistableBundle.putBoolean("isBot", this.f1868);
        persistableBundle.putBoolean("isImportant", this.f1869);
        return persistableBundle;
    }
}
