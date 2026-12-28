package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;

/* JADX INFO: loaded from: classes.dex */
interface LineBreaker {
    String getLinedString(LttOcrResult.BlockInfo blockInfo);
}
