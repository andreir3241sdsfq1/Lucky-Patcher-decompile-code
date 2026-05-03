package org.jf.dexlib2.dexbacked;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1491;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.dexbacked.util.AnnotationsDirectory;
import org.jf.dexlib2.dexbacked.util.EncodedArrayItemIterator;
import org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;
import org.jf.dexlib2.immutable.reference.ImmutableMethodReference;

/* JADX INFO: loaded from: classes.dex */
public class DexBackedClassDef extends BaseTypeReference implements ClassDef {
    private AnnotationsDirectory annotationsDirectory;
    private final int classDefOffset;
    public final DexBackedDexFile dexFile;
    private final int directMethodCount;
    private final int instanceFieldCount;
    private final int staticFieldCount;
    private final int staticFieldsOffset;
    private final int virtualMethodCount;
    private int instanceFieldsOffset = 0;
    private int directMethodsOffset = 0;
    private int virtualMethodsOffset = 0;

    /* JADX INFO: renamed from: org.jf.dexlib2.dexbacked.DexBackedClassDef$5, reason: invalid class name */
    class AnonymousClass5 implements Iterable<DexBackedMethod> {
        final AnnotationsDirectory.AnnotationIterator methodAnnotationIterator;
        final AnnotationsDirectory.AnnotationIterator parameterAnnotationIterator;
        final /* synthetic */ AnnotationsDirectory val$annotationsDirectory;
        final /* synthetic */ int val$methodsStartOffset;
        final /* synthetic */ boolean val$skipDuplicates;

        AnonymousClass5(AnnotationsDirectory annotationsDirectory, int i, boolean z) {
            this.val$annotationsDirectory = annotationsDirectory;
            this.val$methodsStartOffset = i;
            this.val$skipDuplicates = z;
            this.methodAnnotationIterator = annotationsDirectory.getMethodAnnotationIterator();
            this.parameterAnnotationIterator = annotationsDirectory.getParameterAnnotationIterator();
        }

        @Override // java.lang.Iterable
        public Iterator<DexBackedMethod> iterator() {
            return new VariableSizeLookaheadIterator<DexBackedMethod>(DexBackedClassDef.this.dexFile.getDataBuffer(), this.val$methodsStartOffset) { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.5.1
                private int count;
                private int previousIndex;
                private MethodReference previousMethod;

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator
                public DexBackedMethod readNextItem(DexReader dexReader) {
                    DexBackedMethod dexBackedMethod;
                    MethodReference methodReference;
                    ImmutableMethodReference immutableMethodReferenceOf;
                    do {
                        int i = this.count + 1;
                        this.count = i;
                        if (i > DexBackedClassDef.this.virtualMethodCount) {
                            return endOfData();
                        }
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        DexBackedClassDef dexBackedClassDef = DexBackedClassDef.this;
                        dexBackedMethod = new DexBackedMethod(dexBackedClassDef.dexFile, dexReader, dexBackedClassDef, this.previousIndex, anonymousClass5.methodAnnotationIterator, anonymousClass5.parameterAnnotationIterator);
                        methodReference = this.previousMethod;
                        immutableMethodReferenceOf = ImmutableMethodReference.of(dexBackedMethod);
                        this.previousMethod = immutableMethodReferenceOf;
                        this.previousIndex = dexBackedMethod.methodIndex;
                        if (!AnonymousClass5.this.val$skipDuplicates || methodReference == null) {
                            break;
                        }
                    } while (methodReference.equals(immutableMethodReferenceOf));
                    return dexBackedMethod;
                }
            };
        }
    }

    public DexBackedClassDef(DexBackedDexFile dexBackedDexFile, int i) {
        this.dexFile = dexBackedDexFile;
        this.classDefOffset = i;
        int smallUint = dexBackedDexFile.getBuffer().readSmallUint(i + 24);
        if (smallUint == 0) {
            this.staticFieldsOffset = -1;
            this.staticFieldCount = 0;
            this.instanceFieldCount = 0;
            this.directMethodCount = 0;
            this.virtualMethodCount = 0;
            return;
        }
        DexReader dexReader = dexBackedDexFile.getDataBuffer().readerAt(smallUint);
        this.staticFieldCount = dexReader.readSmallUleb128();
        this.instanceFieldCount = dexReader.readSmallUleb128();
        this.directMethodCount = dexReader.readSmallUleb128();
        this.virtualMethodCount = dexReader.readSmallUleb128();
        this.staticFieldsOffset = dexReader.getOffset();
    }

    private AnnotationsDirectory getAnnotationsDirectory() {
        if (this.annotationsDirectory == null) {
            this.annotationsDirectory = AnnotationsDirectory.newOrEmpty(this.dexFile, this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 20));
        }
        return this.annotationsDirectory;
    }

    private int getDirectMethodsOffset() {
        int i = this.directMethodsOffset;
        if (i > 0) {
            return i;
        }
        DexReader dexReader = this.dexFile.getDataBuffer().readerAt(getInstanceFieldsOffset());
        DexBackedField.skipFields(dexReader, this.instanceFieldCount);
        int offset = dexReader.getOffset();
        this.directMethodsOffset = offset;
        return offset;
    }

    private int getInstanceFieldsOffset() {
        int i = this.instanceFieldsOffset;
        if (i > 0) {
            return i;
        }
        DexReader dexReader = this.dexFile.getDataBuffer().readerAt(this.staticFieldsOffset);
        DexBackedField.skipFields(dexReader, this.staticFieldCount);
        int offset = dexReader.getOffset();
        this.instanceFieldsOffset = offset;
        return offset;
    }

    private int getVirtualMethodsOffset() {
        int i = this.virtualMethodsOffset;
        if (i > 0) {
            return i;
        }
        DexReader dexReader = this.dexFile.getDataBuffer().readerAt(getDirectMethodsOffset());
        DexBackedMethod.skipMethods(dexReader, this.directMethodCount);
        int offset = dexReader.getOffset();
        this.virtualMethodsOffset = offset;
        return offset;
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public int getAccessFlags() {
        return this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 4);
    }

    @Override // org.jf.dexlib2.iface.ClassDef, org.jf.dexlib2.iface.Annotatable
    public Set<? extends DexBackedAnnotation> getAnnotations() {
        return getAnnotationsDirectory().getClassAnnotations();
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedMethod> getDirectMethods() {
        return getDirectMethods(true);
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedField> getFields() {
        return C1491.m5335(getStaticFields(), getInstanceFields());
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedField> getInstanceFields() {
        return getInstanceFields(true);
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public List<String> getInterfaces() {
        final int smallUint = this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 12);
        if (smallUint <= 0) {
            return AbstractC1447.m5208();
        }
        final int smallUint2 = this.dexFile.getDataBuffer().readSmallUint(smallUint);
        return new AbstractList<String>() { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return smallUint2;
            }

            @Override // java.util.AbstractList, java.util.List
            public String get(int i) {
                return DexBackedClassDef.this.dexFile.getTypeSection().get(DexBackedClassDef.this.dexFile.getDataBuffer().readUshort(smallUint + 4 + (i * 2)));
            }
        };
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedMethod> getMethods() {
        return C1491.m5335(getDirectMethods(), getVirtualMethods());
    }

    public int getSize() {
        int size = getInterfaces().size();
        int size2 = size > 0 ? 40 + (size * 2) : 36;
        AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
        if (!AnnotationsDirectory.EMPTY.equals(annotationsDirectory)) {
            int i = size2 + 16;
            Set<? extends DexBackedAnnotation> classAnnotations = annotationsDirectory.getClassAnnotations();
            size2 = !classAnnotations.isEmpty() ? size2 + 20 + (classAnnotations.size() * 4) : i;
        }
        int smallUint = this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 28);
        if (smallUint != 0) {
            size2 += this.dexFile.getDataBuffer().readerAt(smallUint).peekSmallUleb128Size();
        }
        int smallUint2 = this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 24);
        if (smallUint2 > 0) {
            DexReader dexReader = this.dexFile.getDataBuffer().readerAt(smallUint2);
            dexReader.readSmallUleb128();
            dexReader.readSmallUleb128();
            dexReader.readSmallUleb128();
            dexReader.readSmallUleb128();
            size2 += dexReader.getOffset() - smallUint2;
        }
        Iterator<? extends DexBackedField> it = getFields().iterator();
        while (it.hasNext()) {
            size2 += it.next().getSize();
        }
        Iterator<? extends DexBackedMethod> it2 = getMethods().iterator();
        while (it2.hasNext()) {
            size2 += it2.next().getSize();
        }
        return size2;
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public String getSourceFile() {
        return this.dexFile.getStringSection().getOptional(this.dexFile.getBuffer().readOptionalUint(this.classDefOffset + 16));
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedField> getStaticFields() {
        return getStaticFields(true);
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public String getSuperclass() {
        return this.dexFile.getTypeSection().getOptional(this.dexFile.getBuffer().readOptionalUint(this.classDefOffset + 8));
    }

    @Override // org.jf.dexlib2.iface.reference.TypeReference, org.jf.dexlib2.iface.ClassDef
    public String getType() {
        return this.dexFile.getTypeSection().get(this.dexFile.getBuffer().readSmallUint(this.classDefOffset));
    }

    public Iterable<? extends DexBackedMethod> getVirtualMethods(boolean z) {
        if (this.virtualMethodCount <= 0) {
            return AbstractC1478.m5280();
        }
        return new AnonymousClass5(getAnnotationsDirectory(), this.dexFile.getDataBuffer().readerAt(getVirtualMethodsOffset()).getOffset(), z);
    }

    public Iterable<? extends DexBackedMethod> getDirectMethods(final boolean z) {
        if (this.directMethodCount > 0) {
            DexReader dexReader = this.dexFile.getDataBuffer().readerAt(getDirectMethodsOffset());
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int offset = dexReader.getOffset();
            return new Iterable<DexBackedMethod>() { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.4
                @Override // java.lang.Iterable
                public Iterator<DexBackedMethod> iterator() {
                    final AnnotationsDirectory.AnnotationIterator methodAnnotationIterator = annotationsDirectory.getMethodAnnotationIterator();
                    final AnnotationsDirectory.AnnotationIterator parameterAnnotationIterator = annotationsDirectory.getParameterAnnotationIterator();
                    return new VariableSizeLookaheadIterator<DexBackedMethod>(DexBackedClassDef.this.dexFile.getDataBuffer(), offset) { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.4.1
                        private int count;
                        private int previousIndex;
                        private MethodReference previousMethod;

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator
                        public DexBackedMethod readNextItem(DexReader dexReader2) {
                            DexBackedMethod dexBackedMethod;
                            MethodReference methodReference;
                            ImmutableMethodReference immutableMethodReferenceOf;
                            do {
                                int i = this.count + 1;
                                this.count = i;
                                if (i > DexBackedClassDef.this.directMethodCount) {
                                    DexBackedClassDef.this.virtualMethodsOffset = dexReader2.getOffset();
                                    return endOfData();
                                }
                                DexBackedClassDef dexBackedClassDef = DexBackedClassDef.this;
                                dexBackedMethod = new DexBackedMethod(dexBackedClassDef.dexFile, dexReader2, dexBackedClassDef, this.previousIndex, methodAnnotationIterator, parameterAnnotationIterator);
                                methodReference = this.previousMethod;
                                immutableMethodReferenceOf = ImmutableMethodReference.of(dexBackedMethod);
                                this.previousMethod = immutableMethodReferenceOf;
                                this.previousIndex = dexBackedMethod.methodIndex;
                                if (!z || methodReference == null) {
                                    break;
                                }
                            } while (methodReference.equals(immutableMethodReferenceOf));
                            return dexBackedMethod;
                        }
                    };
                }
            };
        }
        int i = this.directMethodsOffset;
        if (i > 0) {
            this.virtualMethodsOffset = i;
        }
        return AbstractC1478.m5280();
    }

    public Iterable<? extends DexBackedField> getInstanceFields(final boolean z) {
        if (this.instanceFieldCount > 0) {
            DexReader dexReader = this.dexFile.getDataBuffer().readerAt(getInstanceFieldsOffset());
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int offset = dexReader.getOffset();
            return new Iterable<DexBackedField>() { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.3
                @Override // java.lang.Iterable
                public Iterator<DexBackedField> iterator() {
                    final AnnotationsDirectory.AnnotationIterator fieldAnnotationIterator = annotationsDirectory.getFieldAnnotationIterator();
                    return new VariableSizeLookaheadIterator<DexBackedField>(DexBackedClassDef.this.dexFile.getDataBuffer(), offset) { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.3.1
                        private int count;
                        private FieldReference previousField;
                        private int previousIndex;

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator
                        public DexBackedField readNextItem(DexReader dexReader2) {
                            DexBackedField dexBackedField;
                            FieldReference fieldReference;
                            ImmutableFieldReference immutableFieldReferenceOf;
                            do {
                                int i = this.count + 1;
                                this.count = i;
                                if (i > DexBackedClassDef.this.instanceFieldCount) {
                                    DexBackedClassDef.this.directMethodsOffset = dexReader2.getOffset();
                                    return endOfData();
                                }
                                DexBackedClassDef dexBackedClassDef = DexBackedClassDef.this;
                                dexBackedField = new DexBackedField(dexBackedClassDef.dexFile, dexReader2, dexBackedClassDef, this.previousIndex, fieldAnnotationIterator);
                                fieldReference = this.previousField;
                                immutableFieldReferenceOf = ImmutableFieldReference.of(dexBackedField);
                                this.previousField = immutableFieldReferenceOf;
                                this.previousIndex = dexBackedField.fieldIndex;
                                if (!z || fieldReference == null) {
                                    break;
                                }
                            } while (fieldReference.equals(immutableFieldReferenceOf));
                            return dexBackedField;
                        }
                    };
                }
            };
        }
        int i = this.instanceFieldsOffset;
        if (i > 0) {
            this.directMethodsOffset = i;
        }
        return AbstractC1478.m5280();
    }

    public Iterable<? extends DexBackedField> getStaticFields(final boolean z) {
        if (this.staticFieldCount <= 0) {
            this.instanceFieldsOffset = this.staticFieldsOffset;
            return AbstractC1478.m5280();
        }
        DexReader dexReader = this.dexFile.getDataBuffer().readerAt(this.staticFieldsOffset);
        final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
        final int smallUint = this.dexFile.getBuffer().readSmallUint(this.classDefOffset + 28);
        final int offset = dexReader.getOffset();
        return new Iterable<DexBackedField>() { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.2
            @Override // java.lang.Iterable
            public Iterator<DexBackedField> iterator() {
                final AnnotationsDirectory.AnnotationIterator fieldAnnotationIterator = annotationsDirectory.getFieldAnnotationIterator();
                final EncodedArrayItemIterator encodedArrayItemIteratorNewOrEmpty = EncodedArrayItemIterator.newOrEmpty(DexBackedClassDef.this.dexFile, smallUint);
                return new VariableSizeLookaheadIterator<DexBackedField>(DexBackedClassDef.this.dexFile.getDataBuffer(), offset) { // from class: org.jf.dexlib2.dexbacked.DexBackedClassDef.2.1
                    private int count;
                    private FieldReference previousField;
                    private int previousIndex;

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator
                    public DexBackedField readNextItem(DexReader dexReader2) {
                        DexBackedField dexBackedField;
                        FieldReference fieldReference;
                        ImmutableFieldReference immutableFieldReferenceOf;
                        do {
                            int i = this.count + 1;
                            this.count = i;
                            if (i > DexBackedClassDef.this.staticFieldCount) {
                                DexBackedClassDef.this.instanceFieldsOffset = dexReader2.getOffset();
                                return endOfData();
                            }
                            DexBackedClassDef dexBackedClassDef = DexBackedClassDef.this;
                            dexBackedField = new DexBackedField(dexBackedClassDef.dexFile, dexReader2, dexBackedClassDef, this.previousIndex, encodedArrayItemIteratorNewOrEmpty, fieldAnnotationIterator);
                            fieldReference = this.previousField;
                            immutableFieldReferenceOf = ImmutableFieldReference.of(dexBackedField);
                            this.previousField = immutableFieldReferenceOf;
                            this.previousIndex = dexBackedField.fieldIndex;
                            if (!z || fieldReference == null) {
                                break;
                            }
                        } while (fieldReference.equals(immutableFieldReferenceOf));
                        return dexBackedField;
                    }
                };
            }
        };
    }

    @Override // org.jf.dexlib2.iface.ClassDef
    public Iterable<? extends DexBackedMethod> getVirtualMethods() {
        return getVirtualMethods(true);
    }
}
