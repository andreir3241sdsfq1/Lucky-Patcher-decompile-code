package p037;

import java.io.File;
import java.io.IOException;
import p085.C3069;
import p086.C3651;
import ru.aaaaabai.installer.R;

/* JADX INFO: renamed from: ʼˎ.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2586 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f7061;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f7062;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private File f7063;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f7064;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private int f7066;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private String[] f7067;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private String f7068;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f7065 = 0;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f7069 = "";

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f7070 = 0;

    public C2586(String str) {
        this.f7068 = str;
        this.f7061 = C3069.m8088().getString("download_resume_lastModified_" + str, "");
        C3069.m8102("Server lastModified:" + this.f7061);
        this.f7062 = 9000;
        this.f7064 = true;
        this.f7066 = 2;
        this.f7067 = new String[]{"Downloading", "Complete", "Pause", "Error"};
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private void m6952(File file) throws IOException {
        C3651.m8345(C2604.m7144(R.string.download_progress_dialog_message_prepare_downloading));
        boolean z = true;
        C2574 c2574M7121 = C2604.m7121(false, this.f7068);
        if (c2574M7121 == null) {
            throw new IOException("Prepare download is fail!");
        }
        this.f7069 = c2574M7121.m6939().getHeaderField("Last-Modified");
        this.f7065 = c2574M7121.m6939().getContentLength();
        this.f7063 = file;
        C3069.m8102("10");
        if (this.f7063.exists() && this.f7063.length() < this.f7065 && this.f7069.equalsIgnoreCase(this.f7061)) {
            z = false;
        }
        this.f7064 = z;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private void m6953(int i, byte[] bArr, boolean z) throws IOException {
        C3069.m8102("Prepare download fro array");
        C3651.m8345(C2604.m7144(R.string.download_progress_dialog_message_prepare_downloading));
        boolean z2 = true;
        C2574 c2574M7121 = C2604.m7121(false, this.f7068);
        if (c2574M7121 == null) {
            if (z) {
                m6957(4);
                C3069.m8102("File not found on server");
            }
            throw new IOException("Prepare download is fail!");
        }
        this.f7069 = c2574M7121.m6939().getHeaderField("Last-Modified");
        int contentLength = c2574M7121.m6939().getContentLength();
        this.f7065 = contentLength;
        if (bArr == null) {
            byte[] bArr2 = new byte[contentLength];
        }
        C3069.m8102("10");
        if (i < this.f7065 && this.f7069.equalsIgnoreCase(this.f7061)) {
            z2 = false;
        }
        this.f7064 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[Catch: IOException -> 0x004b, TRY_LEAVE, TryCatch #2 {IOException -> 0x004b, blocks: (B:14:0x003e, B:17:0x0047, B:20:0x004e, B:25:0x0083, B:28:0x00b8, B:51:0x01d1, B:52:0x01db, B:53:0x01e4, B:29:0x00fd, B:31:0x0103, B:32:0x0106, B:34:0x0110, B:35:0x0117, B:55:0x01e7, B:23:0x0076, B:37:0x0198, B:38:0x019a, B:40:0x01a0, B:42:0x01a7, B:44:0x01bf, B:46:0x01c8), top: B:65:0x003e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e7 A[Catch: IOException -> 0x004b, TRY_LEAVE, TryCatch #2 {IOException -> 0x004b, blocks: (B:14:0x003e, B:17:0x0047, B:20:0x004e, B:25:0x0083, B:28:0x00b8, B:51:0x01d1, B:52:0x01db, B:53:0x01e4, B:29:0x00fd, B:31:0x0103, B:32:0x0106, B:34:0x0110, B:35:0x0117, B:55:0x01e7, B:23:0x0076, B:37:0x0198, B:38:0x019a, B:40:0x01a0, B:42:0x01a7, B:44:0x01bf, B:46:0x01c8), top: B:65:0x003e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ea A[SYNTHETIC] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6954() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2586.m6954():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2 A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #2 {IOException -> 0x0070, blocks: (B:18:0x002f, B:20:0x004f, B:25:0x0075, B:26:0x0078, B:29:0x007e, B:30:0x0081, B:35:0x00b2, B:38:0x00e2, B:57:0x020e, B:58:0x0215, B:59:0x021b, B:39:0x0118, B:61:0x021e, B:33:0x00a5, B:41:0x0192, B:42:0x0194, B:44:0x019a, B:46:0x01a1, B:48:0x01a6, B:51:0x01b1, B:53:0x01e2, B:55:0x01e6), top: B:73:0x002f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021e A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #2 {IOException -> 0x0070, blocks: (B:18:0x002f, B:20:0x004f, B:25:0x0075, B:26:0x0078, B:29:0x007e, B:30:0x0081, B:35:0x00b2, B:38:0x00e2, B:57:0x020e, B:58:0x0215, B:59:0x021b, B:39:0x0118, B:61:0x021e, B:33:0x00a5, B:41:0x0192, B:42:0x0194, B:44:0x019a, B:46:0x01a1, B:48:0x01a6, B:51:0x01b1, B:53:0x01e2, B:55:0x01e6), top: B:73:0x002f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0221 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m6955(boolean r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037.C2586.m6955(boolean):byte[]");
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int m6956() {
        return this.f7066;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m6957(int i) {
        this.f7066 = i;
    }
}
