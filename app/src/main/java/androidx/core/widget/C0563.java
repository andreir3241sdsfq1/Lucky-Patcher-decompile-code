package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p001.C1862;
import p055.C2825;

/* JADX INFO: renamed from: androidx.core.widget.ᵔᵔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C0563 {

    /* JADX INFO: renamed from: androidx.core.widget.ᵔᵔ$ʻ, reason: contains not printable characters */
    private static class ActionModeCallbackC0564 implements ActionMode.Callback {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private final ActionMode.Callback f2032;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private final TextView f2033;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private Class<?> f2034;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private Method f2035;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean f2036;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f2037 = false;

        ActionModeCallbackC0564(ActionMode.Callback callback, TextView textView) {
            this.f2032 = callback;
            this.f2033 = textView;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Intent m1710() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Intent m1711(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m1710().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m1713(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private List<ResolveInfo> m1712(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m1710(), 0)) {
                if (m1714(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private boolean m1713(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private boolean m1714(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private void m1715(Menu menu) {
            Context context = this.f2033.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.f2037) {
                this.f2037 = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f2034 = cls;
                    this.f2035 = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.f2036 = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f2034 = null;
                    this.f2035 = null;
                    this.f2036 = false;
                }
            }
            try {
                Method declaredMethod = (this.f2036 && this.f2034.isInstance(menu)) ? this.f2035 : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listM1712 = m1712(context, packageManager);
                for (int i = 0; i < listM1712.size(); i++) {
                    ResolveInfo resolveInfo = listM1712.get(i);
                    menu.add(0, 0, i + 100, resolveInfo.loadLabel(packageManager)).setIntent(m1711(resolveInfo, this.f2033)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f2032.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f2032.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f2032.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m1715(menu);
            return this.f2032.onPrepareActionMode(actionMode, menu);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Drawable[] m1694(TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            return textView.getCompoundDrawablesRelative();
        }
        if (i < 17) {
            return textView.getCompoundDrawables();
        }
        boolean z = textView.getLayoutDirection() == 1;
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        if (z) {
            Drawable drawable = compoundDrawables[2];
            Drawable drawable2 = compoundDrawables[0];
            compoundDrawables[0] = drawable;
            compoundDrawables[2] = drawable2;
        }
        return compoundDrawables;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static int m1695(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static int m1696(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private static int m1697(TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 6;
        }
        return textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL ? 7 : 1;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static TextDirectionHeuristic m1698(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(DecimalFormatSymbols.getInstance(textView.getTextLocale()).getDigitStrings()[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z) {
                }
                break;
        }
        return TextDirectionHeuristics.LTR;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public static C1862.C1863 m1699(TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C1862.C1863(textView.getTextMetricsParams());
        }
        C1862.C1863.C1864 c1864 = new C1862.C1863.C1864(new TextPaint(textView.getPaint()));
        if (i >= 23) {
            c1864.m5582(textView.getBreakStrategy());
            c1864.m5583(textView.getHyphenationFrequency());
        }
        if (i >= 18) {
            c1864.m5584(m1698(textView));
        }
        return c1864.m5581();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static void m1700(TextView textView, ColorStateList colorStateList) {
        C2825.m7553(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintList(colorStateList);
        } else if (textView instanceof InterfaceC0566) {
            ((InterfaceC0566) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public static void m1701(TextView textView, PorterDuff.Mode mode) {
        C2825.m7553(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintMode(mode);
        } else if (textView instanceof InterfaceC0566) {
            ((InterfaceC0566) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m1702(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
            return;
        }
        if (i < 17) {
            textView.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
            return;
        }
        boolean z = textView.getLayoutDirection() == 1;
        Drawable drawable5 = z ? drawable3 : drawable;
        if (!z) {
            drawable = drawable3;
        }
        textView.setCompoundDrawables(drawable5, drawable2, drawable, drawable4);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m1703(TextView textView, int i) {
        C2825.m7551(i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            textView.setFirstBaselineToTopHeight(i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = (i2 < 16 || textView.getIncludeFontPadding()) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1704(TextView textView, int i) {
        C2825.m7551(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = (Build.VERSION.SDK_INT < 16 || textView.getIncludeFontPadding()) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m1705(TextView textView, int i) {
        C2825.m7551(i);
        if (i != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i - r0, 1.0f);
        }
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public static void m1706(TextView textView, C1862 c1862) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(c1862.m5575());
        } else {
            if (!m1699(textView).m5576(c1862.m5574())) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(c1862);
        }
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public static void m1707(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i);
        } else {
            textView.setTextAppearance(textView.getContext(), i);
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public static void m1708(TextView textView, C1862.C1863 c1863) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            textView.setTextDirection(m1697(c1863.m5579()));
        }
        if (i >= 23) {
            textView.getPaint().set(c1863.m5580());
            textView.setBreakStrategy(c1863.m5577());
            textView.setHyphenationFrequency(c1863.m5578());
        } else {
            float textScaleX = c1863.m5580().getTextScaleX();
            textView.getPaint().set(c1863.m5580());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public static ActionMode.Callback m1709(TextView textView, ActionMode.Callback callback) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof ActionModeCallbackC0564)) ? callback : new ActionModeCallbackC0564(callback, textView);
    }
}
