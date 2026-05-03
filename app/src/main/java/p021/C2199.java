package p021;

import p016.InterfaceC2154;
import p016.InterfaceC2155;
import p016.InterfaceC2156;
import p016.InterfaceC2157;
import p016.InterfaceC2158;
import p016.InterfaceC2161;
import p016.InterfaceC2162;
import p016.InterfaceC2163;
import p016.InterfaceC2166;

/* JADX INFO: renamed from: ʻᵢ.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C2199 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static boolean m5849(InterfaceC2158 interfaceC2158) {
        int valueType = interfaceC2158.getValueType();
        if (valueType == 0) {
            return ((InterfaceC2155) interfaceC2158).getValue() == 0;
        }
        if (valueType == 6) {
            return ((InterfaceC2163) interfaceC2158).getValue() == 0;
        }
        if (valueType == 2) {
            return ((InterfaceC2166) interfaceC2158).getValue() == 0;
        }
        if (valueType == 3) {
            return ((InterfaceC2156) interfaceC2158).getValue() == 0;
        }
        if (valueType == 4) {
            return ((InterfaceC2162) interfaceC2158).getValue() == 0;
        }
        if (valueType == 16) {
            return ((InterfaceC2161) interfaceC2158).getValue() == 0.0f;
        }
        if (valueType == 17) {
            return ((InterfaceC2157) interfaceC2158).getValue() == 0.0d;
        }
        if (valueType == 30) {
            return true;
        }
        if (valueType != 31) {
            return false;
        }
        return !((InterfaceC2154) interfaceC2158).getValue();
    }
}
