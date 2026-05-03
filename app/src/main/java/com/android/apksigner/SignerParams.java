package com.android.apksigner;

import com.android.apksig.SigningCertificateLineage;
import com.android.apksig.internal.util.X509CertificateUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import javax.crypto.EncryptedPrivateKeyInfo;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SignerParams {
    private String certFile;
    private List<X509Certificate> certs;
    private String keyFile;
    private String keyPasswordSpec;
    private String keystoreFile;
    private String keystoreKeyAlias;
    private String keystorePasswordSpec;
    private String keystoreProviderArg;
    private String keystoreProviderClass;
    private String keystoreProviderName;
    private String keystoreType;
    private String name;
    private Charset passwordCharset;
    private PrivateKey privateKey;
    private final SigningCertificateLineage.SignerCapabilities.Builder signerCapabilitiesBuilder = new SigningCertificateLineage.SignerCapabilities.Builder();
    private String v1SigFileBasename;

    private static PKCS8EncodedKeySpec decryptPkcs8EncodedKey(EncryptedPrivateKeyInfo encryptedPrivateKeyInfo, List<char[]> list) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(encryptedPrivateKeyInfo.getAlgName());
        Iterator<char[]> it = list.iterator();
        InvalidKeyException e = null;
        InvalidKeySpecException e2 = null;
        while (it.hasNext()) {
            try {
                return encryptedPrivateKeyInfo.getKeySpec(secretKeyFactory.generateSecret(new PBEKeySpec(it.next())));
            } catch (InvalidKeyException e3) {
                e = e3;
            } catch (InvalidKeySpecException e4) {
                e2 = e4;
            }
        }
        if (e == null && e2 == null) {
            throw new RuntimeException("No passwords");
        }
        if (e != null) {
            throw e;
        }
        throw e2;
    }

    private static void drain(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[65536];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static Key getKeyStoreKey(KeyStore keyStore, String str, List<char[]> list) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException {
        Iterator<char[]> it = list.iterator();
        UnrecoverableKeyException e = null;
        while (it.hasNext()) {
            try {
                return keyStore.getKey(str, it.next());
            } catch (UnrecoverableKeyException e2) {
                e = e2;
            }
        }
        if (e == null) {
            throw new RuntimeException("No key passwords");
        }
        throw e;
    }

    private static void loadKeyStoreFromFile(KeyStore keyStore, String str, List<char[]> list) throws Exception {
        Exception e = null;
        for (char[] cArr : list) {
            try {
                if (str == null) {
                    keyStore.load(null, cArr);
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(str);
                try {
                    continue;
                    keyStore.load(fileInputStream, cArr);
                    fileInputStream.close();
                    return;
                } finally {
                    try {
                        continue;
                    } catch (Throwable th) {
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
        throw new RuntimeException("No keystore passwords");
    }

    private static PrivateKey loadPkcs8EncodedPrivateKey(PKCS8EncodedKeySpec pKCS8EncodedKeySpec) throws InvalidKeySpecException, NoSuchAlgorithmException {
        try {
            try {
                try {
                    return KeyFactory.getInstance("RSA").generatePrivate(pKCS8EncodedKeySpec);
                } catch (InvalidKeySpecException unused) {
                    return KeyFactory.getInstance("EC").generatePrivate(pKCS8EncodedKeySpec);
                }
            } catch (InvalidKeySpecException unused2) {
                return KeyFactory.getInstance("DSA").generatePrivate(pKCS8EncodedKeySpec);
            }
        } catch (InvalidKeySpecException unused3) {
            throw new InvalidKeySpecException("Not an RSA, EC, or DSA private key");
        }
    }

    private void loadPrivateKeyAndCertsFromFiles(PasswordRetriever passwordRetriever) throws Exception {
        PKCS8EncodedKeySpec pKCS8EncodedKeySpec;
        if (this.keyFile == null) {
            throw new ParameterException("Private key file (--key) must be specified");
        }
        if (this.certFile == null) {
            throw new ParameterException("Certificate file (--cert) must be specified");
        }
        byte[] fully = readFully(new File(this.keyFile));
        try {
            EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(fully);
            String str = this.keyPasswordSpec;
            if (str == null) {
                str = PasswordRetriever.SPEC_STDIN;
            }
            Charset charset = this.passwordCharset;
            pKCS8EncodedKeySpec = decryptPkcs8EncodedKey(encryptedPrivateKeyInfo, passwordRetriever.getPasswords(str, "Private key password for " + this.name, charset != null ? new Charset[]{charset} : new Charset[0]));
        } catch (IOException e) {
            if (this.keyPasswordSpec != null) {
                throw new InvalidKeySpecException("Failed to parse encrypted private key blob " + this.keyFile, e);
            }
            pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(fully);
        }
        try {
            this.privateKey = loadPkcs8EncodedPrivateKey(pKCS8EncodedKeySpec);
            FileInputStream fileInputStream = new FileInputStream(this.certFile);
            try {
                Collection<? extends Certificate> collectionGenerateCertificates = X509CertificateUtils.generateCertificates(fileInputStream);
                fileInputStream.close();
                ArrayList arrayList = new ArrayList(collectionGenerateCertificates.size());
                Iterator<? extends Certificate> it = collectionGenerateCertificates.iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) it.next());
                }
                this.certs = arrayList;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (InvalidKeySpecException e2) {
            throw new InvalidKeySpecException("Failed to load PKCS #8 encoded private key from " + this.keyFile, e2);
        }
    }

    private void loadPrivateKeyAndCertsFromKeyStore(PasswordRetriever passwordRetriever) throws Exception {
        KeyStore keyStore;
        Key keyStoreKey;
        if (this.keystoreFile == null) {
            throw new ParameterException("KeyStore (--ks) must be specified");
        }
        String defaultType = this.keystoreType;
        if (defaultType == null) {
            defaultType = KeyStore.getDefaultType();
        }
        String str = this.keystoreProviderName;
        String str2 = null;
        if (str != null) {
            keyStore = KeyStore.getInstance(defaultType, str);
        } else {
            String str3 = this.keystoreProviderClass;
            if (str3 != null) {
                Class<?> cls = Class.forName(str3);
                if (!Provider.class.isAssignableFrom(cls)) {
                    throw new ParameterException("Keystore Provider class " + this.keystoreProviderClass + " not subclass of " + Provider.class.getName());
                }
                keyStore = KeyStore.getInstance(defaultType, this.keystoreProviderArg != null ? (Provider) cls.getConstructor(String.class).newInstance(this.keystoreProviderArg) : (Provider) cls.getConstructor(null).newInstance(null));
            } else {
                keyStore = KeyStore.getInstance(defaultType);
            }
        }
        String str4 = this.keystorePasswordSpec;
        if (str4 == null) {
            str4 = PasswordRetriever.SPEC_STDIN;
        }
        Charset charset = this.passwordCharset;
        Charset[] charsetArr = charset != null ? new Charset[]{charset} : new Charset[0];
        List<char[]> passwords = passwordRetriever.getPasswords(str4, "Keystore password for " + this.name, charsetArr);
        loadKeyStoreFromFile(keyStore, "NONE".equals(this.keystoreFile) ? null : this.keystoreFile, passwords);
        try {
            if (this.keystoreKeyAlias == null) {
                Enumeration<String> enumerationAliases = keyStore.aliases();
                if (enumerationAliases != null) {
                    while (enumerationAliases.hasMoreElements()) {
                        String strNextElement = enumerationAliases.nextElement();
                        if (keyStore.isKeyEntry(strNextElement)) {
                            try {
                                if (this.keystoreKeyAlias != null) {
                                    throw new ParameterException(this.keystoreFile + " contains multiple key entries. --ks-key-alias option must be used to specify which entry to use.");
                                }
                                this.keystoreKeyAlias = strNextElement;
                            } catch (UnrecoverableKeyException e) {
                                e = e;
                                str2 = strNextElement;
                                throw new IOException("Failed to obtain key with alias \"" + str2 + "\" from " + this.keystoreFile + ". Wrong password?", e);
                            }
                        }
                    }
                }
                if (this.keystoreKeyAlias == null) {
                    throw new ParameterException(this.keystoreFile + " does not contain key entries");
                }
            }
            str2 = this.keystoreKeyAlias;
            if (!keyStore.isKeyEntry(str2)) {
                throw new ParameterException(this.keystoreFile + " entry \"" + str2 + "\" does not contain a key");
            }
            String str5 = this.keyPasswordSpec;
            if (str5 != null) {
                keyStoreKey = getKeyStoreKey(keyStore, str2, passwordRetriever.getPasswords(str5, "Key \"" + str2 + "\" password for " + this.name, charsetArr));
            } else {
                try {
                    keyStoreKey = getKeyStoreKey(keyStore, str2, passwords);
                } catch (UnrecoverableKeyException unused) {
                    keyStoreKey = getKeyStoreKey(keyStore, str2, passwordRetriever.getPasswords(PasswordRetriever.SPEC_STDIN, "Key \"" + str2 + "\" password for " + this.name, charsetArr));
                }
            }
            if (keyStoreKey == null) {
                throw new ParameterException(this.keystoreFile + " entry \"" + str2 + "\" does not contain a key");
            }
            if (!(keyStoreKey instanceof PrivateKey)) {
                throw new ParameterException(this.keystoreFile + " entry \"" + str2 + "\" does not contain a private key. It contains a key of algorithm: " + keyStoreKey.getAlgorithm());
            }
            this.privateKey = (PrivateKey) keyStoreKey;
            Certificate[] certificateChain = keyStore.getCertificateChain(str2);
            if (certificateChain == null || certificateChain.length == 0) {
                throw new ParameterException(this.keystoreFile + " entry \"" + str2 + "\" does not contain certificates");
            }
            this.certs = new ArrayList(certificateChain.length);
            for (Certificate certificate : certificateChain) {
                this.certs.add((X509Certificate) certificate);
            }
        } catch (UnrecoverableKeyException e2) {
            e = e2;
            throw new IOException("Failed to obtain key with alias \"" + str2 + "\" from " + this.keystoreFile + ". Wrong password?", e);
        }
    }

    private static byte[] readFully(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            drain(fileInputStream, byteArrayOutputStream);
            fileInputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            }
            throw th;
        }
    }

    public List<X509Certificate> getCerts() {
        return this.certs;
    }

    public String getKeyFile() {
        return this.keyFile;
    }

    public String getKeystoreKeyAlias() {
        return this.keystoreKeyAlias;
    }

    public String getName() {
        return this.name;
    }

    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }

    public SigningCertificateLineage.SignerCapabilities.Builder getSignerCapabilitiesBuilder() {
        return this.signerCapabilitiesBuilder;
    }

    public String getV1SigFileBasename() {
        return this.v1SigFileBasename;
    }

    boolean isEmpty() {
        return this.name == null && this.keystoreFile == null && this.keystoreKeyAlias == null && this.keystorePasswordSpec == null && this.keyPasswordSpec == null && this.passwordCharset == null && this.keystoreType == null && this.keystoreProviderName == null && this.keystoreProviderClass == null && this.keystoreProviderArg == null && this.keyFile == null && this.certFile == null && this.v1SigFileBasename == null && this.privateKey == null && this.certs == null;
    }

    public void loadPrivateKeyAndCerts(PasswordRetriever passwordRetriever) throws Exception {
        if (this.keystoreFile == null) {
            if (this.keyFile == null) {
                throw new ParameterException("KeyStore (--ks) or private key file (--key) must be specified");
            }
            loadPrivateKeyAndCertsFromFiles(passwordRetriever);
        } else {
            if (this.keyFile != null) {
                throw new ParameterException("--ks and --key may not be specified at the same time");
            }
            if (this.certFile != null) {
                throw new ParameterException("--ks and --cert may not be specified at the same time");
            }
            loadPrivateKeyAndCertsFromKeyStore(passwordRetriever);
        }
    }

    public void setCertFile(String str) {
        this.certFile = str;
    }

    public void setKeyFile(String str) {
        this.keyFile = str;
    }

    public void setKeyPasswordSpec(String str) {
        this.keyPasswordSpec = str;
    }

    public void setKeystoreFile(String str) {
        this.keystoreFile = str;
    }

    public void setKeystoreKeyAlias(String str) {
        this.keystoreKeyAlias = str;
    }

    public void setKeystorePasswordSpec(String str) {
        this.keystorePasswordSpec = str;
    }

    public void setKeystoreProviderArg(String str) {
        this.keystoreProviderArg = str;
    }

    public void setKeystoreProviderClass(String str) {
        this.keystoreProviderClass = str;
    }

    public void setKeystoreProviderName(String str) {
        this.keystoreProviderName = str;
    }

    public void setKeystoreType(String str) {
        this.keystoreType = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPasswordCharset(Charset charset) {
        this.passwordCharset = charset;
    }

    public void setV1SigFileBasename(String str) {
        this.v1SigFileBasename = str;
    }
}
