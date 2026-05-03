package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.C0391;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p028.C2377;
import p053.C2800;
import p053.C2802;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private final MaterialButtonToggleGroup f4347;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private final View.OnClickListener f4348;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private final ClockHandView f4349;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private final ClockFaceView f4350;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private final Chip f4351;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private final Chip f4352;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ʻ, reason: contains not printable characters */
    class ViewOnClickListenerC1261 implements View.OnClickListener {
        ViewOnClickListenerC1261() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m4835(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ʼ, reason: contains not printable characters */
    class C1262 implements MaterialButtonToggleGroup.InterfaceC1020 {
        C1262() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC1020
        /* JADX INFO: renamed from: ʻ */
        public void mo3878(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            TimePickerView.m4836(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ʽ, reason: contains not printable characters */
    class C1263 extends GestureDetector.SimpleOnGestureListener {
        C1263() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
            TimePickerView.m4837(TimePickerView.this);
            return zOnDoubleTap;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ʾ, reason: contains not printable characters */
    class ViewOnTouchListenerC1264 implements View.OnTouchListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ GestureDetector f4356;

        ViewOnTouchListenerC1264(GestureDetector gestureDetector) {
            this.f4356 = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f4356.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ʿ, reason: contains not printable characters */
    interface InterfaceC1265 {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ˆ, reason: contains not printable characters */
    interface InterfaceC1266 {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ˈ, reason: contains not printable characters */
    interface InterfaceC1267 {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1267 m4835(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1266 m4836(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    static /* synthetic */ InterfaceC1265 m4837(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private void m4838() {
        Chip chip = this.f4351;
        int i = C2800.f8240;
        chip.setTag(i, 12);
        this.f4352.setTag(i, 10);
        this.f4351.setOnClickListener(this.f4348);
        this.f4352.setOnClickListener(this.f4348);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private void m4839() {
        ViewOnTouchListenerC1264 viewOnTouchListenerC1264 = new ViewOnTouchListenerC1264(new GestureDetector(getContext(), new C1263()));
        this.f4351.setOnTouchListener(viewOnTouchListenerC1264);
        this.f4352.setOnTouchListener(viewOnTouchListenerC1264);
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private void m4840() {
        if (this.f4347.getVisibility() == 0) {
            C0391 c0391 = new C0391();
            c0391.m1252(this);
            c0391.m1250(C2800.f8247, C2377.m6297(this) == 0 ? 2 : 1);
            c0391.m1248(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m4840();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m4840();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4348 = new ViewOnClickListenerC1261();
        LayoutInflater.from(context).inflate(C2802.f8292, this);
        this.f4350 = (ClockFaceView) findViewById(C2800.f8249);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C2800.f8253);
        this.f4347 = materialButtonToggleGroup;
        materialButtonToggleGroup.m3867(new C1262());
        this.f4351 = (Chip) findViewById(C2800.f8258);
        this.f4352 = (Chip) findViewById(C2800.f8255);
        this.f4349 = (ClockHandView) findViewById(C2800.f8251);
        m4839();
        m4838();
    }
}
