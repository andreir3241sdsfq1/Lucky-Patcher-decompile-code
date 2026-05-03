package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0128;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC0144 extends C0128 implements SubMenu {

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    private C0132 f591;

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    private C0128 f592;

    public SubMenuC0144(Context context, C0128 c0128, C0132 c0132) {
        super(context);
        this.f592 = c0128;
        this.f591 = c0132;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f591;
    }

    @Override // androidx.appcompat.view.menu.C0128, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f592.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m433(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m435(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m436(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f591.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0128, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f592.setQwertyMode(z);
    }

    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters */
    public Menu m530() {
        return this.f592;
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ʿʿ */
    public C0128 mo446() {
        return this.f592.mo446();
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ˆ */
    public boolean mo447(C0132 c0132) {
        return this.f592.mo447(c0132);
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ˆˆ */
    public boolean mo448() {
        return this.f592.mo448();
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ˉ */
    boolean mo450(C0128 c0128, MenuItem menuItem) {
        return super.mo450(c0128, menuItem) || this.f592.mo450(c0128, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ˉˉ */
    public boolean mo451() {
        return this.f592.mo451();
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ˑ */
    public boolean mo456(C0132 c0132) {
        return this.f592.mo456(c0132);
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ــ */
    public boolean mo460() {
        return this.f592.mo460();
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ⁱ */
    public String mo472() {
        C0132 c0132 = this.f591;
        int itemId = c0132 != null ? c0132.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo472() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.C0128
    /* JADX INFO: renamed from: ﹳﹳ */
    public void mo475(C0128.InterfaceC0129 interfaceC0129) {
        this.f592.mo475(interfaceC0129);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m432(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m434(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f591.setIcon(i);
        return this;
    }
}
