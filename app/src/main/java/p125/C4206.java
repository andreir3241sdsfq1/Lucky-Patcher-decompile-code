package p125;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ᐧ.ˆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4206 implements InterfaceC4204 {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    AbstractC4216 f11496;

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int f11498;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public int f11499;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public InterfaceC4204 f11493 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public boolean f11494 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public boolean f11495 = false;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    EnumC4207 f11497 = EnumC4207.UNKNOWN;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    int f11500 = 1;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    C4208 f11501 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean f11502 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    List<InterfaceC4204> f11503 = new ArrayList();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    List<C4206> f11504 = new ArrayList();

    /* JADX INFO: renamed from: ᐧ.ˆ$ʻ, reason: contains not printable characters */
    enum EnumC4207 {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C4206(AbstractC4216 abstractC4216) {
        this.f11496 = abstractC4216;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11496.f11529.m9379());
        sb.append(":");
        sb.append(this.f11497);
        sb.append("(");
        sb.append(this.f11502 ? Integer.valueOf(this.f11499) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f11504.size());
        sb.append(":d=");
        sb.append(this.f11503.size());
        sb.append(">");
        return sb.toString();
    }

    @Override // p125.InterfaceC4204
    /* JADX INFO: renamed from: ʻ */
    public void mo9453(InterfaceC4204 interfaceC4204) {
        Iterator<C4206> it = this.f11504.iterator();
        while (it.hasNext()) {
            if (!it.next().f11502) {
                return;
            }
        }
        this.f11495 = true;
        InterfaceC4204 interfaceC42042 = this.f11493;
        if (interfaceC42042 != null) {
            interfaceC42042.mo9453(this);
        }
        if (this.f11494) {
            this.f11496.mo9453(this);
            return;
        }
        C4206 c4206 = null;
        int i = 0;
        for (C4206 c42062 : this.f11504) {
            if (!(c42062 instanceof C4208)) {
                i++;
                c4206 = c42062;
            }
        }
        if (c4206 != null && i == 1 && c4206.f11502) {
            C4208 c4208 = this.f11501;
            if (c4208 != null) {
                if (!c4208.f11502) {
                    return;
                } else {
                    this.f11498 = this.f11500 * c4208.f11499;
                }
            }
            mo9475(c4206.f11499 + this.f11498);
        }
        InterfaceC4204 interfaceC42043 = this.f11493;
        if (interfaceC42043 != null) {
            interfaceC42043.mo9453(this);
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m9473(InterfaceC4204 interfaceC4204) {
        this.f11503.add(interfaceC4204);
        if (this.f11502) {
            interfaceC4204.mo9453(interfaceC4204);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public void m9474() {
        this.f11504.clear();
        this.f11503.clear();
        this.f11502 = false;
        this.f11499 = 0;
        this.f11495 = false;
        this.f11494 = false;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo9475(int i) {
        if (this.f11502) {
            return;
        }
        this.f11502 = true;
        this.f11499 = i;
        for (InterfaceC4204 interfaceC4204 : this.f11503) {
            interfaceC4204.mo9453(interfaceC4204);
        }
    }
}
