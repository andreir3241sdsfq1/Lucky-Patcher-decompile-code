package p107;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p141.InterfaceSubMenuC4490;

/* JADX INFO: renamed from: ˉ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class SubMenuC4081 extends MenuC4079 implements SubMenu {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private final InterfaceSubMenuC4490 f10994;

    SubMenuC4081(Context context, InterfaceSubMenuC4490 interfaceSubMenuC4490) {
        super(context, interfaceSubMenuC4490);
        this.f10994 = interfaceSubMenuC4490;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f10994.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m8922(this.f10994.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        this.f10994.setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        this.f10994.setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f10994.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f10994.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f10994.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f10994.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f10994.setIcon(drawable);
        return this;
    }
}
