package p107;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p141.InterfaceMenuC4488;

/* JADX INFO: renamed from: ˉ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class MenuC4079 extends AbstractC4067 implements Menu {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final InterfaceMenuC4488 f10993;

    public MenuC4079(Context context, InterfaceMenuC4488 interfaceMenuC4488) {
        super(context);
        if (interfaceMenuC4488 == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f10993 = interfaceMenuC4488;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m8922(this.f10993.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f10993.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m8922(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m8923(this.f10993.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m8924();
        this.f10993.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f10993.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return m8922(this.f10993.findItem(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return m8922(this.f10993.getItem(i));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f10993.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f10993.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.f10993.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f10993.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        m8925(i);
        this.f10993.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m8926(i);
        this.f10993.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f10993.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.f10993.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.f10993.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f10993.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f10993.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m8922(this.f10993.add(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return m8923(this.f10993.addSubMenu(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m8922(this.f10993.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return m8923(this.f10993.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m8922(this.f10993.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return m8923(this.f10993.addSubMenu(i, i2, i3, i4));
    }
}
