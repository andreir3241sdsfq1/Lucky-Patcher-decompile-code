package p028;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import p141.InterfaceMenuItemC4489;

/* JADX INFO: renamed from: ʼʼ.ﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2509 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static MenuItem m6613(MenuItem menuItem, AbstractC2469 abstractC2469) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            return ((InterfaceMenuItemC4489) menuItem).mo484(abstractC2469);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static void m6614(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static void m6615(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static void m6616(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static void m6617(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static void m6618(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m6619(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC4489) {
            ((InterfaceMenuItemC4489) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setTooltipText(charSequence);
        }
    }
}
