package p124;

import java.util.Iterator;
import p011.InterfaceC2072;
import p011.InterfaceC2073;
import p011.InterfaceC2079;
import p016.InterfaceC2153;
import p016.InterfaceC2158;
import p016.InterfaceC2167;
import p140.AbstractC4487;

/* JADX INFO: renamed from: ٴٴ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4197 extends AbstractC4487 implements InterfaceC2079 {
    @Override // p012.InterfaceC2086
    public String getSignature() {
        InterfaceC2072 next;
        InterfaceC2153 interfaceC2153;
        Iterator<? extends InterfaceC2072> it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getType().equals("Ldalvik/annotation/Signature;")) {
                break;
            }
        }
        if (next == null) {
            return null;
        }
        Iterator<? extends InterfaceC2073> it2 = next.getElements().iterator();
        while (true) {
            if (!it2.hasNext()) {
                interfaceC2153 = null;
                break;
            }
            InterfaceC2073 next2 = it2.next();
            if (next2.getName().equals("value")) {
                InterfaceC2158 value = next2.getValue();
                if (value.getValueType() != 28) {
                    return null;
                }
                interfaceC2153 = (InterfaceC2153) value;
            }
        }
        if (interfaceC2153 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (InterfaceC2158 interfaceC2158 : interfaceC2153.getValue()) {
            if (interfaceC2158.getValueType() != 23) {
                return null;
            }
            sb.append(((InterfaceC2167) interfaceC2158).getValue());
        }
        return sb.toString();
    }
}
