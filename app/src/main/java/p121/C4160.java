package p121;

/* JADX INFO: renamed from: ـ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4160<T> implements InterfaceC4159<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object[] f11232;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f11233;

    C4160(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f11232 = new Object[i];
    }

    @Override // p121.InterfaceC4159
    /* JADX INFO: renamed from: ʻ */
    public boolean mo9261(T t) {
        int i = this.f11233;
        Object[] objArr = this.f11232;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f11233 = i + 1;
        return true;
    }

    @Override // p121.InterfaceC4159
    /* JADX INFO: renamed from: ʼ */
    public T mo9262() {
        int i = this.f11233;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f11232;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f11233 = i - 1;
        return t;
    }

    @Override // p121.InterfaceC4159
    /* JADX INFO: renamed from: ʽ */
    public void mo9263(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.f11233;
            Object[] objArr = this.f11232;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.f11233 = i3 + 1;
            }
        }
    }
}
