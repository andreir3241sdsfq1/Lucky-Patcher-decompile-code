package p082;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: ʾʾ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2994 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC2997 f9056;

    /* JADX INFO: renamed from: ʾʾ.ˆ$ʽ, reason: contains not printable characters */
    private interface InterfaceC2997 {
        /* JADX INFO: renamed from: ʻ */
        void mo7994();

        /* JADX INFO: renamed from: ʼ */
        Uri mo7995();

        /* JADX INFO: renamed from: ʽ */
        ClipDescription mo7996();

        /* JADX INFO: renamed from: ʾ */
        Object mo7997();

        /* JADX INFO: renamed from: ʿ */
        Uri mo7998();
    }

    public C2994(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f9056 = new C2995(uri, clipDescription, uri2);
        } else {
            this.f9056 = new C2996(uri, clipDescription, uri2);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C2994 m7988(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C2994(new C2995(obj));
        }
        return null;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public Uri m7989() {
        return this.f9056.mo7998();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public ClipDescription m7990() {
        return this.f9056.mo7996();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public Uri m7991() {
        return this.f9056.mo7995();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m7992() {
        this.f9056.mo7994();
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public Object m7993() {
        return this.f9056.mo7997();
    }

    /* JADX INFO: renamed from: ʾʾ.ˆ$ʻ, reason: contains not printable characters */
    private static final class C2995 implements InterfaceC2997 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final InputContentInfo f9057;

        C2995(Object obj) {
            this.f9057 = (InputContentInfo) obj;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void mo7994() {
            this.f9057.requestPermission();
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public Uri mo7995() {
            return this.f9057.getLinkUri();
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public ClipDescription mo7996() {
            return this.f9057.getDescription();
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public Object mo7997() {
            return this.f9057;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public Uri mo7998() {
            return this.f9057.getContentUri();
        }

        C2995(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f9057 = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private C2994(InterfaceC2997 interfaceC2997) {
        this.f9056 = interfaceC2997;
    }

    /* JADX INFO: renamed from: ʾʾ.ˆ$ʼ, reason: contains not printable characters */
    private static final class C2996 implements InterfaceC2997 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final Uri f9058;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final ClipDescription f9059;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private final Uri f9060;

        C2996(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f9058 = uri;
            this.f9059 = clipDescription;
            this.f9060 = uri2;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʼ */
        public Uri mo7995() {
            return this.f9060;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʽ */
        public ClipDescription mo7996() {
            return this.f9059;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʾ */
        public Object mo7997() {
            return null;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʿ */
        public Uri mo7998() {
            return this.f9058;
        }

        @Override // p082.C2994.InterfaceC2997
        /* JADX INFO: renamed from: ʻ */
        public void mo7994() {
        }
    }
}
