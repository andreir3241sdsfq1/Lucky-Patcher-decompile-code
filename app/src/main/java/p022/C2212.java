package p022;

import java.io.IOException;
import java.lang.CharSequence;
import p027.C2332;

/* JADX INFO: renamed from: ʻⁱ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C2212<StringKey extends CharSequence, TypeKey extends CharSequence> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final InterfaceC2232<StringKey, ?> f6401;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final InterfaceC2234<StringKey, TypeKey, ?> f6402;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final C2213 f6403;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f6404;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private int f6405;

    C2212(InterfaceC2232<StringKey, ?> interfaceC2232, InterfaceC2234<StringKey, TypeKey, ?> interfaceC2234, C2213 c2213) {
        this.f6401 = interfaceC2232;
        this.f6402 = interfaceC2234;
        this.f6403 = c2213;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private void m5884(int i) throws IOException {
        int i2 = i - this.f6405;
        if (i2 != 0) {
            this.f6403.write(2);
            this.f6403.m5911(i2);
            this.f6405 = i;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m5885(int i) throws IOException {
        int i2 = i - this.f6404;
        if (i2 > 0) {
            this.f6403.write(1);
            this.f6403.m5914(i2);
            this.f6404 = i;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m5886(int i, int i2) throws IOException {
        this.f6403.write((byte) ((i2 * 15) + 10 + i + 4));
        this.f6405 += i;
        this.f6404 += i2;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void m5887(int i) {
        this.f6404 = 0;
        this.f6405 = i;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public void m5888(int i, int i2) throws IOException {
        m5885(i);
        this.f6403.write(5);
        this.f6403.m5914(i2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    public void m5889(int i) throws IOException {
        m5885(i);
        this.f6403.write(8);
    }

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public void m5890(int i, int i2) throws IOException {
        int i3 = i2 - this.f6405;
        int i4 = i - this.f6404;
        if (i4 < 0) {
            throw new C2332("debug info items must have non-decreasing code addresses", new Object[0]);
        }
        if (i3 < -4 || i3 > 10) {
            m5884(i2);
            i3 = 0;
        }
        if ((i3 < 2 && i4 > 16) || (i3 > 1 && i4 > 15)) {
            m5885(i);
            i4 = 0;
        }
        m5886(i3, i4);
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public void m5891(int i) throws IOException {
        m5885(i);
        this.f6403.write(7);
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    public void m5892(int i, int i2) throws IOException {
        m5885(i);
        this.f6403.write(6);
        this.f6403.m5914(i2);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m5893(int i, StringKey stringkey) throws IOException {
        m5885(i);
        this.f6403.write(9);
        this.f6403.m5914(this.f6401.getNullableItemIndex(stringkey) + 1);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m5894(int i, int i2, StringKey stringkey, TypeKey typekey, StringKey stringkey2) throws IOException {
        int nullableItemIndex = this.f6401.getNullableItemIndex(stringkey);
        int nullableItemIndex2 = this.f6402.getNullableItemIndex(typekey);
        int nullableItemIndex3 = this.f6401.getNullableItemIndex(stringkey2);
        m5885(i);
        if (nullableItemIndex3 == -1) {
            this.f6403.write(3);
            this.f6403.m5914(i2);
            this.f6403.m5914(nullableItemIndex + 1);
            this.f6403.m5914(nullableItemIndex2 + 1);
            return;
        }
        this.f6403.write(4);
        this.f6403.m5914(i2);
        this.f6403.m5914(nullableItemIndex + 1);
        this.f6403.m5914(nullableItemIndex2 + 1);
        this.f6403.m5914(nullableItemIndex3 + 1);
    }
}
