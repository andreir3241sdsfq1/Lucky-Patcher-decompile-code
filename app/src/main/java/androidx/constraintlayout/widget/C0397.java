package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0397 extends ViewGroup {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    C0391 f1452;

    public C0391 getConstraintSet() {
        if (this.f1452 == null) {
            this.f1452 = new C0391();
        }
        this.f1452.m1253(this);
        return this.f1452;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0398 generateDefaultLayoutParams() {
        return new C0398(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0398 generateLayoutParams(AttributeSet attributeSet) {
        return new C0398(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0368(layoutParams);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ᴵ$ʻ, reason: contains not printable characters */
    public static class C0398 extends ConstraintLayout.C0368 {

        /* JADX INFO: renamed from: ʻᵎ, reason: contains not printable characters */
        public float f1453;

        /* JADX INFO: renamed from: ʻᵔ, reason: contains not printable characters */
        public boolean f1454;

        /* JADX INFO: renamed from: ʻᵢ, reason: contains not printable characters */
        public float f1455;

        /* JADX INFO: renamed from: ʻⁱ, reason: contains not printable characters */
        public float f1456;

        /* JADX INFO: renamed from: ʻﹳ, reason: contains not printable characters */
        public float f1457;

        /* JADX INFO: renamed from: ʻﹶ, reason: contains not printable characters */
        public float f1458;

        /* JADX INFO: renamed from: ʻﾞ, reason: contains not printable characters */
        public float f1459;

        /* JADX INFO: renamed from: ʼʻ, reason: contains not printable characters */
        public float f1460;

        /* JADX INFO: renamed from: ʼʽ, reason: contains not printable characters */
        public float f1461;

        /* JADX INFO: renamed from: ʼʾ, reason: contains not printable characters */
        public float f1462;

        /* JADX INFO: renamed from: ʼʿ, reason: contains not printable characters */
        public float f1463;

        /* JADX INFO: renamed from: ʼˆ, reason: contains not printable characters */
        public float f1464;

        /* JADX INFO: renamed from: ʼˈ, reason: contains not printable characters */
        public float f1465;

        public C0398(int i, int i2) {
            super(i, i2);
            this.f1453 = 1.0f;
            this.f1454 = false;
            this.f1455 = 0.0f;
            this.f1456 = 0.0f;
            this.f1457 = 0.0f;
            this.f1458 = 0.0f;
            this.f1459 = 1.0f;
            this.f1460 = 1.0f;
            this.f1461 = 0.0f;
            this.f1462 = 0.0f;
            this.f1463 = 0.0f;
            this.f1464 = 0.0f;
            this.f1465 = 0.0f;
        }

        public C0398(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1453 = 1.0f;
            this.f1454 = false;
            this.f1455 = 0.0f;
            this.f1456 = 0.0f;
            this.f1457 = 0.0f;
            this.f1458 = 0.0f;
            this.f1459 = 1.0f;
            this.f1460 = 1.0f;
            this.f1461 = 0.0f;
            this.f1462 = 0.0f;
            this.f1463 = 0.0f;
            this.f1464 = 0.0f;
            this.f1465 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0402.f1600);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == C0402.f1601) {
                    this.f1453 = typedArrayObtainStyledAttributes.getFloat(index, this.f1453);
                } else if (index == C0402.f1613) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.f1455 = typedArrayObtainStyledAttributes.getFloat(index, this.f1455);
                        this.f1454 = true;
                    }
                } else if (index == C0402.f1610) {
                    this.f1457 = typedArrayObtainStyledAttributes.getFloat(index, this.f1457);
                } else if (index == C0402.f1611) {
                    this.f1458 = typedArrayObtainStyledAttributes.getFloat(index, this.f1458);
                } else if (index == C0402.f1609) {
                    this.f1456 = typedArrayObtainStyledAttributes.getFloat(index, this.f1456);
                } else if (index == C0402.f1607) {
                    this.f1459 = typedArrayObtainStyledAttributes.getFloat(index, this.f1459);
                } else if (index == C0402.f1608) {
                    this.f1460 = typedArrayObtainStyledAttributes.getFloat(index, this.f1460);
                } else if (index == C0402.f1602) {
                    this.f1461 = typedArrayObtainStyledAttributes.getFloat(index, this.f1461);
                } else if (index == C0402.f1603) {
                    this.f1462 = typedArrayObtainStyledAttributes.getFloat(index, this.f1462);
                } else if (index == C0402.f1604) {
                    this.f1463 = typedArrayObtainStyledAttributes.getFloat(index, this.f1463);
                } else if (index == C0402.f1606) {
                    this.f1464 = typedArrayObtainStyledAttributes.getFloat(index, this.f1464);
                } else if (index == C0402.f1612 && Build.VERSION.SDK_INT >= 21) {
                    this.f1465 = typedArrayObtainStyledAttributes.getFloat(index, this.f1465);
                }
            }
        }
    }
}
