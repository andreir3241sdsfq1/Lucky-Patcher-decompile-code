package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p052.C2794;
import p105.AbstractC4047;

/* JADX INFO: renamed from: androidx.appcompat.app.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0037 {

    /* JADX INFO: renamed from: androidx.appcompat.app.ʻ$ʼ, reason: contains not printable characters */
    public interface InterfaceC0039 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        void m94(boolean z);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʻ$ʽ, reason: contains not printable characters */
    @Deprecated
    public static abstract class AbstractC0040 {
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public abstract CharSequence m95();

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public abstract View m96();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        public abstract Drawable m97();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public abstract CharSequence m98();

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public abstract void m99();
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public boolean mo77() {
        return false;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public abstract boolean mo78();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public abstract void mo79(boolean z);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract int mo80();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract Context mo81();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean mo82() {
        return false;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public void mo83(Configuration configuration) {
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    void mo84() {
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public abstract boolean mo85(int i, KeyEvent keyEvent);

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public boolean mo86(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public boolean mo87() {
        return false;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public abstract void mo88(boolean z);

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public abstract void mo89(int i);

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public abstract void mo90(Drawable drawable);

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public abstract void mo91(boolean z);

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    public abstract void mo92(CharSequence charSequence);

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public AbstractC4047 mo93(AbstractC4047.InterfaceC4048 interfaceC4048) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ʻ$ʻ, reason: contains not printable characters */
    public static class C0038 extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public int f178;

        public C0038(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f178 = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2794.f8129);
            this.f178 = typedArrayObtainStyledAttributes.getInt(C2794.f8131, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0038(int i, int i2) {
            super(i, i2);
            this.f178 = 8388627;
        }

        public C0038(C0038 c0038) {
            super((ViewGroup.MarginLayoutParams) c0038);
            this.f178 = 0;
            this.f178 = c0038.f178;
        }

        public C0038(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f178 = 0;
        }
    }
}
