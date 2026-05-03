package androidx.loader.app;

import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0762;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.loader.app.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0764 {
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <T extends InterfaceC0735 & InterfaceC0762> AbstractC0764 m2475(T t) {
        return new C0765(t, t.getViewModelStore());
    }

    @Deprecated
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public abstract void mo2476(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public abstract void mo2477();
}
