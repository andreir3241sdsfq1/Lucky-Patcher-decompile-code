package p107;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p115.C4142;
import p141.InterfaceMenuItemC4489;
import p141.InterfaceSubMenuC4490;

/* JADX INFO: renamed from: ˉ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4067 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Context f10979;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private C4142<InterfaceMenuItemC4489, MenuItem> f10980;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C4142<InterfaceSubMenuC4490, SubMenu> f10981;

    AbstractC4067(Context context) {
        this.f10979 = context;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final MenuItem m8922(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC4489)) {
            return menuItem;
        }
        InterfaceMenuItemC4489 interfaceMenuItemC4489 = (InterfaceMenuItemC4489) menuItem;
        if (this.f10980 == null) {
            this.f10980 = new C4142<>();
        }
        MenuItem menuItem2 = this.f10980.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC4068 menuItemC4068 = new MenuItemC4068(this.f10979, interfaceMenuItemC4489);
        this.f10980.put(interfaceMenuItemC4489, menuItemC4068);
        return menuItemC4068;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final SubMenu m8923(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC4490)) {
            return subMenu;
        }
        InterfaceSubMenuC4490 interfaceSubMenuC4490 = (InterfaceSubMenuC4490) subMenu;
        if (this.f10981 == null) {
            this.f10981 = new C4142<>();
        }
        SubMenu subMenu2 = this.f10981.get(interfaceSubMenuC4490);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC4081 subMenuC4081 = new SubMenuC4081(this.f10979, interfaceSubMenuC4490);
        this.f10981.put(interfaceSubMenuC4490, subMenuC4081);
        return subMenuC4081;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final void m8924() {
        C4142<InterfaceMenuItemC4489, MenuItem> c4142 = this.f10980;
        if (c4142 != null) {
            c4142.clear();
        }
        C4142<InterfaceSubMenuC4490, SubMenu> c41422 = this.f10981;
        if (c41422 != null) {
            c41422.clear();
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    final void m8925(int i) {
        if (this.f10980 == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f10980.size()) {
            if (this.f10980.m9165(i2).getGroupId() == i) {
                this.f10980.m9167(i2);
                i2--;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    final void m8926(int i) {
        if (this.f10980 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f10980.size(); i2++) {
            if (this.f10980.m9165(i2).getItemId() == i) {
                this.f10980.m9167(i2);
                return;
            }
        }
    }
}
