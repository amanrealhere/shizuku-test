package com.quramsoft.agifEncoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class QuramAGIFEncoder {
    private static final String TAG = "QuramAGIFEncoder";
    protected long mHandle = 0;

    static {
        loadLib();
    }

    public QuramAGIFEncoder() {
        nativeInitHandle(this);
    }

    public static void loadLib() {
        try {
            System.loadLibrary("agifencoder.quram");
        } catch (Exception e2) {
            Log.e(TAG, "Load library fail : " + e2.toString());
        }
    }

    public static byte[] makeContactAGIF(byte[] bArr, int i11, int i12) {
        return nativeMakeContactBuffer(bArr, i11, i12, 0).toByteArray();
    }

    public static native ByteArrayOutputStream nativeMakeContactBuffer(byte[] bArr, int i11, int i12, int i13);

    public static native int nativeMakeContactImage(String str, String str2, int i11);

    public static native int nativeMakeContactImageRect(String str, String str2, int i11, int i12, int i13, int i14);

    public static native ByteArrayOutputStream nativeMakeContactRectBuffer(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16);

    public static native ByteArrayOutputStream nativeMakeContactRectResizeBuffer(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18);

    public static native int nativeMakeContactResizeImageRect(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16);

    public boolean addFrame(Bitmap bitmap) {
        if (bitmap != null) {
            setSize(bitmap.getWidth(), bitmap.getHeight());
        }
        return nativeAddFrame(this.mHandle, bitmap);
    }

    public boolean addFrameMP(Bitmap bitmap) {
        if (bitmap != null) {
            setSize(bitmap.getWidth(), bitmap.getHeight());
        }
        return nativeAddFrameMP(this.mHandle, bitmap);
    }

    public boolean addFrameTP(Bitmap bitmap) {
        if (bitmap != null) {
            setSize(bitmap.getWidth(), bitmap.getHeight());
        }
        return nativeAddFrameTP(this.mHandle, bitmap);
    }

    public boolean finish() {
        boolean zNativeFinish = nativeFinish(this.mHandle);
        this.mHandle = 0L;
        return zNativeFinish;
    }

    public byte[] finishByteArray() {
        byte[] bArrNativeFinishByteArray = nativeFinishByteArray(this.mHandle);
        this.mHandle = 0L;
        return bArrNativeFinishByteArray;
    }

    public boolean finishFileDescriptor(FileDescriptor fileDescriptor) {
        byte[] bArrNativeFinishByteArray = nativeFinishByteArray(this.mHandle);
        this.mHandle = 0L;
        if (bArrNativeFinishByteArray == null) {
            return false;
        }
        try {
            new FileOutputStream(fileDescriptor).write(bArrNativeFinishByteArray);
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public boolean finishURI(Context context, Uri uri) {
        FileDescriptor fileDescriptor;
        byte[] bArrNativeFinishByteArray = nativeFinishByteArray(this.mHandle);
        this.mHandle = 0L;
        if (bArrNativeFinishByteArray == null) {
            return false;
        }
        try {
            fileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw").getFileDescriptor();
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            fileDescriptor = null;
        }
        try {
            new FileOutputStream(fileDescriptor).write(bArrNativeFinishByteArray);
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return true;
        }
    }

    public native boolean nativeAddFrame(long j11, Bitmap bitmap);

    public native boolean nativeAddFrameMP(long j11, Bitmap bitmap);

    public native boolean nativeAddFrameTP(long j11, Bitmap bitmap);

    public native boolean nativeFinish(long j11);

    public native byte[] nativeFinishByteArray(long j11);

    public native void nativeInitHandle(QuramAGIFEncoder quramAGIFEncoder);

    public native void nativeSetDelay(long j11, int i11);

    public native void nativeSetDispose(long j11, int i11);

    public native void nativeSetDither(long j11, int i11);

    public native void nativeSetFrameRate(long j11, float f11);

    public native void nativeSetGlobalSize(long j11, int i11, int i12);

    public native void nativeSetMaxResolution(long j11, int i11);

    public native void nativeSetMaxTask(long j11, int i11);

    public native void nativeSetMaxTaskTP(long j11, int i11);

    public native void nativeSetPosition(long j11, int i11, int i12);

    public native void nativeSetQuality(long j11, int i11);

    public native void nativeSetRepeat(long j11, int i11);

    public native void nativeSetSize(long j11, int i11, int i12);

    public native void nativeSetThreshold(long j11, int i11);

    public native void nativeSetTransPair(long j11, int i11);

    public native void nativeSetTransparent(long j11, int i11);

    public native void nativeSetWriteFunc(long j11, int i11);

    public native boolean nativeStart(long j11, String str);

    public native boolean nativeStartByteArray(long j11);

    public native boolean nativeStartFD(long j11, FileDescriptor fileDescriptor);

    public native void nativeTest(String str);

    public void setDelay(int i11) {
        nativeSetDelay(this.mHandle, i11);
    }

    public void setDispose(int i11) {
        nativeSetDispose(this.mHandle, i11);
    }

    public void setDither(int i11) {
        nativeSetDither(this.mHandle, i11);
    }

    public void setFrameRate(float f11) {
        nativeSetFrameRate(this.mHandle, f11);
    }

    public void setGlobalSize(int i11, int i12) {
        nativeSetGlobalSize(this.mHandle, i11, i12);
    }

    public void setMaxResolution(int i11) {
        nativeSetMaxResolution(this.mHandle, i11);
    }

    public void setMaxTask(int i11) {
        nativeSetMaxTask(this.mHandle, i11);
    }

    public void setMaxTaskTP(int i11) {
        nativeSetMaxTaskTP(this.mHandle, i11);
    }

    public void setPosition(int i11, int i12) {
        nativeSetPosition(this.mHandle, i11, i12);
    }

    public void setRepeat(int i11) {
        nativeSetRepeat(this.mHandle, i11);
    }

    public void setSize(int i11, int i12) {
        nativeSetSize(this.mHandle, i11, i12);
    }

    public void setThreshold(int i11) {
        nativeSetThreshold(this.mHandle, i11);
    }

    public void setTransPair(int i11) {
        nativeSetTransPair(this.mHandle, i11);
    }

    public void setTransparent(int i11) {
        nativeSetTransparent(this.mHandle, i11);
    }

    public void setWriteFunc(int i11) {
        nativeSetWriteFunc(this.mHandle, i11);
    }

    public boolean start(String str) {
        return nativeStart(this.mHandle, str);
    }

    public boolean startByteArray() {
        return nativeStartByteArray(this.mHandle);
    }

    public boolean startFD(FileDescriptor fileDescriptor) {
        return nativeStartFD(this.mHandle, fileDescriptor);
    }

    public static byte[] makeContactAGIF(byte[] bArr, int i11, Rect rect) {
        return nativeMakeContactRectBuffer(bArr, i11, 0, rect.left, rect.top, rect.width(), rect.height()).toByteArray();
    }

    public static byte[] makeContactAGIF(byte[] bArr, int i11, int i12, int i13, Rect rect) {
        return nativeMakeContactRectResizeBuffer(bArr, i11, 0, i12, i13, rect.left, rect.top, rect.width(), rect.height()).toByteArray();
    }

    public static int makeContactAGIF(String str, String str2, Rect rect) {
        return nativeMakeContactImageRect(str, str2, rect.left, rect.top, rect.width(), rect.height());
    }

    public static int makeContactAGIF(String str, String str2, int i11, int i12, Rect rect) {
        return nativeMakeContactResizeImageRect(str, str2, i11, i12, rect.left, rect.top, rect.width(), rect.height());
    }

    public static int makeContactAGIF(String str, String str2, int i11) {
        return nativeMakeContactImage(str, str2, i11);
    }
}
