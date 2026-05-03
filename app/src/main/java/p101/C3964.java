package p101;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p101.C3957;

/* JADX INFO: renamed from: ʿ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
class C3964 extends C3957 {

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C3965 f10804;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private boolean f10805;

    /* JADX INFO: renamed from: ʿ.ˉ$ʻ, reason: contains not printable characters */
    static class C3965 extends C3957.AbstractC3961 {

        /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
        int[][] f10806;

        C3965(C3965 c3965, C3964 c3964, Resources resources) {
            super(c3965, c3964, resources);
            if (c3965 != null) {
                this.f10806 = c3965.f10806;
            } else {
                this.f10806 = new int[m8683()][];
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3964(this, null);
        }

        @Override // p101.C3957.AbstractC3961
        /* JADX INFO: renamed from: ـ */
        public void mo8692(int i, int i2) {
            super.mo8692(i, i2);
            int[][] iArr = new int[i2][];
            System.arraycopy(this.f10806, 0, iArr, 0, i);
            this.f10806 = iArr;
        }

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        int m8711(int[] iArr) {
            int[][] iArr2 = this.f10806;
            int iM8685 = m8685();
            for (int i = 0; i < iM8685; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // p101.C3957.AbstractC3961
        /* JADX INFO: renamed from: ᴵ */
        void mo8658() {
            int[][] iArr = this.f10806;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.f10806[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.f10806 = iArr2;
        }

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        int m8712(int[] iArr, Drawable drawable) {
            int iM8679 = m8679(drawable);
            this.f10806[iM8679] = iArr;
            return iM8679;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C3964(this, resources);
        }
    }

    C3964(C3965 c3965, Resources resources) {
        mo8645(new C3965(c3965, this, resources));
        onStateChange(getState());
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f10805 && super.mutate() == this) {
            this.f10804.mo8658();
            this.f10805 = true;
        }
        return this;
    }

    @Override // p101.C3957, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iM8711 = this.f10804.m8711(iArr);
        if (iM8711 < 0) {
            iM8711 = this.f10804.m8711(StateSet.WILD_CARD);
        }
        return m8670(iM8711) || zOnStateChange;
    }

    @Override // p101.C3957
    /* JADX INFO: renamed from: ˉ */
    void mo8645(C3957.AbstractC3961 abstractC3961) {
        super.mo8645(abstractC3961);
        if (abstractC3961 instanceof C3965) {
            this.f10804 = (C3965) abstractC3961;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p101.C3957
    /* JADX INFO: renamed from: ˋ, reason: merged with bridge method [inline-methods] */
    public C3965 mo8644() {
        return new C3965(this.f10804, this, null);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    int[] m8710(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    C3964(C3965 c3965) {
        if (c3965 != null) {
            mo8645(c3965);
        }
    }
}
