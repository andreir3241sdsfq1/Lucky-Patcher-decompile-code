package p077;

/* JADX INFO: renamed from: ʽﾞ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C2910<T> extends AbstractC2933<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final C2910<Object> f8968 = new C2910<>();

    private C2910() {
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static <T> AbstractC2933<T> m7837() {
        return f8968;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }

    @Override // p077.AbstractC2933
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public T mo7838(T t) {
        return (T) C2938.m7896(t, "use Optional.orNull() instead of Optional.or(null)");
    }
}
