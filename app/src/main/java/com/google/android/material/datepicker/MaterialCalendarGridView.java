package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.internal.C1172;
import java.util.Calendar;
import p028.C2377;
import p028.C2447;
import p053.C2800;
import p055.C2821;
import p102.C3968;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Calendar f3684;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final boolean f3685;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$ʻ, reason: contains not printable characters */
    class C1046 extends C2447 {
        C1046() {
        }

        @Override // p028.C2447
        /* JADX INFO: renamed from: ˈ */
        public void mo1609(View view, C3968 c3968) {
            super.mo1609(view, c3968);
            c3968.m8736(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m4122(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter().m4234());
        } else if (i == 130) {
            setSelection(getAdapter().m4229());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int m4123(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static boolean m4124(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int iM4228;
        int iM4123;
        int iM42282;
        int iM41232;
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C1083 adapter = getAdapter();
        InterfaceC1053<?> interfaceC1053 = adapter.f3790;
        C1052 c1052 = adapter.f3792;
        Long item = adapter.getItem(adapter.m4229());
        Long item2 = adapter.getItem(adapter.m4234());
        for (C2821<Long, Long> c2821 : interfaceC1053.m4148()) {
            Long l = c2821.f8749;
            if (l != null) {
                if (c2821.f8750 != null) {
                    Long l2 = l;
                    long jLongValue = l2.longValue();
                    Long l3 = c2821.f8750;
                    long jLongValue2 = l3.longValue();
                    if (!m4124(item, item2, l2, l3)) {
                        boolean zM4567 = C1172.m4567(this);
                        if (jLongValue < item.longValue()) {
                            iM4228 = adapter.m4229();
                            iM4123 = adapter.m4232(iM4228) ? 0 : !zM4567 ? materialCalendarGridView.getChildAt(iM4228 - 1).getRight() : materialCalendarGridView.getChildAt(iM4228 - 1).getLeft();
                        } else {
                            materialCalendarGridView.f3684.setTimeInMillis(jLongValue);
                            iM4228 = adapter.m4228(materialCalendarGridView.f3684.get(5));
                            iM4123 = m4123(materialCalendarGridView.getChildAt(iM4228));
                        }
                        if (jLongValue2 > item2.longValue()) {
                            iM42282 = Math.min(adapter.m4234(), getChildCount() - 1);
                            iM41232 = adapter.m4233(iM42282) ? getWidth() : !zM4567 ? materialCalendarGridView.getChildAt(iM42282).getRight() : materialCalendarGridView.getChildAt(iM42282).getLeft();
                        } else {
                            materialCalendarGridView.f3684.setTimeInMillis(jLongValue2);
                            iM42282 = adapter.m4228(materialCalendarGridView.f3684.get(5));
                            iM41232 = m4123(materialCalendarGridView.getChildAt(iM42282));
                        }
                        int itemId = (int) adapter.getItemId(iM4228);
                        int itemId2 = (int) adapter.getItemId(iM42282);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt.getTop() + c1052.f3705.m4143();
                            int bottom = childAt.getBottom() - c1052.f3705.m4142();
                            if (zM4567) {
                                int i2 = iM42282 > numColumns2 ? 0 : iM41232;
                                width = numColumns > iM4228 ? getWidth() : iM4123;
                                i = i2;
                            } else {
                                i = numColumns > iM4228 ? 0 : iM4123;
                                width = iM42282 > numColumns2 ? getWidth() : iM41232;
                            }
                            canvas.drawRect(i, top, width, bottom, c1052.f3712);
                            itemId++;
                            materialCalendarGridView = this;
                            adapter = adapter;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            m4122(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m4229()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().m4229());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f3685) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().m4229()) {
            super.setSelection(getAdapter().m4229());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1083 getAdapter() {
        return (C1083) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3684 = C1095.m4261();
        if (C1073.m4200(getContext())) {
            setNextFocusLeftId(C2800.f8237);
            setNextFocusRightId(C2800.f8241);
        }
        this.f3685 = C1073.m4201(getContext());
        C2377.m6315(this, new C1046());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C1083)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C1083.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
