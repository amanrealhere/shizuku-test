package com.samsung.android.sdk.scs.p071ai.language.spac.image;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageEditParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImagesResponse;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageClient {
    Task<ImagesResponse> edit(ImageEditParams imageEditParams);
}
