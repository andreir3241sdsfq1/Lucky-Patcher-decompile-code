package p095;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p094.C3895;

/* JADX INFO: renamed from: ʾᐧ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C3904 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f10687;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private short f10688;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private C3895 f10689;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private C3895 f10690;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private Map<Short, C3911> f10691 = new HashMap();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    private Map<Short, List<C3909>> f10692 = new HashMap();

    public C3904(C3900 c3900) {
        this.f10687 = c3900.m8497();
        this.f10688 = (short) c3900.m8495();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m8528(C3909 c3909) {
        List<C3909> arrayList = this.f10692.get(Short.valueOf(c3909.m8552()));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f10692.put(Short.valueOf(c3909.m8552()), arrayList);
        }
        arrayList.add(c3909);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m8529(C3911 c3911) {
        this.f10691.put(Short.valueOf(c3911.m8571()), c3911);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public short m8530() {
        return this.f10688;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public C3895 m8531() {
        return this.f10690;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public C3911 m8532(short s) {
        return this.f10691.get(Short.valueOf(s));
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public C3895 m8533() {
        return this.f10689;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public List<C3909> m8534(short s) {
        return this.f10692.get(Short.valueOf(s));
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m8535(C3895 c3895) {
        this.f10690 = c3895;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m8536(C3895 c3895) {
        this.f10689 = c3895;
    }
}
