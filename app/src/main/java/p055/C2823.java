package p055;

/* JADX INFO: renamed from: ʽʽ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2823<T> implements InterfaceC2822<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Object[] f8751;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f8752;

    public C2823(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f8751 = new Object[i];
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean m7548(T t) {
        for (int i = 0; i < this.f8752; i++) {
            if (this.f8751[i] == t) {
                return true;
            }
        }
        return false;
    }

    @Override // p055.InterfaceC2822
    /* JADX INFO: renamed from: ʻ */
    public boolean mo7546(T t) {
        if (m7548(t)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i = this.f8752;
        Object[] objArr = this.f8751;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f8752 = i + 1;
        return true;
    }

    @Override // p055.InterfaceC2822
    /* JADX INFO: renamed from: ʼ */
    public T mo7547() {
        int i = this.f8752;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f8751;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f8752 = i - 1;
        return t;
    }
}
