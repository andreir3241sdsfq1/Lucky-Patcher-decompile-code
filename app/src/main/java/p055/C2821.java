package p055;

/* JADX INFO: renamed from: ʽʽ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2821<F, S> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public final F f8749;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public final S f8750;

    public boolean equals(Object obj) {
        if (!(obj instanceof C2821)) {
            return false;
        }
        C2821 c2821 = (C2821) obj;
        return C2820.m7544(c2821.f8749, this.f8749) && C2820.m7544(c2821.f8750, this.f8750);
    }

    public int hashCode() {
        F f = this.f8749;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.f8750;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f8749 + " " + this.f8750 + "}";
    }
}
