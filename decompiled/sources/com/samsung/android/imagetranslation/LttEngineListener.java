package com.samsung.android.imagetranslation;

import android.graphics.Bitmap;
import com.samsung.android.imagetranslation.data.MaskResponse;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;

/* JADX INFO: loaded from: classes.dex */
public interface LttEngineListener {
    void onFailure(int i11, int i12);

    void onInPaintingSuccess(int i11, InpainterResult inpainterResult);

    default void onMaskAvailable(int i11, MaskResponse maskResponse) {
    }

    default void onMessageReceived(int i11, Object obj) {
    }

    default void onRenderFailure(String str) {
    }

    void onRenderSuccess(int i11, Bitmap bitmap);

    default void onRenderSuccess(Bitmap bitmap) {
    }
}
