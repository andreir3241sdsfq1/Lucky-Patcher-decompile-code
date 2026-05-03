package p077;

/* JADX INFO: renamed from: ʽﾞ.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C2947<T> extends AbstractC2933<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final T f8999;

    C2947(T t) {
        this.f8999 = t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2947) {
            return this.f8999.equals(((C2947) obj).f8999);
        }
        return false;
    }

    public int hashCode() {
        return this.f8999.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f8999 + ")";
    }

    @Override // p077.AbstractC2933
    /* JADX INFO: renamed from: ʽ */
    public T mo7838(T t) {
        C2938.m7896(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.f8999;
    }
}
