package sun.security.x509;

import java.io.IOException;
import java.io.OutputStream;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import sun.security.pkcs.PKCS9Attribute;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class NameConstraintsExtension extends Extension implements CertAttrSet<String>, Cloneable {
    public static final String EXCLUDED_SUBTREES = "excluded_subtrees";
    public static final String IDENT = "x509.info.extensions.NameConstraints";
    public static final String NAME = "NameConstraints";
    public static final String PERMITTED_SUBTREES = "permitted_subtrees";
    private static final byte TAG_EXCLUDED = 1;
    private static final byte TAG_PERMITTED = 0;
    private GeneralSubtrees excluded;
    private boolean hasMax;
    private boolean hasMin;
    private boolean minMaxValid;
    private GeneralSubtrees permitted;

    public NameConstraintsExtension(GeneralSubtrees generalSubtrees, GeneralSubtrees generalSubtrees2) throws IOException {
        this.minMaxValid = false;
        this.permitted = generalSubtrees;
        this.excluded = generalSubtrees2;
        this.extensionId = PKIXExtensions.NameConstraints_Id;
        this.critical = true;
        encodeThis();
    }

    private void calcMinMax() throws IOException {
        this.hasMin = false;
        this.hasMax = false;
        if (this.excluded != null) {
            for (int i = 0; i < this.excluded.size(); i++) {
                GeneralSubtree generalSubtree = this.excluded.get(i);
                if (generalSubtree.getMinimum() != 0) {
                    this.hasMin = true;
                }
                if (generalSubtree.getMaximum() != -1) {
                    this.hasMax = true;
                }
            }
        }
        if (this.permitted != null) {
            for (int i2 = 0; i2 < this.permitted.size(); i2++) {
                GeneralSubtree generalSubtree2 = this.permitted.get(i2);
                if (generalSubtree2.getMinimum() != 0) {
                    this.hasMin = true;
                }
                if (generalSubtree2.getMaximum() != -1) {
                    this.hasMax = true;
                }
            }
        }
        this.minMaxValid = true;
    }

    private void encodeThis() throws IOException {
        this.minMaxValid = false;
        if (this.permitted == null && this.excluded == null) {
            this.extensionValue = null;
            return;
        }
        DerOutputStream derOutputStream = new DerOutputStream();
        DerOutputStream derOutputStream2 = new DerOutputStream();
        if (this.permitted != null) {
            DerOutputStream derOutputStream3 = new DerOutputStream();
            this.permitted.encode(derOutputStream3);
            derOutputStream2.writeImplicit(DerValue.createTag(DerValue.TAG_CONTEXT, true, (byte) 0), derOutputStream3);
        }
        if (this.excluded != null) {
            DerOutputStream derOutputStream4 = new DerOutputStream();
            this.excluded.encode(derOutputStream4);
            derOutputStream2.writeImplicit(DerValue.createTag(DerValue.TAG_CONTEXT, true, (byte) 1), derOutputStream4);
        }
        derOutputStream.write((byte) 48, derOutputStream2);
        this.extensionValue = derOutputStream.toByteArray();
    }

    public Object clone() {
        try {
            NameConstraintsExtension nameConstraintsExtension = (NameConstraintsExtension) super.clone();
            GeneralSubtrees generalSubtrees = this.permitted;
            if (generalSubtrees != null) {
                nameConstraintsExtension.permitted = (GeneralSubtrees) generalSubtrees.clone();
            }
            GeneralSubtrees generalSubtrees2 = this.excluded;
            if (generalSubtrees2 != null) {
                nameConstraintsExtension.excluded = (GeneralSubtrees) generalSubtrees2.clone();
            }
            return nameConstraintsExtension;
        } catch (CloneNotSupportedException unused) {
            throw new RuntimeException("CloneNotSupportedException while cloning NameConstraintsException. This should never happen.");
        }
    }

    @Override // sun.security.x509.CertAttrSet
    public void delete(String str) throws IOException {
        if (str.equalsIgnoreCase(PERMITTED_SUBTREES)) {
            this.permitted = null;
        } else {
            if (!str.equalsIgnoreCase(EXCLUDED_SUBTREES)) {
                throw new IOException("Attribute name not recognized by CertAttrSet:NameConstraintsExtension.");
            }
            this.excluded = null;
        }
        encodeThis();
    }

    @Override // sun.security.x509.CertAttrSet
    public void encode(OutputStream outputStream) throws IOException {
        DerOutputStream derOutputStream = new DerOutputStream();
        if (this.extensionValue == null) {
            this.extensionId = PKIXExtensions.NameConstraints_Id;
            this.critical = true;
            encodeThis();
        }
        super.encode(derOutputStream);
        outputStream.write(derOutputStream.toByteArray());
    }

    @Override // sun.security.x509.CertAttrSet
    public Object get(String str) throws IOException {
        if (str.equalsIgnoreCase(PERMITTED_SUBTREES)) {
            return this.permitted;
        }
        if (str.equalsIgnoreCase(EXCLUDED_SUBTREES)) {
            return this.excluded;
        }
        throw new IOException("Attribute name not recognized by CertAttrSet:NameConstraintsExtension.");
    }

    @Override // sun.security.x509.CertAttrSet
    public Enumeration<String> getElements() {
        AttributeNameEnumeration attributeNameEnumeration = new AttributeNameEnumeration();
        attributeNameEnumeration.addElement(PERMITTED_SUBTREES);
        attributeNameEnumeration.addElement(EXCLUDED_SUBTREES);
        return attributeNameEnumeration.elements();
    }

    @Override // sun.security.x509.CertAttrSet
    public String getName() {
        return NAME;
    }

    public void merge(NameConstraintsExtension nameConstraintsExtension) throws IOException {
        GeneralSubtrees generalSubtreesIntersect;
        if (nameConstraintsExtension == null) {
            return;
        }
        GeneralSubtrees generalSubtrees = (GeneralSubtrees) nameConstraintsExtension.get(EXCLUDED_SUBTREES);
        GeneralSubtrees generalSubtrees2 = this.excluded;
        if (generalSubtrees2 == null) {
            this.excluded = generalSubtrees != null ? (GeneralSubtrees) generalSubtrees.clone() : null;
        } else if (generalSubtrees != null) {
            generalSubtrees2.union(generalSubtrees);
        }
        GeneralSubtrees generalSubtrees3 = (GeneralSubtrees) nameConstraintsExtension.get(PERMITTED_SUBTREES);
        GeneralSubtrees generalSubtrees4 = this.permitted;
        if (generalSubtrees4 == null) {
            this.permitted = generalSubtrees3 != null ? (GeneralSubtrees) generalSubtrees3.clone() : null;
        } else if (generalSubtrees3 != null && (generalSubtreesIntersect = generalSubtrees4.intersect(generalSubtrees3)) != null) {
            GeneralSubtrees generalSubtrees5 = this.excluded;
            if (generalSubtrees5 != null) {
                generalSubtrees5.union(generalSubtreesIntersect);
            } else {
                this.excluded = (GeneralSubtrees) generalSubtreesIntersect.clone();
            }
        }
        GeneralSubtrees generalSubtrees6 = this.permitted;
        if (generalSubtrees6 != null) {
            generalSubtrees6.reduce(this.excluded);
        }
        encodeThis();
    }

    @Override // sun.security.x509.CertAttrSet
    public void set(String str, Object obj) throws IOException {
        if (str.equalsIgnoreCase(PERMITTED_SUBTREES)) {
            if (!(obj instanceof GeneralSubtrees)) {
                throw new IOException("Attribute value should be of type GeneralSubtrees.");
            }
            this.permitted = (GeneralSubtrees) obj;
        } else {
            if (!str.equalsIgnoreCase(EXCLUDED_SUBTREES)) {
                throw new IOException("Attribute name not recognized by CertAttrSet:NameConstraintsExtension.");
            }
            if (!(obj instanceof GeneralSubtrees)) {
                throw new IOException("Attribute value should be of type GeneralSubtrees.");
            }
            this.excluded = (GeneralSubtrees) obj;
        }
        encodeThis();
    }

    @Override // sun.security.x509.Extension, sun.security.x509.CertAttrSet
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("NameConstraints: [");
        String str2 = "";
        if (this.permitted == null) {
            str = "";
        } else {
            str = "\n    Permitted:" + this.permitted.toString();
        }
        sb.append(str);
        if (this.excluded != null) {
            str2 = "\n    Excluded:" + this.excluded.toString();
        }
        sb.append(str2);
        sb.append("   ]\n");
        return sb.toString();
    }

    public boolean verify(X509Certificate x509Certificate) throws IOException {
        if (x509Certificate == null) {
            throw new IOException("Certificate is null");
        }
        if (!this.minMaxValid) {
            calcMinMax();
        }
        if (this.hasMin) {
            throw new IOException("Non-zero minimum BaseDistance in name constraints not supported");
        }
        if (this.hasMax) {
            throw new IOException("Maximum BaseDistance in name constraints not supported");
        }
        X500Name x500NameAsX500Name = X500Name.asX500Name(x509Certificate.getSubjectX500Principal());
        if (!x500NameAsX500Name.isEmpty() && !verify(x500NameAsX500Name)) {
            return false;
        }
        try {
            SubjectAlternativeNameExtension subjectAlternativeNameExtension = X509CertImpl.toImpl(x509Certificate).getSubjectAlternativeNameExtension();
            GeneralNames generalNames = subjectAlternativeNameExtension != null ? (GeneralNames) subjectAlternativeNameExtension.get(SubjectAlternativeNameExtension.SUBJECT_NAME) : null;
            if (generalNames == null) {
                return verifyRFC822SpecialCase(x500NameAsX500Name);
            }
            for (int i = 0; i < generalNames.size(); i++) {
                if (!verify(generalNames.get(i).getName())) {
                    return false;
                }
            }
            return true;
        } catch (CertificateException e) {
            throw new IOException("Unable to extract extensions from certificate: " + e.getMessage());
        }
    }

    public boolean verifyRFC822SpecialCase(X500Name x500Name) throws IOException {
        String valueString;
        for (AVA ava : x500Name.allAvas()) {
            if (ava.getObjectIdentifier().equals(PKCS9Attribute.EMAIL_ADDRESS_OID) && (valueString = ava.getValueString()) != null) {
                try {
                    if (!verify(new RFC822Name(valueString))) {
                        return false;
                    }
                } catch (IOException unused) {
                }
            }
        }
        return true;
    }

    public NameConstraintsExtension(Boolean bool, Object obj) throws IOException {
        this.permitted = null;
        this.excluded = null;
        this.minMaxValid = false;
        this.extensionId = PKIXExtensions.NameConstraints_Id;
        this.critical = bool.booleanValue();
        byte[] bArr = (byte[]) obj;
        this.extensionValue = bArr;
        DerValue derValue = new DerValue(bArr);
        if (derValue.tag == 48) {
            if (derValue.data == null) {
                return;
            }
            while (derValue.data.available() != 0) {
                DerValue derValue2 = derValue.data.getDerValue();
                if (derValue2.isContextSpecific((byte) 0) && derValue2.isConstructed()) {
                    if (this.permitted == null) {
                        derValue2.resetTag((byte) 48);
                        this.permitted = new GeneralSubtrees(derValue2);
                    } else {
                        throw new IOException("Duplicate permitted GeneralSubtrees in NameConstraintsExtension.");
                    }
                } else if (derValue2.isContextSpecific((byte) 1) && derValue2.isConstructed()) {
                    if (this.excluded == null) {
                        derValue2.resetTag((byte) 48);
                        this.excluded = new GeneralSubtrees(derValue2);
                    } else {
                        throw new IOException("Duplicate excluded GeneralSubtrees in NameConstraintsExtension.");
                    }
                } else {
                    throw new IOException("Invalid encoding of NameConstraintsExtension.");
                }
            }
            this.minMaxValid = false;
            return;
        }
        throw new IOException("Invalid encoding for NameConstraintsExtension.");
    }

    public boolean verify(GeneralNameInterface generalNameInterface) throws IOException {
        GeneralName name;
        GeneralNameInterface name2;
        GeneralName name3;
        GeneralNameInterface name4;
        int iConstrains;
        if (generalNameInterface != null) {
            GeneralSubtrees generalSubtrees = this.excluded;
            if (generalSubtrees != null && generalSubtrees.size() > 0) {
                for (int i = 0; i < this.excluded.size(); i++) {
                    GeneralSubtree generalSubtree = this.excluded.get(i);
                    if (generalSubtree != null && (name3 = generalSubtree.getName()) != null && (name4 = name3.getName()) != null && ((iConstrains = name4.constrains(generalNameInterface)) == 0 || iConstrains == 1)) {
                        return false;
                    }
                }
            }
            GeneralSubtrees generalSubtrees2 = this.permitted;
            if (generalSubtrees2 != null && generalSubtrees2.size() > 0) {
                boolean z = false;
                for (int i2 = 0; i2 < this.permitted.size(); i2++) {
                    GeneralSubtree generalSubtree2 = this.permitted.get(i2);
                    if (generalSubtree2 != null && (name = generalSubtree2.getName()) != null && (name2 = name.getName()) != null) {
                        int iConstrains2 = name2.constrains(generalNameInterface);
                        if (iConstrains2 == 0 || iConstrains2 == 1) {
                            return true;
                        }
                        if (iConstrains2 == 2 || iConstrains2 == 3) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    return false;
                }
            }
            return true;
        }
        throw new IOException("name is null");
    }
}
