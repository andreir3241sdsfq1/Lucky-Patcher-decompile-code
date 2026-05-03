package com.android.apksigner;

import com.android.apksig.ApkSigner;
import com.android.apksig.SigningCertificateLineage;
import com.android.apksig.apk.ApkFormatException;
import com.android.apksig.util.DataSources;
import com.android.apksigner.OptionsParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.security.interfaces.DSAKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.util.Arrays;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class ApkSignerTool {
    private static final String HELP_PAGE_GENERAL = "help.txt";
    private static final String HELP_PAGE_LINEAGE = "help_lineage.txt";
    private static final String HELP_PAGE_ROTATE = "help_rotate.txt";
    private static final String HELP_PAGE_SIGN = "help_sign.txt";
    private static final String HELP_PAGE_VERIFY = "help_verify.txt";
    private static final String VERSION = "0.9";
    public static final int ZIP_MAGIC = 67324752;
    private static MessageDigest md5;
    private static MessageDigest sha1;
    private static MessageDigest sha256;

    private static class ProviderInstallSpec {
        String className;
        String constructorParam;
        Integer position;

        private ProviderInstallSpec() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void installProvider() throws Exception {
            String str = this.className;
            if (str == null) {
                throw new ParameterException("JCA Provider class name (--provider-class) must be specified");
            }
            Class<?> cls = Class.forName(str);
            if (!Provider.class.isAssignableFrom(cls)) {
                throw new ParameterException("JCA Provider class " + cls + " not subclass of " + Provider.class.getName());
            }
            Provider provider = this.constructorParam != null ? (Provider) cls.getConstructor(String.class).newInstance(this.constructorParam) : (Provider) cls.getConstructor(null).newInstance(null);
            Integer num = this.position;
            if (num == null) {
                Security.addProvider(provider);
            } else {
                Security.insertProviderAt(provider, num.intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isEmpty() {
            return this.className == null && this.constructorParam == null && this.position == null;
        }
    }

    private static SigningCertificateLineage getLineageFromInputFile(File file) throws ParameterException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, InternalZipConstants.READ_MODE);
            try {
                if (randomAccessFile.length() < 4) {
                    throw new ParameterException("The input file is not a valid lineage file.");
                }
                int i = DataSources.asDataSource(randomAccessFile).getByteBuffer(0L, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
                if (i == 1056913873) {
                    SigningCertificateLineage fromFile = SigningCertificateLineage.readFromFile(file);
                    randomAccessFile.close();
                    return fromFile;
                }
                if (i != 67324752) {
                    throw new ParameterException("The input file is not a valid lineage file.");
                }
                SigningCertificateLineage fromApkFile = SigningCertificateLineage.readFromApkFile(file);
                randomAccessFile.close();
                return fromApkFile;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (ApkFormatException | IOException | IllegalArgumentException e) {
            throw new ParameterException(e.getMessage());
        }
    }

    public static ApkSigner.SignerConfig getSignerConfig(SignerParams signerParams, PasswordRetriever passwordRetriever) {
        String name;
        try {
            signerParams.loadPrivateKeyAndCerts(passwordRetriever);
            if (signerParams.getV1SigFileBasename() != null) {
                name = signerParams.getV1SigFileBasename();
            } else if (signerParams.getKeystoreKeyAlias() != null) {
                name = signerParams.getKeystoreKeyAlias();
            } else {
                if (signerParams.getKeyFile() == null) {
                    throw new RuntimeException("Neither KeyStore key alias nor private key file available");
                }
                name = new File(signerParams.getKeyFile()).getName();
                int iIndexOf = name.indexOf(46);
                if (iIndexOf != -1) {
                    name = name.substring(0, iIndexOf);
                }
            }
            return new ApkSigner.SignerConfig.Builder(name, signerParams.getPrivateKey(), signerParams.getCerts()).build();
        } catch (ParameterException e) {
            System.err.println("Failed to load signer \"" + signerParams.getName() + "\": " + e.getMessage());
            System.exit(2);
            return null;
        } catch (Exception e2) {
            System.err.println("Failed to load signer \"" + signerParams.getName() + "\"");
            e2.printStackTrace();
            System.exit(2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        printUsage(com.android.apksigner.ApkSignerTool.HELP_PAGE_LINEAGE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void lineage(java.lang.String[] r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksigner.ApkSignerTool.lineage(java.lang.String[]):void");
    }

    private static void loadPrivateKeyAndCerts(SignerParams signerParams, PasswordRetriever passwordRetriever) throws ParameterException {
        try {
            signerParams.loadPrivateKeyAndCerts(passwordRetriever);
            if (signerParams.getKeystoreKeyAlias() != null) {
                signerParams.setName(signerParams.getKeystoreKeyAlias());
                return;
            }
            if (signerParams.getKeyFile() == null) {
                throw new RuntimeException("Neither KeyStore key alias nor private key file available for " + signerParams.getName());
            }
            String name = new File(signerParams.getKeyFile()).getName();
            int iIndexOf = name.indexOf(46);
            if (iIndexOf == -1) {
                signerParams.setName(name);
            } else {
                signerParams.setName(name.substring(0, iIndexOf));
            }
        } catch (ParameterException e) {
            throw new ParameterException("Failed to load signer \"" + signerParams.getName() + "\":" + e.getMessage());
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ParameterException("Failed to load signer \"" + signerParams.getName() + "\"");
        }
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0 || "--help".equals(strArr[0]) || "-h".equals(strArr[0])) {
            printUsage(HELP_PAGE_GENERAL);
            return;
        }
        if ("--version".equals(strArr[0])) {
            System.out.println(VERSION);
            return;
        }
        String str = strArr[0];
        try {
            if ("sign".equals(str)) {
                sign((String[]) Arrays.copyOfRange(strArr, 1, strArr.length));
                return;
            }
            if ("verify".equals(str)) {
                verify((String[]) Arrays.copyOfRange(strArr, 1, strArr.length));
                return;
            }
            if ("rotate".equals(str)) {
                rotate((String[]) Arrays.copyOfRange(strArr, 1, strArr.length));
                return;
            }
            if ("lineage".equals(str)) {
                lineage((String[]) Arrays.copyOfRange(strArr, 1, strArr.length));
                return;
            }
            if ("help".equals(str)) {
                printUsage(HELP_PAGE_GENERAL);
                return;
            }
            if ("version".equals(str)) {
                System.out.println(VERSION);
                return;
            }
            throw new ParameterException("Unsupported command: " + str + ". See --help for supported commands");
        } catch (OptionsParser.OptionsException e) {
            e = e;
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (ParameterException e2) {
            e = e2;
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    public static void printCapabilities(SigningCertificateLineage.SignerCapabilities signerCapabilities) {
        PrintStream printStream = System.out;
        printStream.println("Has installed data capability: " + signerCapabilities.hasInstalledData());
        printStream.println("Has shared UID capability    : " + signerCapabilities.hasSharedUid());
        printStream.println("Has permission capability    : " + signerCapabilities.hasPermission());
        printStream.println("Has rollback capability      : " + signerCapabilities.hasRollback());
        printStream.println("Has auth capability          : " + signerCapabilities.hasAuth());
    }

    public static void printCertificate(X509Certificate x509Certificate, String str, boolean z) throws NoSuchAlgorithmException, CertificateEncodingException {
        DSAParams params;
        if (x509Certificate == null) {
            throw new NullPointerException("cert == null");
        }
        if (sha256 == null || sha1 == null || md5 == null) {
            sha256 = MessageDigest.getInstance("SHA-256");
            sha1 = MessageDigest.getInstance("SHA-1");
            md5 = MessageDigest.getInstance("MD5");
        }
        PrintStream printStream = System.out;
        printStream.println(str + " certificate DN: " + x509Certificate.getSubjectDN());
        byte[] encoded = x509Certificate.getEncoded();
        printStream.println(str + " certificate SHA-256 digest: " + HexEncoding.encode(sha256.digest(encoded)));
        printStream.println(str + " certificate SHA-1 digest: " + HexEncoding.encode(sha1.digest(encoded)));
        printStream.println(str + " certificate MD5 digest: " + HexEncoding.encode(md5.digest(encoded)));
        if (z) {
            PublicKey publicKey = x509Certificate.getPublicKey();
            printStream.println(str + " key algorithm: " + publicKey.getAlgorithm());
            int iBitLength = publicKey instanceof RSAKey ? ((RSAKey) publicKey).getModulus().bitLength() : publicKey instanceof ECKey ? ((ECKey) publicKey).getParams().getOrder().bitLength() : (!(publicKey instanceof DSAKey) || (params = ((DSAKey) publicKey).getParams()) == null) ? -1 : params.getP().bitLength();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" key size (bits): ");
            sb.append(iBitLength != -1 ? String.valueOf(iBitLength) : "n/a");
            printStream.println(sb.toString());
            byte[] encoded2 = publicKey.getEncoded();
            printStream.println(str + " public key SHA-256 digest: " + HexEncoding.encode(sha256.digest(encoded2)));
            printStream.println(str + " public key SHA-1 digest: " + HexEncoding.encode(sha1.digest(encoded2)));
            printStream.println(str + " public key MD5 digest: " + HexEncoding.encode(md5.digest(encoded2)));
        }
    }

    private static void printUsage(String str) throws IllegalAccessException, InvocationTargetException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(ApkSignerTool.class.getResourceAsStream(str), "UTF-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return;
                    }
                    System.out.println(line);
                } finally {
                }
            }
        } catch (IOException unused) {
            throw new RuntimeException("Failed to read " + str + " resource");
        }
    }

    private static SignerParams processSignerParams(OptionsParser optionsParser) throws ParameterException, OptionsParser.OptionsException {
        SignerParams signerParams = new SignerParams();
        while (true) {
            String strNextOption = optionsParser.nextOption();
            if (strNextOption != null) {
                if (!"ks".equals(strNextOption)) {
                    if (!"ks-key-alias".equals(strNextOption)) {
                        if (!"ks-pass".equals(strNextOption)) {
                            if (!"key-pass".equals(strNextOption)) {
                                if (!"pass-encoding".equals(strNextOption)) {
                                    if (!"ks-type".equals(strNextOption)) {
                                        if (!"ks-provider-name".equals(strNextOption)) {
                                            if (!"ks-provider-class".equals(strNextOption)) {
                                                if (!"ks-provider-arg".equals(strNextOption)) {
                                                    if (!"key".equals(strNextOption)) {
                                                        if (!"cert".equals(strNextOption)) {
                                                            if (!"set-installed-data".equals(strNextOption)) {
                                                                if (!"set-shared-uid".equals(strNextOption)) {
                                                                    if (!"set-permission".equals(strNextOption)) {
                                                                        if (!"set-rollback".equals(strNextOption)) {
                                                                            if (!"set-auth".equals(strNextOption)) {
                                                                                optionsParser.putOption();
                                                                                break;
                                                                            }
                                                                            signerParams.getSignerCapabilitiesBuilder().setAuth(optionsParser.getOptionalBooleanValue(true));
                                                                        } else {
                                                                            signerParams.getSignerCapabilitiesBuilder().setRollback(optionsParser.getOptionalBooleanValue(true));
                                                                        }
                                                                    } else {
                                                                        signerParams.getSignerCapabilitiesBuilder().setPermission(optionsParser.getOptionalBooleanValue(true));
                                                                    }
                                                                } else {
                                                                    signerParams.getSignerCapabilitiesBuilder().setSharedUid(optionsParser.getOptionalBooleanValue(true));
                                                                }
                                                            } else {
                                                                signerParams.getSignerCapabilitiesBuilder().setInstalledData(optionsParser.getOptionalBooleanValue(true));
                                                            }
                                                        } else {
                                                            signerParams.setCertFile(optionsParser.getRequiredValue("Certificate file"));
                                                        }
                                                    } else {
                                                        signerParams.setKeyFile(optionsParser.getRequiredValue("Private key file"));
                                                    }
                                                } else {
                                                    signerParams.setKeystoreProviderArg(optionsParser.getRequiredValue("JCA KeyStore Provider constructor argument"));
                                                }
                                            } else {
                                                signerParams.setKeystoreProviderClass(optionsParser.getRequiredValue("JCA KeyStore Provider class name"));
                                            }
                                        } else {
                                            signerParams.setKeystoreProviderName(optionsParser.getRequiredValue("JCA KeyStore Provider name"));
                                        }
                                    } else {
                                        signerParams.setKeystoreType(optionsParser.getRequiredValue("KeyStore type"));
                                    }
                                } else {
                                    String requiredValue = optionsParser.getRequiredValue("Password character encoding");
                                    try {
                                        signerParams.setPasswordCharset(PasswordRetriever.getCharsetByName(requiredValue));
                                    } catch (IllegalArgumentException unused) {
                                        throw new ParameterException("Unsupported password character encoding requested using --pass-encoding: " + requiredValue);
                                    }
                                }
                            } else {
                                signerParams.setKeyPasswordSpec(optionsParser.getRequiredValue("Key password"));
                            }
                        } else {
                            signerParams.setKeystorePasswordSpec(optionsParser.getRequiredValue("KeyStore password"));
                        }
                    } else {
                        signerParams.setKeystoreKeyAlias(optionsParser.getRequiredValue("KeyStore key alias"));
                    }
                } else {
                    signerParams.setKeystoreFile(optionsParser.getRequiredValue("KeyStore file"));
                }
            } else {
                break;
            }
        }
        if (signerParams.isEmpty()) {
            throw new ParameterException("Signer specified without arguments");
        }
        return signerParams;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0114, code lost:
    
        printUsage(com.android.apksigner.ApkSignerTool.HELP_PAGE_ROTATE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0117, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void rotate(java.lang.String[] r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksigner.ApkSignerTool.rotate(java.lang.String[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x02d7, code lost:
    
        printUsage(com.android.apksigner.ApkSignerTool.HELP_PAGE_SIGN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02da, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void sign(java.lang.String[] r27) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksigner.ApkSignerTool.sign(java.lang.String[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        printUsage(com.android.apksigner.ApkSignerTool.HELP_PAGE_VERIFY);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void verify(java.lang.String[] r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksigner.ApkSignerTool.verify(java.lang.String[]):void");
    }
}
