package com.samsung.android.sdk.scs.p071ai.extension.lts;

/* JADX INFO: loaded from: classes2.dex */
public interface ILongTextSummarizer {
    void addOnCompleteListener(OnCompleteListener<LtsResult> onCompleteListener);

    boolean process(String str);

    void stop();
}
