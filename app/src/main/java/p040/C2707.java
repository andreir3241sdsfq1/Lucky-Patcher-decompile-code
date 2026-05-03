package p040;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: ʼי.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2707 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f7427;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f7428 = "";

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f7429 = "";

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public File f7430 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public ArrayList<File> f7431 = new ArrayList<>();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public ArrayList<C2727> f7432 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public ArrayList<C2722> f7433 = new ArrayList<>();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public ArrayList<Byte> f7434 = new ArrayList<>();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f7435 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f7436 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean f7437 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean f7438 = false;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean f7439 = false;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public ArrayList<C2723> f7440 = new ArrayList<>();

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public String f7441 = "";

    public C2707(String str) {
        this.f7427 = "";
        this.f7427 = str;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m7419(String str) {
        this.f7441 += str + "\n";
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m7420(String str, File file) {
        this.f7440.add(new C2723(str, file));
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String m7421(File file) {
        ArrayList<C2723> arrayList = this.f7440;
        String str = "";
        if (arrayList != null && arrayList.size() > 0) {
            for (C2723 c2723 : this.f7440) {
                if (c2723.f7520.equals(file)) {
                    str = str + c2723.f7521 + "\n";
                }
            }
        }
        return str;
    }
}
