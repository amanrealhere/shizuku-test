package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface Rule {
    double getScore(List<LttOcrResult.BlockInfo> list);
}
