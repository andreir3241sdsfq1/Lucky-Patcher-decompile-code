package p121;

import java.util.Arrays;
import p121.C4152;

/* JADX INFO: renamed from: ـ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4151 implements C4152.InterfaceC4153 {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static float f11189 = 0.001f;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C4152 f11191;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected final C4154 f11192;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int f11190 = 0;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11193 = 8;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private C4164 f11194 = null;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int[] f11195 = new int[8];

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private int[] f11196 = new int[8];

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private float[] f11197 = new float[8];

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f11198 = -1;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f11199 = -1;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f11200 = false;

    C4151(C4152 c4152, C4154 c4154) {
        this.f11191 = c4152;
        this.f11192 = c4154;
    }

    @Override // p121.C4152.InterfaceC4153
    public final void clear() {
        int i = this.f11198;
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            C4164 c4164 = this.f11192.f11210[this.f11195[i]];
            if (c4164 != null) {
                c4164.m9275(this.f11191);
            }
            i = this.f11196[i];
        }
        this.f11198 = -1;
        this.f11199 = -1;
        this.f11200 = false;
        this.f11190 = 0;
    }

    public String toString() {
        int i = this.f11198;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            str = ((str + " -> ") + this.f11197[i] + " : ") + this.f11192.f11210[this.f11195[i]];
            i = this.f11196[i];
        }
        return str;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public float mo9190(int i) {
        int i2 = this.f11198;
        for (int i3 = 0; i2 != -1 && i3 < this.f11190; i3++) {
            if (i3 == i) {
                return this.f11197[i2];
            }
            i2 = this.f11196[i2];
        }
        return 0.0f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public float mo9191(C4152 c4152, boolean z) {
        float fMo9196 = mo9196(c4152.f11201);
        mo9195(c4152.f11201, z);
        C4152.InterfaceC4153 interfaceC4153 = c4152.f11205;
        int iMo9200 = interfaceC4153.mo9200();
        for (int i = 0; i < iMo9200; i++) {
            C4164 c4164Mo9194 = interfaceC4153.mo9194(i);
            mo9192(c4164Mo9194, interfaceC4153.mo9196(c4164Mo9194) * fMo9196, z);
        }
        return fMo9196;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void mo9192(C4164 c4164, float f, boolean z) {
        float f2 = f11189;
        if (f <= (-f2) || f >= f2) {
            int i = this.f11198;
            if (i == -1) {
                this.f11198 = 0;
                this.f11197[0] = f;
                this.f11195[0] = c4164.f11247;
                this.f11196[0] = -1;
                c4164.f11257++;
                c4164.m9274(this.f11191);
                this.f11190++;
                if (this.f11200) {
                    return;
                }
                int i2 = this.f11199 + 1;
                this.f11199 = i2;
                int[] iArr = this.f11195;
                if (i2 >= iArr.length) {
                    this.f11200 = true;
                    this.f11199 = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f11190; i4++) {
                int i5 = this.f11195[i];
                int i6 = c4164.f11247;
                if (i5 == i6) {
                    float[] fArr = this.f11197;
                    float f3 = fArr[i] + f;
                    float f4 = f11189;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.f11198) {
                            this.f11198 = this.f11196[i];
                        } else {
                            int[] iArr2 = this.f11196;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            c4164.m9275(this.f11191);
                        }
                        if (this.f11200) {
                            this.f11199 = i;
                        }
                        c4164.f11257--;
                        this.f11190--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f11196[i];
            }
            int length = this.f11199;
            int i7 = length + 1;
            if (this.f11200) {
                int[] iArr3 = this.f11195;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i7;
            }
            int[] iArr4 = this.f11195;
            if (length >= iArr4.length && this.f11190 < iArr4.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr5 = this.f11195;
                    if (i8 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr6 = this.f11195;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i9 = this.f11193 * 2;
                this.f11193 = i9;
                this.f11200 = false;
                this.f11199 = length - 1;
                this.f11197 = Arrays.copyOf(this.f11197, i9);
                this.f11195 = Arrays.copyOf(this.f11195, this.f11193);
                this.f11196 = Arrays.copyOf(this.f11196, this.f11193);
            }
            this.f11195[length] = c4164.f11247;
            this.f11197[length] = f;
            if (i3 != -1) {
                int[] iArr7 = this.f11196;
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                this.f11196[length] = this.f11198;
                this.f11198 = length;
            }
            c4164.f11257++;
            c4164.m9274(this.f11191);
            this.f11190++;
            if (!this.f11200) {
                this.f11199++;
            }
            int i10 = this.f11199;
            int[] iArr8 = this.f11195;
            if (i10 >= iArr8.length) {
                this.f11200 = true;
                this.f11199 = iArr8.length - 1;
            }
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public boolean mo9193(C4164 c4164) {
        int i = this.f11198;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            if (this.f11195[i] == c4164.f11247) {
                return true;
            }
            i = this.f11196[i];
        }
        return false;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C4164 mo9194(int i) {
        int i2 = this.f11198;
        for (int i3 = 0; i2 != -1 && i3 < this.f11190; i3++) {
            if (i3 == i) {
                return this.f11192.f11210[this.f11195[i2]];
            }
            i2 = this.f11196[i2];
        }
        return null;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public final float mo9195(C4164 c4164, boolean z) {
        if (this.f11194 == c4164) {
            this.f11194 = null;
        }
        int i = this.f11198;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f11190) {
            if (this.f11195[i] == c4164.f11247) {
                if (i == this.f11198) {
                    this.f11198 = this.f11196[i];
                } else {
                    int[] iArr = this.f11196;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c4164.m9275(this.f11191);
                }
                c4164.f11257--;
                this.f11190--;
                this.f11195[i] = -1;
                if (this.f11200) {
                    this.f11199 = i;
                }
                return this.f11197[i];
            }
            i2++;
            i3 = i;
            i = this.f11196[i];
        }
        return 0.0f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public final float mo9196(C4164 c4164) {
        int i = this.f11198;
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            if (this.f11195[i] == c4164.f11247) {
                return this.f11197[i];
            }
            i = this.f11196[i];
        }
        return 0.0f;
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo9197(float f) {
        int i = this.f11198;
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            float[] fArr = this.f11197;
            fArr[i] = fArr[i] / f;
            i = this.f11196[i];
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void mo9198(C4164 c4164, float f) {
        if (f == 0.0f) {
            mo9195(c4164, true);
            return;
        }
        int i = this.f11198;
        if (i == -1) {
            this.f11198 = 0;
            this.f11197[0] = f;
            this.f11195[0] = c4164.f11247;
            this.f11196[0] = -1;
            c4164.f11257++;
            c4164.m9274(this.f11191);
            this.f11190++;
            if (this.f11200) {
                return;
            }
            int i2 = this.f11199 + 1;
            this.f11199 = i2;
            int[] iArr = this.f11195;
            if (i2 >= iArr.length) {
                this.f11200 = true;
                this.f11199 = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f11190; i4++) {
            int i5 = this.f11195[i];
            int i6 = c4164.f11247;
            if (i5 == i6) {
                this.f11197[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f11196[i];
        }
        int length = this.f11199;
        int i7 = length + 1;
        if (this.f11200) {
            int[] iArr2 = this.f11195;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f11195;
        if (length >= iArr3.length && this.f11190 < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f11195;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f11195;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.f11193 * 2;
            this.f11193 = i9;
            this.f11200 = false;
            this.f11199 = length - 1;
            this.f11197 = Arrays.copyOf(this.f11197, i9);
            this.f11195 = Arrays.copyOf(this.f11195, this.f11193);
            this.f11196 = Arrays.copyOf(this.f11196, this.f11193);
        }
        this.f11195[length] = c4164.f11247;
        this.f11197[length] = f;
        if (i3 != -1) {
            int[] iArr6 = this.f11196;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.f11196[length] = this.f11198;
            this.f11198 = length;
        }
        c4164.f11257++;
        c4164.m9274(this.f11191);
        int i10 = this.f11190 + 1;
        this.f11190 = i10;
        if (!this.f11200) {
            this.f11199++;
        }
        int[] iArr7 = this.f11195;
        if (i10 >= iArr7.length) {
            this.f11200 = true;
        }
        if (this.f11199 >= iArr7.length) {
            this.f11200 = true;
            this.f11199 = iArr7.length - 1;
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void mo9199() {
        int i = this.f11198;
        for (int i2 = 0; i != -1 && i2 < this.f11190; i2++) {
            float[] fArr = this.f11197;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f11196[i];
        }
    }

    @Override // p121.C4152.InterfaceC4153
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public int mo9200() {
        return this.f11190;
    }
}
