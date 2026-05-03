package androidx.constraintlayout.widget;

import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import p123.C4188;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ﹶ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0404 extends AbstractC0377 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f1790;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f1791;

    @Override // androidx.constraintlayout.widget.AbstractC0377, android.view.View
    public void onAttachedToWindow() {
        ViewParent parent;
        super.onAttachedToWindow();
        if ((this.f1790 || this.f1791) && (parent = getParent()) != null && (parent instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.f1329; i++) {
                View viewM1197 = constraintLayout.m1197(this.f1328[i]);
                if (viewM1197 != null) {
                    if (this.f1790) {
                        viewM1197.setVisibility(visibility);
                    }
                    if (this.f1791 && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        viewM1197.setTranslationZ(viewM1197.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        m1220();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m1220();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0377
    /* JADX INFO: renamed from: ˈ */
    protected void mo1184(AttributeSet attributeSet) {
        super.mo1184(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0402.f1529);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1531) {
                    this.f1790 = true;
                } else if (index == C0402.f1536) {
                    this.f1791 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void m1278(C4188 c4188, int i, int i2) {
    }
}
