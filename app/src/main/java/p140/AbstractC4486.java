package p140;

import p015.InterfaceC2150;

/* JADX INFO: renamed from: ﹶﹶ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4486 implements InterfaceC2150 {
    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return getString().charAt(i);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof InterfaceC2150)) {
            return false;
        }
        return getString().equals(((InterfaceC2150) obj).getString());
    }

    public int hashCode() {
        return getString().hashCode();
    }

    @Override // java.lang.CharSequence
    public int length() {
        return getString().length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return getString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return getString();
    }

    @Override // java.lang.Comparable
    public int compareTo(CharSequence charSequence) {
        return getString().compareTo(charSequence.toString());
    }
}
