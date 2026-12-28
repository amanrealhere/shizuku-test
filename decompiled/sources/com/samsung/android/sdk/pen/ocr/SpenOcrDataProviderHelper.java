package com.samsung.android.sdk.pen.ocr;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrDataProviderHelper {
    private static final String TAG = "SpenOcrDataProviderHelper";

    private static synchronized void closeContentProviderClient(ContentProviderClient contentProviderClient) {
        Log.i(TAG, "Close ContentProviderClient");
        if (contentProviderClient == null) {
            Log.e(TAG, "closeContentProviderClient() content provider client is null!");
        } else {
            contentProviderClient.close();
        }
    }

    public static synchronized AssetFileDescriptor getAssetFileDescriptor(Context context, String str, SpenDBType spenDBType) {
        AssetFileDescriptor assetFileDescriptorOpenAssetFile;
        Log.d(TAG, "getAssetFileDescriptor");
        ContentProviderClient contentProviderClientOpenContentProviderClient = openContentProviderClient(context);
        AssetFileDescriptor assetFileDescriptor = null;
        if (contentProviderClientOpenContentProviderClient == null) {
            Log.e(TAG, "getAssetFileDescriptor : ContentProviderClient is null");
            return null;
        }
        try {
            if (SpenRecogConfig.getOneUIVersion() < 80500) {
                Uri uri = Uri.parse("content://com.samsung.android.sdk.ocr.resourcemanager/" + str);
                String str2 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_OCRDB;
                if (spenDBType.equals(SpenDBType.BlockAnalyzer)) {
                    str2 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_BLOCK_ANALYZER;
                } else if (spenDBType.equals(SpenDBType.MoireDetector)) {
                    str2 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_MOIRE_DETECTOR;
                }
                Log.i(TAG, uri.toString());
                assetFileDescriptorOpenAssetFile = contentProviderClientOpenContentProviderClient.openAssetFile(uri, str2);
            } else {
                String str3 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_OCRDB;
                if (spenDBType.equals(SpenDBType.BlockAnalyzer)) {
                    str3 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_BLOCK_ANALYZER;
                } else if (spenDBType.equals(SpenDBType.MoireDetector)) {
                    str3 = SpenOcrDataProviderContract.ASSETS_MODEL_DIR_MOIRE_DETECTOR;
                }
                Uri uri2 = Uri.parse("content://com.samsung.android.sdk.ocr.resourcemanager/" + (str3 + ":" + str));
                Log.i(TAG, uri2.toString());
                assetFileDescriptorOpenAssetFile = contentProviderClientOpenContentProviderClient.openAssetFile(uri2, "");
            }
            assetFileDescriptor = assetFileDescriptorOpenAssetFile;
            Log.i(TAG, "getAssetFileDescriptor : asset data size: " + assetFileDescriptor.getLength());
        } catch (Exception e2) {
            Log.e(TAG, e2.toString());
        }
        closeContentProviderClient(contentProviderClientOpenContentProviderClient);
        return assetFileDescriptor;
    }

    private static synchronized byte[] getBytesFrom(AssetFileDescriptor assetFileDescriptor) {
        try {
            if (assetFileDescriptor == null) {
                Log.e(TAG, "getBytesFrom : AssetFileDescriptor is null");
                return null;
            }
            ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptor.getParcelFileDescriptor();
            long startOffset = assetFileDescriptor.getStartOffset();
            long length = assetFileDescriptor.getLength();
            if (length == -1) {
                Log.e(TAG, "getBytesFrom : UNKNOWN_LENGTH");
                return null;
            }
            return getBytesFrom(parcelFileDescriptor, startOffset, (int) length);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized String getCachedFilePath(Context context, String str, String str2, SpenDBType spenDBType) {
        return getCachedFilePath(context, str, str2, spenDBType, getBytesFrom(getAssetFileDescriptor(context, str2, spenDBType)));
    }

    private static synchronized List<String> getSupportedLanguageList(ContentProviderClient contentProviderClient) {
        Log.i(TAG, "getSupportedLanguageList : start query");
        ArrayList arrayList = new ArrayList();
        if (contentProviderClient == null) {
            Log.e(TAG, "getSupportedLanguageList : client is null");
            return arrayList;
        }
        try {
            Cursor cursorQuery = contentProviderClient.query(SpenOcrDataProviderContract.InstalledLanguages.CONTENT_URI, new String[0], "", new String[0], "");
            try {
                if (cursorQuery == null) {
                    Log.e(TAG, "getSupportedLanguageList : cursor is null!");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
                for (boolean zMoveToFirst = cursorQuery.moveToFirst(); zMoveToFirst; zMoveToFirst = cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("language")));
                }
                cursorQuery.close();
                Log.i(TAG, "getSupportedLanguageList : " + arrayList);
                return arrayList;
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "getSupportedLanguageList : query exception : " + e2.getMessage());
        }
    }

    public static synchronized List<String> getSupportedLanguages(Context context) {
        List<String> supportedLanguageList;
        Log.d(TAG, "getSupportedLanguages");
        ContentProviderClient contentProviderClientOpenContentProviderClient = openContentProviderClient(context);
        supportedLanguageList = getSupportedLanguageList(contentProviderClientOpenContentProviderClient);
        closeContentProviderClient(contentProviderClientOpenContentProviderClient);
        return supportedLanguageList;
    }

    private static synchronized ContentProviderClient openContentProviderClient(Context context) {
        Log.i(TAG, "Open ContentProviderClient");
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        if (contentResolver == null) {
            Log.e(TAG, "openContentProviderClient() content resolver is null!");
            return null;
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = contentResolver.acquireContentProviderClient(SpenOcrDataProviderContract.AUTHORITY);
        if (contentProviderClientAcquireContentProviderClient != null) {
            return contentProviderClientAcquireContentProviderClient;
        }
        Log.e(TAG, "openContentProviderClient() content provider client is null!");
        return null;
    }

    private static synchronized void readAndWriteToBuffer(OutputStream outputStream, InputStream inputStream, byte[] bArr, int i11) throws IOException {
        outputStream.write(bArr, 0, inputStream.read(bArr, 0, i11));
    }

    public static synchronized void releaseCachedDBFilePath(Context context, String str) {
        Log.d(TAG, "releaseCachedDBFilePath dbFilePath : " + str);
        File file = new File(Uri.parse(str).getPath());
        file.delete();
        if (file.exists()) {
            try {
                file.getCanonicalFile().delete();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (file.exists()) {
                context.deleteFile(file.getName());
            }
        }
    }

    private static synchronized boolean writeBytesToFile(File file, byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        return true;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e2) {
                    Log.e(TAG, "writeBytesToFile : error message = " + e2.getMessage());
                    return false;
                }
            }
        }
        Log.e(TAG, "writeBytesToFile : input bytes is wrong!");
        return false;
    }

    public static synchronized String getCachedFilePath(Context context, String str, String str2, SpenDBType spenDBType, byte[] bArr) {
        String strConcat;
        File file;
        File cacheDir = context.getApplicationContext().getCacheDir();
        if (cacheDir == null) {
            Log.e(TAG, "cache dir is null!");
            return "";
        }
        String str3 = cacheDir.getAbsolutePath() + File.separator + SpenOcrDataProviderContract.ASSETS_MODEL_DIR_OCRDB;
        File file2 = new File(str3);
        if (!file2.exists() && !file2.mkdirs()) {
            Log.e(TAG, "Fail to create moire cache dir!");
            return "";
        }
        if (!spenDBType.equals(SpenDBType.MoireDetector)) {
            file = new File(str3, "_" + str2 + SpenOcrDataProviderContract.DBNAME_EXTENSION);
        } else {
            if (str != null && str.length() > 0) {
                strConcat = str.concat(SpenOcrDataProviderContract.TFLITE_EXTENSION);
            } else {
                strConcat = "_moire.tflite";
            }
            file = new File(str3, strConcat);
        }
        if (file.exists()) {
            if (!file.delete()) {
                Log.e(TAG, "Fail to delete existing file!");
                return "";
            }
            Log.d(TAG, "Success to delete existing file!");
        }
        if (!writeBytesToFile(file, bArr)) {
            return "";
        }
        return file.getAbsolutePath();
    }

    private static synchronized byte[] getBytesFrom(ParcelFileDescriptor parcelFileDescriptor, long j11, int i11) {
        Log.i(TAG, "getBytesFrom : startOffset = " + j11 + ", bufferSize = " + i11);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
            try {
                long jSkip = bufferedInputStream.skip(j11);
                if (j11 != jSkip) {
                    Log.e(TAG, "getBytesFrom : startoffset skip failed!");
                    byte[] bArr = new byte[0];
                    bufferedInputStream.close();
                    return bArr;
                }
                byte[] bArr2 = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
                int i12 = i11 / SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                int i13 = i11 % SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                for (int i14 = 0; i14 < i12; i14++) {
                    readAndWriteToBuffer(byteArrayOutputStream, bufferedInputStream, bArr2, SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                }
                readAndWriteToBuffer(byteArrayOutputStream, bufferedInputStream, bArr2, i13);
                bufferedInputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
}
