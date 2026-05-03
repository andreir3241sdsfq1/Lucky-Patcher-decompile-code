package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C0343;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.C2377;
import p028.C2447;
import p052.C2785;
import p102.C3968;
import p104.AbstractC4043;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends C0343 implements Checkable {

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final int[] f3911 = {R.attr.state_checked};

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f3912;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private boolean f3913;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private boolean f3914;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$ʻ, reason: contains not printable characters */
    class C1128 extends C2447 {
        C1128() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˆ */
        public void mo1608(View view, AccessibilityEvent accessibilityEvent) {
            super.mo1608(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8732(CheckableImageButton.this.m4400());
            c3968.m8733(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$ʼ, reason: contains not printable characters */
    static class C1129 extends AbstractC4043 {
        public static final Parcelable.Creator<C1129> CREATOR = new C1130();

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f3916;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$ʼ$ʻ, reason: contains not printable characters */
        static class C1130 implements Parcelable.ClassLoaderCreator<C1129> {
            C1130() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1129 createFromParcel(Parcel parcel) {
                return new C1129(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1129 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C1129(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1129[] newArray(int i) {
                return new C1129[i];
            }
        }

        public C1129(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private void m4401(Parcel parcel) {
            this.f3916 = parcel.readInt() == 1;
        }

        @Override // p104.AbstractC4043, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3916 ? 1 : 0);
        }

        public C1129(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m4401(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7701);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f3912;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.f3912) {
            return super.onCreateDrawableState(i);
        }
        int[] iArr = f3911;
        return View.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1129)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1129 c1129 = (C1129) parcelable;
        super.onRestoreInstanceState(c1129.m8868());
        setChecked(c1129.f3916);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C1129 c1129 = new C1129(super.onSaveInstanceState());
        c1129.f3916 = this.f3912;
        return c1129;
    }

    public void setCheckable(boolean z) {
        if (this.f3913 != z) {
            this.f3913 = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f3913 || this.f3912 == z) {
            return;
        }
        this.f3912 = z;
        refreshDrawableState();
        sendAccessibilityEvent(InternalZipConstants.UFT8_NAMES_FLAG);
    }

    public void setPressable(boolean z) {
        this.f3914 = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f3914) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f3912);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public boolean m4400() {
        return this.f3913;
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3913 = true;
        this.f3914 = true;
        C2377.m6315(this, new C1128());
    }
}
