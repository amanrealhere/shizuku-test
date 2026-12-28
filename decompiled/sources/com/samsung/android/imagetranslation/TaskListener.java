package com.samsung.android.imagetranslation;

import android.graphics.Bitmap;
import com.samsung.android.imagetranslation.data.MaskResponse;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;

/* JADX INFO: loaded from: classes.dex */
public interface TaskListener {
    void onFailure(int i11, int i12);

    void onInpaintingSuccess(int i11, InpainterResult inpainterResult);

    void onMaskAvailable(int i11, MaskResponse maskResponse);

    void onRenderSuccess(int i11, Bitmap bitmap);
}
