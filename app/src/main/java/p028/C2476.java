package p028;

import p055.C2820;

/* JADX INFO: renamed from: ʼʼ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2476 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object f6714;

    private C2476(Object obj) {
        this.f6714 = obj;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static C2476 m6572(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C2476(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2476.class != obj.getClass()) {
            return false;
        }
        return C2820.m7544(this.f6714, ((C2476) obj).f6714);
    }

    public int hashCode() {
        Object obj = this.f6714;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f6714 + "}";
    }
}
