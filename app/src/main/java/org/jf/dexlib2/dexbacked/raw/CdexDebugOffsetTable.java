package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.CDexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;

/* JADX INFO: loaded from: classes.dex */
public class CdexDebugOffsetTable {
    public static void annotate(DexAnnotator dexAnnotator, DexBuffer dexBuffer) {
        int i = 16;
        DexReader dexReader = dexBuffer.readerAt(dexAnnotator.getCursor());
        SectionAnnotator annotator = dexAnnotator.getAnnotator(ItemType.DEBUG_INFO_ITEM);
        int size = dexAnnotator.dexFile.getMethodSection().size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 16;
            dexAnnotator.annotate(0, "Offset chuck for methods %d-%d", Integer.valueOf(i2), Integer.valueOf(Math.min(i3, size)));
            dexAnnotator.indent();
            int ubyte = (dexReader.readUbyte() << 8) | dexReader.readUbyte();
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < i; i4++) {
                sb.append((ubyte >> i4) & 1);
            }
            dexAnnotator.annotate(2, "bitmask: 0b%s", sb.reverse());
            int debugInfoBase = ((CDexBackedDexFile) dexAnnotator.dexFile).getDebugInfoBase();
            int i5 = 0;
            while (i5 < i) {
                if ((ubyte & 1) != 0) {
                    int bigUleb128 = dexReader.readBigUleb128();
                    debugInfoBase += bigUleb128;
                    int i6 = i2 + i5;
                    dexAnnotator.annotateTo(dexReader.getOffset(), "[method_id: %d]: offset_delta: %d  (offset=0x%x)", Integer.valueOf(i6), Integer.valueOf(bigUleb128), Integer.valueOf(debugInfoBase));
                    annotator.setItemIdentity(debugInfoBase, dexAnnotator.dexFile.getMethodSection().get(i6).toString());
                }
                ubyte >>= 1;
                i5++;
                i = 16;
            }
            dexAnnotator.deindent();
            i2 = i3;
            i = 16;
        }
    }
}
