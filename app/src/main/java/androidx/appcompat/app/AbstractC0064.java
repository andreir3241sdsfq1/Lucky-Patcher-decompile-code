package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.C0043;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p105.AbstractC4047;
import p115.C4131;

/* JADX INFO: renamed from: androidx.appcompat.app.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0064 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f254 = -100;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final C4131<WeakReference<AbstractC0064>> f255 = new C4131<>();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static final Object f256 = new Object();

    AbstractC0064() {
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m179(AbstractC0064 abstractC0064) {
        synchronized (f256) {
            m184(abstractC0064);
            f255.add(new WeakReference<>(abstractC0064));
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static AbstractC0064 m180(Activity activity, InterfaceC0063 interfaceC0063) {
        return new LayoutInflaterFactory2C0065(activity, interfaceC0063);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static AbstractC0064 m181(Dialog dialog, InterfaceC0063 interfaceC0063) {
        return new LayoutInflaterFactory2C0065(dialog, interfaceC0063);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static int m182() {
        return f254;
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    static void m183(AbstractC0064 abstractC0064) {
        synchronized (f256) {
            m184(abstractC0064);
        }
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private static void m184(AbstractC0064 abstractC0064) {
        synchronized (f256) {
            try {
                Iterator<WeakReference<AbstractC0064>> it = f255.iterator();
                while (it.hasNext()) {
                    AbstractC0064 abstractC00642 = it.next().get();
                    if (abstractC00642 == abstractC0064 || abstractC00642 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    public abstract void mo185(View view);

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    public abstract void mo186(Toolbar toolbar);

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    public abstract void mo187(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public abstract void mo188(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public abstract void mo189(CharSequence charSequence);

    @Deprecated
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m190(Context context) {
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public void mo191(int i) {
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public Context mo192(Context context) {
        m190(context);
        return context;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public abstract <T extends View> T mo193(int i);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract C0043.InterfaceC0045 mo194();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public int mo195() {
        return -100;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public abstract MenuInflater mo196();

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public abstract AbstractC0037 mo197();

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public abstract void mo198();

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public abstract AbstractC4047 mo199(AbstractC4047.InterfaceC4048 interfaceC4048);

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public abstract void mo200();

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public abstract void mo201(Configuration configuration);

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public abstract boolean mo202(int i);

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public abstract void mo203(Bundle bundle);

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public abstract void mo204(int i);

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public abstract void mo205();

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public abstract void mo206(Bundle bundle);

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public abstract void mo207();

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public abstract void mo208(Bundle bundle);

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public abstract void mo209();

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public abstract void mo210();
}
