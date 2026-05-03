package p040;

/* JADX INFO: renamed from: ʼי.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2715 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public String f7466;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public String f7467;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public String f7468;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public byte[] f7469;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public byte[] f7470;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public byte[] f7471;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public byte[] f7472;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public boolean f7473;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean f7474;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f7475;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean f7476;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public byte[] f7477;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean f7478;

    public C2715(String str, String str2) {
        this.f7474 = false;
        this.f7475 = false;
        this.f7477 = null;
        this.f7478 = false;
        this.f7466 = str;
        this.f7467 = str2;
        this.f7469 = new byte[4];
        this.f7470 = new byte[4];
        this.f7473 = false;
        this.f7471 = new byte[2];
        this.f7472 = new byte[2];
        this.f7468 = "";
        this.f7476 = false;
    }

    public C2715(String str, String str2, String str3) {
        this.f7468 = "";
        this.f7469 = null;
        this.f7470 = null;
        this.f7471 = null;
        this.f7472 = null;
        this.f7473 = false;
        this.f7474 = false;
        this.f7475 = false;
        this.f7476 = false;
        this.f7477 = null;
        this.f7478 = false;
        this.f7466 = str;
        this.f7467 = str2;
        if (str3 != null && !str3.equals("")) {
            this.f7476 = true;
            this.f7468 = str3;
            this.f7477 = new byte[4];
        } else {
            this.f7468 = "";
            this.f7476 = false;
        }
        this.f7469 = new byte[4];
        this.f7470 = new byte[4];
        this.f7473 = false;
        this.f7471 = new byte[2];
        this.f7472 = new byte[2];
    }

    public C2715(C2715 c2715) {
        this.f7466 = "";
        this.f7467 = "";
        this.f7468 = "";
        this.f7469 = null;
        this.f7470 = null;
        this.f7471 = null;
        this.f7472 = null;
        this.f7473 = false;
        this.f7474 = false;
        this.f7475 = false;
        this.f7476 = false;
        this.f7477 = null;
        this.f7478 = false;
        this.f7466 = c2715.f7466;
        this.f7467 = c2715.f7467;
        this.f7468 = c2715.f7468;
        byte[] bArr = new byte[4];
        this.f7469 = bArr;
        this.f7470 = new byte[4];
        this.f7471 = new byte[2];
        this.f7472 = new byte[2];
        byte[] bArr2 = c2715.f7469;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = c2715.f7470;
        System.arraycopy(bArr3, 0, this.f7470, 0, bArr3.length);
        byte[] bArr4 = c2715.f7471;
        System.arraycopy(bArr4, 0, this.f7471, 0, bArr4.length);
        byte[] bArr5 = c2715.f7472;
        System.arraycopy(bArr5, 0, this.f7472, 0, bArr5.length);
        this.f7473 = c2715.f7473;
        this.f7474 = c2715.f7474;
        this.f7475 = c2715.f7475;
        this.f7476 = c2715.f7476;
    }
}
