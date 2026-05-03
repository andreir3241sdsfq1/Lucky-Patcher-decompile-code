package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC0754;
import androidx.lifecycle.C0741;
import androidx.lifecycle.C0755;
import androidx.lifecycle.C0761;
import androidx.lifecycle.InterfaceC0735;
import androidx.lifecycle.InterfaceC0742;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import org.jf.dexlib2.Opcode;
import p055.C2818;
import p115.C4143;
import p118.C4146;

/* JADX INFO: renamed from: androidx.loader.app.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C0765 extends AbstractC0764 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static boolean f2624 = false;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC0735 f2625;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final C0767 f2626;

    /* JADX INFO: renamed from: androidx.loader.app.ʼ$ʻ, reason: contains not printable characters */
    public static class C0766<D> extends C0741<D> {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private final int f2627;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private final Bundle f2628;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private InterfaceC0735 f2629;

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f2627);
            sb.append(" : ");
            C2818.m7542(null, sb);
            sb.append("}}");
            return sb.toString();
        }

        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: ˆ */
        protected void mo2385() {
            if (C0765.f2624) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: ˈ */
        protected void mo2386() {
            if (C0765.f2624) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: ˉ */
        public void mo2387(InterfaceC0742<? super D> interfaceC0742) {
            super.mo2387(interfaceC0742);
            this.f2629 = null;
        }

        @Override // androidx.lifecycle.C0741, androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: ˊ */
        public void mo2388(D d) {
            super.mo2388(d);
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        C4146<D> m2478(boolean z) {
            if (C0765.f2624) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        public void m2479(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f2627);
            printWriter.print(" mArgs=");
            printWriter.println(this.f2628);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        void m2480() {
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.ʼ$ʼ, reason: contains not printable characters */
    static class C0767 extends AbstractC0754 {

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private static final C0755.InterfaceC0757 f2630 = new C0768();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private C4143<C0766> f2631 = new C4143<>();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean f2632 = false;

        /* JADX INFO: renamed from: androidx.loader.app.ʼ$ʼ$ʻ, reason: contains not printable characters */
        static class C0768 implements C0755.InterfaceC0757 {
            C0768() {
            }

            @Override // androidx.lifecycle.C0755.InterfaceC0757
            /* JADX INFO: renamed from: ʻ */
            public <T extends AbstractC0754> T mo2224(Class<T> cls) {
                return new C0767();
            }
        }

        C0767() {
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        static C0767 m2481(C0761 c0761) {
            return (C0767) new C0755(c0761, f2630).m2466(C0767.class);
        }

        @Override // androidx.lifecycle.AbstractC0754
        /* JADX INFO: renamed from: ʾ */
        protected void mo2213() {
            super.mo2213();
            int iM9179 = this.f2631.m9179();
            for (int i = 0; i < iM9179; i++) {
                this.f2631.m9180(i).m2478(true);
            }
            this.f2631.m9172();
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m2482(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f2631.m9179() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f2631.m9179(); i++) {
                    C0766 c0766M9180 = this.f2631.m9180(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f2631.m9177(i));
                    printWriter.print(": ");
                    printWriter.println(c0766M9180.toString());
                    c0766M9180.m2479(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        void m2483() {
            int iM9179 = this.f2631.m9179();
            for (int i = 0; i < iM9179; i++) {
                this.f2631.m9180(i).m2480();
            }
        }
    }

    C0765(InterfaceC0735 interfaceC0735, C0761 c0761) {
        this.f2625 = interfaceC0735;
        this.f2626 = C0767.m2481(c0761);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Opcode.VOLATILE_FIELD_ACCESSOR);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C2818.m7542(this.f2625, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.loader.app.AbstractC0764
    @Deprecated
    /* JADX INFO: renamed from: ʻ */
    public void mo2476(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f2626.m2482(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.AbstractC0764
    /* JADX INFO: renamed from: ʽ */
    public void mo2477() {
        this.f2626.m2483();
    }
}
