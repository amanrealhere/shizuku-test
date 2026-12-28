package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.content.Context;
import android.util.MalformedJsonException;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IDpsC2pa;
import java.util.List;
import java.util.Objects;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.C13113q;
import p610zc.EnumC13103h;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClient {
    private static final String TAG = "C2paClient";
    private final C2paServiceExecutor mServiceExecutor;

    public C2paClient(Context context) {
        Log.m9289d(TAG, "C2paClient");
        this.mServiceExecutor = new C2paServiceExecutor(context);
    }

    public static C2paManifestList fromJson(String str) throws MalformedJsonException {
        C13108l c13108l = new C13108l();
        EnumC13103h enumC13103h = EnumC13103h.LOWER_CASE_WITH_UNDERSCORES;
        Objects.requireNonNull(enumC13103h);
        c13108l.f48302c = enumC13103h;
        c13108l.m22583c(Data.class, new DataFieldDeserializer());
        C13107k c13107k = new C13107k(c13108l);
        try {
            C2paManifestList c2paManifestList = (C2paManifestList) c13107k.m22571d(str, C2paManifestList.class);
            c2paManifestList.calculateValidation();
            List<String> manifestKeys = c2paManifestList.getManifestKeys();
            C13113q c13113q = (C13113q) c13107k.m22571d(str, C13113q.class);
            for (String str2 : manifestKeys) {
                if (c2paManifestList.getManifest(str2) != null) {
                    c2paManifestList.getManifest(str2).setAssertionsJsonArray(c13113q.m22589C("manifests").m22589C(str2).m22588B("assertions"));
                }
            }
            return c2paManifestList;
        } catch (Exception e2) {
            throw new MalformedJsonException("Not matched with C2PA Manifest Store : message - " + e2.getMessage() + ", cause - " + e2.getCause());
        }
    }

    public Task<Boolean> clearManifestsFromCache(String str) {
        Log.m9289d(TAG, "clearManifestsFromCache()");
        C2paClientClearManifestsFromCacheRunnable c2paClientClearManifestsFromCacheRunnable = new C2paClientClearManifestsFromCacheRunnable(this.mServiceExecutor);
        c2paClientClearManifestsFromCacheRunnable.setFilePath(str);
        this.mServiceExecutor.execute(c2paClientClearManifestsFromCacheRunnable);
        return c2paClientClearManifestsFromCacheRunnable.getTask();
    }

    public Task<C2paResult> embedManifestToFile(String str, String str2, String str3, List<String> list) {
        Log.m9289d(TAG, "embedManifestToFile()");
        C2paClientEmbedManifestRunnable c2paClientEmbedManifestRunnable = new C2paClientEmbedManifestRunnable(this.mServiceExecutor);
        c2paClientEmbedManifestRunnable.setJson(str);
        c2paClientEmbedManifestRunnable.setTargetPath(str2);
        c2paClientEmbedManifestRunnable.setParentPath(str3);
        c2paClientEmbedManifestRunnable.setIngredientPaths(list);
        this.mServiceExecutor.execute(c2paClientEmbedManifestRunnable);
        return c2paClientEmbedManifestRunnable.getTask();
    }

    public Task<IDpsC2pa> getC2paService() {
        C2paGetServiceRunnable c2paGetServiceRunnable = new C2paGetServiceRunnable(this.mServiceExecutor);
        this.mServiceExecutor.execute(c2paGetServiceRunnable);
        return c2paGetServiceRunnable.getTask();
    }

    public Task<C2paResult> getManifestsAsString(String str) {
        Log.m9289d(TAG, "getManifestsAsString()");
        C2paClientGetManifestRunnable c2paClientGetManifestRunnable = new C2paClientGetManifestRunnable(this.mServiceExecutor);
        c2paClientGetManifestRunnable.setFilePath(str);
        this.mServiceExecutor.execute(c2paClientGetManifestRunnable);
        return c2paClientGetManifestRunnable.getTask();
    }

    public Task<Boolean> isC2paExist(String str) {
        Log.m9289d(TAG, "isC2paExist()");
        C2paClientIsC2paExistRunnable c2paClientIsC2paExistRunnable = new C2paClientIsC2paExistRunnable(this.mServiceExecutor);
        c2paClientIsC2paExistRunnable.setParentPath(str);
        this.mServiceExecutor.execute(c2paClientIsC2paExistRunnable);
        return c2paClientIsC2paExistRunnable.getTask();
    }

    public void release() {
        Log.m9289d(TAG, "release()");
        this.mServiceExecutor.deInit();
    }

    public Task<String> saveManifestsToCache(String str) {
        Log.m9289d(TAG, "saveManifestsToCache()");
        C2paClientSaveManifestsToCacheRunnable c2paClientSaveManifestsToCacheRunnable = new C2paClientSaveManifestsToCacheRunnable(this.mServiceExecutor);
        c2paClientSaveManifestsToCacheRunnable.setFilePath(str);
        this.mServiceExecutor.execute(c2paClientSaveManifestsToCacheRunnable);
        return c2paClientSaveManifestsToCacheRunnable.getTask();
    }

    public Task<C2paResult> saveToCacheEmbedToFile(String str, String str2, String str3, List<String> list) {
        Log.m9289d(TAG, "saveToCacheEmbedToFile()");
        C2paClientSaveToCacheEmbedToFileRunnable c2paClientSaveToCacheEmbedToFileRunnable = new C2paClientSaveToCacheEmbedToFileRunnable(this.mServiceExecutor);
        c2paClientSaveToCacheEmbedToFileRunnable.setJson(str);
        c2paClientSaveToCacheEmbedToFileRunnable.setTargetPath(str2);
        c2paClientSaveToCacheEmbedToFileRunnable.setParentPath(str3);
        c2paClientSaveToCacheEmbedToFileRunnable.setIngredientPaths(list);
        this.mServiceExecutor.execute(c2paClientSaveToCacheEmbedToFileRunnable);
        return c2paClientSaveToCacheEmbedToFileRunnable.getTask();
    }
}
