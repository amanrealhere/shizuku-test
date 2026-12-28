package com.samsung.android.sdk.pen.ocr;

import android.content.Context;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrModelManager implements SpenIOcrModelManager {
    private static final String TAG = "SpenOcrManager";
    private long mNativeHandle;

    public SpenOcrModelManager(long j11) {
        this.mNativeHandle = j11;
        Log.i(TAG, "SpenOcrModelManager is created! mNativeHandle : " + Long.toHexString(this.mNativeHandle));
    }

    private native void Native_finalize(long j11);

    private native int Native_findDB(long j11, SpenDBConfig spenDBConfig);

    private native String Native_getDBVersion(long j11, int i11);

    private native int Native_loadDB(long j11, FileDescriptor fileDescriptor, long j12, long j13, SpenDBConfig spenDBConfig);

    private native int Native_loadDB(long j11, String str, SpenDBConfig spenDBConfig);

    private native void Native_setMaxDBNumber(long j11, int i11);

    private native void Native_setModelLoader(long j11, long j12);

    private native void Native_unloadAllDB(long j11);

    private native void Native_unloadDB(long j11, int i11);

    private static void saveFile(String str, byte[] bArr) {
        if (bArr == null) {
            Log.e(TAG, "SpenOcrManager::saveFile data is invalid");
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public void close() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_finalize(j11);
        }
        this.mNativeHandle = 0L;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public int findDB(SpenDBConfig spenDBConfig) {
        Log.i(TAG, "SpenOcrManager::FindDB");
        return Native_findDB(this.mNativeHandle, spenDBConfig);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public String getDBVersion(int i11) {
        Log.i(TAG, "SpenOcrManager::GetDBVersion id[" + i11 + "]");
        return Native_getDBVersion(this.mNativeHandle, i11);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public int loadDB(Context context, String str, SpenDBConfig spenDBConfig) {
        if (str == null) {
            Log.e(TAG, "SpenOcrManager::LoadDB : filePath is null!");
            return -1;
        }
        int iFindDB = findDB(spenDBConfig);
        if (iFindDB != -1) {
            Log.w(TAG, "SpenOcrManager::LoadDB : There is already DB num[" + iFindDB + "]");
            return iFindDB;
        }
        int iNative_loadDB = Native_loadDB(this.mNativeHandle, str, spenDBConfig);
        Log.i(TAG, "SpenOcrManager::LoadDB : succeed! DB num[" + iNative_loadDB + "]");
        return iNative_loadDB;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public void setMaxDBNumber(int i11) {
        Log.i(TAG, "SpenOcrManager::setMaxDBNumber " + i11);
        Native_setMaxDBNumber(this.mNativeHandle, i11);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public void setModelLoader(SpenIOcrModelLoaderNative spenIOcrModelLoaderNative) {
        long jNativeHandle = spenIOcrModelLoaderNative != null ? spenIOcrModelLoaderNative.nativeHandle() : 0L;
        Log.i(TAG, "SpenOcrManager::setModelLoader " + jNativeHandle);
        Native_setModelLoader(this.mNativeHandle, jNativeHandle);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public void unloadAllDB() {
        Log.i(TAG, "SpenOcrManager::UnloadAllDB");
        Native_unloadAllDB(this.mNativeHandle);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public void unloadDB(int i11) {
        Log.i(TAG, "SpenOcrManager::UnloadDB id[" + i11 + "]");
        Native_unloadDB(this.mNativeHandle, i11);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelManager
    public int loadDB(Context context, Object[] objArr, SpenDBConfig spenDBConfig) {
        if (objArr == null || objArr[0] == null) {
            Log.e(TAG, "SpenOcrManager::LoadDB : FileDescriptor is null!");
            return -1;
        }
        Log.i(TAG, "SpenOcrManager::LoadDB : fd[" + objArr[0] + "], start[" + objArr[1] + "], len[" + objArr[2] + "]");
        int iFindDB = findDB(spenDBConfig);
        if (iFindDB != -1) {
            Log.w(TAG, "SpenOcrManager::LoadDB : There is already DB num[" + iFindDB + "]");
            return iFindDB;
        }
        int iNative_loadDB = Native_loadDB(this.mNativeHandle, (FileDescriptor) objArr[0], Long.valueOf(String.valueOf(objArr[1])).longValue(), Long.valueOf(String.valueOf(objArr[2])).longValue(), spenDBConfig);
        Log.i(TAG, "SpenOcrManager::LoadDB : succeed! DB num[" + iNative_loadDB + "]");
        return iNative_loadDB;
    }
}
