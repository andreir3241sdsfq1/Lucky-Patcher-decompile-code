package p140;

import p015.InterfaceC2151;

/* JADX INFO: renamed from: ﹶﹶ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4487 implements InterfaceC2151 {
    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return getType().charAt(i);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof InterfaceC2151) {
            return getType().equals(((InterfaceC2151) obj).getType());
        }
        if (obj instanceof CharSequence) {
            return getType().equals(obj.toString());
        }
        return false;
    }

    public int hashCode() {
        return getType().hashCode();
    }

    @Override // java.lang.CharSequence
    public int length() {
        return getType().length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return getType().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return getType();
    }

    @Override // java.lang.Comparable
    public int compareTo(CharSequence charSequence) {
        return getType().compareTo(charSequence.toString());
    }
}
