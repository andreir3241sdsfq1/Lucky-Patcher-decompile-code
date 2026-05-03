package com.android.apksig.internal.zip;

import com.android.apksig.internal.util.ByteBufferSink;
import com.android.apksig.util.DataSink;
import com.android.apksig.util.DataSource;
import com.android.apksig.zip.ZipFormatException;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class LocalFileRecord {
    private static final int COMPRESSED_SIZE_OFFSET = 18;
    private static final int CRC32_OFFSET = 14;
    private static final int DATA_DESCRIPTOR_SIGNATURE = 134695760;
    private static final int DATA_DESCRIPTOR_SIZE_BYTES_WITHOUT_SIGNATURE = 12;
    private static final ByteBuffer EMPTY_BYTE_BUFFER = ByteBuffer.allocate(0);
    private static final int EXTRA_LENGTH_OFFSET = 28;
    private static final int GP_FLAGS_OFFSET = 6;
    private static final int HEADER_SIZE_BYTES = 30;
    private static final int NAME_LENGTH_OFFSET = 26;
    private static final int NAME_OFFSET = 30;
    private static final int RECORD_SIGNATURE = 67324752;
    private static final int UNCOMPRESSED_SIZE_OFFSET = 22;
    private final boolean mDataCompressed;
    private final long mDataSize;
    private final int mDataStartOffset;
    private final ByteBuffer mExtra;
    private final String mName;
    private final int mNameSizeBytes;
    private final long mSize;
    private final long mStartOffsetInArchive;
    private final long mUncompressedDataSize;

    private static class InflateSinkAdapter implements DataSink, Closeable {
        private boolean mClosed;
        private final DataSink mDelegate;
        private Inflater mInflater;
        private byte[] mInputBuffer;
        private byte[] mOutputBuffer;
        private long mOutputByteCount;

        private void checkNotClosed() {
            if (this.mClosed) {
                throw new IllegalStateException("Closed");
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mClosed = true;
            this.mInputBuffer = null;
            this.mOutputBuffer = null;
            Inflater inflater = this.mInflater;
            if (inflater != null) {
                inflater.end();
                this.mInflater = null;
            }
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(byte[] bArr, int i, int i2) throws IOException {
            checkNotClosed();
            this.mInflater.setInput(bArr, i, i2);
            if (this.mOutputBuffer == null) {
                this.mOutputBuffer = new byte[65536];
            }
            while (!this.mInflater.finished()) {
                try {
                    int iInflate = this.mInflater.inflate(this.mOutputBuffer);
                    if (iInflate == 0) {
                        return;
                    }
                    this.mDelegate.consume(this.mOutputBuffer, 0, iInflate);
                    this.mOutputByteCount += (long) iInflate;
                } catch (DataFormatException e) {
                    throw new IOException("Failed to inflate data", e);
                }
            }
        }

        public long getOutputByteCount() {
            return this.mOutputByteCount;
        }

        private InflateSinkAdapter(DataSink dataSink) {
            this.mInflater = new Inflater(true);
            this.mDelegate = dataSink;
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(ByteBuffer byteBuffer) throws IOException {
            checkNotClosed();
            if (byteBuffer.hasArray()) {
                consume(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
                byteBuffer.position(byteBuffer.limit());
                return;
            }
            if (this.mInputBuffer == null) {
                this.mInputBuffer = new byte[65536];
            }
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.mInputBuffer.length);
                byteBuffer.get(this.mInputBuffer, 0, iMin);
                consume(this.mInputBuffer, 0, iMin);
            }
        }
    }

    private LocalFileRecord(String str, int i, ByteBuffer byteBuffer, long j, long j2, int i2, long j3, boolean z, long j4) {
        this.mName = str;
        this.mNameSizeBytes = i;
        this.mExtra = byteBuffer;
        this.mStartOffsetInArchive = j;
        this.mSize = j2;
        this.mDataStartOffset = i2;
        this.mDataSize = j3;
        this.mDataCompressed = z;
        this.mUncompressedDataSize = j4;
    }

    public static LocalFileRecord getRecord(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j) throws IOException, ZipFormatException {
        return getRecord(dataSource, centralDirectoryRecord, j, true, true);
    }

    public static byte[] getUncompressedData(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j) throws IllegalAccessException, IOException, ZipFormatException, InvocationTargetException {
        if (centralDirectoryRecord.getUncompressedSize() <= 2147483647L) {
            byte[] bArr = new byte[(int) centralDirectoryRecord.getUncompressedSize()];
            outputUncompressedData(dataSource, centralDirectoryRecord, j, new ByteBufferSink(ByteBuffer.wrap(bArr)));
            return bArr;
        }
        throw new IOException(centralDirectoryRecord.getName() + " too large: " + centralDirectoryRecord.getUncompressedSize());
    }

    public static long outputRecordWithDeflateCompressedData(String str, int i, int i2, byte[] bArr, long j, long j2, DataSink dataSink) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 30);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(67324752);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, 20);
        byteBufferAllocate.putShort(ZipUtils.GP_FLAG_EFS);
        byteBufferAllocate.putShort((short) 8);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, i);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, i2);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, j);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, bArr.length);
        ZipUtils.putUnsignedInt32(byteBufferAllocate, j2);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, bytes.length);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, 0);
        byteBufferAllocate.put(bytes);
        if (byteBufferAllocate.hasRemaining()) {
            throw new RuntimeException("pos: " + byteBufferAllocate.position() + ", limit: " + byteBufferAllocate.limit());
        }
        byteBufferAllocate.flip();
        long jRemaining = byteBufferAllocate.remaining();
        dataSink.consume(byteBufferAllocate);
        long length = jRemaining + ((long) bArr.length);
        dataSink.consume(bArr, 0, bArr.length);
        return length;
    }

    public int getDataStartOffsetInRecord() {
        return this.mDataStartOffset;
    }

    public ByteBuffer getExtra() {
        return this.mExtra.capacity() > 0 ? this.mExtra.slice() : this.mExtra;
    }

    public int getExtraFieldStartOffsetInsideRecord() {
        return this.mNameSizeBytes + 30;
    }

    public String getName() {
        return this.mName;
    }

    public long getSize() {
        return this.mSize;
    }

    public long getStartOffsetInArchive() {
        return this.mStartOffsetInArchive;
    }

    public boolean isDataCompressed() {
        return this.mDataCompressed;
    }

    public long outputRecord(DataSource dataSource, DataSink dataSink) throws IOException {
        long size = getSize();
        dataSource.feed(getStartOffsetInArchive(), size, dataSink);
        return size;
    }

    public long outputRecordWithModifiedExtra(DataSource dataSource, ByteBuffer byteBuffer, DataSink dataSink) throws IOException {
        long startOffsetInArchive = getStartOffsetInArchive();
        int extraFieldStartOffsetInsideRecord = getExtraFieldStartOffsetInsideRecord();
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(extraFieldStartOffsetInsideRecord + iRemaining);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        dataSource.copyTo(startOffsetInArchive, extraFieldStartOffsetInsideRecord, byteBufferAllocate);
        byteBufferAllocate.put(byteBuffer.slice());
        byteBufferAllocate.flip();
        ZipUtils.setUnsignedInt16(byteBufferAllocate, 28, iRemaining);
        long jRemaining = byteBufferAllocate.remaining();
        dataSink.consume(byteBufferAllocate);
        long size = getSize();
        int i = this.mDataStartOffset;
        long j = size - ((long) i);
        dataSource.feed(startOffsetInArchive + ((long) i), j, dataSink);
        return jRemaining + j;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[Catch: IOException -> 0x0088, TryCatch #0 {IOException -> 0x0088, blocks: (B:3:0x0007, B:28:0x008b, B:21:0x0062, B:23:0x006a, B:24:0x0087, B:27:0x008a, B:5:0x000b, B:9:0x0022, B:20:0x0061, B:19:0x005e), top: B:36:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[Catch: IOException -> 0x0088, TryCatch #0 {IOException -> 0x0088, blocks: (B:3:0x0007, B:28:0x008b, B:21:0x0062, B:23:0x006a, B:24:0x0087, B:27:0x008a, B:5:0x000b, B:9:0x0022, B:20:0x0061, B:19:0x005e), top: B:36:0x0007, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void outputUncompressedData(com.android.apksig.util.DataSource r11, com.android.apksig.util.DataSink r12) throws java.lang.IllegalAccessException, java.io.IOException, com.android.apksig.zip.ZipFormatException, java.lang.reflect.InvocationTargetException {
        /*
            r10 = this;
            long r0 = r10.mStartOffsetInArchive
            int r2 = r10.mDataStartOffset
            long r2 = (long) r2
            long r5 = r0 + r2
            boolean r0 = r10.mDataCompressed     // Catch: java.io.IOException -> L88
            if (r0 == 0) goto L8b
            com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter r0 = new com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter     // Catch: java.io.IOException -> L26
            r1 = 0
            r0.<init>(r12)     // Catch: java.io.IOException -> L26
            long r7 = r10.mDataSize     // Catch: java.lang.Throwable -> L58
            r4 = r11
            r9 = r0
            r4.feed(r5, r7, r9)     // Catch: java.lang.Throwable -> L58
            long r11 = r0.getOutputByteCount()     // Catch: java.lang.Throwable -> L58
            long r1 = r10.mUncompressedDataSize     // Catch: java.lang.Throwable -> L58
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 != 0) goto L28
            r0.close()     // Catch: java.io.IOException -> L26
            goto L92
        L26:
            r11 = move-exception
            goto L62
        L28:
            com.android.apksig.zip.ZipFormatException r1 = new com.android.apksig.zip.ZipFormatException     // Catch: java.lang.Throwable -> L58
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = "Unexpected size of uncompressed data of "
            r2.append(r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = r10.mName     // Catch: java.lang.Throwable -> L58
            r2.append(r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = ". Expected: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L58
            long r3 = r10.mUncompressedDataSize     // Catch: java.lang.Throwable -> L58
            r2.append(r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = " bytes, actual: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L58
            r2.append(r11)     // Catch: java.lang.Throwable -> L58
            java.lang.String r11 = " bytes"
            r2.append(r11)     // Catch: java.lang.Throwable -> L58
            java.lang.String r11 = r2.toString()     // Catch: java.lang.Throwable -> L58
            r1.<init>(r11)     // Catch: java.lang.Throwable -> L58
            throw r1     // Catch: java.lang.Throwable -> L58
        L58:
            r11 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L5d
            goto L61
        L5d:
            r12 = move-exception
            p137.C4428.m9917(r11, r12)     // Catch: java.io.IOException -> L26
        L61:
            throw r11     // Catch: java.io.IOException -> L26
        L62:
            java.lang.Throwable r12 = r11.getCause()     // Catch: java.io.IOException -> L88
            boolean r12 = r12 instanceof java.util.zip.DataFormatException     // Catch: java.io.IOException -> L88
            if (r12 == 0) goto L8a
            com.android.apksig.zip.ZipFormatException r12 = new com.android.apksig.zip.ZipFormatException     // Catch: java.io.IOException -> L88
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L88
            r0.<init>()     // Catch: java.io.IOException -> L88
            java.lang.String r1 = "Data of entry "
            r0.append(r1)     // Catch: java.io.IOException -> L88
            java.lang.String r1 = r10.mName     // Catch: java.io.IOException -> L88
            r0.append(r1)     // Catch: java.io.IOException -> L88
            java.lang.String r1 = " malformed"
            r0.append(r1)     // Catch: java.io.IOException -> L88
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L88
            r12.<init>(r0, r11)     // Catch: java.io.IOException -> L88
            throw r12     // Catch: java.io.IOException -> L88
        L88:
            r11 = move-exception
            goto L93
        L8a:
            throw r11     // Catch: java.io.IOException -> L88
        L8b:
            long r7 = r10.mDataSize     // Catch: java.io.IOException -> L88
            r4 = r11
            r9 = r12
            r4.feed(r5, r7, r9)     // Catch: java.io.IOException -> L88
        L92:
            return
        L93:
            java.io.IOException r12 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Failed to read data of "
            r0.append(r1)
            boolean r1 = r10.mDataCompressed
            if (r1 == 0) goto La6
            java.lang.String r1 = "compressed"
            goto La8
        La6:
            java.lang.String r1 = "uncompressed"
        La8:
            r0.append(r1)
            java.lang.String r1 = " entry "
            r0.append(r1)
            java.lang.String r1 = r10.mName
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.<init>(r0, r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksig.internal.zip.LocalFileRecord.outputUncompressedData(com.android.apksig.util.DataSource, com.android.apksig.util.DataSink):void");
    }

    private static LocalFileRecord getRecord(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j, boolean z, boolean z2) throws IOException, ZipFormatException {
        long j2;
        DataSource dataSource2;
        String name = centralDirectoryRecord.getName();
        int nameSizeBytes = centralDirectoryRecord.getNameSizeBytes();
        int i = nameSizeBytes + 30;
        long localFileHeaderOffset = centralDirectoryRecord.getLocalFileHeaderOffset();
        long j3 = ((long) i) + localFileHeaderOffset;
        if (j3 > j) {
            throw new ZipFormatException("Local File Header of " + name + " extends beyond start of Central Directory. LFH end: " + j3 + ", CD start: " + j);
        }
        try {
            ByteBuffer byteBuffer = dataSource.getByteBuffer(localFileHeaderOffset, i);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBuffer.order(byteOrder);
            int i2 = byteBuffer.getInt();
            if (i2 != 67324752) {
                throw new ZipFormatException("Not a Local File Header record for entry " + name + ". Signature: 0x" + Long.toHexString(((long) i2) & InternalZipConstants.ZIP_64_LIMIT));
            }
            int i3 = byteBuffer.getShort(6) & 8;
            boolean z3 = i3 != 0;
            boolean z4 = (centralDirectoryRecord.getGpFlags() & 8) != 0;
            if (z3 != z4) {
                throw new ZipFormatException("Data Descriptor presence mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + z3 + ", CD: " + z4);
            }
            boolean z5 = z3;
            long crc32 = centralDirectoryRecord.getCrc32();
            long compressedSize = centralDirectoryRecord.getCompressedSize();
            long uncompressedSize = centralDirectoryRecord.getUncompressedSize();
            if (z5) {
                j2 = localFileHeaderOffset;
            } else {
                j2 = localFileHeaderOffset;
                long unsignedInt32 = ZipUtils.getUnsignedInt32(byteBuffer, 14);
                if (unsignedInt32 != crc32) {
                    throw new ZipFormatException("CRC-32 mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt32 + ", CD: " + crc32);
                }
                long unsignedInt322 = ZipUtils.getUnsignedInt32(byteBuffer, 18);
                if (unsignedInt322 != compressedSize) {
                    throw new ZipFormatException("Compressed size mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt322 + ", CD: " + compressedSize);
                }
                long unsignedInt323 = ZipUtils.getUnsignedInt32(byteBuffer, 22);
                if (unsignedInt323 != uncompressedSize) {
                    throw new ZipFormatException("Uncompressed size mismatch between Local File Header and Central Directory for entry " + name + ". LFH: " + unsignedInt323 + ", CD: " + uncompressedSize);
                }
            }
            int unsignedInt16 = ZipUtils.getUnsignedInt16(byteBuffer, 26);
            if (unsignedInt16 > nameSizeBytes) {
                throw new ZipFormatException("Name mismatch between Local File Header and Central Directory for entry" + name + ". LFH: " + unsignedInt16 + " bytes, CD: " + nameSizeBytes + " bytes");
            }
            String name2 = CentralDirectoryRecord.getName(byteBuffer, 30, unsignedInt16);
            if (!name.equals(name2)) {
                throw new ZipFormatException("Name mismatch between Local File Header and Central Directory. LFH: \"" + name2 + "\", CD: \"" + name + "\"");
            }
            int unsignedInt162 = ZipUtils.getUnsignedInt16(byteBuffer, 28);
            long j4 = j2 + 30 + ((long) unsignedInt16);
            long j5 = ((long) unsignedInt162) + j4;
            boolean z6 = centralDirectoryRecord.getCompressionMethod() != 0;
            long j6 = z6 ? compressedSize : uncompressedSize;
            long j7 = j5 + j6;
            if (j7 > j) {
                throw new ZipFormatException("Local File Header data of " + name + " overlaps with Central Directory. LFH data start: " + j5 + ", LFH data end: " + j7 + ", CD start: " + j);
            }
            ByteBuffer byteBuffer2 = EMPTY_BYTE_BUFFER;
            if (!z || unsignedInt162 <= 0) {
                dataSource2 = dataSource;
            } else {
                dataSource2 = dataSource;
                byteBuffer2 = dataSource2.getByteBuffer(j4, unsignedInt162);
            }
            if (z2 && i3 != 0) {
                long j8 = 12 + j7;
                if (j8 > j) {
                    throw new ZipFormatException("Data Descriptor of " + name + " overlaps with Central Directory. Data Descriptor end: " + j7 + ", CD start: " + j);
                }
                ByteBuffer byteBuffer3 = dataSource2.getByteBuffer(j7, 4);
                byteBuffer3.order(byteOrder);
                if (byteBuffer3.getInt() == DATA_DESCRIPTOR_SIGNATURE) {
                    j8 = 16 + j7;
                    if (j8 > j) {
                        throw new ZipFormatException("Data Descriptor of " + name + " overlaps with Central Directory. Data Descriptor end: " + j7 + ", CD start: " + j);
                    }
                }
                j7 = j8;
            }
            return new LocalFileRecord(name, nameSizeBytes, byteBuffer2, j2, j7 - j2, unsignedInt16 + 30 + unsignedInt162, j6, z6, uncompressedSize);
        } catch (IOException e) {
            throw new IOException("Failed to read Local File Header of " + name, e);
        }
    }

    public static void outputUncompressedData(DataSource dataSource, CentralDirectoryRecord centralDirectoryRecord, long j, DataSink dataSink) throws IllegalAccessException, IOException, ZipFormatException, InvocationTargetException {
        getRecord(dataSource, centralDirectoryRecord, j, false, false).outputUncompressedData(dataSource, dataSink);
    }
}
