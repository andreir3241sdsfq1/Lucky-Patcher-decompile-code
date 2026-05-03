package org.jf.dexlib2.base.value;

import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.FloatEncodedValue;
import p083.C3000;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFloatEncodedValue implements FloatEncodedValue {
    @Override // org.jf.dexlib2.iface.value.FloatEncodedValue
    public boolean equals(Object obj) {
        return obj != null && (obj instanceof FloatEncodedValue) && Float.floatToRawIntBits(getValue()) == Float.floatToRawIntBits(((FloatEncodedValue) obj).getValue());
    }

    @Override // org.jf.dexlib2.iface.value.EncodedValue
    public int getValueType() {
        return 16;
    }

    @Override // org.jf.dexlib2.iface.value.FloatEncodedValue
    public int hashCode() {
        return Float.floatToRawIntBits(getValue());
    }

    @Override // org.jf.dexlib2.iface.value.FloatEncodedValue, java.lang.Comparable
    public int compareTo(EncodedValue encodedValue) {
        int iM8001 = C3000.m8001(getValueType(), encodedValue.getValueType());
        return iM8001 != 0 ? iM8001 : Float.compare(getValue(), ((FloatEncodedValue) encodedValue).getValue());
    }
}
