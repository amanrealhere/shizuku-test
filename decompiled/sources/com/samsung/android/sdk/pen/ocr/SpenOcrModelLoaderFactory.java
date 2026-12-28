package com.samsung.android.sdk.pen.ocr;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrModelLoaderFactory {

    public enum MODEL_LOADER {
        PROVIDER_LATEST,
        PROVIDER_ONEUI411,
        ONEUI41,
        ASSETS
    }

    public static SpenIOcrModelLoader createModelLoader(Context context, SpenIOcrModelManager spenIOcrModelManager, MODEL_LOADER model_loader) {
        if (model_loader == MODEL_LOADER.PROVIDER_LATEST) {
            return new SpenOcrModelLoaderForDataProvider_Dynamic(context, spenIOcrModelManager);
        }
        if (model_loader == MODEL_LOADER.PROVIDER_ONEUI411) {
            return new SpenOcrModelLoaderForDataProvider(context, spenIOcrModelManager);
        }
        return model_loader == MODEL_LOADER.ONEUI41 ? new SpenOcrModelLoaderForDataProvider_OneUI41(context, spenIOcrModelManager) : new SpenOcrModelLoaderForLocalAssetFile(context, spenIOcrModelManager);
    }
}
