package p004;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1465;
import java.util.Iterator;
import java.util.List;
import p003.AbstractC1887;
import p003.C1889;
import p014.InterfaceC2121;
import p138.EnumC4441;
import p138.EnumC4442;

/* JADX INFO: renamed from: ʻʾ.ʾʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1911 extends AbstractC1887 implements InterfaceC2121 {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public static final EnumC4442 f5996 = EnumC4442.f12282;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    protected final List<C1915> f5997;

    public C1911(int i, List<? extends C1889> list) {
        super(f5996);
        if (list == null) {
            this.f5997 = AbstractC1447.m5208();
            return;
        }
        this.f5997 = C1465.m5258();
        Iterator<? extends C1889> it = list.iterator();
        while (it.hasNext()) {
            this.f5997.add(new C1915(this, i, it.next()));
            i++;
        }
    }

    @Override // p003.AbstractC1885, p013.InterfaceC2096
    public int getCodeUnits() {
        return (this.f5997.size() * 2) + 4;
    }

    @Override // p013.InterfaceC2103
    public List<C1915> getSwitchElements() {
        return this.f5997;
    }

    @Override // p003.AbstractC1885
    /* JADX INFO: renamed from: ʼ */
    public EnumC4441 mo5603() {
        return f5996.f12324;
    }
}
