package com.samsung.android.sdk.scs.p071ai;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.extension.lts.ILongTextSummarizer;
import com.samsung.android.sdk.scs.p071ai.extension.lts.LongTextSummarizer;
import com.samsung.android.sdk.scs.p071ai.language.Summarizer;

/* JADX INFO: loaded from: classes2.dex */
public class AiServicesExtension {
    private AiServicesExtension() {
    }

    public static ILongTextSummarizer getLongTextSummarizer(Context context, Summarizer summarizer) {
        return new LongTextSummarizer(context, summarizer);
    }
}
