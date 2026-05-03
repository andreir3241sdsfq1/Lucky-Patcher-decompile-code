package p121;

import java.util.Arrays;
import java.util.HashMap;
import p121.C4164;
import p123.C4176;
import p123.C4179;

/* JADX INFO: renamed from: ـ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4155 {

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private static int f11211 = 1000;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public static boolean f11212 = true;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static long f11213;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public static long f11214;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private InterfaceC4156 f11217;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    C4152[] f11220;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    final C4154 f11227;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private InterfaceC4156 f11230;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    int f11215 = 0;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private HashMap<String, C4164> f11216 = null;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f11218 = 32;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f11219 = 32;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean f11221 = false;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f11222 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean[] f11223 = new boolean[32];

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int f11224 = 1;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int f11225 = 0;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f11226 = 32;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C4164[] f11228 = new C4164[f11211];

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private int f11229 = 0;

    /* JADX INFO: renamed from: ـ.ʾ$ʻ, reason: contains not printable characters */
    interface InterfaceC4156 {
        void clear();

        C4164 getKey();

        /* JADX INFO: renamed from: ʻ */
        void mo9203(C4164 c4164);

        /* JADX INFO: renamed from: ʼ */
        void mo9205(InterfaceC4156 interfaceC4156);

        /* JADX INFO: renamed from: ʽ */
        C4164 mo9206(C4155 c4155, boolean[] zArr);
    }

    /* JADX INFO: renamed from: ـ.ʾ$ʼ, reason: contains not printable characters */
    class C4157 extends C4152 {
        public C4157(C4154 c4154) {
            this.f11205 = new C4166(this, c4154);
        }
    }

    public C4155() {
        this.f11220 = null;
        this.f11220 = new C4152[32];
        m9232();
        C4154 c4154 = new C4154();
        this.f11227 = c4154;
        this.f11217 = new C4161(c4154);
        if (f11212) {
            this.f11230 = new C4157(c4154);
        } else {
            this.f11230 = new C4152(c4154);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C4164 m9231(C4164.EnumC4165 enumC4165, String str) {
        C4164 c4164Mo9262 = this.f11227.f11209.mo9262();
        if (c4164Mo9262 == null) {
            c4164Mo9262 = new C4164(enumC4165, str);
            c4164Mo9262.m9278(enumC4165, str);
        } else {
            c4164Mo9262.m9276();
            c4164Mo9262.m9278(enumC4165, str);
        }
        int i = this.f11229;
        int i2 = f11211;
        if (i >= i2) {
            int i3 = i2 * 2;
            f11211 = i3;
            this.f11228 = (C4164[]) Arrays.copyOf(this.f11228, i3);
        }
        C4164[] c4164Arr = this.f11228;
        int i4 = this.f11229;
        this.f11229 = i4 + 1;
        c4164Arr[i4] = c4164Mo9262;
        return c4164Mo9262;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private void m9232() {
        int i = 0;
        if (f11212) {
            while (true) {
                C4152[] c4152Arr = this.f11220;
                if (i >= c4152Arr.length) {
                    return;
                }
                C4152 c4152 = c4152Arr[i];
                if (c4152 != null) {
                    this.f11227.f11207.mo9261(c4152);
                }
                this.f11220[i] = null;
                i++;
            }
        } else {
            while (true) {
                C4152[] c4152Arr2 = this.f11220;
                if (i >= c4152Arr2.length) {
                    return;
                }
                C4152 c41522 = c4152Arr2[i];
                if (c41522 != null) {
                    this.f11227.f11208.mo9261(c41522);
                }
                this.f11220[i] = null;
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final void m9233(C4152 c4152) {
        if (f11212) {
            C4152 c41522 = this.f11220[this.f11225];
            if (c41522 != null) {
                this.f11227.f11207.mo9261(c41522);
            }
        } else {
            C4152 c41523 = this.f11220[this.f11225];
            if (c41523 != null) {
                this.f11227.f11208.mo9261(c41523);
            }
        }
        C4152[] c4152Arr = this.f11220;
        int i = this.f11225;
        c4152Arr[i] = c4152;
        C4164 c4164 = c4152.f11201;
        c4164.f11248 = i;
        this.f11225 = i + 1;
        c4164.m9279(c4152);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private void m9234() {
        for (int i = 0; i < this.f11225; i++) {
            C4152 c4152 = this.f11220[i];
            c4152.f11201.f11250 = c4152.f11202;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final int m9235(InterfaceC4156 interfaceC4156, boolean z) {
        for (int i = 0; i < this.f11224; i++) {
            this.f11223[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.f11224 * 2) {
                return i2;
            }
            if (interfaceC4156.getKey() != null) {
                this.f11223[interfaceC4156.getKey().f11247] = true;
            }
            C4164 c4164Mo9206 = interfaceC4156.mo9206(this, this.f11223);
            if (c4164Mo9206 != null) {
                boolean[] zArr = this.f11223;
                int i3 = c4164Mo9206.f11247;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (c4164Mo9206 != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.f11225; i5++) {
                    C4152 c4152 = this.f11220[i5];
                    if (c4152.f11201.f11254 != C4164.EnumC4165.UNRESTRICTED && !c4152.f11206 && c4152.m9226(c4164Mo9206)) {
                        float fMo9196 = c4152.f11205.mo9196(c4164Mo9206);
                        if (fMo9196 < 0.0f) {
                            float f2 = (-c4152.f11202) / fMo9196;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    C4152 c41522 = this.f11220[i4];
                    c41522.f11201.f11248 = -1;
                    c41522.m9229(c4164Mo9206);
                    C4164 c4164 = c41522.f11201;
                    c4164.f11248 = i4;
                    c4164.m9279(c41522);
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public static C4152 m9236(C4155 c4155, C4164 c4164, C4164 c41642, float f) {
        return c4155.m9256().m9214(c4164, c41642, f);
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private int m9237(InterfaceC4156 interfaceC4156) throws Exception {
        for (int i = 0; i < this.f11225; i++) {
            C4152 c4152 = this.f11220[i];
            if (c4152.f11201.f11254 != C4164.EnumC4165.UNRESTRICTED && c4152.f11202 < 0.0f) {
                boolean z = false;
                int i2 = 0;
                while (!z) {
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.f11225) {
                            break;
                        }
                        C4152 c41522 = this.f11220[i3];
                        if (c41522.f11201.f11254 != C4164.EnumC4165.UNRESTRICTED && !c41522.f11206 && c41522.f11202 < 0.0f) {
                            for (int i7 = 1; i7 < this.f11224; i7++) {
                                C4164 c4164 = this.f11227.f11210[i7];
                                float fMo9196 = c41522.f11205.mo9196(c4164);
                                if (fMo9196 > 0.0f) {
                                    for (int i8 = 0; i8 < 9; i8++) {
                                        float f2 = c4164.f11252[i8] / fMo9196;
                                        if ((f2 < f && i8 == i6) || i8 > i6) {
                                            f = f2;
                                            i4 = i3;
                                            i5 = i7;
                                            i6 = i8;
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        C4152 c41523 = this.f11220[i4];
                        c41523.f11201.f11248 = -1;
                        c41523.m9229(this.f11227.f11210[i5]);
                        C4164 c41642 = c41523.f11201;
                        c41642.f11248 = i4;
                        c41642.m9279(c41523);
                    } else {
                        z = true;
                    }
                    if (i2 > this.f11224 / 2) {
                        z = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public static C4158 m9238() {
        return null;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m9239() {
        int i = this.f11218 * 2;
        this.f11218 = i;
        this.f11220 = (C4152[]) Arrays.copyOf(this.f11220, i);
        C4154 c4154 = this.f11227;
        c4154.f11210 = (C4164[]) Arrays.copyOf(c4154.f11210, this.f11218);
        int i2 = this.f11218;
        this.f11223 = new boolean[i2];
        this.f11219 = i2;
        this.f11226 = i2;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9240(C4179 c4179, C4179 c41792, float f, int i) {
        C4176.EnumC4178 enumC4178 = C4176.EnumC4178.LEFT;
        C4164 c4164M9254 = m9254(c4179.mo9369(enumC4178));
        C4176.EnumC4178 enumC41782 = C4176.EnumC4178.TOP;
        C4164 c4164M92542 = m9254(c4179.mo9369(enumC41782));
        C4176.EnumC4178 enumC41783 = C4176.EnumC4178.RIGHT;
        C4164 c4164M92543 = m9254(c4179.mo9369(enumC41783));
        C4176.EnumC4178 enumC41784 = C4176.EnumC4178.BOTTOM;
        C4164 c4164M92544 = m9254(c4179.mo9369(enumC41784));
        C4164 c4164M92545 = m9254(c41792.mo9369(enumC4178));
        C4164 c4164M92546 = m9254(c41792.mo9369(enumC41782));
        C4164 c4164M92547 = m9254(c41792.mo9369(enumC41783));
        C4164 c4164M92548 = m9254(c41792.mo9369(enumC41784));
        C4152 c4152M9256 = m9256();
        double d = f;
        double dSin = Math.sin(d);
        double d2 = i;
        Double.isNaN(d2);
        c4152M9256.m9221(c4164M92542, c4164M92544, c4164M92546, c4164M92548, (float) (dSin * d2));
        m9243(c4152M9256);
        C4152 c4152M92562 = m9256();
        double dCos = Math.cos(d);
        Double.isNaN(d2);
        c4152M92562.m9221(c4164M9254, c4164M92543, c4164M92545, c4164M92547, (float) (dCos * d2));
        m9243(c4152M92562);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m9241(C4164 c4164, C4164 c41642, int i, float f, C4164 c41643, C4164 c41644, int i2, int i3) {
        C4152 c4152M9256 = m9256();
        c4152M9256.m9212(c4164, c41642, i, f, c41643, c41644, i2);
        if (i3 != 8) {
            c4152M9256.m9208(this, i3);
        }
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public void m9242() {
        C4154 c4154;
        int i = 0;
        while (true) {
            c4154 = this.f11227;
            C4164[] c4164Arr = c4154.f11210;
            if (i >= c4164Arr.length) {
                break;
            }
            C4164 c4164 = c4164Arr[i];
            if (c4164 != null) {
                c4164.m9276();
            }
            i++;
        }
        c4154.f11209.mo9263(this.f11228, this.f11229);
        this.f11229 = 0;
        Arrays.fill(this.f11227.f11210, (Object) null);
        HashMap<String, C4164> map = this.f11216;
        if (map != null) {
            map.clear();
        }
        this.f11215 = 0;
        this.f11217.clear();
        this.f11224 = 1;
        for (int i2 = 0; i2 < this.f11225; i2++) {
            this.f11220[i2].f11203 = false;
        }
        m9232();
        this.f11225 = 0;
        if (f11212) {
            this.f11230 = new C4157(this.f11227);
        } else {
            this.f11230 = new C4152(this.f11227);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m9243(C4152 c4152) {
        C4164 c4164M9228;
        if (c4152 == null) {
            return;
        }
        boolean z = true;
        if (this.f11225 + 1 >= this.f11226 || this.f11224 + 1 >= this.f11219) {
            m9239();
        }
        boolean z2 = false;
        if (!c4152.f11206) {
            c4152.m9207(this);
            if (c4152.m9227()) {
                return;
            }
            c4152.m9223();
            if (c4152.m9210(this)) {
                C4164 c4164M9253 = m9253();
                c4152.f11201 = c4164M9253;
                m9233(c4152);
                this.f11230.mo9205(c4152);
                m9235(this.f11230, true);
                if (c4164M9253.f11248 == -1) {
                    if (c4152.f11201 == c4164M9253 && (c4164M9228 = c4152.m9228(c4164M9253)) != null) {
                        c4152.m9229(c4164M9228);
                    }
                    if (!c4152.f11206) {
                        c4152.f11201.m9279(c4152);
                    }
                    this.f11225--;
                }
            } else {
                z = false;
            }
            if (!c4152.m9225()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        m9233(c4152);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C4152 m9244(C4164 c4164, C4164 c41642, int i, int i2) {
        if (i2 == 8 && c41642.f11251 && c4164.f11248 == -1) {
            c4164.m9277(this, c41642.f11250 + i);
            return null;
        }
        C4152 c4152M9256 = m9256();
        c4152M9256.m9218(c4164, c41642, i);
        if (i2 != 8) {
            c4152M9256.m9208(this, i2);
        }
        m9243(c4152M9256);
        return c4152M9256;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m9245(C4164 c4164, int i) {
        int i2 = c4164.f11248;
        if (i2 == -1) {
            c4164.m9277(this, i);
            return;
        }
        if (i2 == -1) {
            C4152 c4152M9256 = m9256();
            c4152M9256.m9213(c4164, i);
            m9243(c4152M9256);
            return;
        }
        C4152 c4152 = this.f11220[i2];
        if (c4152.f11206) {
            c4152.f11202 = i;
            return;
        }
        if (c4152.f11205.mo9200() == 0) {
            c4152.f11206 = true;
            c4152.f11202 = i;
        } else {
            C4152 c4152M92562 = m9256();
            c4152M92562.m9217(c4164, i);
            m9243(c4152M92562);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m9246(C4164 c4164, C4164 c41642, int i, boolean z) {
        C4152 c4152M9256 = m9256();
        C4164 c4164M9257 = m9257();
        c4164M9257.f11249 = 0;
        c4152M9256.m9219(c4164, c41642, c4164M9257, i);
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m9247(C4164 c4164, C4164 c41642, int i, int i2) {
        C4152 c4152M9256 = m9256();
        C4164 c4164M9257 = m9257();
        c4164M9257.f11249 = 0;
        c4152M9256.m9219(c4164, c41642, c4164M9257, i);
        if (i2 != 8) {
            m9251(c4152M9256, (int) (c4152M9256.f11205.mo9196(c4164M9257) * (-1.0f)), i2);
        }
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m9248(C4164 c4164, C4164 c41642, int i, boolean z) {
        C4152 c4152M9256 = m9256();
        C4164 c4164M9257 = m9257();
        c4164M9257.f11249 = 0;
        c4152M9256.m9220(c4164, c41642, c4164M9257, i);
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m9249(C4164 c4164, C4164 c41642, int i, int i2) {
        C4152 c4152M9256 = m9256();
        C4164 c4164M9257 = m9257();
        c4164M9257.f11249 = 0;
        c4152M9256.m9220(c4164, c41642, c4164M9257, i);
        if (i2 != 8) {
            m9251(c4152M9256, (int) (c4152M9256.f11205.mo9196(c4164M9257) * (-1.0f)), i2);
        }
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9250(C4164 c4164, C4164 c41642, C4164 c41643, C4164 c41644, float f, int i) {
        C4152 c4152M9256 = m9256();
        c4152M9256.m9215(c4164, c41642, c41643, c41644, f);
        if (i != 8) {
            c4152M9256.m9208(this, i);
        }
        m9243(c4152M9256);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    void m9251(C4152 c4152, int i, int i2) {
        c4152.m9209(m9252(i2, null), i);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public C4164 m9252(int i, String str) {
        if (this.f11224 + 1 >= this.f11219) {
            m9239();
        }
        C4164 c4164M9231 = m9231(C4164.EnumC4165.ERROR, str);
        int i2 = this.f11215 + 1;
        this.f11215 = i2;
        this.f11224++;
        c4164M9231.f11247 = i2;
        c4164M9231.f11249 = i;
        this.f11227.f11210[i2] = c4164M9231;
        this.f11217.mo9203(c4164M9231);
        return c4164M9231;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public C4164 m9253() {
        if (this.f11224 + 1 >= this.f11219) {
            m9239();
        }
        C4164 c4164M9231 = m9231(C4164.EnumC4165.SLACK, null);
        int i = this.f11215 + 1;
        this.f11215 = i;
        this.f11224++;
        c4164M9231.f11247 = i;
        this.f11227.f11210[i] = c4164M9231;
        return c4164M9231;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public C4164 m9254(Object obj) {
        C4164 c4164M9310 = null;
        if (obj == null) {
            return null;
        }
        if (this.f11224 + 1 >= this.f11219) {
            m9239();
        }
        if (obj instanceof C4176) {
            C4176 c4176 = (C4176) obj;
            c4164M9310 = c4176.m9310();
            if (c4164M9310 == null) {
                c4176.m9317(this.f11227);
                c4164M9310 = c4176.m9310();
            }
            int i = c4164M9310.f11247;
            if (i == -1 || i > this.f11215 || this.f11227.f11210[i] == null) {
                if (i != -1) {
                    c4164M9310.m9276();
                }
                int i2 = this.f11215 + 1;
                this.f11215 = i2;
                this.f11224++;
                c4164M9310.f11247 = i2;
                c4164M9310.f11254 = C4164.EnumC4165.UNRESTRICTED;
                this.f11227.f11210[i2] = c4164M9310;
            }
        }
        return c4164M9310;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    void m9255(InterfaceC4156 interfaceC4156) throws Exception {
        m9237(interfaceC4156);
        m9235(interfaceC4156, false);
        m9234();
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public C4152 m9256() {
        C4152 c4152Mo9262;
        if (f11212) {
            c4152Mo9262 = this.f11227.f11207.mo9262();
            if (c4152Mo9262 == null) {
                c4152Mo9262 = new C4157(this.f11227);
                f11214++;
            } else {
                c4152Mo9262.m9230();
            }
        } else {
            c4152Mo9262 = this.f11227.f11208.mo9262();
            if (c4152Mo9262 == null) {
                c4152Mo9262 = new C4152(this.f11227);
                f11213++;
            } else {
                c4152Mo9262.m9230();
            }
        }
        C4164.m9273();
        return c4152Mo9262;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public C4164 m9257() {
        if (this.f11224 + 1 >= this.f11219) {
            m9239();
        }
        C4164 c4164M9231 = m9231(C4164.EnumC4165.SLACK, null);
        int i = this.f11215 + 1;
        this.f11215 = i;
        this.f11224++;
        c4164M9231.f11247 = i;
        this.f11227.f11210[i] = c4164M9231;
        return c4164M9231;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public C4154 m9258() {
        return this.f11227;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public int m9259(Object obj) {
        C4164 c4164M9310 = ((C4176) obj).m9310();
        if (c4164M9310 != null) {
            return (int) (c4164M9310.f11250 + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public void m9260() throws Exception {
        if (!this.f11221 && !this.f11222) {
            m9255(this.f11217);
            return;
        }
        for (int i = 0; i < this.f11225; i++) {
            if (!this.f11220[i].f11206) {
                m9255(this.f11217);
                return;
            }
        }
        m9234();
    }
}
