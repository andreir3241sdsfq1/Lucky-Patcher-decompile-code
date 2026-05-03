package sun.security.x509;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import sun.security.util.DerOutputStream;
import sun.security.util.ObjectIdentifier;

/* JADX INFO: loaded from: classes.dex */
public class DeltaCRLIndicatorExtension extends CRLNumberExtension {
    private static final String LABEL = "Base CRL Number";
    public static final String NAME = "DeltaCRLIndicator";

    public DeltaCRLIndicatorExtension(int i) throws IOException {
        super(PKIXExtensions.DeltaCRLIndicator_Id, true, BigInteger.valueOf(i), NAME, LABEL);
    }

    @Override // sun.security.x509.CRLNumberExtension, sun.security.x509.CertAttrSet
    public void encode(OutputStream outputStream) throws IOException {
        new DerOutputStream();
        super.encode(outputStream, PKIXExtensions.DeltaCRLIndicator_Id, true);
    }

    public DeltaCRLIndicatorExtension(BigInteger bigInteger) throws IOException {
        super(PKIXExtensions.DeltaCRLIndicator_Id, true, bigInteger, NAME, LABEL);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DeltaCRLIndicatorExtension(Boolean bool, Object obj) throws IOException {
        ObjectIdentifier objectIdentifier = PKIXExtensions.DeltaCRLIndicator_Id;
        bool.booleanValue();
        super(objectIdentifier, bool, obj, NAME, LABEL);
    }
}
