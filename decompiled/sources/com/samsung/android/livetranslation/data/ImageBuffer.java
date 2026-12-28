package com.samsung.android.livetranslation.data;

/* JADX INFO: loaded from: classes.dex */
public class ImageBuffer {
    private int mBaseImageHash;
    private byte[] mImageBuffer;

    public ImageBuffer(byte[] bArr, int i11) {
        this.mImageBuffer = bArr;
        this.mBaseImageHash = i11;
    }

    public int getBaseImageHash() {
        return this.mBaseImageHash;
    }

    public byte[] getImageBuffer() {
        return this.mImageBuffer;
    }
}
