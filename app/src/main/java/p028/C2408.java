package p028;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: ʼʼ.ʽʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2408 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f6649;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f6650;

    public C2408(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m6439() {
        return this.f6649 | this.f6650;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m6440(View view, View view2, int i) {
        m6441(view, view2, i, 0);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m6441(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f6650 = i;
        } else {
            this.f6649 = i;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m6442(View view, int i) {
        if (i == 1) {
            this.f6650 = 0;
        } else {
            this.f6649 = 0;
        }
    }
}
