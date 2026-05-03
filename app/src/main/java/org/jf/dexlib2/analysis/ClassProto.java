package org.jf.dexlib2.analysis;

import com.google.common.collect.AbstractC1426;
import com.google.common.collect.AbstractC1478;
import com.google.common.collect.C1398;
import com.google.common.collect.C1465;
import com.google.common.collect.C1491;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.analysis.util.TypeProtoUtils;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Annotation;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.MethodParameter;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.util.AlignmentUtils;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.util.ExceptionWithContext;
import org.jf.util.SparseArray;
import p077.C2927;
import p077.C2940;
import p077.C2958;
import p077.InterfaceC2957;
import p083.C3000;

/* JADX INFO: loaded from: classes.dex */
public class ClassProto implements TypeProto {
    private static final byte OTHER = 2;
    private static final byte REFERENCE = 0;
    private static final byte WIDE = 1;
    protected final ClassPath classPath;
    protected final String type;
    protected boolean vtableFullyResolved = true;
    protected boolean interfacesFullyResolved = true;
    protected Set<String> unresolvedInterfaces = null;
    private final InterfaceC2957<ClassDef> classDefSupplier = C2958.m7927(new InterfaceC2957<ClassDef>() { // from class: org.jf.dexlib2.analysis.ClassProto.1
        @Override // p077.InterfaceC2957
        public ClassDef get() {
            ClassProto classProto = ClassProto.this;
            return classProto.classPath.getClassDef(classProto.type);
        }
    });
    private final InterfaceC2957<LinkedHashMap<String, ClassDef>> preDefaultMethodInterfaceSupplier = C2958.m7927(new InterfaceC2957<LinkedHashMap<String, ClassDef>>() { // from class: org.jf.dexlib2.analysis.ClassProto.2
        @Override // p077.InterfaceC2957
        public LinkedHashMap<String, ClassDef> get() {
            HashSet hashSet = new HashSet(0);
            LinkedHashMap<String, ClassDef> linkedHashMapM5085 = C1398.m5085();
            try {
                for (String str : ClassProto.this.getClassDef().getInterfaces()) {
                    if (!linkedHashMapM5085.containsKey(str)) {
                        try {
                            linkedHashMapM5085.put(str, ClassProto.this.classPath.getClassDef(str));
                        } catch (UnresolvedClassException unused) {
                            linkedHashMapM5085.put(str, null);
                            hashSet.add(str);
                            ClassProto.this.interfacesFullyResolved = false;
                        }
                        ClassProto classProto = (ClassProto) ClassProto.this.classPath.getClass(str);
                        for (String str2 : classProto.getInterfaces().keySet()) {
                            if (!linkedHashMapM5085.containsKey(str2)) {
                                linkedHashMapM5085.put(str2, classProto.getInterfaces().get(str2));
                            }
                        }
                        if (!classProto.interfacesFullyResolved) {
                            hashSet.addAll(classProto.getUnresolvedInterfaces());
                            ClassProto.this.interfacesFullyResolved = false;
                        }
                    }
                }
            } catch (UnresolvedClassException unused2) {
                linkedHashMapM5085.put(ClassProto.this.type, null);
                hashSet.add(ClassProto.this.type);
                ClassProto.this.interfacesFullyResolved = false;
            }
            if (ClassProto.this.isInterface() && !linkedHashMapM5085.containsKey(ClassProto.this.getType())) {
                linkedHashMapM5085.put(ClassProto.this.getType(), null);
            }
            String superclass = ClassProto.this.getSuperclass();
            if (superclass != null) {
                try {
                    ClassProto classProto2 = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                    for (String str3 : classProto2.getInterfaces().keySet()) {
                        if (!linkedHashMapM5085.containsKey(str3)) {
                            linkedHashMapM5085.put(str3, null);
                        }
                    }
                    if (!classProto2.interfacesFullyResolved) {
                        hashSet.addAll(classProto2.getUnresolvedInterfaces());
                        ClassProto.this.interfacesFullyResolved = false;
                    }
                } catch (UnresolvedClassException unused3) {
                    hashSet.add(superclass);
                    ClassProto.this.interfacesFullyResolved = false;
                }
            }
            if (hashSet.size() > 0) {
                ClassProto.this.unresolvedInterfaces = hashSet;
            }
            return linkedHashMapM5085;
        }
    });
    private final InterfaceC2957<LinkedHashMap<String, ClassDef>> postDefaultMethodInterfaceSupplier = C2958.m7927(new InterfaceC2957<LinkedHashMap<String, ClassDef>>() { // from class: org.jf.dexlib2.analysis.ClassProto.3
        @Override // p077.InterfaceC2957
        public LinkedHashMap<String, ClassDef> get() {
            HashSet hashSet = new HashSet(0);
            LinkedHashMap<String, ClassDef> linkedHashMapM5085 = C1398.m5085();
            String superclass = ClassProto.this.getSuperclass();
            if (superclass != null) {
                ClassProto classProto = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                Iterator<String> it = classProto.getInterfaces().keySet().iterator();
                while (it.hasNext()) {
                    linkedHashMapM5085.put(it.next(), null);
                }
                if (!classProto.interfacesFullyResolved) {
                    hashSet.addAll(classProto.getUnresolvedInterfaces());
                    ClassProto.this.interfacesFullyResolved = false;
                }
            }
            try {
                for (String str : ClassProto.this.getClassDef().getInterfaces()) {
                    if (!linkedHashMapM5085.containsKey(str)) {
                        ClassProto classProto2 = (ClassProto) ClassProto.this.classPath.getClass(str);
                        try {
                            for (Map.Entry<String, ClassDef> entry : classProto2.getInterfaces().entrySet()) {
                                if (!linkedHashMapM5085.containsKey(entry.getKey())) {
                                    linkedHashMapM5085.put(entry.getKey(), entry.getValue());
                                }
                            }
                        } catch (UnresolvedClassException unused) {
                            linkedHashMapM5085.put(str, null);
                            hashSet.add(str);
                            ClassProto.this.interfacesFullyResolved = false;
                        }
                        if (!classProto2.interfacesFullyResolved) {
                            hashSet.addAll(classProto2.getUnresolvedInterfaces());
                            ClassProto.this.interfacesFullyResolved = false;
                        }
                        try {
                            linkedHashMapM5085.put(str, ClassProto.this.classPath.getClassDef(str));
                        } catch (UnresolvedClassException unused2) {
                            linkedHashMapM5085.put(str, null);
                            hashSet.add(str);
                            ClassProto.this.interfacesFullyResolved = false;
                        }
                    }
                }
            } catch (UnresolvedClassException unused3) {
                linkedHashMapM5085.put(ClassProto.this.type, null);
                hashSet.add(ClassProto.this.type);
                ClassProto.this.interfacesFullyResolved = false;
            }
            if (hashSet.size() > 0) {
                ClassProto.this.unresolvedInterfaces = hashSet;
            }
            return linkedHashMapM5085;
        }
    });
    private final InterfaceC2957<SparseArray<FieldReference>> dalvikInstanceFieldsSupplier = C2958.m7927(new InterfaceC2957<SparseArray<FieldReference>>() { // from class: org.jf.dexlib2.analysis.ClassProto.4
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private ArrayList<Field> getSortedInstanceFields(ClassDef classDef) {
            ArrayList<Field> arrayListM5259 = C1465.m5259(classDef.getInstanceFields());
            Collections.sort(arrayListM5259);
            return arrayListM5259;
        }

        private void swap(byte[] bArr, List<Field> list, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
            list.set(i2, list.set(i, list.get(i2)));
        }

        @Override // p077.InterfaceC2957
        public SparseArray<FieldReference> get() {
            ClassProto classProto;
            int nextFieldOffset;
            ArrayList<Field> sortedInstanceFields = getSortedInstanceFields(ClassProto.this.getClassDef());
            int size = sortedInstanceFields.size();
            byte[] bArr = new byte[sortedInstanceFields.size()];
            for (int i = 0; i < size; i++) {
                bArr[i] = ClassProto.getFieldType(sortedInstanceFields.get(i));
            }
            int size2 = sortedInstanceFields.size() - 1;
            int i2 = 0;
            while (i2 < size) {
                if (bArr[i2] != 0) {
                    while (true) {
                        if (size2 <= i2) {
                            break;
                        }
                        if (bArr[size2] == 0) {
                            swap(bArr, sortedInstanceFields, i2, size2);
                            size2--;
                            break;
                        }
                        size2--;
                    }
                }
                if (bArr[i2] != 0) {
                    break;
                }
                i2++;
            }
            String superclass = ClassProto.this.getSuperclass();
            int i3 = 8;
            if (superclass != null) {
                classProto = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                nextFieldOffset = classProto.getNextFieldOffset();
            } else {
                classProto = null;
                nextFieldOffset = 8;
            }
            int i4 = nextFieldOffset % 8 == 0 ? 0 : 1;
            if (i2 < size && i2 % 2 != i4) {
                if (bArr[i2] == 1) {
                    int i5 = size - 1;
                    while (true) {
                        if (i5 <= i2) {
                            break;
                        }
                        if (bArr[i5] == 2) {
                            swap(bArr, sortedInstanceFields, i2, i5);
                            i2++;
                            break;
                        }
                        i5--;
                    }
                } else {
                    i2++;
                }
            }
            int i6 = size - 1;
            while (i2 < size) {
                if (bArr[i2] != 1) {
                    while (true) {
                        if (i6 <= i2) {
                            break;
                        }
                        if (bArr[i6] == 1) {
                            swap(bArr, sortedInstanceFields, i2, i6);
                            i6--;
                            break;
                        }
                        i6--;
                    }
                }
                if (bArr[i2] != 1) {
                    break;
                }
                i2++;
            }
            SparseArray<FieldReference> instanceFields = classProto != null ? classProto.getInstanceFields() : new SparseArray<>();
            int size3 = instanceFields.size();
            SparseArray<FieldReference> sparseArray = new SparseArray<>(size3 + size);
            if (classProto != null && size3 > 0) {
                for (int i7 = 0; i7 < size3; i7++) {
                    sparseArray.append(instanceFields.keyAt(i7), instanceFields.valueAt(i7));
                }
                int i8 = size3 - 1;
                int iKeyAt = sparseArray.keyAt(i8);
                char cCharAt = instanceFields.valueAt(i8).getType().charAt(0);
                i3 = (cCharAt == 'J' || cCharAt == 'D') ? iKeyAt + 8 : iKeyAt + 4;
            }
            boolean z = false;
            for (int i9 = 0; i9 < size; i9++) {
                Field field = sortedInstanceFields.get(i9);
                if (bArr[i9] == 1 && !z) {
                    if (i3 % 8 != 0) {
                        i3 += 4;
                    }
                    z = true;
                }
                sparseArray.append(i3, field);
                i3 = bArr[i9] == 1 ? i3 + 8 : i3 + 4;
            }
            return sparseArray;
        }
    });
    private final InterfaceC2957<SparseArray<FieldReference>> artInstanceFieldsSupplier = C2958.m7927(new InterfaceC2957<SparseArray<FieldReference>>() { // from class: org.jf.dexlib2.analysis.ClassProto.5
        private void addFieldGap(int i, int i2, PriorityQueue<FieldGap> priorityQueue) {
            while (i < i2) {
                int i3 = i2 - i;
                if (i3 >= 4 && i % 4 == 0) {
                    priorityQueue.add(FieldGap.newFieldGap(i, 4, ClassProto.this.classPath.oatVersion));
                    i += 4;
                } else if (i3 < 2 || i % 2 != 0) {
                    priorityQueue.add(FieldGap.newFieldGap(i, 1, ClassProto.this.classPath.oatVersion));
                    i++;
                } else {
                    priorityQueue.add(FieldGap.newFieldGap(i, 2, ClassProto.this.classPath.oatVersion));
                    i += 2;
                }
            }
        }

        private int getFieldSize(FieldReference fieldReference) {
            return ClassProto.getTypeSize(fieldReference.getType().charAt(0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getFieldSortOrder(FieldReference fieldReference) {
            char cCharAt = fieldReference.getType().charAt(0);
            if (cCharAt == 'F') {
                return 4;
            }
            if (cCharAt != 'L') {
                if (cCharAt == 'S') {
                    return 6;
                }
                if (cCharAt == 'I') {
                    return 3;
                }
                if (cCharAt == 'J') {
                    return 1;
                }
                if (cCharAt == 'Z') {
                    return 7;
                }
                if (cCharAt != '[') {
                    switch (cCharAt) {
                        case 'B':
                            return 8;
                        case 'C':
                            return 5;
                        case 'D':
                            return 2;
                        default:
                            throw new ExceptionWithContext("Invalid field type: %s", fieldReference.getType());
                    }
                }
            }
            return 0;
        }

        private ArrayList<Field> getSortedInstanceFields(ClassDef classDef) {
            ArrayList<Field> arrayListM5259 = C1465.m5259(classDef.getInstanceFields());
            Collections.sort(arrayListM5259, new Comparator<Field>() { // from class: org.jf.dexlib2.analysis.ClassProto.5.1
                @Override // java.util.Comparator
                public int compare(Field field, Field field2) {
                    int iM8001 = C3000.m8001(getFieldSortOrder(field), getFieldSortOrder(field2));
                    if (iM8001 != 0) {
                        return iM8001;
                    }
                    int iCompareTo = field.getName().compareTo(field2.getName());
                    return iCompareTo != 0 ? iCompareTo : field.getType().compareTo(field2.getType());
                }
            });
            return arrayListM5259;
        }

        @Override // p077.InterfaceC2957
        public SparseArray<FieldReference> get() {
            PriorityQueue<FieldGap> priorityQueue = new PriorityQueue<>();
            SparseArray<FieldReference> sparseArray = new SparseArray<>();
            ArrayList<Field> sortedInstanceFields = getSortedInstanceFields(ClassProto.this.getClassDef());
            String superclass = ClassProto.this.getSuperclass();
            int fieldSize = 0;
            if (superclass != null) {
                SparseArray<FieldReference> instanceFields = ((ClassProto) ClassProto.this.classPath.getClass(superclass)).getInstanceFields();
                FieldReference fieldReferenceValueAt = null;
                int iKeyAt = 0;
                for (int i = 0; i < instanceFields.size(); i++) {
                    iKeyAt = instanceFields.keyAt(i);
                    fieldReferenceValueAt = instanceFields.valueAt(i);
                    sparseArray.put(iKeyAt, fieldReferenceValueAt);
                }
                if (fieldReferenceValueAt != null) {
                    fieldSize = iKeyAt + getFieldSize(fieldReferenceValueAt);
                }
            }
            for (Field field : sortedInstanceFields) {
                int fieldSize2 = getFieldSize(field);
                if (!AlignmentUtils.isAligned(fieldSize, fieldSize2)) {
                    int iAlignOffset = AlignmentUtils.alignOffset(fieldSize, fieldSize2);
                    addFieldGap(fieldSize, iAlignOffset, priorityQueue);
                    fieldSize = iAlignOffset;
                }
                FieldGap fieldGapPeek = priorityQueue.peek();
                if (fieldGapPeek == null || fieldGapPeek.size < fieldSize2) {
                    sparseArray.append(fieldSize, field);
                    fieldSize += fieldSize2;
                } else {
                    priorityQueue.poll();
                    sparseArray.put(fieldGapPeek.offset, field);
                    int i2 = fieldGapPeek.size;
                    if (i2 > fieldSize2) {
                        int i3 = fieldGapPeek.offset;
                        addFieldGap(fieldSize2 + i3, i3 + i2, priorityQueue);
                    }
                }
            }
            return sparseArray;
        }
    });
    private final InterfaceC2957<List<Method>> preDefaultMethodVtableSupplier = C2958.m7927(new InterfaceC2957<List<Method>>() { // from class: org.jf.dexlib2.analysis.ClassProto.6
        @Override // p077.InterfaceC2957
        public List<Method> get() {
            ArrayList arrayListM5258 = C1465.m5258();
            try {
                String superclass = ClassProto.this.getSuperclass();
                if (superclass != null) {
                    ClassProto classProto = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                    arrayListM5258.addAll(classProto.getVtable());
                    if (!classProto.vtableFullyResolved) {
                        ClassProto.this.vtableFullyResolved = false;
                        return arrayListM5258;
                    }
                }
                if (!ClassProto.this.isInterface()) {
                    ClassProto classProto2 = ClassProto.this;
                    classProto2.addToVtable(classProto2.getClassDef().getVirtualMethods(), arrayListM5258, true, true);
                    for (ClassDef classDef : ClassProto.this.getDirectInterfaces()) {
                        ArrayList arrayListM52582 = C1465.m5258();
                        Iterator<? extends Method> it = classDef.getVirtualMethods().iterator();
                        while (it.hasNext()) {
                            arrayListM52582.add(new ReparentedMethod(it.next(), ClassProto.this.type));
                        }
                        ClassProto.this.addToVtable(arrayListM52582, arrayListM5258, false, true);
                    }
                }
                return arrayListM5258;
            } catch (UnresolvedClassException unused) {
                arrayListM5258.addAll(((ClassProto) ClassProto.this.classPath.getClass("Ljava/lang/Object;")).getVtable());
                ClassProto.this.vtableFullyResolved = false;
                return arrayListM5258;
            }
        }
    });
    private final InterfaceC2957<List<Method>> buggyPostDefaultMethodVtableSupplier = C2958.m7927(new InterfaceC2957<List<Method>>() { // from class: org.jf.dexlib2.analysis.ClassProto.7
        @Override // p077.InterfaceC2957
        public List<Method> get() {
            ArrayList arrayList;
            ArrayList arrayListM5258 = C1465.m5258();
            try {
                String superclass = ClassProto.this.getSuperclass();
                if (superclass != null) {
                    ClassProto classProto = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                    arrayListM5258.addAll(classProto.getVtable());
                    if (!classProto.vtableFullyResolved) {
                        ClassProto.this.vtableFullyResolved = false;
                        return arrayListM5258;
                    }
                }
                if (!ClassProto.this.isInterface()) {
                    ClassProto classProto2 = ClassProto.this;
                    classProto2.addToVtable(classProto2.getClassDef().getVirtualMethods(), arrayListM5258, true, true);
                    ArrayList arrayListM5259 = C1465.m5259(ClassProto.this.getInterfaces().keySet());
                    ArrayList arrayListM52582 = C1465.m5258();
                    ArrayList arrayListM52583 = C1465.m5258();
                    ArrayList arrayListM52584 = C1465.m5258();
                    final HashMap mapM5084 = C1398.m5084();
                    for (int size = arrayListM5259.size() - 1; size >= 0; size--) {
                        for (Method method : ClassProto.this.classPath.getClassDef((String) arrayListM5259.get(size)).getVirtualMethods()) {
                            int iFindMethodIndexInVtableReverse = ClassProto.this.findMethodIndexInVtableReverse(arrayListM5258, method);
                            Method method2 = iFindMethodIndexInVtableReverse >= 0 ? (Method) arrayListM5258.get(iFindMethodIndexInVtableReverse) : null;
                            int i = 0;
                            while (i < arrayListM5258.size()) {
                                Method method3 = (Method) arrayListM5258.get(i);
                                if (MethodUtil.methodSignaturesMatch(method3, method)) {
                                    if (ClassProto.this.classPath.shouldCheckPackagePrivateAccess()) {
                                        arrayList = arrayListM5259;
                                        if (AnalyzedMethodUtil.canAccess(ClassProto.this, method3, true, false, false)) {
                                        }
                                    } else {
                                        arrayList = arrayListM5259;
                                    }
                                    if (ClassProto.this.interfaceMethodOverrides(method, method3)) {
                                        arrayListM5258.set(i, method);
                                    }
                                } else {
                                    arrayList = arrayListM5259;
                                }
                                i++;
                                arrayListM5259 = arrayList;
                            }
                            ArrayList arrayList2 = arrayListM5259;
                            if (iFindMethodIndexInVtableReverse < 0 || ClassProto.this.isOverridableByDefaultMethod((Method) arrayListM5258.get(iFindMethodIndexInVtableReverse))) {
                                int iFindMethodIndexInVtable = ClassProto.this.findMethodIndexInVtable(arrayListM52582, method);
                                if (iFindMethodIndexInVtable >= 0) {
                                    if (!AccessFlags.ABSTRACT.isSet(method.getAccessFlags()) && !((ClassProto) ClassProto.this.classPath.getClass(((Method) arrayListM52582.get(iFindMethodIndexInVtable)).getDefiningClass())).implementsInterface(method.getDefiningClass())) {
                                        arrayListM52583.add((Method) arrayListM52582.remove(iFindMethodIndexInVtable));
                                    }
                                } else if (ClassProto.this.findMethodIndexInVtable(arrayListM52583, method) < 0) {
                                    int iFindMethodIndexInVtable2 = ClassProto.this.findMethodIndexInVtable(arrayListM52584, method);
                                    if (iFindMethodIndexInVtable2 >= 0) {
                                        if (!AccessFlags.ABSTRACT.isSet(method.getAccessFlags()) && !((ClassProto) ClassProto.this.classPath.getClass(((Method) arrayListM52584.get(iFindMethodIndexInVtable2)).getDefiningClass())).implementsInterface(method.getDefiningClass())) {
                                            Integer num = (Integer) mapM5084.get((Method) arrayListM52584.remove(iFindMethodIndexInVtable2));
                                            num.intValue();
                                            mapM5084.put(method, num);
                                            arrayListM52582.add(method);
                                        }
                                    } else if (AccessFlags.ABSTRACT.isSet(method.getAccessFlags())) {
                                        if (method2 == null) {
                                            arrayListM52584.add(method);
                                            mapM5084.put(method, Integer.valueOf(mapM5084.size()));
                                        }
                                    } else if (method2 == null || ClassProto.this.interfaceMethodOverrides(method, method2)) {
                                        arrayListM52582.add(method);
                                        mapM5084.put(method, Integer.valueOf(mapM5084.size()));
                                    }
                                }
                            }
                            arrayListM5259 = arrayList2;
                        }
                    }
                    Comparator<MethodReference> comparator = new Comparator<MethodReference>() { // from class: org.jf.dexlib2.analysis.ClassProto.7.1
                        @Override // java.util.Comparator
                        public int compare(MethodReference methodReference, MethodReference methodReference2) {
                            return C3000.m8001(((Integer) mapM5084.get(methodReference)).intValue(), ((Integer) mapM5084.get(methodReference2)).intValue());
                        }
                    };
                    Collections.sort(arrayListM52584, comparator);
                    Collections.sort(arrayListM52582, comparator);
                    Collections.sort(arrayListM52583, comparator);
                    arrayListM5258.addAll(arrayListM52584);
                    arrayListM5258.addAll(arrayListM52582);
                    arrayListM5258.addAll(arrayListM52583);
                }
                return arrayListM5258;
            } catch (UnresolvedClassException unused) {
                arrayListM5258.addAll(((ClassProto) ClassProto.this.classPath.getClass("Ljava/lang/Object;")).getVtable());
                ClassProto.this.vtableFullyResolved = false;
                return arrayListM5258;
            }
        }
    });
    private final InterfaceC2957<List<Method>> postDefaultMethodVtableSupplier = C2958.m7927(new InterfaceC2957<List<Method>>() { // from class: org.jf.dexlib2.analysis.ClassProto.8
        @Override // p077.InterfaceC2957
        public List<Method> get() {
            ArrayList arrayListM5258 = C1465.m5258();
            try {
                String superclass = ClassProto.this.getSuperclass();
                if (superclass != null) {
                    ClassProto classProto = (ClassProto) ClassProto.this.classPath.getClass(superclass);
                    arrayListM5258.addAll(classProto.getVtable());
                    if (!classProto.vtableFullyResolved) {
                        ClassProto.this.vtableFullyResolved = false;
                        return arrayListM5258;
                    }
                }
                if (!ClassProto.this.isInterface()) {
                    ClassProto classProto2 = ClassProto.this;
                    classProto2.addToVtable(classProto2.getClassDef().getVirtualMethods(), arrayListM5258, true, true);
                    List listM5262 = C1465.m5262(C1465.m5259(ClassProto.this.getDirectInterfaces()));
                    ArrayList arrayListM52582 = C1465.m5258();
                    ArrayList arrayListM52583 = C1465.m5258();
                    ArrayList arrayListM52584 = C1465.m5258();
                    final HashMap mapM5084 = C1398.m5084();
                    Iterator it = listM5262.iterator();
                    while (it.hasNext()) {
                        for (Method method : ((ClassDef) it.next()).getVirtualMethods()) {
                            int iFindMethodIndexInVtable = ClassProto.this.findMethodIndexInVtable(arrayListM5258, method);
                            if (iFindMethodIndexInVtable < 0) {
                                int iFindMethodIndexInVtable2 = ClassProto.this.findMethodIndexInVtable(arrayListM52582, method);
                                if (iFindMethodIndexInVtable2 >= 0) {
                                    if (!AccessFlags.ABSTRACT.isSet(method.getAccessFlags()) && !((ClassProto) ClassProto.this.classPath.getClass(((Method) arrayListM52582.get(iFindMethodIndexInVtable2)).getDefiningClass())).implementsInterface(method.getDefiningClass())) {
                                        arrayListM52583.add((Method) arrayListM52582.remove(iFindMethodIndexInVtable2));
                                    }
                                } else if (ClassProto.this.findMethodIndexInVtable(arrayListM52583, method) < 0) {
                                    int iFindMethodIndexInVtable3 = ClassProto.this.findMethodIndexInVtable(arrayListM52584, method);
                                    if (iFindMethodIndexInVtable3 >= 0) {
                                        if (!AccessFlags.ABSTRACT.isSet(method.getAccessFlags()) && !((ClassProto) ClassProto.this.classPath.getClass(((Method) arrayListM52584.get(iFindMethodIndexInVtable3)).getDefiningClass())).implementsInterface(method.getDefiningClass())) {
                                            Integer num = (Integer) mapM5084.get((Method) arrayListM52584.remove(iFindMethodIndexInVtable3));
                                            num.intValue();
                                            mapM5084.put(method, num);
                                            arrayListM52582.add(method);
                                        }
                                    } else if (AccessFlags.ABSTRACT.isSet(method.getAccessFlags())) {
                                        arrayListM52584.add(method);
                                        mapM5084.put(method, Integer.valueOf(mapM5084.size()));
                                    } else {
                                        arrayListM52582.add(method);
                                        mapM5084.put(method, Integer.valueOf(mapM5084.size()));
                                    }
                                }
                            } else if (ClassProto.this.interfaceMethodOverrides(method, (Method) arrayListM5258.get(iFindMethodIndexInVtable))) {
                                arrayListM5258.set(iFindMethodIndexInVtable, method);
                            }
                        }
                    }
                    Comparator<MethodReference> comparator = new Comparator<MethodReference>() { // from class: org.jf.dexlib2.analysis.ClassProto.8.1
                        @Override // java.util.Comparator
                        public int compare(MethodReference methodReference, MethodReference methodReference2) {
                            return C3000.m8001(((Integer) mapM5084.get(methodReference)).intValue(), ((Integer) mapM5084.get(methodReference2)).intValue());
                        }
                    };
                    Collections.sort(arrayListM52582, comparator);
                    Collections.sort(arrayListM52583, comparator);
                    Collections.sort(arrayListM52584, comparator);
                    ClassProto.this.addToVtable(arrayListM52582, arrayListM5258, false, false);
                    ClassProto.this.addToVtable(arrayListM52583, arrayListM5258, false, false);
                    ClassProto.this.addToVtable(arrayListM52584, arrayListM5258, false, false);
                }
                return arrayListM5258;
            } catch (UnresolvedClassException unused) {
                arrayListM5258.addAll(((ClassProto) ClassProto.this.classPath.getClass("Ljava/lang/Object;")).getVtable());
                ClassProto.this.vtableFullyResolved = false;
                return arrayListM5258;
            }
        }
    });

    private static abstract class FieldGap implements Comparable<FieldGap> {
        public final int offset;
        public final int size;

        public static FieldGap newFieldGap(int i, int i2, int i3) {
            return i3 >= 67 ? new FieldGap(i, i2) { // from class: org.jf.dexlib2.analysis.ClassProto.FieldGap.1
                @Override // java.lang.Comparable
                public int compareTo(FieldGap fieldGap) {
                    int iM8001 = C3000.m8001(fieldGap.size, this.size);
                    return iM8001 != 0 ? iM8001 : C3000.m8001(this.offset, fieldGap.offset);
                }
            } : new FieldGap(i, i2) { // from class: org.jf.dexlib2.analysis.ClassProto.FieldGap.2
                @Override // java.lang.Comparable
                public int compareTo(FieldGap fieldGap) {
                    int iM8001 = C3000.m8001(this.size, fieldGap.size);
                    return iM8001 != 0 ? iM8001 : C3000.m8001(fieldGap.offset, this.offset);
                }
            };
        }

        private FieldGap(int i, int i2) {
            this.offset = i;
            this.size = i2;
        }
    }

    static class ReparentedMethod extends BaseMethodReference implements Method {
        private final String definingClass;
        private final Method method;

        public ReparentedMethod(Method method, String str) {
            this.method = method;
            this.definingClass = str;
        }

        @Override // org.jf.dexlib2.iface.Method, org.jf.dexlib2.iface.Member
        public int getAccessFlags() {
            return this.method.getAccessFlags();
        }

        @Override // org.jf.dexlib2.iface.Method, org.jf.dexlib2.iface.Annotatable
        public Set<? extends Annotation> getAnnotations() {
            return this.method.getAnnotations();
        }

        @Override // org.jf.dexlib2.iface.reference.MethodReference, org.jf.dexlib2.iface.Method, org.jf.dexlib2.iface.Member
        public String getDefiningClass() {
            return this.definingClass;
        }

        @Override // org.jf.dexlib2.iface.Method
        public MethodImplementation getImplementation() {
            return this.method.getImplementation();
        }

        @Override // org.jf.dexlib2.iface.reference.MethodReference, org.jf.dexlib2.iface.Method, org.jf.dexlib2.iface.Member
        public String getName() {
            return this.method.getName();
        }

        @Override // org.jf.dexlib2.iface.reference.MethodReference
        public List<? extends CharSequence> getParameterTypes() {
            return this.method.getParameterTypes();
        }

        @Override // org.jf.dexlib2.iface.Method
        public List<? extends MethodParameter> getParameters() {
            return this.method.getParameters();
        }

        @Override // org.jf.dexlib2.iface.reference.MethodReference, org.jf.dexlib2.iface.Method
        public String getReturnType() {
            return this.method.getReturnType();
        }
    }

    public ClassProto(ClassPath classPath, String str) {
        if (str.charAt(0) != 'L') {
            throw new ExceptionWithContext("Cannot construct ClassProto for non reference type: %s", str);
        }
        this.classPath = classPath;
        this.type = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addToVtable(Iterable<? extends Method> iterable, List<Method> list, boolean z, boolean z2) {
        Iterable<Method> iterable2 = iterable;
        if (z2) {
            ArrayList arrayListM5259 = C1465.m5259(iterable);
            Collections.sort(arrayListM5259);
            iterable2 = arrayListM5259;
        }
        for (Method method : iterable2) {
            int iFindMethodIndexInVtable = findMethodIndexInVtable(list, method);
            if (iFindMethodIndexInVtable < 0) {
                list.add(method);
            } else if (z) {
                list.set(iFindMethodIndexInVtable, method);
            }
        }
    }

    private boolean checkInterface(ClassProto classProto) {
        boolean zIsInterface;
        boolean z;
        try {
            zIsInterface = isInterface();
            z = true;
        } catch (UnresolvedClassException unused) {
            zIsInterface = true;
            z = false;
        }
        if (zIsInterface) {
            try {
                if (classProto.implementsInterface(getType())) {
                    return true;
                }
            } catch (UnresolvedClassException e) {
                if (z) {
                    throw e;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findMethodIndexInVtableReverse(List<Method> list, MethodReference methodReference) {
        for (int size = list.size() - 1; size >= 0; size--) {
            Method method = list.get(size);
            if (MethodUtil.methodSignaturesMatch(method, methodReference) && (!this.classPath.shouldCheckPackagePrivateAccess() || AnalyzedMethodUtil.canAccess(this, method, true, false, false))) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getFieldType(FieldReference fieldReference) {
        char cCharAt = fieldReference.getType().charAt(0);
        if (cCharAt == 'D' || cCharAt == 'J') {
            return (byte) 1;
        }
        return (cCharAt == 'L' || cCharAt == '[') ? (byte) 0 : (byte) 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNextFieldOffset() {
        SparseArray<FieldReference> instanceFields = getInstanceFields();
        if (instanceFields.size() == 0) {
            return this.classPath.isArt() ? 0 : 8;
        }
        int size = instanceFields.size() - 1;
        int iKeyAt = instanceFields.keyAt(size);
        FieldReference fieldReferenceValueAt = instanceFields.valueAt(size);
        if (this.classPath.isArt()) {
            return iKeyAt + getTypeSize(fieldReferenceValueAt.getType().charAt(0));
        }
        char cCharAt = fieldReferenceValueAt.getType().charAt(0);
        return (cCharAt == 'D' || cCharAt == 'J') ? iKeyAt + 8 : iKeyAt + 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTypeSize(char c) {
        if (c == 'F' || c == 'L') {
            return 4;
        }
        if (c == 'S') {
            return 2;
        }
        if (c == 'I') {
            return 4;
        }
        if (c == 'J') {
            return 8;
        }
        if (c != 'Z') {
            if (c == '[') {
                return 4;
            }
            switch (c) {
                case 'B':
                    break;
                case 'C':
                    return 2;
                case 'D':
                    return 8;
                default:
                    throw new ExceptionWithContext("Invalid type: %s", Character.valueOf(c));
            }
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean interfaceMethodOverrides(Method method, Method method2) {
        if (((ClassProto) this.classPath.getClass(method2.getDefiningClass())).isInterface()) {
            return ((ClassProto) this.classPath.getClass(method.getDefiningClass())).implementsInterface(method2.getDefiningClass());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOverridableByDefaultMethod(Method method) {
        return ((ClassProto) this.classPath.getClass(method.getDefiningClass())).isInterface();
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public int findMethodIndexInVtable(MethodReference methodReference) {
        return findMethodIndexInVtable(getVtable(), methodReference);
    }

    public ClassDef getClassDef() {
        return this.classDefSupplier.get();
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public ClassPath getClassPath() {
        return this.classPath;
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public TypeProto getCommonSuperclass(TypeProto typeProto) {
        boolean z;
        if (!(typeProto instanceof ClassProto)) {
            return typeProto.getCommonSuperclass(this);
        }
        if (this == typeProto || getType().equals(typeProto.getType()) || getType().equals("Ljava/lang/Object;")) {
            return this;
        }
        if (typeProto.getType().equals("Ljava/lang/Object;")) {
            return typeProto;
        }
        try {
        } catch (UnresolvedClassException unused) {
            z = true;
        }
        if (checkInterface((ClassProto) typeProto)) {
            return this;
        }
        z = false;
        try {
            if (((ClassProto) typeProto).checkInterface(this)) {
                return typeProto;
            }
        } catch (UnresolvedClassException unused2) {
            z = true;
        }
        if (z) {
            return this.classPath.getUnknownClass();
        }
        ArrayList arrayListM5261 = C1465.m5261(this);
        C1491.m5331(arrayListM5261, TypeProtoUtils.getSuperclassChain(this));
        ArrayList arrayListM52612 = C1465.m5261(typeProto);
        C1491.m5331(arrayListM52612, TypeProtoUtils.getSuperclassChain(typeProto));
        List listM5262 = C1465.m5262(arrayListM5261);
        List listM52622 = C1465.m5262(arrayListM52612);
        for (int iMin = Math.min(listM5262.size(), listM52622.size()) - 1; iMin >= 0; iMin--) {
            TypeProto typeProto2 = (TypeProto) listM5262.get(iMin);
            if (typeProto2.getType().equals(((TypeProto) listM52622.get(iMin)).getType())) {
                return typeProto2;
            }
        }
        return this.classPath.getUnknownClass();
    }

    protected Iterable<ClassDef> getDirectInterfaces() {
        AbstractC1426 abstractC1426M5151 = AbstractC1426.m5149(getInterfaces().values()).m5151(C2940.m7903());
        if (this.interfacesFullyResolved) {
            return abstractC1426M5151;
        }
        throw new UnresolvedClassException("Interfaces for class %s not fully resolved: %s", getType(), C2927.m7859(',').m7864(getUnresolvedInterfaces()));
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public FieldReference getFieldByOffset(int i) {
        if (getInstanceFields().size() == 0) {
            return null;
        }
        return getInstanceFields().get(i);
    }

    public SparseArray<FieldReference> getInstanceFields() {
        return this.classPath.isArt() ? this.artInstanceFieldsSupplier.get() : this.dalvikInstanceFieldsSupplier.get();
    }

    protected LinkedHashMap<String, ClassDef> getInterfaces() {
        return (!this.classPath.isArt() || this.classPath.oatVersion < 72) ? this.preDefaultMethodInterfaceSupplier.get() : this.postDefaultMethodInterfaceSupplier.get();
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public Method getMethodByVtableIndex(int i) {
        List<Method> vtable = getVtable();
        if (i < 0 || i >= vtable.size()) {
            return null;
        }
        return vtable.get(i);
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public String getSuperclass() {
        return getClassDef().getSuperclass();
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public String getType() {
        return this.type;
    }

    protected Set<String> getUnresolvedInterfaces() {
        Set<String> set = this.unresolvedInterfaces;
        return set == null ? AbstractC1478.m5280() : set;
    }

    public List<Method> getVtable() {
        int i;
        return (!this.classPath.isArt() || (i = this.classPath.oatVersion) < 72) ? this.preDefaultMethodVtableSupplier.get() : i < 87 ? this.buggyPostDefaultMethodVtableSupplier.get() : this.postDefaultMethodVtableSupplier.get();
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public boolean implementsInterface(String str) {
        if (getInterfaces().containsKey(str)) {
            return true;
        }
        if (this.interfacesFullyResolved) {
            return false;
        }
        throw new UnresolvedClassException("Interfaces for class %s not fully resolved", getType());
    }

    @Override // org.jf.dexlib2.analysis.TypeProto
    public boolean isInterface() {
        return (getClassDef().getAccessFlags() & AccessFlags.INTERFACE.getValue()) != 0;
    }

    public String toString() {
        return this.type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findMethodIndexInVtable(List<Method> list, MethodReference methodReference) {
        for (int i = 0; i < list.size(); i++) {
            Method method = list.get(i);
            if (MethodUtil.methodSignaturesMatch(method, methodReference) && (!this.classPath.shouldCheckPackagePrivateAccess() || AnalyzedMethodUtil.canAccess(this, method, true, false, false))) {
                return i;
            }
        }
        return -1;
    }
}
