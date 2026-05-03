package sun.security.x509;

import java.io.IOException;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class DNSName implements GeneralNameInterface {
    private static final String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String alphaDigitsAndHyphen = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-";
    private static final String digitsAndHyphen = "0123456789-";
    private String name;

    public DNSName(DerValue derValue) throws IOException {
        this.name = derValue.getIA5String();
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface generalNameInterface) throws UnsupportedOperationException {
        if (generalNameInterface == null || generalNameInterface.getType() != 2) {
            return -1;
        }
        String lowerCase = ((DNSName) generalNameInterface).getName().toLowerCase();
        String lowerCase2 = this.name.toLowerCase();
        if (lowerCase.equals(lowerCase2)) {
            return 0;
        }
        if (lowerCase2.endsWith(lowerCase)) {
            if (lowerCase2.charAt(lowerCase2.lastIndexOf(lowerCase) - 1) == '.') {
                return 2;
            }
        } else if (lowerCase.endsWith(lowerCase2) && lowerCase.charAt(lowerCase.lastIndexOf(lowerCase2) - 1) == '.') {
            return 1;
        }
        return 3;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream derOutputStream) throws IOException {
        derOutputStream.putIA5String(this.name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DNSName) {
            return this.name.equalsIgnoreCase(((DNSName) obj).name);
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 2;
    }

    public int hashCode() {
        return this.name.toUpperCase().hashCode();
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        String strSubstring = this.name;
        int i = 1;
        while (strSubstring.lastIndexOf(46) >= 0) {
            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(46));
            i++;
        }
        return i;
    }

    public String toString() {
        return "DNSName: " + this.name;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r0 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DNSName(java.lang.String r7) throws java.io.IOException {
        /*
            r6 = this;
            r6.<init>()
            if (r7 == 0) goto L88
            int r0 = r7.length()
            if (r0 == 0) goto L88
            r0 = 32
            int r0 = r7.indexOf(r0)
            r1 = -1
            if (r0 != r1) goto L80
            r0 = 0
            char r1 = r7.charAt(r0)
            r2 = 46
            if (r1 == r2) goto L78
            int r1 = r7.length()
            r3 = 1
            int r1 = r1 - r3
            char r1 = r7.charAt(r1)
            if (r1 == r2) goto L78
        L29:
            int r1 = r7.length()
            if (r0 >= r1) goto L75
            int r1 = r7.indexOf(r2, r0)
            if (r1 >= 0) goto L39
            int r1 = r7.length()
        L39:
            int r4 = r1 - r0
            if (r4 < r3) goto L6d
            java.lang.String r4 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
            char r5 = r7.charAt(r0)
            int r4 = r4.indexOf(r5)
            if (r4 < 0) goto L65
        L49:
            int r0 = r0 + 1
            if (r0 >= r1) goto L62
            char r4 = r7.charAt(r0)
            java.lang.String r5 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-"
            int r4 = r5.indexOf(r4)
            if (r4 < 0) goto L5a
            goto L49
        L5a:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNSName components must consist of letters, digits, and hyphens"
            r7.<init>(r0)
            throw r7
        L62:
            int r0 = r1 + 1
            goto L29
        L65:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNSName components must begin with a letter"
            r7.<init>(r0)
            throw r7
        L6d:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNSName SubjectAltNames with empty components are not permitted"
            r7.<init>(r0)
            throw r7
        L75:
            r6.name = r7
            return
        L78:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNS names or NameConstraints may not begin or end with a ."
            r7.<init>(r0)
            throw r7
        L80:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNS names or NameConstraints with blank components are not permitted"
            r7.<init>(r0)
            throw r7
        L88:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "DNS name must not be null"
            r7.<init>(r0)
            goto L91
        L90:
            throw r7
        L91:
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.security.x509.DNSName.<init>(java.lang.String):void");
    }
}
