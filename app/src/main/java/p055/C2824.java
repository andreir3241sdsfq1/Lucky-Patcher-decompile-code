package p055;

/* JADX INFO: renamed from: ʽʽ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2824<T> extends C2823<T> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final Object f8753;

    public C2824(int i) {
        super(i);
        this.f8753 = new Object();
    }

    @Override // p055.C2823, p055.InterfaceC2822
    /* JADX INFO: renamed from: ʻ */
    public boolean mo7546(T t) {
        boolean zMo7546;
        synchronized (this.f8753) {
            zMo7546 = super.mo7546(t);
        }
        return zMo7546;
    }

    @Override // p055.C2823, p055.InterfaceC2822
    /* JADX INFO: renamed from: ʼ */
    public T mo7547() {
        T t;
        synchronized (this.f8753) {
            t = (T) super.mo7547();
        }
        return t;
    }
}
