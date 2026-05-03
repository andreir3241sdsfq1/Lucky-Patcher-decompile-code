package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.iface.reference.Reference;

/* JADX INFO: loaded from: classes.dex */
public class DexBackedStringReference extends BaseStringReference {
    public final DexBackedDexFile dexFile;
    public final int stringIndex;

    public DexBackedStringReference(DexBackedDexFile dexBackedDexFile, int i) {
        this.dexFile = dexBackedDexFile;
        this.stringIndex = i;
    }

    public int getSize() {
        DexReader dexReader = this.dexFile.getDataBuffer().readerAt(this.dexFile.getBuffer().readSmallUint(this.dexFile.getStringSection().getOffset(this.stringIndex)));
        return dexReader.peekSmallUleb128Size() + 4 + dexReader.peekStringLength(dexReader.readSmallUleb128());
    }

    @Override // org.jf.dexlib2.iface.reference.StringReference
    public String getString() {
        return this.dexFile.getStringSection().get(this.stringIndex);
    }

    @Override // org.jf.dexlib2.base.reference.BaseReference, org.jf.dexlib2.iface.reference.Reference
    public void validateReference() throws Reference.InvalidReferenceException {
        int i = this.stringIndex;
        if (i < 0 || i >= this.dexFile.getStringSection().size()) {
            throw new Reference.InvalidReferenceException("string@" + this.stringIndex);
        }
    }
}
