package com.samsung.android.sdk.pen.ocr;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public interface SpenIOcrModelManager {
    void close();

    int findDB(SpenDBConfig spenDBConfig);

    String getDBVersion(int i11);

    int loadDB(Context context, String str, SpenDBConfig spenDBConfig);

    int loadDB(Context context, Object[] objArr, SpenDBConfig spenDBConfig);

    void setMaxDBNumber(int i11);

    void setModelLoader(SpenIOcrModelLoaderNative spenIOcrModelLoaderNative);

    void unloadAllDB();

    void unloadDB(int i11);
}
