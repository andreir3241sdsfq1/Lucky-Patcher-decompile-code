package p021;

import p138.C4447;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻᵢ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2207 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static int m5862(int i) {
        if (i < 0 || i > 5) {
            throw new IllegalArgumentException(String.format("Invalid register count: %d. Must be between 0 and 5, inclusive.", Integer.valueOf(i)));
        }
        return i;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m5863(int i) {
        if (i < -128 || i > 127) {
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -128 and 127, inclusive.", Integer.valueOf(i)));
        }
        return i;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m5864(int i) {
        if ((i & (-256)) == 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v255, inclusive.", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m5865(EnumC4442 enumC4442, EnumC4441 enumC4441) {
        if (enumC4442.f12324 != enumC4441) {
            throw new IllegalArgumentException(String.format("Invalid opcode %s for %s", enumC4442.f12322, enumC4441.name()));
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static int m5866(int i) {
        if ((65535 & i) == 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid literal value: %d. Low 16 bits must be zeroed out.", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static long m5867(long j) {
        if ((281474976710655L & j) == 0) {
            return j;
        }
        throw new IllegalArgumentException(String.format("Invalid literal value: %d. Low 48 bits must be zeroed out.", Long.valueOf(j)));
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static int m5868(int i) {
        if (i < -8 || i > 7) {
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -8 and 7, inclusive.", Integer.valueOf(i)));
        }
        return i;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static int m5869(int i) {
        if ((i & (-16)) == 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v15, inclusive.", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static int m5870(int i) {
        if ((i & (-256)) == 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid register count: %d. Must be between 0 and 255, inclusive.", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static int m5871(int i) {
        if (i < -32768 || i > 32767) {
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -32768 and 32767, inclusive.", Integer.valueOf(i)));
        }
        return i;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static int m5872(int i) {
        if (((-65536) & i) == 0) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v65535, inclusive.", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m5873(int i, int i2) {
        if (i > i2) {
            if (i2 != 0) {
                throw new IllegalArgumentException(String.format("Invalid value_arg value %d for an encoded_value. Expecting 0..%d, inclusive", Integer.valueOf(i), Integer.valueOf(i2)));
            }
            throw new IllegalArgumentException(String.format("Invalid value_arg value %d for an encoded_value. Expecting 0", Integer.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static int m5874(int i) {
        if (C4447.m9985(i)) {
            return i;
        }
        throw new IllegalArgumentException(String.format("Invalid verification error value: %d. Must be between 1 and 9, inclusive", Integer.valueOf(i)));
    }
}
