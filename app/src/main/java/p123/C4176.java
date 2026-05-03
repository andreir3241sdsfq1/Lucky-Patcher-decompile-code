package p123;

import java.util.HashSet;
import java.util.Iterator;
import p121.C4154;
import p121.C4164;

/* JADX INFO: renamed from: ٴ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4176 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final C4179 f11319;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final EnumC4178 f11320;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C4176 f11321;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    C4164 f11324;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private HashSet<C4176> f11318 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public int f11322 = 0;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f11323 = -1;

    /* JADX INFO: renamed from: ٴ.ʾ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C4177 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f11325;

        static {
            int[] iArr = new int[EnumC4178.values().length];
            f11325 = iArr;
            try {
                iArr[EnumC4178.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11325[EnumC4178.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11325[EnumC4178.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11325[EnumC4178.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11325[EnumC4178.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11325[EnumC4178.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11325[EnumC4178.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11325[EnumC4178.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11325[EnumC4178.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: ٴ.ʾ$ʼ, reason: contains not printable characters */
    public enum EnumC4178 {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C4176(C4179 c4179, EnumC4178 enumC4178) {
        this.f11319 = c4179;
        this.f11320 = enumC4178;
    }

    public String toString() {
        return this.f11319.m9379() + ":" + this.f11320.toString();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m9306(C4176 c4176, int i, int i2, boolean z) {
        if (c4176 == null) {
            m9316();
            return true;
        }
        if (!z && !m9315(c4176)) {
            return false;
        }
        this.f11321 = c4176;
        if (c4176.f11318 == null) {
            c4176.f11318 = new HashSet<>();
        }
        this.f11321.f11318.add(this);
        if (i > 0) {
            this.f11322 = i;
        } else {
            this.f11322 = 0;
        }
        this.f11323 = i2;
        return true;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public int m9307() {
        C4176 c4176;
        if (this.f11319.m9366() == 8) {
            return 0;
        }
        return (this.f11323 <= -1 || (c4176 = this.f11321) == null || c4176.f11319.m9366() != 8) ? this.f11322 : this.f11323;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final C4176 m9308() {
        switch (C4177.f11325[this.f11320.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f11319.f11365;
            case 3:
                return this.f11319.f11395;
            case 4:
                return this.f11319.f11363;
            case 5:
                return this.f11319.f11338;
            default:
                throw new AssertionError(this.f11320.name());
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C4179 m9309() {
        return this.f11319;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C4164 m9310() {
        return this.f11324;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C4176 m9311() {
        return this.f11321;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public EnumC4178 m9312() {
        return this.f11320;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean m9313() {
        HashSet<C4176> hashSet = this.f11318;
        if (hashSet == null) {
            return false;
        }
        Iterator<C4176> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m9308().m9314()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean m9314() {
        return this.f11321 != null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m9315(C4176 c4176) {
        if (c4176 == null) {
            return false;
        }
        EnumC4178 enumC4178M9312 = c4176.m9312();
        EnumC4178 enumC4178 = this.f11320;
        if (enumC4178M9312 == enumC4178) {
            return enumC4178 != EnumC4178.BASELINE || (c4176.m9309().m9387() && m9309().m9387());
        }
        switch (C4177.f11325[enumC4178.ordinal()]) {
            case 1:
                return (enumC4178M9312 == EnumC4178.BASELINE || enumC4178M9312 == EnumC4178.CENTER_X || enumC4178M9312 == EnumC4178.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = enumC4178M9312 == EnumC4178.LEFT || enumC4178M9312 == EnumC4178.RIGHT;
                if (c4176.m9309() instanceof C4183) {
                    return z || enumC4178M9312 == EnumC4178.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = enumC4178M9312 == EnumC4178.TOP || enumC4178M9312 == EnumC4178.BOTTOM;
                if (c4176.m9309() instanceof C4183) {
                    return z2 || enumC4178M9312 == EnumC4178.CENTER_Y;
                }
                return z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f11320.name());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m9316() {
        HashSet<C4176> hashSet;
        C4176 c4176 = this.f11321;
        if (c4176 != null && (hashSet = c4176.f11318) != null) {
            hashSet.remove(this);
        }
        this.f11321 = null;
        this.f11322 = 0;
        this.f11323 = -1;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m9317(C4154 c4154) {
        C4164 c4164 = this.f11324;
        if (c4164 == null) {
            this.f11324 = new C4164(C4164.EnumC4165.UNRESTRICTED, null);
        } else {
            c4164.m9276();
        }
    }
}
