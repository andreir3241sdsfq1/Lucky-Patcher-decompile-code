package p107;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p028.AbstractC2469;
import p131.C4362;
import p139.C4470;
import p141.InterfaceMenuItemC4489;

/* JADX INFO: renamed from: ˉ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4066 implements InterfaceMenuItemC4489 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f10959;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f10960;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f10961;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private CharSequence f10962;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private CharSequence f10963;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Intent f10964;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private char f10965;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private char f10967;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Drawable f10969;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Context f10970;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private MenuItem.OnMenuItemClickListener f10971;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private CharSequence f10972;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    private CharSequence f10973;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f10966 = 4096;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private int f10968 = 4096;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private ColorStateList f10974 = null;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private PorterDuff.Mode f10975 = null;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f10976 = false;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f10977 = false;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private int f10978 = 16;

    public C4066(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f10970 = context;
        this.f10959 = i2;
        this.f10960 = i;
        this.f10961 = i4;
        this.f10962 = charSequence;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m8918() {
        Drawable drawable = this.f10969;
        if (drawable != null) {
            if (this.f10976 || this.f10977) {
                Drawable drawableM10029 = C4470.m10029(drawable);
                this.f10969 = drawableM10029;
                Drawable drawableMutate = drawableM10029.mutate();
                this.f10969 = drawableMutate;
                if (this.f10976) {
                    C4470.m10026(drawableMutate, this.f10974);
                }
                if (this.f10977) {
                    C4470.m10027(this.f10969, this.f10975);
                }
            }
        }
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f10968;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f10967;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f10972;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f10960;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f10969;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f10974;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f10975;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f10964;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f10959;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f10966;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f10965;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f10961;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f10962;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f10963;
        return charSequence != null ? charSequence : this.f10962;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f10973;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f10978 & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f10978 & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f10978 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f10978 & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f10967 = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f10978 = (z ? 1 : 0) | (this.f10978 & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f10978 = (z ? 2 : 0) | (this.f10978 & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f10978 = (z ? 16 : 0) | (this.f10978 & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f10969 = drawable;
        m8918();
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f10974 = colorStateList;
        this.f10976 = true;
        m8918();
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f10975 = mode;
        this.f10977 = true;
        m8918();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f10964 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f10965 = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f10971 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f10965 = c;
        this.f10967 = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f10962 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f10963 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.f10978 = (this.f10978 & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489
    /* JADX INFO: renamed from: ʻ */
    public InterfaceMenuItemC4489 mo484(AbstractC2469 abstractC2469) {
        throw new UnsupportedOperationException();
    }

    @Override // p141.InterfaceMenuItemC4489
    /* JADX INFO: renamed from: ʼ */
    public AbstractC2469 mo485() {
        return null;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceMenuItemC4489 setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f10967 = Character.toLowerCase(c);
        this.f10968 = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC4489 setContentDescription(CharSequence charSequence) {
        this.f10972 = charSequence;
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f10965 = c;
        this.f10966 = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f10962 = this.f10970.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC4489 setTooltipText(CharSequence charSequence) {
        this.f10973 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f10969 = C4362.m9749(this.f10970, i);
        m8918();
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f10965 = c;
        this.f10966 = KeyEvent.normalizeMetaState(i);
        this.f10967 = Character.toLowerCase(c2);
        this.f10968 = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // p141.InterfaceMenuItemC4489, android.view.MenuItem
    public void setShowAsAction(int i) {
    }
}
