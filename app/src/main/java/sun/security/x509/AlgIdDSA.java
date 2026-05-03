package sun.security.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.ProviderException;
import java.security.interfaces.DSAParams;
import sun.security.util.Debug;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public final class AlgIdDSA extends AlgorithmId implements DSAParams {
    private static final long serialVersionUID = 3437177836797504046L;
    private BigInteger g;
    private BigInteger p;
    private BigInteger q;

    public AlgIdDSA() {
    }

    private void initializeParams() throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        derOutputStream.putInteger(this.p);
        derOutputStream.putInteger(this.q);
        derOutputStream.putInteger(this.g);
        this.params = new DerValue((byte) 48, derOutputStream.toByteArray());
    }

    @Override // sun.security.x509.AlgorithmId
    protected void decodeParams() throws IOException {
        DerValue derValue = this.params;
        if (derValue == null) {
            throw new IOException("DSA alg params are null");
        }
        if (derValue.tag != 48) {
            throw new IOException("DSA alg parsing error");
        }
        derValue.data.reset();
        this.p = this.params.data.getBigInteger();
        this.q = this.params.data.getBigInteger();
        this.g = this.params.data.getBigInteger();
        if (this.params.data.available() == 0) {
            return;
        }
        throw new IOException("AlgIdDSA params, extra=" + this.params.data.available());
    }

    @Override // java.security.interfaces.DSAParams
    public BigInteger getG() {
        return this.g;
    }

    @Override // sun.security.x509.AlgorithmId
    public String getName() {
        return "DSA";
    }

    @Override // java.security.interfaces.DSAParams
    public BigInteger getP() {
        return this.p;
    }

    @Override // java.security.interfaces.DSAParams
    public BigInteger getQ() {
        return this.q;
    }

    @Override // sun.security.x509.AlgorithmId
    protected String paramsToString() {
        if (this.params == null) {
            return " null\n";
        }
        return "\n    p:\n" + Debug.toHexString(this.p) + "\n    q:\n" + Debug.toHexString(this.q) + "\n    g:\n" + Debug.toHexString(this.g) + "\n";
    }

    @Override // sun.security.x509.AlgorithmId
    public String toString() {
        return paramsToString();
    }

    AlgIdDSA(DerValue derValue) throws IOException {
        super(derValue.getOID());
    }

    public AlgIdDSA(byte[] bArr) throws IOException {
        super(new DerValue(bArr).getOID());
    }

    public AlgIdDSA(byte[] bArr, byte[] bArr2, byte[] bArr3) throws IOException {
        this(new BigInteger(1, bArr), new BigInteger(1, bArr2), new BigInteger(1, bArr3));
    }

    public AlgIdDSA(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(AlgorithmId.DSA_oid);
        if (bigInteger == null && bigInteger2 == null && bigInteger3 == null) {
            return;
        }
        if (bigInteger != null && bigInteger2 != null && bigInteger3 != null) {
            try {
                this.p = bigInteger;
                this.q = bigInteger2;
                this.g = bigInteger3;
                initializeParams();
                return;
            } catch (IOException unused) {
                throw new ProviderException("Construct DSS/DSA Algorithm ID");
            }
        }
        throw new ProviderException("Invalid parameters for DSS/DSA Algorithm ID");
    }
}
