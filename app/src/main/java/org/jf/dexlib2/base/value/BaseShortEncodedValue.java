package org.jf.dexlib2.base.value;

import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.iface.value.ShortEncodedValue;
import p083.C3000;
import p083.C3002;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseShortEncodedValue implements ShortEncodedValue {
    @Override // org.jf.dexlib2.iface.value.ShortEncodedValue
    public boolean equals(Object obj) {
        return (obj instanceof ShortEncodedValue) && getValue() == ((ShortEncodedValue) obj).getValue();
    }

    @Override // org.jf.dexlib2.iface.value.EncodedValue
    public int getValueType() {
        return 2;
    }

    @Override // org.jf.dexlib2.iface.value.ShortEncodedValue
    public int hashCode() {
        return getValue();
    }

    @Override // org.jf.dexlib2.iface.value.ShortEncodedValue, java.lang.Comparable
    public int compareTo(EncodedValue encodedValue) {
        int iM8001 = C3000.m8001(getValueType(), encodedValue.getValueType());
        return iM8001 != 0 ? iM8001 : C3002.m8004(getValue(), ((ShortEncodedValue) encodedValue).getValue());
    }
}
