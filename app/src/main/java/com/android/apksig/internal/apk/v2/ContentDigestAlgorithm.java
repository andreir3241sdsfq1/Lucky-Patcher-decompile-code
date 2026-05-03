package com.android.apksig.internal.apk.v2;

/* JADX INFO: loaded from: classes.dex */
public enum ContentDigestAlgorithm {
    CHUNKED_SHA256("SHA-256", 32),
    CHUNKED_SHA512("SHA-512", 64);

    private final int mChunkDigestOutputSizeBytes;
    private final String mJcaMessageDigestAlgorithm;

    ContentDigestAlgorithm(String str, int i) {
        this.mJcaMessageDigestAlgorithm = str;
        this.mChunkDigestOutputSizeBytes = i;
    }

    int getChunkDigestOutputSizeBytes() {
        return this.mChunkDigestOutputSizeBytes;
    }

    String getJcaMessageDigestAlgorithm() {
        return this.mJcaMessageDigestAlgorithm;
    }
}
