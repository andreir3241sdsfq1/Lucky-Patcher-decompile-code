package p123;

import p121.C4155;
import p121.C4164;
import p123.C4179;

/* JADX INFO: renamed from: ٴ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4173 extends C4186 {

    /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
    private int f11293 = 0;

    /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
    private boolean f11294 = true;

    /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
    private int f11295 = 0;

    @Override // p123.C4179
    public String toString() {
        String str = "[Barrier] " + m9379() + " {";
        for (int i = 0; i < this.f11448; i++) {
            C4179 c4179 = this.f11447[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + c4179.m9379();
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: ʼˑ, reason: contains not printable characters */
    public boolean m9292() {
        return this.f11294;
    }

    /* JADX INFO: renamed from: ʼי, reason: contains not printable characters */
    public int m9293() {
        return this.f11293;
    }

    /* JADX INFO: renamed from: ʼـ, reason: contains not printable characters */
    public int m9294() {
        return this.f11295;
    }

    /* JADX INFO: renamed from: ʼٴ, reason: contains not printable characters */
    protected void m9295() {
        for (int i = 0; i < this.f11448; i++) {
            C4179 c4179 = this.f11447[i];
            int i2 = this.f11293;
            if (i2 == 0 || i2 == 1) {
                c4179.m9335(0, true);
            } else if (i2 == 2 || i2 == 3) {
                c4179.m9335(1, true);
            }
        }
    }

    /* JADX INFO: renamed from: ʼᐧ, reason: contains not printable characters */
    public void m9296(boolean z) {
        this.f11294 = z;
    }

    /* JADX INFO: renamed from: ʼᴵ, reason: contains not printable characters */
    public void m9297(int i) {
        this.f11293 = i;
    }

    /* JADX INFO: renamed from: ʼᵎ, reason: contains not printable characters */
    public void m9298(int i) {
        this.f11295 = i;
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo9299(C4155 c4155) {
        C4176[] c4176Arr;
        boolean z;
        int i;
        int i2;
        int i3;
        C4176[] c4176Arr2 = this.f11375;
        c4176Arr2[0] = this.f11395;
        c4176Arr2[2] = this.f11338;
        c4176Arr2[1] = this.f11365;
        c4176Arr2[3] = this.f11363;
        int i4 = 0;
        while (true) {
            c4176Arr = this.f11375;
            if (i4 >= c4176Arr.length) {
                break;
            }
            C4176 c4176 = c4176Arr[i4];
            c4176.f11324 = c4155.m9254(c4176);
            i4++;
        }
        int i5 = this.f11293;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        C4176 c41762 = c4176Arr[i5];
        for (int i6 = 0; i6 < this.f11448; i6++) {
            C4179 c4179 = this.f11447[i6];
            if ((this.f11294 || c4179.mo9300()) && ((((i2 = this.f11293) == 0 || i2 == 1) && c4179.m9392() == C4179.EnumC4181.MATCH_CONSTRAINT && c4179.f11395.f11321 != null && c4179.f11365.f11321 != null) || (((i3 = this.f11293) == 2 || i3 == 3) && c4179.m9363() == C4179.EnumC4181.MATCH_CONSTRAINT && c4179.f11338.f11321 != null && c4179.f11363.f11321 != null))) {
                z = true;
                break;
            }
        }
        z = false;
        boolean z2 = this.f11395.m9313() || this.f11365.m9313();
        boolean z3 = this.f11338.m9313() || this.f11363.m9313();
        int i7 = !(!z && (((i = this.f11293) == 0 && z2) || ((i == 2 && z3) || ((i == 1 && z2) || (i == 3 && z3))))) ? 4 : 5;
        for (int i8 = 0; i8 < this.f11448; i8++) {
            C4179 c41792 = this.f11447[i8];
            if (this.f11294 || c41792.mo9300()) {
                C4164 c4164M9254 = c4155.m9254(c41792.f11375[this.f11293]);
                C4176[] c4176Arr3 = c41792.f11375;
                int i9 = this.f11293;
                C4176 c41763 = c4176Arr3[i9];
                c41763.f11324 = c4164M9254;
                C4176 c41764 = c41763.f11321;
                int i10 = (c41764 == null || c41764.f11319 != this) ? 0 : c41763.f11322;
                if (i9 == 0 || i9 == 2) {
                    c4155.m9248(c41762.f11324, c4164M9254, this.f11295 - i10, z);
                } else {
                    c4155.m9246(c41762.f11324, c4164M9254, this.f11295 + i10, z);
                }
                c4155.m9244(c41762.f11324, c4164M9254, this.f11295 + i10, i7);
            }
        }
        int i11 = this.f11293;
        if (i11 == 0) {
            c4155.m9244(this.f11365.f11324, this.f11395.f11324, 0, 8);
            c4155.m9244(this.f11395.f11324, this.f11383.f11365.f11324, 0, 4);
            c4155.m9244(this.f11395.f11324, this.f11383.f11395.f11324, 0, 0);
            return;
        }
        if (i11 == 1) {
            c4155.m9244(this.f11395.f11324, this.f11365.f11324, 0, 8);
            c4155.m9244(this.f11395.f11324, this.f11383.f11395.f11324, 0, 4);
            c4155.m9244(this.f11395.f11324, this.f11383.f11365.f11324, 0, 0);
        } else if (i11 == 2) {
            c4155.m9244(this.f11363.f11324, this.f11338.f11324, 0, 8);
            c4155.m9244(this.f11338.f11324, this.f11383.f11363.f11324, 0, 4);
            c4155.m9244(this.f11338.f11324, this.f11383.f11338.f11324, 0, 0);
        } else if (i11 == 3) {
            c4155.m9244(this.f11338.f11324, this.f11363.f11324, 0, 8);
            c4155.m9244(this.f11338.f11324, this.f11383.f11338.f11324, 0, 4);
            c4155.m9244(this.f11338.f11324, this.f11383.f11363.f11324, 0, 0);
        }
    }

    @Override // p123.C4179
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean mo9300() {
        return true;
    }
}
