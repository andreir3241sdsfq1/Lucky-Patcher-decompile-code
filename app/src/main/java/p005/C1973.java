package p005;

/* JADX INFO: renamed from: ʻʿ.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1973 extends AbstractC1961 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C1956 f6217;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6218;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f6219;

    public C1973(C1974 c1974) {
        this.f6217 = (C1956) c1974.f6094;
        this.f6218 = c1974.m5703();
        this.f6219 = c1974.m5703();
    }

    @Override // p011.InterfaceC2075
    public String getExceptionType() {
        return this.f6217.m5747(this.f6218);
    }

    @Override // p011.InterfaceC2075
    public int getHandlerCodeAddress() {
        return this.f6219;
    }
}
