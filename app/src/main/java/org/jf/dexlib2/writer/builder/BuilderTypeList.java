package org.jf.dexlib2.writer.builder;

import com.google.common.collect.AbstractC1447;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BuilderTypeList extends AbstractList<BuilderTypeReference> {
    static final BuilderTypeList EMPTY = new BuilderTypeList(AbstractC1447.m5208());
    int offset = 0;
    final List<? extends BuilderTypeReference> types;

    public BuilderTypeList(List<? extends BuilderTypeReference> list) {
        this.types = list;
    }

    public int getOffset() {
        return this.offset;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.types.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public BuilderTypeReference get(int i) {
        return this.types.get(i);
    }
}
