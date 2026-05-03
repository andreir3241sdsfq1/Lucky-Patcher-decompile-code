package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.InterfaceC0137;
import androidx.appcompat.view.menu.InterfaceC0139;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0118 implements InterfaceC0137 {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected Context f426;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    protected Context f427;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected C0128 f428;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    protected LayoutInflater f429;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    protected LayoutInflater f430;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private InterfaceC0137.InterfaceC0138 f431;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private int f432;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private int f433;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    protected InterfaceC0139 f434;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private int f435;

    public AbstractC0118(Context context, int i, int i2) {
        this.f426 = context;
        this.f429 = LayoutInflater.from(context);
        this.f432 = i;
        this.f433 = i2;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo368(C0128 c0128, boolean z) {
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f431;
        if (interfaceC0138 != null) {
            interfaceC0138.mo275(c0128, z);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected void m369(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f434).addView(view, i);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public int mo370() {
        return this.f435;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo371(Context context, C0128 c0128) {
        this.f427 = context;
        this.f430 = LayoutInflater.from(context);
        this.f428 = c0128;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public abstract void mo372(C0132 c0132, InterfaceC0139.InterfaceC0140 interfaceC0140);

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public boolean mo373(C0128 c0128, C0132 c0132) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean mo374(C0128 c0128, C0132 c0132) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void mo375(InterfaceC0137.InterfaceC0138 interfaceC0138) {
        this.f431 = interfaceC0138;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public InterfaceC0139.InterfaceC0140 m376(ViewGroup viewGroup) {
        return (InterfaceC0139.InterfaceC0140) this.f429.inflate(this.f433, viewGroup, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public boolean mo377(SubMenuC0144 subMenuC0144) {
        InterfaceC0137.InterfaceC0138 interfaceC0138 = this.f431;
        C0128 c0128 = subMenuC0144;
        if (interfaceC0138 == null) {
            return false;
        }
        if (subMenuC0144 == null) {
            c0128 = this.f428;
        }
        return interfaceC0138.mo276(c0128);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC0137
    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    public void mo378(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f434;
        if (viewGroup == null) {
            return;
        }
        C0128 c0128 = this.f428;
        int i = 0;
        if (c0128 != null) {
            c0128.m468();
            ArrayList<C0132> arrayListM444 = this.f428.m444();
            int size = arrayListM444.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0132 c0132 = arrayListM444.get(i3);
                if (mo384(i2, c0132)) {
                    View childAt = viewGroup.getChildAt(i2);
                    C0132 itemData = childAt instanceof InterfaceC0139.InterfaceC0140 ? ((InterfaceC0139.InterfaceC0140) childAt).getItemData() : null;
                    View viewMo381 = mo381(c0132, childAt, viewGroup);
                    if (c0132 != itemData) {
                        viewMo381.setPressed(false);
                        viewMo381.jumpDrawablesToCurrentState();
                    }
                    if (viewMo381 != childAt) {
                        m369(viewMo381, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!mo379(viewGroup, i)) {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    protected boolean mo379(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* JADX INFO: renamed from: ٴ, reason: contains not printable characters */
    public InterfaceC0137.InterfaceC0138 m380() {
        return this.f431;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᐧ, reason: contains not printable characters */
    public View mo381(C0132 c0132, View view, ViewGroup viewGroup) {
        InterfaceC0139.InterfaceC0140 interfaceC0140M376 = view instanceof InterfaceC0139.InterfaceC0140 ? (InterfaceC0139.InterfaceC0140) view : m376(viewGroup);
        mo372(c0132, interfaceC0140M376);
        return (View) interfaceC0140M376;
    }

    /* JADX INFO: renamed from: ᴵ, reason: contains not printable characters */
    public InterfaceC0139 mo382(ViewGroup viewGroup) {
        if (this.f434 == null) {
            InterfaceC0139 interfaceC0139 = (InterfaceC0139) this.f429.inflate(this.f432, viewGroup, false);
            this.f434 = interfaceC0139;
            interfaceC0139.mo361(this.f428);
            mo378(true);
        }
        return this.f434;
    }

    /* JADX INFO: renamed from: ᵎ, reason: contains not printable characters */
    public void m383(int i) {
        this.f435 = i;
    }

    /* JADX INFO: renamed from: ᵔ, reason: contains not printable characters */
    public abstract boolean mo384(int i, C0132 c0132);
}
