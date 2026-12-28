package com.samsung.android.sdk.pen.ocr;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrModelLoaderForLocalAssetFile extends SpenOcrModelLoaderBase {
    private static final String ASSETS_MODEL_BLOCK_ANALYZER_DIRECTORY = "models/blockanalyzer";
    private static final String ASSETS_MODEL_BLOCK_ANALYZER_FILE_NAME = "ba";
    private static final String ASSETS_MODEL_STANDARD_DIRECTORY = "models";
    private static final String FILES_MODEL_STANDARD_DIRECTORY = "ocr";
    private static final String TAG = "LoaderForLocalAssetFile";
    private static final List<String> mSupportedLanguages = Arrays.asList(SpenOcrLanguage.ENGLISH.toLanguageCode(), SpenOcrLanguage.KOREAN.toLanguageCode(), SpenOcrLanguage.GERMAN.toLanguageCode(), SpenOcrLanguage.SPANISH.toLanguageCode(), SpenOcrLanguage.FRENCH.toLanguageCode(), SpenOcrLanguage.ITALIAN.toLanguageCode(), SpenOcrLanguage.PORTUGUESE.toLanguageCode(), SpenOcrLanguage.CHINESE.toLanguageCode());
    private String blockAnalyzerDBPath;

    public SpenOcrModelLoaderForLocalAssetFile(Context context, SpenIOcrModelManager spenIOcrModelManager) {
        super(context, spenIOcrModelManager);
        this.blockAnalyzerDBPath = null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[SYNTHETIC] */
    private boolean copyFile(AssetManager assetManager, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            try {
                fileOutputStream = new FileOutputStream(new File(str2));
                try {
                    copyFile(inputStreamOpen, fileOutputStream);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused) {
                        }
                    }
                    try {
                        fileOutputStream.close();
                        return true;
                    } catch (IOException unused2) {
                        return true;
                    }
                } catch (IOException e2) {
                    e = e2;
                    inputStream = inputStreamOpen;
                    try {
                        Log.e(TAG, "SPenMathResourceExtractor::copyFile() Failed to copy asset file: " + str, e);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (IOException unused4) {
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException unused6) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (IOException e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    private String createBlockAnalyzerDbPath() {
        String[] list;
        String str = this.blockAnalyzerDBPath;
        if (str != null) {
            return str;
        }
        AssetManager assets = this.mContext.getAssets();
        try {
            list = assets.list(ASSETS_MODEL_BLOCK_ANALYZER_DIRECTORY);
        } catch (IOException e2) {
            Log.e(TAG, "SpenOcrEngine::createBlockAnalyzerDbPath() Failed to get asset file list.", e2);
            list = null;
        }
        if (list == null) {
            Log.e(TAG, "SpenOcrEngine::createBlockAnalyzerDbPath() files == null");
            return null;
        }
        String modelDir = getModelDir();
        this.blockAnalyzerDBPath = modelDir;
        if (modelDir == null) {
            Log.e(TAG, "SpenOcrEngine::createBlockAnalyzerDbPath() dstDir == null");
            return null;
        }
        for (String str2 : list) {
            if (str2.contains("ba")) {
                Log.d(TAG, "SpenOcrEngine::createBlockAnalyzerDbPath() file : ".concat(str2));
                this.blockAnalyzerDBPath = AbstractC6317a.m14170n(new StringBuilder(), this.blockAnalyzerDBPath, "/", str2);
                if (!copyFile(assets, "models/blockanalyzer/".concat(str2), this.blockAnalyzerDBPath)) {
                    break;
                }
                return this.blockAnalyzerDBPath;
            }
        }
        return null;
    }

    private String getAssetDBFilePath(AssetManager assetManager, String str, SpenDBType spenDBType) {
        if (assetManager == null) {
            Log.e(TAG, "getAssetDBFilePath : AssetManager is null!");
            return "";
        }
        if (spenDBType.equals(SpenDBType.MoireDetector)) {
            return "moire.tflite";
        }
        if (spenDBType.equals(SpenDBType.BlockAnalyzer)) {
            StringBuilder sb2 = new StringBuilder(ASSETS_MODEL_STANDARD_DIRECTORY);
            String str2 = File.separator;
            return AbstractC0073a.m168t(sb2, str2, SpenOcrDataProviderContract.ASSETS_MODEL_DIR_BLOCK_ANALYZER, str2, "ba.dat");
        }
        try {
            String[] list = assetManager.list(ASSETS_MODEL_STANDARD_DIRECTORY + File.separator + str);
            if (list != null) {
                for (String str3 : list) {
                    if (str3.contains(str)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(ASSETS_MODEL_STANDARD_DIRECTORY);
                        String str4 = File.separator;
                        sb3.append(str4);
                        sb3.append(str);
                        sb3.append(str4);
                        sb3.append(str3);
                        return sb3.toString();
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private String getModelDir() {
        File filesDir = this.mContext.getFilesDir();
        File file = new File(filesDir, FILES_MODEL_STANDARD_DIRECTORY);
        if (!file.exists()) {
            try {
                file.mkdir();
            } catch (Exception e2) {
                Log.e(TAG, "SpenOcrEngine::getModelDir() mkdir failed.", e2);
                return null;
            }
        }
        return filesDir + "/ocr";
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelLoader
    public String getCachedDBFilePath(Context context, String str, String str2, SpenDBType spenDBType) {
        AssetManager assets = context.getAssets();
        String assetDBFilePath = getAssetDBFilePath(assets, str2, spenDBType);
        Log.i(TAG, "getCachedDBFilePath : path = " + assetDBFilePath);
        try {
            InputStream inputStreamOpen = assets.open(assetDBFilePath);
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                int i11 = inputStreamOpen.read(bArr);
                inputStreamOpen.close();
                if (i11 > 0) {
                    String cachedFilePath = SpenOcrDataProviderHelper.getCachedFilePath(context, str, str2, spenDBType, bArr);
                    inputStreamOpen.close();
                    return cachedFilePath;
                }
                Log.e(TAG, "There is nothing to read from asset DB File path");
                inputStreamOpen.close();
                return "";
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenOcrModelLoaderBase, com.samsung.android.sdk.pen.ocr.SpenIOcrModelLoader
    public boolean loadCommonDB() {
        String strCreateBlockAnalyzerDbPath = createBlockAnalyzerDbPath();
        if (strCreateBlockAnalyzerDbPath != null) {
            return loadDBby(strCreateBlockAnalyzerDbPath, "common", SpenDBType.BlockAnalyzer);
        }
        Log.e(TAG, "loadCommonDB() Failed to get db Path");
        return false;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenOcrModelLoaderBase
    public boolean loadOcrModel(String str, SpenDBType spenDBType) throws Throwable {
        String[] list;
        boolean zCopyFile;
        String strM8492i = AbstractC2834b.m8492i("models/", str);
        AssetManager assets = this.mContext.getAssets();
        try {
            list = assets.list(strM8492i);
        } catch (IOException e2) {
            Log.e(TAG, "loadLanguageDB Failed to get asset file list.", e2);
            list = null;
        }
        if (list == null) {
            Log.e(TAG, "loadLanguageDB files == null");
            return false;
        }
        String modelDir = getModelDir();
        if (modelDir == null) {
            Log.e(TAG, "loadLanguageDB dstDir == null");
            return false;
        }
        int length = list.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                zCopyFile = false;
                break;
            }
            String str2 = list[i11];
            if (str2.contains(str)) {
                Log.d(TAG, "loadLanguageDB file : ".concat(str2));
                String str3 = modelDir + "/" + str2;
                zCopyFile = copyFile(assets, AbstractC10177l0.m19442h(strM8492i, "/", str2), str3);
                modelDir = str3;
                break;
            }
            i11++;
        }
        if (zCopyFile) {
            return loadDBby(modelDir, str, spenDBType);
        }
        Log.e(TAG, "loadLanguageModel() Fail to prepare language File DB: " + str);
        return false;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrModelLoader
    public void releaseCachedDBFilePath(Context context, String str) {
        SpenOcrDataProviderHelper.releaseCachedDBFilePath(context, str);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenOcrModelLoaderBase
    public List<String> supportedLanguages() {
        return mSupportedLanguages;
    }

    private void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
            }
        }
    }
}
