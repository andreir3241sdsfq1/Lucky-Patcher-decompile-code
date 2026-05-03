package org.jf.dexlib2.dexbacked.util;

import com.google.common.collect.AbstractC1393;
import java.util.Iterator;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

/* JADX INFO: loaded from: classes.dex */
public abstract class VariableSizeLookaheadIterator<T> extends AbstractC1393<T> implements Iterator<T> {
    private final DexReader reader;

    protected VariableSizeLookaheadIterator(DexBuffer dexBuffer, int i) {
        this.reader = dexBuffer.readerAt(i);
    }

    @Override // com.google.common.collect.AbstractC1393
    protected T computeNext() {
        return readNextItem(this.reader);
    }

    public final int getReaderOffset() {
        return this.reader.getOffset();
    }

    protected abstract T readNextItem(DexReader dexReader);
}
