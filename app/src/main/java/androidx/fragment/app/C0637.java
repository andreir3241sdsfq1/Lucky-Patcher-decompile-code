package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.InterfaceC0762;
import p055.C2825;

/* JADX INFO: renamed from: androidx.fragment.app.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0637 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final AbstractC0641<?> f2291;

    private C0637(AbstractC0641<?> abstractC0641) {
        this.f2291 = abstractC0641;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static C0637 m2018(AbstractC0641<?> abstractC0641) {
        return new C0637((AbstractC0641) C2825.m7554(abstractC0641, "callbacks == null"));
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m2019(Fragment fragment) {
        AbstractC0641<?> abstractC0641 = this.f2291;
        abstractC0641.f2297.m2172(abstractC0641, abstractC0641, fragment);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m2020() {
        this.f2291.f2297.m2190();
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m2021(Configuration configuration) {
        this.f2291.f2297.m2182(configuration);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public boolean m2022(MenuItem menuItem) {
        return this.f2291.f2297.m2183(menuItem);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m2023() {
        this.f2291.f2297.m2106();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean m2024(Menu menu, MenuInflater menuInflater) {
        return this.f2291.f2297.m2146(menu, menuInflater);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m2025() {
        this.f2291.f2297.m2124();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m2026() {
        this.f2291.f2297.m2160();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public void m2027(boolean z) {
        this.f2291.f2297.m2180(z);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m2028(MenuItem menuItem) {
        return this.f2291.f2297.m2168(menuItem);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m2029(Menu menu) {
        this.f2291.f2297.m2166(menu);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void m2030() {
        this.f2291.f2297.m2170();
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m2031(boolean z) {
        this.f2291.f2297.m2175(z);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean m2032(Menu menu) {
        return this.f2291.f2297.m2173(menu);
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public void m2033() {
        this.f2291.f2297.m2185();
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public void m2034() {
        this.f2291.f2297.m2178();
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m2035() {
        this.f2291.f2297.m2186();
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public boolean m2036() {
        return this.f2291.f2297.m2108(true);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public AbstractC0649 m2037() {
        return this.f2291.f2297;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void m2038() {
        this.f2291.f2297.m2143();
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public View m2039(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2291.f2297.m2121().onCreateView(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public void m2040(Parcelable parcelable) {
        AbstractC0641<?> abstractC0641 = this.f2291;
        if (!(abstractC0641 instanceof InterfaceC0762)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        abstractC0641.f2297.m2153(parcelable);
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public Parcelable m2041() {
        return this.f2291.f2297.m2154();
    }
}
