package p105;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0132;
import androidx.appcompat.widget.C0224;
import androidx.appcompat.widget.C0298;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import net.lingala.zip4j.util.InternalZipConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p028.AbstractC2469;
import p028.C2509;
import p052.C2794;
import p107.MenuItemC4068;
import p141.InterfaceMenuC4488;

/* JADX INFO: renamed from: ˈ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4055 extends MenuInflater {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static final Class<?>[] f10908;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static final Class<?>[] f10909;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Object[] f10910;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final Object[] f10911;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    Context f10912;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Object f10913;

    /* JADX INFO: renamed from: ˈ.ˉ$ʻ, reason: contains not printable characters */
    private static class MenuItemOnMenuItemClickListenerC4056 implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static final Class<?>[] f10914 = {MenuItem.class};

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Object f10915;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private Method f10916;

        public MenuItemOnMenuItemClickListenerC4056(Object obj, String str) {
            this.f10915 = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f10916 = cls.getMethod(str, f10914);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f10916.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f10916.invoke(this.f10915, menuItem)).booleanValue();
                }
                this.f10916.invoke(this.f10915, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: ˈ.ˉ$ʼ, reason: contains not printable characters */
    private class C4057 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private Menu f10917;

        /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
        private CharSequence f10918;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private int f10919;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private int f10921;

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        private int f10923;

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private int f10924;

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        private boolean f10926;

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        private boolean f10927;

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        private boolean f10928;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private int f10929;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private int f10930;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private CharSequence f10931;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private CharSequence f10932;

        /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
        private int f10933;

        /* JADX INFO: renamed from: י, reason: contains not printable characters */
        private char f10934;

        /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
        private int f10935;

        /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
        private char f10936;

        /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
        private int f10937;

        /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
        AbstractC2469 f10938;

        /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
        private int f10939;

        /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
        private CharSequence f10940;

        /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
        private boolean f10941;

        /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
        private boolean f10942;

        /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
        private boolean f10943;

        /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
        private int f10944;

        /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
        private int f10945;

        /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
        private String f10946;

        /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
        private String f10947;

        /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
        private String f10948;

        /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
        private ColorStateList f10922 = null;

        /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
        private PorterDuff.Mode f10920 = null;

        public C4057(Menu menu) {
            this.f10917 = menu;
            m8902();
        }

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private char m8894(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
        private <T> T m8895(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C4055.this.f10912.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private void m8896(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f10941).setVisible(this.f10942).setEnabled(this.f10943).setCheckable(this.f10939 >= 1).setTitleCondensed(this.f10932).setIcon(this.f10933);
            int i = this.f10944;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f10948 != null) {
                if (C4055.this.f10912.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC4056(C4055.this.m8893(), this.f10948));
            }
            if (this.f10939 >= 2) {
                if (menuItem instanceof C0132) {
                    ((C0132) menuItem).m503(true);
                } else if (menuItem instanceof MenuItemC4068) {
                    ((MenuItemC4068) menuItem).m8927(true);
                }
            }
            String str = this.f10946;
            if (str != null) {
                menuItem.setActionView((View) m8895(str, C4055.f10908, C4055.this.f10910));
                z = true;
            }
            int i2 = this.f10945;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            AbstractC2469 abstractC2469 = this.f10938;
            if (abstractC2469 != null) {
                C2509.m6613(menuItem, abstractC2469);
            }
            C2509.m6615(menuItem, this.f10940);
            C2509.m6619(menuItem, this.f10918);
            C2509.m6614(menuItem, this.f10934, this.f10935);
            C2509.m6618(menuItem, this.f10936, this.f10937);
            PorterDuff.Mode mode = this.f10920;
            if (mode != null) {
                C2509.m6617(menuItem, mode);
            }
            ColorStateList colorStateList = this.f10922;
            if (colorStateList != null) {
                C2509.m6616(menuItem, colorStateList);
            }
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        public void m8897() {
            this.f10928 = true;
            m8896(this.f10917.add(this.f10919, this.f10929, this.f10930, this.f10931));
        }

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        public SubMenu m8898() {
            this.f10928 = true;
            SubMenu subMenuAddSubMenu = this.f10917.addSubMenu(this.f10919, this.f10929, this.f10930, this.f10931);
            m8896(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
        public boolean m8899() {
            return this.f10928;
        }

        /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
        public void m8900(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C4055.this.f10912.obtainStyledAttributes(attributeSet, C2794.f7975);
            this.f10919 = typedArrayObtainStyledAttributes.getResourceId(C2794.f7977, 0);
            this.f10921 = typedArrayObtainStyledAttributes.getInt(C2794.f7979, 0);
            this.f10923 = typedArrayObtainStyledAttributes.getInt(C2794.f7980, 0);
            this.f10924 = typedArrayObtainStyledAttributes.getInt(C2794.f7981, 0);
            this.f10926 = typedArrayObtainStyledAttributes.getBoolean(C2794.f7978, true);
            this.f10927 = typedArrayObtainStyledAttributes.getBoolean(C2794.f7976, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
        public void m8901(AttributeSet attributeSet) {
            C0298 c0298M1015 = C0298.m1015(C4055.this.f10912, attributeSet, C2794.f7982);
            this.f10929 = c0298M1015.m1030(C2794.f7985, 0);
            this.f10930 = (c0298M1015.m1027(C2794.f7988, this.f10921) & (-65536)) | (c0298M1015.m1027(C2794.f7989, this.f10923) & InternalZipConstants.MAX_ALLOWED_ZIP_COMMENT_LENGTH);
            this.f10931 = c0298M1015.m1032(C2794.f7990);
            this.f10932 = c0298M1015.m1032(C2794.f7991);
            this.f10933 = c0298M1015.m1030(C2794.f7983, 0);
            this.f10934 = m8894(c0298M1015.m1031(C2794.f7993));
            this.f10935 = c0298M1015.m1027(C2794.f8001, 4096);
            this.f10936 = m8894(c0298M1015.m1031(C2794.f7994));
            this.f10937 = c0298M1015.m1027(C2794.f8005, 4096);
            int i = C2794.f7995;
            if (c0298M1015.m1035(i)) {
                this.f10939 = c0298M1015.m1017(i, false) ? 1 : 0;
            } else {
                this.f10939 = this.f10924;
            }
            this.f10941 = c0298M1015.m1017(C2794.f7986, false);
            this.f10942 = c0298M1015.m1017(C2794.f7987, this.f10926);
            this.f10943 = c0298M1015.m1017(C2794.f7984, this.f10927);
            this.f10944 = c0298M1015.m1027(C2794.f8006, -1);
            this.f10948 = c0298M1015.m1031(C2794.f7996);
            this.f10945 = c0298M1015.m1030(C2794.f7998, 0);
            this.f10946 = c0298M1015.m1031(C2794.f8000);
            String strM1031 = c0298M1015.m1031(C2794.f7999);
            this.f10947 = strM1031;
            boolean z = strM1031 != null;
            if (z && this.f10945 == 0 && this.f10946 == null) {
                this.f10938 = (AbstractC2469) m8895(strM1031, C4055.f10909, C4055.this.f10911);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f10938 = null;
            }
            this.f10940 = c0298M1015.m1032(C2794.f8002);
            this.f10918 = c0298M1015.m1032(C2794.f8007);
            int i2 = C2794.f8004;
            if (c0298M1015.m1035(i2)) {
                this.f10920 = C0224.m818(c0298M1015.m1027(i2, -1), this.f10920);
            } else {
                this.f10920 = null;
            }
            int i3 = C2794.f8003;
            if (c0298M1015.m1035(i3)) {
                this.f10922 = c0298M1015.m1019(i3);
            } else {
                this.f10922 = null;
            }
            c0298M1015.m1036();
            this.f10928 = false;
        }

        /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
        public void m8902() {
            this.f10919 = 0;
            this.f10921 = 0;
            this.f10923 = 0;
            this.f10924 = 0;
            this.f10926 = true;
            this.f10927 = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f10908 = clsArr;
        f10909 = clsArr;
    }

    public C4055(Context context) {
        super(context);
        this.f10912 = context;
        Object[] objArr = {context};
        this.f10910 = objArr;
        this.f10911 = objArr;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Object m8891(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m8891(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m8892(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        C4057 c4057 = new C4057(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        c4057.m8902();
                    } else if (name2.equals("item")) {
                        if (!c4057.m8899()) {
                            AbstractC2469 abstractC2469 = c4057.f10938;
                            if (abstractC2469 == null || !abstractC2469.mo6553()) {
                                c4057.m8897();
                            } else {
                                c4057.m8898();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    c4057.m8900(attributeSet);
                } else if (name3.equals("item")) {
                    c4057.m8901(attributeSet);
                } else if (name3.equals("menu")) {
                    m8892(xmlPullParser, attributeSet, c4057.m8898());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof InterfaceMenuC4488)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f10912.getResources().getLayout(i);
                    m8892(layout, Xml.asAttributeSet(layout), menu);
                } catch (XmlPullParserException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (layout != null) {
                layout.close();
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    Object m8893() {
        if (this.f10913 == null) {
            this.f10913 = m8891(this.f10912);
        }
        return this.f10913;
    }
}
