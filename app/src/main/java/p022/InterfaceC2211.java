package p022;

import java.io.IOException;
import java.lang.CharSequence;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p003.C1896;
import p011.InterfaceC2075;
import p011.InterfaceC2080;
import p012.InterfaceC2082;
import p013.InterfaceC2096;

/* JADX INFO: renamed from: ʻⁱ.ʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2211<StringKey extends CharSequence, TypeKey extends CharSequence, TypeListKey, ClassKey, FieldKey, MethodKey, AnnotationSetKey, EncodedValue> extends InterfaceC2224<ClassKey> {
    int getAccessFlags(ClassKey classkey);

    int getAnnotationDirectoryOffset(ClassKey classkey);

    int getAnnotationSetRefListOffset(MethodKey methodkey);

    AnnotationSetKey getClassAnnotations(ClassKey classkey);

    Map.Entry<? extends ClassKey, Integer> getClassEntryByType(TypeKey typekey);

    int getCodeItemOffset(MethodKey methodkey);

    Iterable<? extends InterfaceC2082> getDebugItems(MethodKey methodkey);

    int getFieldAccessFlags(FieldKey fieldkey);

    AnnotationSetKey getFieldAnnotations(FieldKey fieldkey);

    Iterable<? extends InterfaceC2096> getInstructions(MethodKey methodkey);

    TypeListKey getInterfaces(ClassKey classkey);

    int getMethodAccessFlags(MethodKey methodkey);

    AnnotationSetKey getMethodAnnotations(MethodKey methodkey);

    List<? extends AnnotationSetKey> getParameterAnnotations(MethodKey methodkey);

    Iterable<? extends StringKey> getParameterNames(MethodKey methodkey);

    int getRegisterCount(MethodKey methodkey);

    Collection<? extends ClassKey> getSortedClasses();

    Collection<? extends MethodKey> getSortedDirectMethods(ClassKey classkey);

    Collection<? extends FieldKey> getSortedFields(ClassKey classkey);

    Collection<? extends FieldKey> getSortedInstanceFields(ClassKey classkey);

    Collection<? extends MethodKey> getSortedMethods(ClassKey classkey);

    Collection<? extends FieldKey> getSortedStaticFields(ClassKey classkey);

    Collection<? extends MethodKey> getSortedVirtualMethods(ClassKey classkey);

    StringKey getSourceFile(ClassKey classkey);

    Collection<? extends EncodedValue> getStaticInitializers(ClassKey classkey);

    TypeKey getSuperclass(ClassKey classkey);

    List<? extends InterfaceC2080<? extends InterfaceC2075>> getTryBlocks(MethodKey methodkey);

    TypeKey getType(ClassKey classkey);

    C1896 makeMutableMethodImplementation(MethodKey methodkey);

    void setAnnotationDirectoryOffset(ClassKey classkey, int i);

    void setAnnotationSetRefListOffset(MethodKey methodkey, int i);

    void setCodeItemOffset(MethodKey methodkey, int i);

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    void mo5880(C2212<StringKey, TypeKey> c2212, InterfaceC2082 interfaceC2082) throws IOException;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void mo5881(ClassKey classkey, int i);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    int mo5882(ClassKey classkey);

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    TypeKey mo5883(InterfaceC2075 interfaceC2075);
}
