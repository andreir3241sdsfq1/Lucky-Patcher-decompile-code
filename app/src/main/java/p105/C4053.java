package p105;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p105.AbstractC4047;
import p107.MenuC4079;
import p107.MenuItemC4068;
import p115.C4142;
import p141.InterfaceMenuC4488;
import p141.InterfaceMenuItemC4489;

/* JADX INFO: renamed from: ˈ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4053 extends ActionMode {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Context f10902;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final AbstractC4047 f10903;

    /* JADX INFO: renamed from: ˈ.ˈ$ʻ, reason: contains not printable characters */
    public static class C4054 implements AbstractC4047.InterfaceC4048 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final ActionMode.Callback f10904;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Context f10905;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final ArrayList<C4053> f10906 = new ArrayList<>();

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        final C4142<Menu, Menu> f10907 = new C4142<>();

        public C4054(Context context, ActionMode.Callback callback) {
            this.f10905 = context;
            this.f10904 = callback;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private Menu m8889(Menu menu) {
            Menu menu2 = this.f10907.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC4079 menuC4079 = new MenuC4079(this.f10905, (InterfaceMenuC4488) menu);
            this.f10907.put(menu, menuC4079);
            return menuC4079;
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʻ */
        public boolean mo277(AbstractC4047 abstractC4047, Menu menu) {
            return this.f10904.onCreateActionMode(m8890(abstractC4047), m8889(menu));
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʼ */
        public boolean mo278(AbstractC4047 abstractC4047, Menu menu) {
            return this.f10904.onPrepareActionMode(m8890(abstractC4047), m8889(menu));
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʽ */
        public void mo279(AbstractC4047 abstractC4047) {
            this.f10904.onDestroyActionMode(m8890(abstractC4047));
        }

        @Override // p105.AbstractC4047.InterfaceC4048
        /* JADX INFO: renamed from: ʾ */
        public boolean mo280(AbstractC4047 abstractC4047, MenuItem menuItem) {
            return this.f10904.onActionItemClicked(m8890(abstractC4047), new MenuItemC4068(this.f10905, (InterfaceMenuItemC4489) menuItem));
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        public ActionMode m8890(AbstractC4047 abstractC4047) {
            int size = this.f10906.size();
            for (int i = 0; i < size; i++) {
                C4053 c4053 = this.f10906.get(i);
                if (c4053 != null && c4053.f10903 == abstractC4047) {
                    return c4053;
                }
            }
            C4053 c40532 = new C4053(this.f10905, abstractC4047);
            this.f10906.add(c40532);
            return c40532;
        }
    }

    public C4053(Context context, AbstractC4047 abstractC4047) {
        this.f10902 = context;
        this.f10903 = abstractC4047;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f10903.mo150();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f10903.mo151();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC4079(this.f10902, (InterfaceMenuC4488) this.f10903.mo152());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f10903.mo153();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f10903.mo154();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f10903.m8880();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f10903.mo155();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f10903.m8881();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f10903.mo156();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f10903.mo157();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f10903.mo158(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f10903.mo160(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f10903.m8882(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f10903.mo162(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f10903.mo163(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f10903.mo159(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f10903.mo161(i);
    }
}
