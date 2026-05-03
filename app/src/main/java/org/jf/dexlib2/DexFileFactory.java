package org.jf.dexlib2;

import com.google.common.collect.AbstractC1447;
import com.google.common.collect.C1465;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.OatFile;
import org.jf.dexlib2.dexbacked.ZipDexContainer;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.jf.dexlib2.writer.pool.DexPool;
import org.jf.util.ExceptionWithContext;
import p077.C2927;
import p080.C2971;
import p080.C2980;

/* JADX INFO: loaded from: classes.dex */
public final class DexFileFactory {

    protected static class DexEntryFinder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final MultiDexContainer<? extends DexBackedDexFile> dexContainer;
        private final String filename;

        public DexEntryFinder(String str, MultiDexContainer<? extends DexBackedDexFile> multiDexContainer) {
            this.filename = str;
            this.dexContainer = multiDexContainer;
        }

        public MultiDexContainer.DexEntry<? extends DexBackedDexFile> findEntry(String str, boolean z) throws IOException {
            if (z) {
                try {
                    MultiDexContainer.DexEntry entry = this.dexContainer.getEntry(str);
                    if (entry != null) {
                        return entry;
                    }
                    throw new DexFileNotFoundException("Could not find entry %s in %s.", str, this.filename);
                } catch (DexBackedDexFile.NotADexFile unused) {
                    throw new UnsupportedFileTypeException("Entry %s in %s is not a dex file", str, this.filename);
                }
            }
            ArrayList arrayListM5258 = C1465.m5258();
            ArrayList arrayListM52582 = C1465.m5258();
            ArrayList arrayListM52583 = C1465.m5258();
            ArrayList arrayListM52584 = C1465.m5258();
            for (String str2 : this.dexContainer.getDexEntryNames()) {
                if (DexFileFactory.fullEntryMatch(str2, str)) {
                    arrayListM5258.add(str2);
                    arrayListM52582.add(this.dexContainer.getEntry(str2));
                } else if (DexFileFactory.partialEntryMatch(str2, str)) {
                    arrayListM52583.add(str2);
                    arrayListM52584.add(this.dexContainer.getEntry(str2));
                }
            }
            if (arrayListM52582.size() == 1) {
                try {
                    return (MultiDexContainer.DexEntry) arrayListM52582.get(0);
                } catch (DexBackedDexFile.NotADexFile unused2) {
                    throw new UnsupportedFileTypeException("Entry %s in %s is not a dex file", arrayListM5258.get(0), this.filename);
                }
            }
            if (arrayListM52582.size() > 1) {
                throw new MultipleMatchingDexEntriesException(String.format("Multiple entries in %s match %s: %s", this.filename, str, C2927.m7860(", ").m7864(arrayListM5258)), new Object[0]);
            }
            if (arrayListM52584.size() == 0) {
                throw new DexFileNotFoundException("Could not find a dex entry in %s matching %s", this.filename, str);
            }
            if (arrayListM52584.size() <= 1) {
                return (MultiDexContainer.DexEntry) arrayListM52584.get(0);
            }
            throw new MultipleMatchingDexEntriesException(String.format("Multiple dex entries in %s match %s: %s", this.filename, str, C2927.m7860(", ").m7864(arrayListM52583)), new Object[0]);
        }
    }

    public static class DexFileNotFoundException extends ExceptionWithContext {
        public DexFileNotFoundException(String str, Object... objArr) {
            super(str, objArr);
        }

        public DexFileNotFoundException(Throwable th, String str, Object... objArr) {
            super(th, str, objArr);
        }
    }

    public static class FilenameVdexProvider implements OatFile.VdexProvider {
        private byte[] buf = null;
        private boolean loadedVdex = false;
        private final File vdexFile;

        public FilenameVdexProvider(File file) {
            this.vdexFile = new File(file.getAbsoluteFile().getParentFile(), C2980.m7970(file.getAbsolutePath()) + ".vdex");
        }

        @Override // org.jf.dexlib2.dexbacked.OatFile.VdexProvider
        public byte[] getVdex() {
            File parentFile;
            if (!this.loadedVdex) {
                File file = this.vdexFile;
                if (!file.exists() && (parentFile = file.getParentFile().getParentFile()) != null) {
                    file = new File(parentFile, this.vdexFile.getName());
                }
                if (file.exists()) {
                    try {
                        this.buf = C2971.m7959(new FileInputStream(file));
                    } catch (FileNotFoundException unused) {
                        this.buf = null;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                this.loadedVdex = true;
            }
            return this.buf;
        }
    }

    public static class MultipleMatchingDexEntriesException extends ExceptionWithContext {
        public MultipleMatchingDexEntriesException(String str, Object... objArr) {
            super(String.format(str, objArr), new Object[0]);
        }
    }

    private static class SingletonMultiDexContainer implements MultiDexContainer<DexBackedDexFile> {
        private final DexBackedDexFile dexFile;
        private final String entryName;

        public SingletonMultiDexContainer(String str, DexBackedDexFile dexBackedDexFile) {
            this.entryName = str;
            this.dexFile = dexBackedDexFile;
        }

        @Override // org.jf.dexlib2.iface.MultiDexContainer
        public List<String> getDexEntryNames() {
            return AbstractC1447.m5209(this.entryName);
        }

        @Override // org.jf.dexlib2.iface.MultiDexContainer
        public MultiDexContainer.DexEntry<DexBackedDexFile> getEntry(final String str) {
            if (str.equals(this.entryName)) {
                return new MultiDexContainer.DexEntry<DexBackedDexFile>() { // from class: org.jf.dexlib2.DexFileFactory.SingletonMultiDexContainer.1
                    @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
                    public MultiDexContainer<? extends DexBackedDexFile> getContainer() {
                        return SingletonMultiDexContainer.this;
                    }

                    @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
                    public String getEntryName() {
                        return str;
                    }

                    @Override // org.jf.dexlib2.iface.MultiDexContainer.DexEntry
                    public DexBackedDexFile getDexFile() {
                        return SingletonMultiDexContainer.this.dexFile;
                    }
                };
            }
            return null;
        }
    }

    public static class UnsupportedFileTypeException extends ExceptionWithContext {
        public UnsupportedFileTypeException(String str, Object... objArr) {
            super(String.format(str, objArr), new Object[0]);
        }
    }

    public static class UnsupportedOatVersionException extends ExceptionWithContext {
        public final OatFile oatFile;

        public UnsupportedOatVersionException(OatFile oatFile) {
            super("Unsupported oat version: %d", Integer.valueOf(oatFile.getOatVersion()));
            this.oatFile = oatFile;
        }
    }

    private DexFileFactory() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean fullEntryMatch(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.charAt(0) == '/') {
            str = str.substring(1);
        }
        if (str2.charAt(0) == '/') {
            str2 = str2.substring(1);
        }
        return str.equals(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[Catch: all -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x002f, blocks: (B:8:0x001e, B:13:0x0031, B:16:0x0042, B:20:0x004f, B:24:0x0059, B:25:0x005e), top: B:32:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.jf.dexlib2.iface.MultiDexContainer<? extends org.jf.dexlib2.dexbacked.DexBackedDexFile> loadDexContainer(java.io.File r6, org.jf.dexlib2.Opcodes r7) throws java.io.IOException {
        /*
            r0 = 0
            r1 = 1
            boolean r2 = r6.exists()
            if (r2 == 0) goto L76
            org.jf.dexlib2.dexbacked.ZipDexContainer r2 = new org.jf.dexlib2.dexbacked.ZipDexContainer
            r2.<init>(r6, r7)
            boolean r3 = r2.isZipFile()
            if (r3 == 0) goto L14
            return r2
        L14:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream
            java.io.FileInputStream r3 = new java.io.FileInputStream
            r3.<init>(r6)
            r2.<init>(r3)
            org.jf.dexlib2.dexbacked.DexBackedDexFile r3 = org.jf.dexlib2.dexbacked.DexBackedDexFile.fromInputStream(r7, r2)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile -> L31
            org.jf.dexlib2.DexFileFactory$SingletonMultiDexContainer r4 = new org.jf.dexlib2.DexFileFactory$SingletonMultiDexContainer     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile -> L31
            java.lang.String r5 = r6.getPath()     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile -> L31
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile -> L31
            r2.close()
            return r4
        L2f:
            r6 = move-exception
            goto L5f
        L31:
            org.jf.dexlib2.dexbacked.DexBackedOdexFile r7 = org.jf.dexlib2.dexbacked.DexBackedOdexFile.fromInputStream(r7, r2)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile -> L42
            org.jf.dexlib2.DexFileFactory$SingletonMultiDexContainer r3 = new org.jf.dexlib2.DexFileFactory$SingletonMultiDexContainer     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile -> L42
            java.lang.String r4 = r6.getPath()     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile -> L42
            r3.<init>(r4, r7)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile -> L42
            r2.close()
            return r3
        L42:
            org.jf.dexlib2.DexFileFactory$FilenameVdexProvider r7 = new org.jf.dexlib2.DexFileFactory$FilenameVdexProvider     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L4c
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L4c
            org.jf.dexlib2.dexbacked.OatFile r7 = org.jf.dexlib2.dexbacked.OatFile.fromInputStream(r2, r7)     // Catch: java.lang.Throwable -> L2f org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L4c
            goto L4d
        L4c:
            r7 = 0
        L4d:
            if (r7 == 0) goto L63
            int r6 = r7.isSupportedVersion()     // Catch: java.lang.Throwable -> L2f
            if (r6 == 0) goto L59
            r2.close()
            return r7
        L59:
            org.jf.dexlib2.DexFileFactory$UnsupportedOatVersionException r6 = new org.jf.dexlib2.DexFileFactory$UnsupportedOatVersionException     // Catch: java.lang.Throwable -> L2f
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L2f
            throw r6     // Catch: java.lang.Throwable -> L2f
        L5f:
            r2.close()
            throw r6
        L63:
            r2.close()
            org.jf.dexlib2.DexFileFactory$UnsupportedFileTypeException r7 = new org.jf.dexlib2.DexFileFactory$UnsupportedFileTypeException
            java.lang.String r6 = r6.getPath()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r6
            java.lang.String r6 = "%s is not an apk, dex, odex or oat file."
            r7.<init>(r6, r1)
            throw r7
        L76:
            org.jf.dexlib2.DexFileFactory$DexFileNotFoundException r7 = new org.jf.dexlib2.DexFileFactory$DexFileNotFoundException
            java.lang.String r6 = r6.getName()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r6
            java.lang.String r6 = "%s does not exist"
            r7.<init>(r6, r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.DexFileFactory.loadDexContainer(java.io.File, org.jf.dexlib2.Opcodes):org.jf.dexlib2.iface.MultiDexContainer");
    }

    public static MultiDexContainer.DexEntry<? extends DexBackedDexFile> loadDexEntry(File file, String str, boolean z, Opcodes opcodes) throws IOException {
        OatFile oatFileFromInputStream;
        if (!file.exists()) {
            throw new DexFileNotFoundException("Container file %s does not exist", file.getName());
        }
        try {
            return new DexEntryFinder(file.getPath(), new ZipDexContainer(file, opcodes)).findEntry(str, z);
        } catch (ZipDexContainer.NotAZipFileException unused) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                try {
                    oatFileFromInputStream = OatFile.fromInputStream(bufferedInputStream, new FilenameVdexProvider(file));
                } finally {
                    bufferedInputStream.close();
                }
            } catch (OatFile.NotAnOatFileException unused2) {
                oatFileFromInputStream = null;
            }
            if (oatFileFromInputStream == null) {
                bufferedInputStream.close();
                throw new UnsupportedFileTypeException("%s is not an apk or oat file.", file.getPath());
            }
            if (oatFileFromInputStream.isSupportedVersion() == 0) {
                throw new UnsupportedOatVersionException(oatFileFromInputStream);
            }
            if (oatFileFromInputStream.getDexFiles().size() != 0) {
                return new DexEntryFinder(file.getPath(), oatFileFromInputStream).findEntry(str, z);
            }
            throw new DexFileNotFoundException("Oat file %s contains no dex files", file.getName());
        }
    }

    public static DexBackedDexFile loadDexFile(String str, Opcodes opcodes) throws IOException {
        return loadDexFile(new File(str), opcodes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean partialEntryMatch(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (!str.endsWith(str2)) {
            return false;
        }
        char cCharAt = str.charAt((str.length() - str2.length()) - 1);
        char cCharAt2 = str2.charAt(0);
        return cCharAt2 == ':' || cCharAt2 == '/' || cCharAt2 == '!' || cCharAt == ':' || cCharAt == '/' || cCharAt == '!';
    }

    public static void writeDexFile(String str, DexFile dexFile) throws IOException {
        DexPool.writeTo(str, dexFile);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #1 {all -> 0x0035, blocks: (B:7:0x002d, B:12:0x0037, B:15:0x003f, B:19:0x004c, B:21:0x0052, B:23:0x005c, B:26:0x0066, B:27:0x0075, B:28:0x0076, B:29:0x007b), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.jf.dexlib2.dexbacked.DexBackedDexFile loadDexFile(java.io.File r5, org.jf.dexlib2.Opcodes r6) throws java.io.IOException {
        /*
            r0 = 0
            r1 = 1
            boolean r2 = r5.exists()
            if (r2 == 0) goto L93
            org.jf.dexlib2.dexbacked.ZipDexContainer r2 = new org.jf.dexlib2.dexbacked.ZipDexContainer     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            r2.<init>(r5, r6)     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            org.jf.dexlib2.DexFileFactory$DexEntryFinder r3 = new org.jf.dexlib2.DexFileFactory$DexEntryFinder     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            java.lang.String r4 = r5.getPath()     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            r3.<init>(r4, r2)     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            java.lang.String r2 = "classes.dex"
            org.jf.dexlib2.iface.MultiDexContainer$DexEntry r2 = r3.findEntry(r2, r1)     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            org.jf.dexlib2.iface.DexFile r2 = r2.getDexFile()     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            org.jf.dexlib2.dexbacked.DexBackedDexFile r2 = (org.jf.dexlib2.dexbacked.DexBackedDexFile) r2     // Catch: org.jf.dexlib2.dexbacked.ZipDexContainer.NotAZipFileException -> L23
            return r2
        L23:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream
            java.io.FileInputStream r3 = new java.io.FileInputStream
            r3.<init>(r5)
            r2.<init>(r3)
            org.jf.dexlib2.dexbacked.DexBackedDexFile r5 = org.jf.dexlib2.dexbacked.DexBackedDexFile.fromInputStream(r6, r2)     // Catch: java.lang.Throwable -> L35 org.jf.dexlib2.dexbacked.DexBackedDexFile.NotADexFile -> L37
            r2.close()
            return r5
        L35:
            r5 = move-exception
            goto L7c
        L37:
            org.jf.dexlib2.dexbacked.DexBackedOdexFile r5 = org.jf.dexlib2.dexbacked.DexBackedOdexFile.fromInputStream(r6, r2)     // Catch: java.lang.Throwable -> L35 org.jf.dexlib2.dexbacked.DexBackedOdexFile.NotAnOdexFile -> L3f
            r2.close()
            return r5
        L3f:
            org.jf.dexlib2.DexFileFactory$FilenameVdexProvider r6 = new org.jf.dexlib2.DexFileFactory$FilenameVdexProvider     // Catch: java.lang.Throwable -> L35 org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L49
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L35 org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L49
            org.jf.dexlib2.dexbacked.OatFile r6 = org.jf.dexlib2.dexbacked.OatFile.fromInputStream(r2, r6)     // Catch: java.lang.Throwable -> L35 org.jf.dexlib2.dexbacked.OatFile.NotAnOatFileException -> L49
            goto L4a
        L49:
            r6 = 0
        L4a:
            if (r6 == 0) goto L80
            int r3 = r6.isSupportedVersion()     // Catch: java.lang.Throwable -> L35
            if (r3 == 0) goto L76
            java.util.List r6 = r6.getDexFiles()     // Catch: java.lang.Throwable -> L35
            int r3 = r6.size()     // Catch: java.lang.Throwable -> L35
            if (r3 == 0) goto L66
            java.lang.Object r5 = r6.get(r0)     // Catch: java.lang.Throwable -> L35
            org.jf.dexlib2.dexbacked.DexBackedDexFile r5 = (org.jf.dexlib2.dexbacked.DexBackedDexFile) r5     // Catch: java.lang.Throwable -> L35
            r2.close()
            return r5
        L66:
            org.jf.dexlib2.DexFileFactory$DexFileNotFoundException r6 = new org.jf.dexlib2.DexFileFactory$DexFileNotFoundException     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = "Oat file %s contains no dex files"
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L35
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L35
            r1[r0] = r5     // Catch: java.lang.Throwable -> L35
            r6.<init>(r3, r1)     // Catch: java.lang.Throwable -> L35
            throw r6     // Catch: java.lang.Throwable -> L35
        L76:
            org.jf.dexlib2.DexFileFactory$UnsupportedOatVersionException r5 = new org.jf.dexlib2.DexFileFactory$UnsupportedOatVersionException     // Catch: java.lang.Throwable -> L35
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L35
            throw r5     // Catch: java.lang.Throwable -> L35
        L7c:
            r2.close()
            throw r5
        L80:
            r2.close()
            org.jf.dexlib2.DexFileFactory$UnsupportedFileTypeException r6 = new org.jf.dexlib2.DexFileFactory$UnsupportedFileTypeException
            java.lang.String r5 = r5.getPath()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r5
            java.lang.String r5 = "%s is not an apk, dex, odex or oat file."
            r6.<init>(r5, r1)
            throw r6
        L93:
            org.jf.dexlib2.DexFileFactory$DexFileNotFoundException r6 = new org.jf.dexlib2.DexFileFactory$DexFileNotFoundException
            java.lang.String r5 = r5.getName()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r5
            java.lang.String r5 = "%s does not exist"
            r6.<init>(r5, r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jf.dexlib2.DexFileFactory.loadDexFile(java.io.File, org.jf.dexlib2.Opcodes):org.jf.dexlib2.dexbacked.DexBackedDexFile");
    }
}
