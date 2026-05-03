package sun.security.util;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public interface DerEncoder {
    void derEncode(OutputStream outputStream) throws IOException;
}
