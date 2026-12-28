package com.samsung.android.qrengine;

import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class FrameData {
    private int height;
    private boolean isBitmap;
    private Bitmap mBitmap;
    private long mId;
    private byte[] mImageBuffer;
    private long mTimeStamp;
    private int width;

    public FrameData(long j11, long j12, byte[] bArr) {
        this.mId = j11;
        this.mTimeStamp = j12;
        this.mImageBuffer = new byte[bArr.length];
        Log.i("SRCB/FrameData", "frameData length: " + bArr.length);
        System.arraycopy(bArr, 0, this.mImageBuffer, 0, bArr.length);
        this.isBitmap = false;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.mId;
    }

    public byte[] getImageBuffer() {
        return this.mImageBuffer;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isBitmap() {
        return this.isBitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setId(long j11) {
        this.mId = j11;
    }

    public void setImageBuffer(byte[] bArr) {
        this.mImageBuffer = bArr;
    }

    public void setIsBitmap(boolean z9) {
        this.isBitmap = z9;
    }

    public void setTimeStamp(long j11) {
        this.mTimeStamp = j11;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    public FrameData(long j11, long j12, Bitmap bitmap) {
        this.mId = j11;
        this.mTimeStamp = j12;
        this.mBitmap = bitmap;
        this.isBitmap = true;
    }
}
