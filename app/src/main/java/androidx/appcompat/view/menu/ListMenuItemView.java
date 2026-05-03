package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0139;
import androidx.appcompat.widget.C0298;
import p028.C2377;
import p052.C2785;
import p052.C2790;
import p052.C2791;
import p052.C2794;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0139.InterfaceC0140, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C0132 f409;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ImageView f410;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private RadioButton f411;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private TextView f412;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private CheckBox f413;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private TextView f414;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private ImageView f415;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ImageView f416;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private LinearLayout f417;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Drawable f418;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f419;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private Context f420;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private boolean f421;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private Drawable f422;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private boolean f423;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private LayoutInflater f424;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f425;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2785.f7707);
    }

    private LayoutInflater getInflater() {
        if (this.f424 == null) {
            this.f424 = LayoutInflater.from(getContext());
        }
        return this.f424;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f415;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private void m362(View view) {
        m363(view, -1);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m363(View view, int i) {
        LinearLayout linearLayout = this.f417;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m364() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C2791.f7858, (ViewGroup) this, false);
        this.f413 = checkBox;
        m362(checkBox);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private void m365() {
        ImageView imageView = (ImageView) getInflater().inflate(C2791.f7859, (ViewGroup) this, false);
        this.f410 = imageView;
        m363(imageView, 0);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private void m366() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C2791.f7861, (ViewGroup) this, false);
        this.f411 = radioButton;
        m362(radioButton);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f416;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f416.getLayoutParams();
        rect.top += this.f416.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    public C0132 getItemData() {
        return this.f409;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        C2377.m6318(this, this.f418);
        TextView textView = (TextView) findViewById(C2790.f7826);
        this.f412 = textView;
        int i = this.f419;
        if (i != -1) {
            textView.setTextAppearance(this.f420, i);
        }
        this.f414 = (TextView) findViewById(C2790.f7818);
        ImageView imageView = (ImageView) findViewById(C2790.f7820);
        this.f415 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f422);
        }
        this.f416 = (ImageView) findViewById(C2790.f7841);
        this.f417 = (LinearLayout) findViewById(C2790.f7831);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f410 != null && this.f421) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f410.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f411 == null && this.f413 == null) {
            return;
        }
        if (this.f409.m494()) {
            if (this.f411 == null) {
                m366();
            }
            compoundButton = this.f411;
            view = this.f413;
        } else {
            if (this.f413 == null) {
                m364();
            }
            compoundButton = this.f413;
            view = this.f411;
        }
        if (z) {
            compoundButton.setChecked(this.f409.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f413;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f411;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f409.m494()) {
            if (this.f411 == null) {
                m366();
            }
            compoundButton = this.f411;
        } else {
            if (this.f413 == null) {
                m364();
            }
            compoundButton = this.f413;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f425 = z;
        this.f421 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f416;
        if (imageView != null) {
            imageView.setVisibility((this.f423 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f409.m509() || this.f425;
        if (z || this.f421) {
            ImageView imageView = this.f410;
            if (imageView == null && drawable == null && !this.f421) {
                return;
            }
            if (imageView == null) {
                m365();
            }
            if (drawable == null && !this.f421) {
                this.f410.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f410;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f410.getVisibility() != 0) {
                this.f410.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f412.getVisibility() != 8) {
                this.f412.setVisibility(8);
            }
        } else {
            this.f412.setText(charSequence);
            if (this.f412.getVisibility() != 0) {
                this.f412.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʾ */
    public boolean mo354() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0139.InterfaceC0140
    /* JADX INFO: renamed from: ʿ */
    public void mo355(C0132 c0132, int i) {
        this.f409 = c0132;
        setVisibility(c0132.isVisible() ? 0 : 8);
        setTitle(c0132.m490(this));
        setCheckable(c0132.isCheckable());
        m367(c0132.m499(), c0132.m488());
        setIcon(c0132.getIcon());
        setEnabled(c0132.isEnabled());
        setSubMenuArrowVisible(c0132.hasSubMenu());
        setContentDescription(c0132.getContentDescription());
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m367(boolean z, char c) {
        int i = (z && this.f409.m499()) ? 0 : 8;
        if (i == 0) {
            this.f414.setText(this.f409.m489());
        }
        if (this.f414.getVisibility() != i) {
            this.f414.setVisibility(i);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C0298 c0298M1016 = C0298.m1016(getContext(), attributeSet, C2794.f8008, i, 0);
        this.f418 = c0298M1016.m1023(C2794.f8010);
        this.f419 = c0298M1016.m1030(C2794.f8009, -1);
        this.f421 = c0298M1016.m1017(C2794.f8011, false);
        this.f420 = context;
        this.f422 = c0298M1016.m1023(C2794.f8012);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C2785.f7731, 0);
        this.f423 = typedArrayObtainStyledAttributes.hasValue(0);
        c0298M1016.m1036();
        typedArrayObtainStyledAttributes.recycle();
    }
}
