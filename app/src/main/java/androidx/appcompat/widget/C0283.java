package androidx.appcompat.widget;

/* JADX INFO: renamed from: androidx.appcompat.widget.ʽˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0283 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private int f1000 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f1001 = 0;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f1002 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f1003 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f1004 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f1005 = 0;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private boolean f1006 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f1007 = false;

    C0283() {
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public int m964() {
        return this.f1006 ? this.f1000 : this.f1001;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m965() {
        return this.f1000;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m966() {
        return this.f1001;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public int m967() {
        return this.f1006 ? this.f1001 : this.f1000;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m968(int i, int i2) {
        this.f1007 = false;
        if (i != Integer.MIN_VALUE) {
            this.f1004 = i;
            this.f1000 = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1005 = i2;
            this.f1001 = i2;
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m969(boolean z) {
        if (z == this.f1006) {
            return;
        }
        this.f1006 = z;
        if (!this.f1007) {
            this.f1000 = this.f1004;
            this.f1001 = this.f1005;
            return;
        }
        if (z) {
            int i = this.f1003;
            if (i == Integer.MIN_VALUE) {
                i = this.f1004;
            }
            this.f1000 = i;
            int i2 = this.f1002;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f1005;
            }
            this.f1001 = i2;
            return;
        }
        int i3 = this.f1002;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.f1004;
        }
        this.f1000 = i3;
        int i4 = this.f1003;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f1005;
        }
        this.f1001 = i4;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m970(int i, int i2) {
        this.f1002 = i;
        this.f1003 = i2;
        this.f1007 = true;
        if (this.f1006) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1000 = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1001 = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1000 = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1001 = i2;
        }
    }
}
