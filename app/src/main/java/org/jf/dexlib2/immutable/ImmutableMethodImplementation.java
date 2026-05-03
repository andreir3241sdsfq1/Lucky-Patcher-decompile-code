package org.jf.dexlib2.immutable;

import com.google.common.collect.AbstractC1447;
import java.util.List;
import org.jf.dexlib2.iface.ExceptionHandler;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.TryBlock;
import org.jf.dexlib2.iface.debug.DebugItem;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.immutable.debug.ImmutableDebugItem;
import org.jf.dexlib2.immutable.instruction.ImmutableInstruction;
import org.jf.util.ImmutableUtils;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableMethodImplementation implements MethodImplementation {
    protected final AbstractC1447<? extends ImmutableDebugItem> debugItems;
    protected final AbstractC1447<? extends ImmutableInstruction> instructions;
    protected final int registerCount;
    protected final AbstractC1447<? extends ImmutableTryBlock> tryBlocks;

    public ImmutableMethodImplementation(int i, Iterable<? extends Instruction> iterable, List<? extends TryBlock<? extends ExceptionHandler>> list, Iterable<? extends DebugItem> iterable2) {
        this.registerCount = i;
        this.instructions = ImmutableInstruction.immutableListOf(iterable);
        this.tryBlocks = ImmutableTryBlock.immutableListOf(list);
        this.debugItems = ImmutableDebugItem.immutableListOf(iterable2);
    }

    public static ImmutableMethodImplementation of(MethodImplementation methodImplementation) {
        if (methodImplementation == null) {
            return null;
        }
        return methodImplementation instanceof ImmutableMethodImplementation ? (ImmutableMethodImplementation) methodImplementation : new ImmutableMethodImplementation(methodImplementation.getRegisterCount(), methodImplementation.getInstructions(), methodImplementation.getTryBlocks(), methodImplementation.getDebugItems());
    }

    @Override // org.jf.dexlib2.iface.MethodImplementation
    public int getRegisterCount() {
        return this.registerCount;
    }

    @Override // org.jf.dexlib2.iface.MethodImplementation
    public AbstractC1447<? extends ImmutableDebugItem> getDebugItems() {
        return this.debugItems;
    }

    @Override // org.jf.dexlib2.iface.MethodImplementation
    public AbstractC1447<? extends ImmutableInstruction> getInstructions() {
        return this.instructions;
    }

    @Override // org.jf.dexlib2.iface.MethodImplementation
    public AbstractC1447<? extends ImmutableTryBlock> getTryBlocks() {
        return this.tryBlocks;
    }

    public ImmutableMethodImplementation(int i, AbstractC1447<? extends ImmutableInstruction> abstractC1447, AbstractC1447<? extends ImmutableTryBlock> abstractC14472, AbstractC1447<? extends ImmutableDebugItem> abstractC14473) {
        this.registerCount = i;
        this.instructions = ImmutableUtils.nullToEmptyList(abstractC1447);
        this.tryBlocks = ImmutableUtils.nullToEmptyList(abstractC14472);
        this.debugItems = ImmutableUtils.nullToEmptyList(abstractC14473);
    }
}
