package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import p028.AbstractC2469;
import p131.C4362;
import p141.InterfaceMenuC4488;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C0128 implements InterfaceMenuC4488 {

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    private static final int[] f491 = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Context f492;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Resources f493;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f494;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private boolean f495;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private InterfaceC0129 f496;

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    private ContextMenu.ContextMenuInfo f504;

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    CharSequence f505;

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    Drawable f506;

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    View f507;

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    private C0132 f515;

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    private boolean f517;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private int f503 = 0;

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    private boolean f508 = false;

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    private boolean f509 = false;

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    private boolean f510 = false;

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    private boolean f511 = false;

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    private boolean f512 = false;

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    private ArrayList<C0132> f513 = new ArrayList<>();

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    private CopyOnWriteArrayList<WeakReference<InterfaceC0137>> f514 = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    private boolean f516 = false;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private ArrayList<C0132> f497 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private ArrayList<C0132> f498 = new ArrayList<>();

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private boolean f499 = true;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private ArrayList<C0132> f500 = new ArrayList<>();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private ArrayList<C0132> f501 = new ArrayList<>();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f502 = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʿ$ʻ, reason: contains not printable characters */
    public interface InterfaceC0129 {
        /* JADX INFO: renamed from: ʻ */
        boolean mo148(C0128 c0128, MenuItem menuItem);

        /* JADX INFO: renamed from: ʼ */
        void mo149(C0128 c0128);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ʿ$ʼ, reason: contains not printable characters */
    public interface InterfaceC0130 {
        /* JADX INFO: renamed from: ʻ */
        boolean mo360(C0132 c0132);
    }

    public C0128(Context context) {
        this.f492 = context;
        this.f493 = context.getResources();
        m421(true);
    }

    /* JADX INFO: renamed from: ʻʾ, reason: contains not printable characters */
    private void m420(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resourcesM441 = m441();
        if (view != null) {
            this.f507 = view;
            this.f505 = null;
            this.f506 = null;
        } else {
            if (i > 0) {
                this.f505 = resourcesM441.getText(i);
            } else if (charSequence != null) {
                this.f505 = charSequence;
            }
            if (i2 > 0) {
                this.f506 = C4362.m9749(m474(), i2);
            } else if (drawable != null) {
                this.f506 = drawable;
            }
            this.f507 = null;
        }
        mo452(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m421(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f493
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f492
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f492
            boolean r3 = p028.C2403.m6434(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f495 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C0128.m421(boolean):void");
    }

    /* JADX INFO: renamed from: ʽʽ, reason: contains not printable characters */
    private static int m422(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f491;
            if (i2 < iArr.length) {
                return (i & InternalZipConstants.MAX_ALLOWED_ZIP_COMMENT_LENGTH) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private C0132 m423(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C0132(this, i, i2, i3, i4, charSequence, i5);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m424(boolean z) {
        if (this.f514.isEmpty()) {
            return;
        }
        m439();
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC0137 = weakReference.get();
            if (interfaceC0137 == null) {
                this.f514.remove(weakReference);
            } else {
                interfaceC0137.mo378(z);
            }
        }
        m438();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m425(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f514.isEmpty()) {
            return;
        }
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC0137 = weakReference.get();
            if (interfaceC0137 == null) {
                this.f514.remove(weakReference);
            } else {
                int iMo370 = interfaceC0137.mo370();
                if (iMo370 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(iMo370)) != null) {
                    interfaceC0137.mo396(parcelable);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m426(Bundle bundle) {
        Parcelable parcelableMo394;
        if (this.f514.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC0137 = weakReference.get();
            if (interfaceC0137 == null) {
                this.f514.remove(weakReference);
            } else {
                int iMo370 = interfaceC0137.mo370();
                if (iMo370 > 0 && (parcelableMo394 = interfaceC0137.mo394()) != null) {
                    sparseArray.put(iMo370, parcelableMo394);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean m427(SubMenuC0144 subMenuC0144, InterfaceC0137 interfaceC0137) {
        if (this.f514.isEmpty()) {
            return false;
        }
        boolean zMo377 = interfaceC0137 != null ? interfaceC0137.mo377(subMenuC0144) : false;
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC01372 = weakReference.get();
            if (interfaceC01372 == null) {
                this.f514.remove(weakReference);
            } else if (!zMo377) {
                zMo377 = interfaceC01372.mo377(subMenuC0144);
            }
        }
        return zMo377;
    }

    /* JADX INFO: renamed from: ˑˑ, reason: contains not printable characters */
    private void m428(int i, boolean z) {
        if (i < 0 || i >= this.f497.size()) {
            return;
        }
        this.f497.remove(i);
        if (z) {
            mo452(true);
        }
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    private static int m429(ArrayList<C0132> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m487() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m430(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f492.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public void clear() {
        C0132 c0132 = this.f515;
        if (c0132 != null) {
            mo447(c0132);
        }
        this.f497.clear();
        mo452(true);
    }

    public void clearHeader() {
        this.f506 = null;
        this.f505 = null;
        this.f507 = null;
        mo452(false);
    }

    @Override // android.view.Menu
    public void close() {
        m445(true);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            C0132 c0132 = this.f497.get(i2);
            if (c0132.getItemId() == i) {
                return c0132;
            }
            if (c0132.hasSubMenu() && (menuItemFindItem = c0132.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f497.get(i);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f517) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f497.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m464(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m455(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0132 c0132M464 = m464(i, keyEvent);
        boolean zM455 = c0132M464 != null ? m455(c0132M464, i2) : false;
        if ((i2 & 2) != 0) {
            m445(true);
        }
        return zM455;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iM457 = m457(i);
        if (iM457 >= 0) {
            int size = this.f497.size() - iM457;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.f497.get(iM457).getGroupId() != i) {
                    break;
                }
                m428(iM457, false);
                i2 = i3;
            }
            mo452(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m428(m462(i), true);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f497.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0132 c0132 = this.f497.get(i2);
            if (c0132.getGroupId() == i) {
                c0132.m503(z2);
                c0132.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f516 = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f497.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0132 c0132 = this.f497.get(i2);
            if (c0132.getGroupId() == i) {
                c0132.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f497.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0132 c0132 = this.f497.get(i2);
            if (c0132.getGroupId() == i && c0132.m508(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo452(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f494 = z;
        mo452(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f497.size();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected MenuItem m430(int i, int i2, int i3, CharSequence charSequence) {
        int iM422 = m422(i3);
        C0132 c0132M423 = m423(i, i2, i3, iM422, charSequence, this.f503);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f504;
        if (contextMenuInfo != null) {
            c0132M423.m505(contextMenuInfo);
        }
        ArrayList<C0132> arrayList = this.f497;
        arrayList.add(m429(arrayList, iM422), c0132M423);
        mo452(true);
        return c0132M423;
    }

    /* JADX INFO: renamed from: ʻʻ, reason: contains not printable characters */
    boolean m431() {
        return this.f511;
    }

    /* JADX INFO: renamed from: ʻʼ, reason: contains not printable characters */
    protected C0128 m432(int i) {
        m420(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: renamed from: ʻʽ, reason: contains not printable characters */
    protected C0128 m433(Drawable drawable) {
        m420(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: ʻʿ, reason: contains not printable characters */
    protected C0128 m434(int i) {
        m420(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters */
    protected C0128 m435(CharSequence charSequence) {
        m420(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters */
    protected C0128 m436(View view) {
        m420(0, null, 0, null, view);
        return this;
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public void m437(boolean z) {
        this.f517 = z;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public void m438() {
        this.f508 = false;
        if (this.f509) {
            this.f509 = false;
            mo452(this.f510);
        }
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public void m439() {
        if (this.f508) {
            return;
        }
        this.f508 = true;
        this.f509 = false;
        this.f510 = false;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m440(InterfaceC0137 interfaceC0137) {
        m442(interfaceC0137, this.f492);
    }

    /* JADX INFO: renamed from: ʼʼ, reason: contains not printable characters */
    Resources m441() {
        return this.f493;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m442(InterfaceC0137 interfaceC0137, Context context) {
        this.f514.add(new WeakReference<>(interfaceC0137));
        interfaceC0137.mo371(context, this);
        this.f502 = true;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m443() {
        InterfaceC0129 interfaceC0129 = this.f496;
        if (interfaceC0129 != null) {
            interfaceC0129.mo149(this);
        }
    }

    /* JADX INFO: renamed from: ʾʾ, reason: contains not printable characters */
    public ArrayList<C0132> m444() {
        if (!this.f499) {
            return this.f498;
        }
        this.f498.clear();
        int size = this.f497.size();
        for (int i = 0; i < size; i++) {
            C0132 c0132 = this.f497.get(i);
            if (c0132.isVisible()) {
                this.f498.add(c0132);
            }
        }
        this.f499 = false;
        this.f502 = true;
        return this.f498;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public final void m445(boolean z) {
        if (this.f512) {
            return;
        }
        this.f512 = true;
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC0137 = weakReference.get();
            if (interfaceC0137 == null) {
                this.f514.remove(weakReference);
            } else {
                interfaceC0137.mo368(this, z);
            }
        }
        this.f512 = false;
    }

    /* JADX INFO: renamed from: ʿʿ, reason: contains not printable characters */
    public C0128 mo446() {
        return this;
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public boolean mo447(C0132 c0132) {
        boolean zMo373 = false;
        if (!this.f514.isEmpty() && this.f515 == c0132) {
            m439();
            for (WeakReference<InterfaceC0137> weakReference : this.f514) {
                InterfaceC0137 interfaceC0137 = weakReference.get();
                if (interfaceC0137 != null) {
                    zMo373 = interfaceC0137.mo373(this, c0132);
                    if (zMo373) {
                        break;
                    }
                } else {
                    this.f514.remove(weakReference);
                }
            }
            m438();
            if (zMo373) {
                this.f515 = null;
            }
        }
        return zMo373;
    }

    /* JADX INFO: renamed from: ˆˆ, reason: contains not printable characters */
    boolean mo448() {
        return this.f494;
    }

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    void m449(C0132 c0132) {
        this.f502 = true;
        mo452(true);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    boolean mo450(C0128 c0128, MenuItem menuItem) {
        InterfaceC0129 interfaceC0129 = this.f496;
        return interfaceC0129 != null && interfaceC0129.mo148(c0128, menuItem);
    }

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    public boolean mo451() {
        return this.f495;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    public void mo452(boolean z) {
        if (this.f508) {
            this.f509 = true;
            if (z) {
                this.f510 = true;
                return;
            }
            return;
        }
        if (z) {
            this.f499 = true;
            this.f502 = true;
        }
        m424(z);
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    void m453(C0132 c0132) {
        this.f499 = true;
        mo452(true);
    }

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    public boolean m454(MenuItem menuItem, InterfaceC0137 interfaceC0137, int i) {
        C0132 c0132 = (C0132) menuItem;
        if (c0132 == null || !c0132.isEnabled()) {
            return false;
        }
        boolean zM492 = c0132.m492();
        AbstractC2469 abstractC2469Mo485 = c0132.mo485();
        boolean z = abstractC2469Mo485 != null && abstractC2469Mo485.mo6553();
        if (c0132.m491()) {
            zM492 |= c0132.expandActionView();
            if (zM492) {
                m445(true);
            }
        } else if (c0132.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m445(false);
            }
            if (!c0132.hasSubMenu()) {
                c0132.m507(new SubMenuC0144(m474(), this, c0132));
            }
            SubMenuC0144 subMenuC0144 = (SubMenuC0144) c0132.getSubMenu();
            if (z) {
                abstractC2469Mo485.mo6558(subMenuC0144);
            }
            zM492 |= m427(subMenuC0144, interfaceC0137);
            if (!zM492) {
                m445(true);
            }
        } else if ((i & 1) == 0) {
            m445(true);
        }
        return zM492;
    }

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    public boolean m455(MenuItem menuItem, int i) {
        return m454(menuItem, null, i);
    }

    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean mo456(C0132 c0132) {
        boolean zMo374 = false;
        if (this.f514.isEmpty()) {
            return false;
        }
        m439();
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC0137 = weakReference.get();
            if (interfaceC0137 != null) {
                zMo374 = interfaceC0137.mo374(this, c0132);
                if (zMo374) {
                    break;
                }
            } else {
                this.f514.remove(weakReference);
            }
        }
        m438();
        if (zMo374) {
            this.f515 = c0132;
        }
        return zMo374;
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public int m457(int i) {
        return m459(i, 0);
    }

    /* JADX INFO: renamed from: יי, reason: contains not printable characters */
    public void m458(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo472());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0144) item.getSubMenu()).m458(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public int m459(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f497.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ــ, reason: contains not printable characters */
    public boolean mo460() {
        return this.f516;
    }

    /* JADX INFO: renamed from: ٴٴ, reason: contains not printable characters */
    public C0128 m461(int i) {
        this.f503 = i;
        return this;
    }

    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public int m462(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f497.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᐧᐧ, reason: contains not printable characters */
    public View m463() {
        return this.f507;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    C0132 m464(int i, KeyEvent keyEvent) {
        ArrayList<C0132> arrayList = this.f513;
        arrayList.clear();
        m466(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zMo448 = mo448();
        for (int i2 = 0; i2 < size; i2++) {
            C0132 c0132 = arrayList.get(i2);
            char alphabeticShortcut = zMo448 ? c0132.getAlphabeticShortcut() : c0132.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo448 && alphabeticShortcut == '\b' && i == 67))) {
                return c0132;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᴵᴵ, reason: contains not printable characters */
    public ArrayList<C0132> m465() {
        m468();
        return this.f501;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    void m466(List<C0132> list, int i, KeyEvent keyEvent) {
        boolean zMo448 = mo448();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f497.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0132 c0132 = this.f497.get(i2);
                if (c0132.hasSubMenu()) {
                    ((C0128) c0132.getSubMenu()).m466(list, i, keyEvent);
                }
                char alphabeticShortcut = zMo448 ? c0132.getAlphabeticShortcut() : c0132.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo448 ? c0132.getAlphabeticModifiers() : c0132.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo448 && alphabeticShortcut == '\b' && i == 67)) && c0132.isEnabled()) {
                        list.add(c0132);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ, reason: contains not printable characters */
    public void m467(Bundle bundle) {
        m425(bundle);
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public void m468() {
        ArrayList<C0132> arrayListM444 = m444();
        if (this.f502) {
            boolean zMo393 = false;
            for (WeakReference<InterfaceC0137> weakReference : this.f514) {
                InterfaceC0137 interfaceC0137 = weakReference.get();
                if (interfaceC0137 == null) {
                    this.f514.remove(weakReference);
                } else {
                    zMo393 |= interfaceC0137.mo393();
                }
            }
            if (zMo393) {
                this.f500.clear();
                this.f501.clear();
                int size = arrayListM444.size();
                for (int i = 0; i < size; i++) {
                    C0132 c0132 = arrayListM444.get(i);
                    if (c0132.m493()) {
                        this.f500.add(c0132);
                    } else {
                        this.f501.add(c0132);
                    }
                }
            } else {
                this.f500.clear();
                this.f501.clear();
                this.f501.addAll(m444());
            }
            this.f502 = false;
        }
    }

    /* JADX INFO: renamed from: ᵔᵔ, reason: contains not printable characters */
    public void m469(InterfaceC0137 interfaceC0137) {
        for (WeakReference<InterfaceC0137> weakReference : this.f514) {
            InterfaceC0137 interfaceC01372 = weakReference.get();
            if (interfaceC01372 == null || interfaceC01372 == interfaceC0137) {
                this.f514.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: ᵢ, reason: contains not printable characters */
    public ArrayList<C0132> m470() {
        m468();
        return this.f500;
    }

    /* JADX INFO: renamed from: ᵢᵢ, reason: contains not printable characters */
    public void m471(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0144) item.getSubMenu()).m471(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo472(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: ⁱ, reason: contains not printable characters */
    protected String mo472() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: ⁱⁱ, reason: contains not printable characters */
    public void m473(Bundle bundle) {
        m426(bundle);
    }

    /* JADX INFO: renamed from: ﹳ, reason: contains not printable characters */
    public Context m474() {
        return this.f492;
    }

    /* JADX INFO: renamed from: ﹳﹳ, reason: contains not printable characters */
    public void mo475(InterfaceC0129 interfaceC0129) {
        this.f496 = interfaceC0129;
    }

    /* JADX INFO: renamed from: ﹶ, reason: contains not printable characters */
    public C0132 m476() {
        return this.f515;
    }

    /* JADX INFO: renamed from: ﹶﹶ, reason: contains not printable characters */
    void m477(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f497.size();
        m439();
        for (int i = 0; i < size; i++) {
            C0132 c0132 = this.f497.get(i);
            if (c0132.getGroupId() == groupId && c0132.m494() && c0132.isCheckable()) {
                c0132.m502(c0132 == menuItem);
            }
        }
        m438();
    }

    /* JADX INFO: renamed from: ﾞ, reason: contains not printable characters */
    public Drawable m478() {
        return this.f506;
    }

    /* JADX INFO: renamed from: ﾞﾞ, reason: contains not printable characters */
    public CharSequence m479() {
        return this.f505;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m430(0, 0, 0, this.f493.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f493.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m430(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0132 c0132 = (C0132) m430(i, i2, i3, charSequence);
        SubMenuC0144 subMenuC0144 = new SubMenuC0144(this.f492, this, c0132);
        c0132.m507(subMenuC0144);
        return subMenuC0144;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m430(i, i2, i3, this.f493.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f493.getString(i4));
    }
}
