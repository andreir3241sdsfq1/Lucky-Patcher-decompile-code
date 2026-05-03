package p022;

import java.util.Collection;

/* JADX INFO: renamed from: ʻⁱ.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2209<StringKey, TypeKey, AnnotationKey, AnnotationElement, EncodedValue> extends InterfaceC2230<AnnotationKey> {
    StringKey getElementName(AnnotationElement annotationelement);

    EncodedValue getElementValue(AnnotationElement annotationelement);

    Collection<? extends AnnotationElement> getElements(AnnotationKey annotationkey);

    TypeKey getType(AnnotationKey annotationkey);

    int getVisibility(AnnotationKey annotationkey);
}
