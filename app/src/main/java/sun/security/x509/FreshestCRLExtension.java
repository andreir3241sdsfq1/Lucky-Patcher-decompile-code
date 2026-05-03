package sun.security.x509;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import sun.security.util.ObjectIdentifier;

/* JADX INFO: loaded from: classes.dex */
public class FreshestCRLExtension extends CRLDistributionPointsExtension {
    public static final String NAME = "FreshestCRL";

    public FreshestCRLExtension(List<DistributionPoint> list) throws IOException {
        super(PKIXExtensions.FreshestCRL_Id, false, list, NAME);
    }

    @Override // sun.security.x509.CRLDistributionPointsExtension, sun.security.x509.CertAttrSet
    public void encode(OutputStream outputStream) throws IOException {
        super.encode(outputStream, PKIXExtensions.FreshestCRL_Id, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FreshestCRLExtension(Boolean bool, Object obj) throws IOException {
        ObjectIdentifier objectIdentifier = PKIXExtensions.FreshestCRL_Id;
        bool.booleanValue();
        super(objectIdentifier, bool, obj, NAME);
    }
}
