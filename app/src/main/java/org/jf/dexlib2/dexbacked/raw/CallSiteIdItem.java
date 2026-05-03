package org.jf.dexlib2.dexbacked.raw;

import java.io.IOException;
import java.io.StringWriter;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.dexbacked.value.DexBackedArrayEncodedValue;
import org.jf.dexlib2.util.AnnotatedBytes;
import org.jf.dexlib2.util.EncodedValueUtils;

/* JADX INFO: loaded from: classes.dex */
public class CallSiteIdItem {
    public static final int ITEM_SIZE = 4;

    public static SectionAnnotator makeAnnotator(DexAnnotator dexAnnotator, MapItem mapItem) {
        return new SectionAnnotator(dexAnnotator, mapItem) { // from class: org.jf.dexlib2.dexbacked.raw.CallSiteIdItem.1
            @Override // org.jf.dexlib2.dexbacked.raw.SectionAnnotator
            protected void annotateItem(AnnotatedBytes annotatedBytes, int i, String str) {
                int smallUint = this.dexFile.getBuffer().readSmallUint(annotatedBytes.getCursor());
                StringWriter stringWriter = new StringWriter();
                try {
                    DexBackedDexFile dexBackedDexFile = this.dexFile;
                    EncodedValueUtils.writeEncodedValue(stringWriter, new DexBackedArrayEncodedValue(dexBackedDexFile, dexBackedDexFile.getDataBuffer().readerAt(smallUint)));
                    annotatedBytes.annotate(4, "call_site_id_item[0x%x] = %s", Integer.valueOf(smallUint), stringWriter.toString());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override // org.jf.dexlib2.dexbacked.raw.SectionAnnotator
            public String getItemName() {
                return "call_site_id_item";
            }
        };
    }
}
