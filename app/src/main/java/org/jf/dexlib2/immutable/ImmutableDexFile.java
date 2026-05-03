package org.jf.dexlib2.immutable;

import com.google.common.collect.AbstractC1478;
import java.util.Collection;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.DexFile;
import org.jf.util.ImmutableUtils;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableDexFile implements DexFile {
    protected final AbstractC1478<? extends ImmutableClassDef> classes;
    private final Opcodes opcodes;

    public ImmutableDexFile(Opcodes opcodes, Collection<? extends ClassDef> collection) {
        this.classes = ImmutableClassDef.immutableSetOf(collection);
        this.opcodes = opcodes;
    }

    public static ImmutableDexFile of(DexFile dexFile) {
        return dexFile instanceof ImmutableDexFile ? (ImmutableDexFile) dexFile : new ImmutableDexFile(dexFile.getOpcodes(), dexFile.getClasses());
    }

    @Override // org.jf.dexlib2.iface.DexFile
    public Opcodes getOpcodes() {
        return this.opcodes;
    }

    @Override // org.jf.dexlib2.iface.DexFile
    public AbstractC1478<? extends ImmutableClassDef> getClasses() {
        return this.classes;
    }

    public ImmutableDexFile(Opcodes opcodes, AbstractC1478<? extends ImmutableClassDef> abstractC1478) {
        this.classes = ImmutableUtils.nullToEmptySet(abstractC1478);
        this.opcodes = opcodes;
    }
}
