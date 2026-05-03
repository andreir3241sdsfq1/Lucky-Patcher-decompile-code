package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import p123.C4173;
import p123.C4179;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends AbstractC0377 {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f1209;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f1210;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private C4173 f1211;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private void m1183(C4179 c4179, int i, boolean z) {
        this.f1210 = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f1209;
            if (i2 == 5) {
                this.f1210 = 0;
            } else if (i2 == 6) {
                this.f1210 = 1;
            }
        } else if (z) {
            int i3 = this.f1209;
            if (i3 == 5) {
                this.f1210 = 1;
            } else if (i3 == 6) {
                this.f1210 = 0;
            }
        } else {
            int i4 = this.f1209;
            if (i4 == 5) {
                this.f1210 = 0;
            } else if (i4 == 6) {
                this.f1210 = 1;
            }
        }
        if (c4179 instanceof C4173) {
            ((C4173) c4179).m9297(this.f1210);
        }
    }

    public int getMargin() {
        return this.f1211.m9294();
    }

    public int getType() {
        return this.f1209;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f1211.m9296(z);
    }

    public void setDpMargin(int i) {
        this.f1211.m9298((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.f1211.m9298(i);
    }

    public void setType(int i) {
        this.f1209 = i;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0377
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    protected void mo1184(AttributeSet attributeSet) {
        super.mo1184(attributeSet);
        this.f1211 = new C4173();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0402.f1529);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1538) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C0402.f1537) {
                    this.f1211.m9296(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0402.f1539) {
                    this.f1211.m9298(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f1331 = this.f1211;
        m1226();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0377
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void mo1185(C4179 c4179, boolean z) {
        m1183(c4179, this.f1209, z);
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m1186() {
        return this.f1211.m9292();
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
