package p105;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p028.C2417;
import p028.C2422;
import p028.InterfaceC2421;

/* JADX INFO: renamed from: ˈ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4058 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Interpolator f10951;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    InterfaceC2421 f10952;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f10953;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private long f10950 = -1;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private final C2422 f10954 = new C4059();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final ArrayList<C2417> f10949 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ.ˊ$ʻ, reason: contains not printable characters */
    class C4059 extends C2422 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private boolean f10955 = false;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f10956 = 0;

        C4059() {
        }

        @Override // p028.InterfaceC2421
        /* JADX INFO: renamed from: ʻ */
        public void mo146(View view) {
            int i = this.f10956 + 1;
            this.f10956 = i;
            if (i == C4058.this.f10949.size()) {
                InterfaceC2421 interfaceC2421 = C4058.this.f10952;
                if (interfaceC2421 != null) {
                    interfaceC2421.mo146(null);
                }
                m8911();
            }
        }

        @Override // p028.C2422, p028.InterfaceC2421
        /* JADX INFO: renamed from: ʼ */
        public void mo274(View view) {
            if (this.f10955) {
                return;
            }
            this.f10955 = true;
            InterfaceC2421 interfaceC2421 = C4058.this.f10952;
            if (interfaceC2421 != null) {
                interfaceC2421.mo274(null);
            }
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        void m8911() {
            this.f10956 = 0;
            this.f10955 = false;
            C4058.this.m8904();
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8903() {
        if (this.f10953) {
            Iterator<C2417> it = this.f10949.iterator();
            while (it.hasNext()) {
                it.next().m6460();
            }
            this.f10953 = false;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    void m8904() {
        this.f10953 = false;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public C4058 m8905(C2417 c2417) {
        if (!this.f10953) {
            this.f10949.add(c2417);
        }
        return this;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C4058 m8906(C2417 c2417, C2417 c24172) {
        this.f10949.add(c2417);
        c24172.m6465(c2417.m6461());
        this.f10949.add(c24172);
        return this;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C4058 m8907(long j) {
        if (!this.f10953) {
            this.f10950 = j;
        }
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C4058 m8908(Interpolator interpolator) {
        if (!this.f10953) {
            this.f10951 = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public C4058 m8909(InterfaceC2421 interfaceC2421) {
        if (!this.f10953) {
            this.f10952 = interfaceC2421;
        }
        return this;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8910() {
        if (this.f10953) {
            return;
        }
        for (C2417 c2417 : this.f10949) {
            long j = this.f10950;
            if (j >= 0) {
                c2417.m6462(j);
            }
            Interpolator interpolator = this.f10951;
            if (interpolator != null) {
                c2417.m6463(interpolator);
            }
            if (this.f10952 != null) {
                c2417.m6464(this.f10954);
            }
            c2417.m6467();
        }
        this.f10953 = true;
    }
}
