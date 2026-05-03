package org.jf.dexlib2.immutable;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.AbstractC1463;
import java.util.List;
import java.util.Map;
import org.jf.dexlib2.iface.MultiDexContainer;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableMultiDexContainer implements MultiDexContainer<ImmutableDexFile> {
    private final AbstractC1463<String, ImmutableDexEntry> entries;

    public class ImmutableDexEntry implements MultiDexContainer.DexEntry<ImmutableDexFile> {
        private final ImmutableDexFile dexFile;
        private final String entryName;

        protected ImmutableDexEntry(String str, ImmutableDexFile immutableDexFile) {
            this.entryName = str;
            this.dexFile = immutableDexFile;
        }

        @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
        public MultiDexContainer<? extends ImmutableDexFile> getContainer() {
            return ImmutableMultiDexContainer.this;
        }

        @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
        public String getEntryName() {
            return this.entryName;
        }

        @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
        public ImmutableDexFile getDexFile() {
            return this.dexFile;
        }
    }

    public ImmutableMultiDexContainer(Map<String, ImmutableDexFile> map) {
        AbstractC1463.C1464 c1464M5245 = AbstractC1463.m5245();
        for (Map.Entry<String, ImmutableDexFile> entry : map.entrySet()) {
            ImmutableDexEntry immutableDexEntry = new ImmutableDexEntry(entry.getKey(), entry.getValue());
            c1464M5245.mo5178(immutableDexEntry.getEntryName(), immutableDexEntry);
        }
        this.entries = c1464M5245.mo5177();
    }

    @Override // org.jf.dexlib2.iface.MultiDexContainer
    public List<String> getDexEntryNames() {
        return AbstractC1447.m5206(this.entries.keySet());
    }

    @Override // org.jf.dexlib2.iface.MultiDexContainer
    public ImmutableDexEntry getEntry(String str) {
        return this.entries.get(str);
    }
}
