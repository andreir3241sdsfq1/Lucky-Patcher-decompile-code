package sun.security.x509;

import java.io.IOException;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* JADX INFO: loaded from: classes.dex */
public class RFC822Name implements GeneralNameInterface {
    private String name;

    public RFC822Name(DerValue derValue) throws IOException {
        String iA5String = derValue.getIA5String();
        this.name = iA5String;
        parseName(iA5String);
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface generalNameInterface) throws UnsupportedOperationException {
        if (generalNameInterface == null || generalNameInterface.getType() != 1) {
            return -1;
        }
        String lowerCase = ((RFC822Name) generalNameInterface).getName().toLowerCase();
        String lowerCase2 = this.name.toLowerCase();
        if (lowerCase.equals(lowerCase2)) {
            return 0;
        }
        if (lowerCase2.endsWith(lowerCase)) {
            if (lowerCase.indexOf(64) == -1 && (lowerCase.startsWith(".") || lowerCase2.charAt(lowerCase2.lastIndexOf(lowerCase) - 1) == '@')) {
                return 2;
            }
        } else if (lowerCase.endsWith(lowerCase2) && lowerCase2.indexOf(64) == -1 && (lowerCase2.startsWith(".") || lowerCase.charAt(lowerCase.lastIndexOf(lowerCase2) - 1) == '@')) {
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
        if (obj instanceof RFC822Name) {
            return this.name.equalsIgnoreCase(((RFC822Name) obj).name);
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 1;
    }

    public int hashCode() {
        return this.name.toUpperCase().hashCode();
    }

    public void parseName(String str) throws IOException {
        if (str == null || str.length() == 0) {
            throw new IOException("RFC822Name may not be null or empty");
        }
        String strSubstring = str.substring(str.indexOf(64) + 1);
        if (strSubstring.length() == 0) {
            throw new IOException("RFC822Name may not end with @");
        }
        if (strSubstring.startsWith(".") && strSubstring.length() == 1) {
            throw new IOException("RFC822Name domain may not be just .");
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        String strSubstring = this.name;
        int iLastIndexOf = strSubstring.lastIndexOf(64);
        int i = 1;
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
            i = 2;
        }
        while (strSubstring.lastIndexOf(46) >= 0) {
            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(46));
            i++;
        }
        return i;
    }

    public String toString() {
        return "RFC822Name: " + this.name;
    }

    public RFC822Name(String str) throws IOException {
        parseName(str);
        this.name = str;
    }
}
