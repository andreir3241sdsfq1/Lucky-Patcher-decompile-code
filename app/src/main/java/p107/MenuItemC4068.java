package p107;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Method;
import p028.AbstractC2469;
import p105.InterfaceC4049;
import p141.InterfaceMenuItemC4489;

/* JADX INFO: renamed from: ˉ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class MenuItemC4068 extends AbstractC4067 implements MenuItem {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final InterfaceMenuItemC4489 f10982;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Method f10983;

    /* JADX INFO: renamed from: ˉ.ʽ$ʻ, reason: contains not printable characters */
    private class C4069 extends AbstractC2469 {

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final ActionProvider f10984;

        C4069(Context context, ActionProvider actionProvider) {
            super(context);
            this.f10984 = actionProvider;
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ʻ */
        public boolean mo6553() {
            return this.f10984.hasSubMenu();
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ʽ */
        public View mo6555() {
            return this.f10984.onCreateActionView();
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ʿ */
        public boolean mo6557() {
            return this.f10984.onPerformDefaultAction();
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ˆ */
        public void mo6558(SubMenu subMenu) {
            this.f10984.onPrepareSubMenu(MenuItemC4068.this.m8923(subMenu));
        }
    }

    /* JADX INFO: renamed from: ˉ.ʽ$ʼ, reason: contains not printable characters */
    private class ActionProviderVisibilityListenerC4070 extends C4069 implements ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private AbstractC2469.InterfaceC2471 f10986;

        ActionProviderVisibilityListenerC4070(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            AbstractC2469.InterfaceC2471 interfaceC2471 = this.f10986;
            if (interfaceC2471 != null) {
                interfaceC2471.onActionProviderVisibilityChanged(z);
            }
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ʼ */
        public boolean mo6554() {
            return this.f10984.isVisible();
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ʾ */
        public View mo6556(MenuItem menuItem) {
            return this.f10984.onCreateActionView(menuItem);
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ˈ */
        public boolean mo6559() {
            return this.f10984.overridesItemVisibility();
        }

        @Override // p028.AbstractC2469
        /* JADX INFO: renamed from: ˋ */
        public void mo6562(AbstractC2469.InterfaceC2471 interfaceC2471) {
            this.f10986 = interfaceC2471;
            this.f10984.setVisibilityListener(interfaceC2471 != null ? this : null);
        }
    }

    /* JADX INFO: renamed from: ˉ.ʽ$ʽ, reason: contains not printable characters */
    static class C4071 extends FrameLayout implements InterfaceC4049 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final CollapsibleActionView f10988;

        /* JADX WARN: Multi-variable type inference failed */
        C4071(View view) {
            super(view.getContext());
            this.f10988 = (CollapsibleActionView) view;
            addView(view);
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        View m8928() {
            return (View) this.f10988;
        }

        @Override // p105.InterfaceC4049
        /* JADX INFO: renamed from: ʽ */
        public void mo620() {
            this.f10988.onActionViewExpanded();
        }

        @Override // p105.InterfaceC4049
        /* JADX INFO: renamed from: ˆ */
        public void mo621() {
            this.f10988.onActionViewCollapsed();
        }
    }

    /* JADX INFO: renamed from: ˉ.ʽ$ʾ, reason: contains not printable characters */
    private class MenuItemOnActionExpandListenerC4072 implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final MenuItem.OnActionExpandListener f10989;

        MenuItemOnActionExpandListenerC4072(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f10989 = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f10989.onMenuItemActionCollapse(MenuItemC4068.this.m8922(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f10989.onMenuItemActionExpand(MenuItemC4068.this.m8922(menuItem));
        }
    }

    /* JADX INFO: renamed from: ˉ.ʽ$ʿ, reason: contains not printable characters */
    private class MenuItemOnMenuItemClickListenerC4073 implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final MenuItem.OnMenuItemClickListener f10991;

        MenuItemOnMenuItemClickListenerC4073(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f10991 = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f10991.onMenuItemClick(MenuItemC4068.this.m8922(menuItem));
        }
    }

    public MenuItemC4068(Context context, InterfaceMenuItemC4489 interfaceMenuItemC4489) {
        super(context);
        if (interfaceMenuItemC4489 == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f10982 = interfaceMenuItemC4489;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f10982.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f10982.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC2469 abstractC2469Mo485 = this.f10982.mo485();
        if (abstractC2469Mo485 instanceof C4069) {
            return ((C4069) abstractC2469Mo485).f10984;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f10982.getActionView();
        return actionView instanceof C4071 ? ((C4071) actionView).m8928() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f10982.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f10982.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f10982.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f10982.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f10982.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f10982.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f10982.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f10982.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f10982.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f10982.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f10982.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f10982.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f10982.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m8923(this.f10982.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f10982.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f10982.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f10982.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f10982.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f10982.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f10982.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f10982.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f10982.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f10982.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        AbstractC2469 actionProviderVisibilityListenerC4070 = Build.VERSION.SDK_INT >= 16 ? new ActionProviderVisibilityListenerC4070(this.f10979, actionProvider) : new C4069(this.f10979, actionProvider);
        InterfaceMenuItemC4489 interfaceMenuItemC4489 = this.f10982;
        if (actionProvider == null) {
            actionProviderVisibilityListenerC4070 = null;
        }
        interfaceMenuItemC4489.mo484(actionProviderVisibilityListenerC4070);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C4071(view);
        }
        this.f10982.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f10982.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f10982.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f10982.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f10982.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f10982.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f10982.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f10982.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f10982.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f10982.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f10982.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f10982.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC4072(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f10982.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItemOnMenuItemClickListenerC4073(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f10982.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f10982.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f10982.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f10982.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f10982.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f10982.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f10982.setVisible(z);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8927(boolean z) {
        try {
            if (this.f10983 == null) {
                this.f10983 = this.f10982.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f10983.invoke(this.f10982, Boolean.valueOf(z));
        } catch (Exception e) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f10982.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f10982.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f10982.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f10982.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f10982.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f10982.setActionView(i);
        View actionView = this.f10982.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f10982.setActionView(new C4071(actionView));
        }
        return this;
    }
}
