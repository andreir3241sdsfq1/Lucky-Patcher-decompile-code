package p113;

import android.content.res.ColorStateList;

/* JADX INFO: renamed from: ˎ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C4119 implements InterfaceC4123 {
    C4119() {
    }

    /* JADX INFO: renamed from: י, reason: contains not printable characters */
    private C4125 m9049(InterfaceC4122 interfaceC4122) {
        return (C4125) interfaceC4122.m9068();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void mo9050(InterfaceC4122 interfaceC4122, float f) {
        m9049(interfaceC4122).m9079(f, interfaceC4122.m9067(), interfaceC4122.m9070());
        m9062(interfaceC4122);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void mo9051(InterfaceC4122 interfaceC4122, ColorStateList colorStateList) {
        m9049(interfaceC4122).m9078(colorStateList);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public ColorStateList mo9052(InterfaceC4122 interfaceC4122) {
        return m9049(interfaceC4122).m9075();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void mo9053(InterfaceC4122 interfaceC4122) {
        mo9050(interfaceC4122, mo9059(interfaceC4122));
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public float mo9054(InterfaceC4122 interfaceC4122) {
        return interfaceC4122.m9066().getElevation();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void mo9055(InterfaceC4122 interfaceC4122, float f) {
        interfaceC4122.m9066().setElevation(f);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public float mo9056(InterfaceC4122 interfaceC4122) {
        return mo9061(interfaceC4122) * 2.0f;
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public float mo9057(InterfaceC4122 interfaceC4122) {
        return mo9061(interfaceC4122) * 2.0f;
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void mo9058(InterfaceC4122 interfaceC4122) {
        mo9050(interfaceC4122, mo9059(interfaceC4122));
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public float mo9059(InterfaceC4122 interfaceC4122) {
        return m9049(interfaceC4122).m9076();
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void mo9060(InterfaceC4122 interfaceC4122, float f) {
        m9049(interfaceC4122).m9080(f);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˑ, reason: contains not printable characters */
    public float mo9061(InterfaceC4122 interfaceC4122) {
        return m9049(interfaceC4122).m9077();
    }

    /* JADX INFO: renamed from: ـ, reason: contains not printable characters */
    public void m9062(InterfaceC4122 interfaceC4122) {
        if (!interfaceC4122.m9067()) {
            interfaceC4122.m9065(0, 0, 0, 0);
            return;
        }
        float fMo9059 = mo9059(interfaceC4122);
        float fMo9061 = mo9061(interfaceC4122);
        int iCeil = (int) Math.ceil(C4126.m9083(fMo9059, fMo9061, interfaceC4122.m9070()));
        int iCeil2 = (int) Math.ceil(C4126.m9084(fMo9059, fMo9061, interfaceC4122.m9070()));
        interfaceC4122.m9065(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // p113.InterfaceC4123
    /* JADX INFO: renamed from: ˎ */
    public void mo9047() {
    }
}
