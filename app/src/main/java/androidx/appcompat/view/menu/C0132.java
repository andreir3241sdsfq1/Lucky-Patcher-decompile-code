package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.InterfaceC0139;
import p028.AbstractC2469;
import p052.C2792;
import p078.C2966;
import p139.C4470;
import p141.InterfaceMenuItemC4489;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0132 implements InterfaceMenuItemC4489 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f522;

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private MenuItem.OnActionExpandListener f523;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f524;

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    private ContextMenu.ContextMenuInfo f525;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f526;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final int f528;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private CharSequence f529;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private CharSequence f530;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private Intent f531;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private char f532;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private char f534;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Drawable f536;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    C0128 f538;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private SubMenuC0144 f539;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private Runnable f540;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private MenuItem.OnMenuItemClickListener f541;

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private View f542;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private CharSequence f543;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private AbstractC2469 f544;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private CharSequence f545;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private int f552;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f533 = 4096;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f535 = 4096;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private int f537 = 0;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private ColorStateList f546 = null;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private PorterDuff.Mode f547 = null;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private boolean f548 = false;

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private boolean f549 = false;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private boolean f550 = false;

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private int f551 = 16;

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private boolean f527 = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ˈ$ʻ, reason: contains not printable characters */
    class C0133 implements AbstractC2469.InterfaceC2471 {
        C0133() {
        }

        @Override // p028.AbstractC2469.InterfaceC2471
        public void onActionProviderVisibilityChanged(boolean z) {
            C0132 c0132 = C0132.this;
            c0132.f538.m453(c0132);
        }
    }

    C0132(C0128 c0128, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f538 = c0128;
        this.f522 = i2;
        this.f524 = i;
        this.f526 = i3;
        this.f528 = i4;
        this.f529 = charSequence;
        this.f552 = i5;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static void m482(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Drawable m483(Drawable drawable) {
        if (drawable != null && this.f550 && (this.f548 || this.f549)) {
            drawable = C4470.m10029(drawable).mutate();
            if (this.f548) {
                C4470.m10026(drawable, this.f546);
            }
            if (this.f549) {
                C4470.m10027(drawable, this.f547);
            }
            this.f550 = false;
        }
        return drawable;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f552 & 8) == 0) {
            return false;
        }
        if (this.f542 == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f523;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f538.mo447(this);
        }
        return false;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean expandActionView() {
        if (!m491()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f523;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f538.mo456(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public View getActionView() {
        View view = this.f542;
        if (view != null) {
            return view;
        }
        AbstractC2469 abstractC2469 = this.f544;
        if (abstractC2469 == null) {
            return null;
        }
        View viewMo6556 = abstractC2469.mo6556(this);
        this.f542 = viewMo6556;
        return viewMo6556;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f535;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f534;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f543;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f524;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f536;
        if (drawable != null) {
            return m483(drawable);
        }
        if (this.f537 == 0) {
            return null;
        }
        Drawable drawableM7943 = C2966.m7943(this.f538.m474(), this.f537);
        this.f537 = 0;
        this.f536 = drawableM7943;
        return m483(drawableM7943);
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f546;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f547;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f531;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f522;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f525;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f533;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f532;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f526;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f539;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f529;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f530;
        if (charSequence == null) {
            charSequence = this.f529;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f545;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f539 != null;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f527;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f551 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f551 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f551 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC2469 abstractC2469 = this.f544;
        return (abstractC2469 == null || !abstractC2469.mo6559()) ? (this.f551 & 8) == 0 : (this.f551 & 8) == 0 && this.f544.mo6554();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f534 == c) {
            return this;
        }
        this.f534 = Character.toLowerCase(c);
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f551;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f551 = i2;
        if (i != i2) {
            this.f538.mo452(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f551 & 4) != 0) {
            this.f538.m477(this);
        } else {
            m502(z);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f551 |= 16;
        } else {
            this.f551 &= -17;
        }
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f537 = 0;
        this.f536 = drawable;
        this.f550 = true;
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f546 = colorStateList;
        this.f548 = true;
        this.f550 = true;
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f547 = mode;
        this.f549 = true;
        this.f550 = true;
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f531 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f532 == c) {
            return this;
        }
        this.f532 = c;
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f523 = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f541 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f532 = c;
        this.f534 = Character.toLowerCase(c2);
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f552 = i;
        this.f538.m449(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f529 = charSequence;
        this.f538.mo452(false);
        SubMenuC0144 subMenuC0144 = this.f539;
        if (subMenuC0144 != null) {
            subMenuC0144.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f530 = charSequence;
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m508(z)) {
            this.f538.m453(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f529;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p141.InterfaceMenuItemC4489
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public InterfaceMenuItemC4489 mo484(AbstractC2469 abstractC2469) {
        AbstractC2469 abstractC24692 = this.f544;
        if (abstractC24692 != null) {
            abstractC24692.m6560();
        }
        this.f542 = null;
        this.f544 = abstractC2469;
        this.f538.mo452(true);
        AbstractC2469 abstractC24693 = this.f544;
        if (abstractC24693 != null) {
            abstractC24693.mo6562(new C0133());
        }
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public AbstractC2469 mo485() {
        return this.f544;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m486() {
        this.f538.m449(this);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public int m487() {
        return this.f528;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    char m488() {
        return this.f538.mo448() ? this.f534 : this.f532;
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    String m489() {
        char cM488 = m488();
        if (cM488 == 0) {
            return "";
        }
        Resources resources = this.f538.m474().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f538.m474()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C2792.f7881));
        }
        int i = this.f538.mo448() ? this.f535 : this.f533;
        m482(sb, i, 65536, resources.getString(C2792.f7877));
        m482(sb, i, 4096, resources.getString(C2792.f7873));
        m482(sb, i, 2, resources.getString(C2792.f7872));
        m482(sb, i, 1, resources.getString(C2792.f7878));
        m482(sb, i, 4, resources.getString(C2792.f7880));
        m482(sb, i, 8, resources.getString(C2792.f7876));
        if (cM488 == '\b') {
            sb.append(resources.getString(C2792.f7874));
        } else if (cM488 == '\n') {
            sb.append(resources.getString(C2792.f7875));
        } else if (cM488 != ' ') {
            sb.append(cM488);
        } else {
            sb.append(resources.getString(C2792.f7879));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    CharSequence m490(InterfaceC0139.InterfaceC0140 interfaceC0140) {
        return (interfaceC0140 == null || !interfaceC0140.mo354()) ? getTitle() : getTitleCondensed();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean m491() {
        AbstractC2469 abstractC2469;
        if ((this.f552 & 8) == 0) {
            return false;
        }
        if (this.f542 == null && (abstractC2469 = this.f544) != null) {
            this.f542 = abstractC2469.mo6556(this);
        }
        return this.f542 != null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public boolean m492() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f541;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0128 c0128 = this.f538;
        if (c0128.mo450(c0128, this)) {
            return true;
        }
        Runnable runnable = this.f540;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f531 != null) {
            try {
                this.f538.m474().startActivity(this.f531);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        AbstractC2469 abstractC2469 = this.f544;
        return abstractC2469 != null && abstractC2469.mo6557();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public boolean m493() {
        return (this.f551 & 32) == 32;
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean m494() {
        return (this.f551 & 4) != 0;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public boolean m495() {
        return (this.f552 & 1) == 1;
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public boolean m496() {
        return (this.f552 & 2) == 2;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setActionView(int i) {
        Context contextM474 = this.f538.m474();
        setActionView(LayoutInflater.from(contextM474).inflate(i, (ViewGroup) new LinearLayout(contextM474), false));
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setActionView(View view) {
        int i;
        this.f542 = view;
        this.f544 = null;
        if (view != null && view.getId() == -1 && (i = this.f522) > 0) {
            view.setId(i);
        }
        this.f538.m449(this);
        return this;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    boolean m499() {
        return this.f538.mo451() && m488() != 0;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public void m500(boolean z) {
        this.f527 = z;
        this.f538.mo452(false);
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public boolean m501() {
        return (this.f552 & 4) == 4;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m502(boolean z) {
        int i = this.f551;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.f551 = i2;
        if (i != i2) {
            this.f538.mo452(false);
        }
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public void m503(boolean z) {
        this.f551 = (z ? 4 : 0) | (this.f551 & (-5));
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public void m504(boolean z) {
        if (z) {
            this.f551 |= 32;
        } else {
            this.f551 &= -33;
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    void m505(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f525 = contextMenuInfo;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public void m507(SubMenuC0144 subMenuC0144) {
        this.f539 = subMenuC0144;
        subMenuC0144.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    boolean m508(boolean z) {
        int i = this.f551;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f551 = i2;
        return i != i2;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public boolean m509() {
        return this.f538.m431();
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC4489 setContentDescription(CharSequence charSequence) {
        this.f543 = charSequence;
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC4489 setTooltipText(CharSequence charSequence) {
        this.f545 = charSequence;
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f534 == c && this.f535 == i) {
            return this;
        }
        this.f534 = Character.toLowerCase(c);
        this.f535 = KeyEvent.normalizeMetaState(i);
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f532 == c && this.f533 == i) {
            return this;
        }
        this.f532 = c;
        this.f533 = KeyEvent.normalizeMetaState(i);
        this.f538.mo452(false);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f532 = c;
        this.f533 = KeyEvent.normalizeMetaState(i);
        this.f534 = Character.toLowerCase(c2);
        this.f535 = KeyEvent.normalizeMetaState(i2);
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f536 = null;
        this.f537 = i;
        this.f550 = true;
        this.f538.mo452(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f538.m474().getString(i));
    }
}
