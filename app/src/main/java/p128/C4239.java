package p128;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p055.InterfaceC2817;
import p115.C4135;
import p115.C4142;
import p128.C4245;
import p137.C4426;

/* JADX INFO: renamed from: ᴵᴵ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4239 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final C4135<String, Typeface> f11586 = new C4135<>(16);

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static final ExecutorService f11587 = C4249.m9548("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final Object f11588 = new Object();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static final C4142<String, ArrayList<InterfaceC2817<C4244>>> f11589 = new C4142<>();

    /* JADX INFO: renamed from: ᴵᴵ.ˆ$ʻ, reason: contains not printable characters */
    class CallableC4240 implements Callable<C4244> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f11590;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Context f11591;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C4238 f11592;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f11593;

        CallableC4240(String str, Context context, C4238 c4238, int i) {
            this.f11590 = str;
            this.f11591 = context;
            this.f11592 = c4238;
            this.f11593 = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C4244 call() {
            return C4239.m9528(this.f11590, this.f11591, this.f11592, this.f11593);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˆ$ʼ, reason: contains not printable characters */
    class C4241 implements InterfaceC2817<C4244> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ C4231 f11594;

        C4241(C4231 c4231) {
            this.f11594 = c4231;
        }

        @Override // p055.InterfaceC2817
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7541(C4244 c4244) {
            this.f11594.m9509(c4244);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˆ$ʽ, reason: contains not printable characters */
    class CallableC4242 implements Callable<C4244> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f11595;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Context f11596;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ C4238 f11597;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final /* synthetic */ int f11598;

        CallableC4242(String str, Context context, C4238 c4238, int i) {
            this.f11595 = str;
            this.f11596 = context;
            this.f11597 = c4238;
            this.f11598 = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C4244 call() {
            return C4239.m9528(this.f11595, this.f11596, this.f11597, this.f11598);
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˆ$ʾ, reason: contains not printable characters */
    class C4243 implements InterfaceC2817<C4244> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ String f11599;

        C4243(String str) {
            this.f11599 = str;
        }

        @Override // p055.InterfaceC2817
        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7541(C4244 c4244) {
            synchronized (C4239.f11588) {
                try {
                    C4142<String, ArrayList<InterfaceC2817<C4244>>> c4142 = C4239.f11589;
                    ArrayList<InterfaceC2817<C4244>> arrayList = c4142.get(this.f11599);
                    if (arrayList == null) {
                        return;
                    }
                    c4142.remove(this.f11599);
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList.get(i).mo7541(c4244);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static String m9526(C4238 c4238, int i) {
        return c4238.m9522() + "-" + i;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m9527(C4245.C4246 c4246) {
        int i = 1;
        if (c4246.m9539() != 0) {
            return c4246.m9539() != 1 ? -3 : -2;
        }
        C4245.C4247[] c4247ArrM9538 = c4246.m9538();
        if (c4247ArrM9538 != null && c4247ArrM9538.length != 0) {
            i = 0;
            for (C4245.C4247 c4247 : c4247ArrM9538) {
                int iM9541 = c4247.m9541();
                if (iM9541 != 0) {
                    if (iM9541 < 0) {
                        return -3;
                    }
                    return iM9541;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static C4244 m9528(String str, Context context, C4238 c4238, int i) {
        C4135<String, Typeface> c4135 = f11586;
        Typeface typefaceM9142 = c4135.m9142(str);
        if (typefaceM9142 != null) {
            return new C4244(typefaceM9142);
        }
        try {
            C4245.C4246 c4246M9515 = C4236.m9515(context, c4238, null);
            int iM9527 = m9527(c4246M9515);
            if (iM9527 != 0) {
                return new C4244(iM9527);
            }
            Typeface typefaceM9910 = C4426.m9910(context, null, c4246M9515.m9538(), i);
            if (typefaceM9910 == null) {
                return new C4244(-3);
            }
            c4135.m9143(str, typefaceM9910);
            return new C4244(typefaceM9910);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C4244(-1);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static Typeface m9529(Context context, C4238 c4238, int i, Executor executor, C4231 c4231) {
        String strM9526 = m9526(c4238, i);
        Typeface typefaceM9142 = f11586.m9142(strM9526);
        if (typefaceM9142 != null) {
            c4231.m9509(new C4244(typefaceM9142));
            return typefaceM9142;
        }
        C4241 c4241 = new C4241(c4231);
        synchronized (f11588) {
            try {
                C4142<String, ArrayList<InterfaceC2817<C4244>>> c4142 = f11589;
                ArrayList<InterfaceC2817<C4244>> arrayList = c4142.get(strM9526);
                if (arrayList != null) {
                    arrayList.add(c4241);
                    return null;
                }
                ArrayList<InterfaceC2817<C4244>> arrayList2 = new ArrayList<>();
                arrayList2.add(c4241);
                c4142.put(strM9526, arrayList2);
                CallableC4242 callableC4242 = new CallableC4242(strM9526, context, c4238, i);
                if (executor == null) {
                    executor = f11587;
                }
                C4249.m9549(executor, callableC4242, new C4243(strM9526));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static Typeface m9530(Context context, C4238 c4238, C4231 c4231, int i, int i2) {
        String strM9526 = m9526(c4238, i);
        Typeface typefaceM9142 = f11586.m9142(strM9526);
        if (typefaceM9142 != null) {
            c4231.m9509(new C4244(typefaceM9142));
            return typefaceM9142;
        }
        if (i2 == -1) {
            C4244 c4244M9528 = m9528(strM9526, context, c4238, i);
            c4231.m9509(c4244M9528);
            return c4244M9528.f11600;
        }
        try {
            C4244 c4244 = (C4244) C4249.m9550(f11587, new CallableC4240(strM9526, context, c4238, i), i2);
            c4231.m9509(c4244);
            return c4244.f11600;
        } catch (InterruptedException unused) {
            c4231.m9509(new C4244(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: ᴵᴵ.ˆ$ʿ, reason: contains not printable characters */
    static final class C4244 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Typeface f11600;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final int f11601;

        C4244(int i) {
            this.f11600 = null;
            this.f11601 = i;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean m9535() {
            return this.f11601 == 0;
        }

        @SuppressLint({"WrongConstant"})
        C4244(Typeface typeface) {
            this.f11600 = typeface;
            this.f11601 = 0;
        }
    }
}
