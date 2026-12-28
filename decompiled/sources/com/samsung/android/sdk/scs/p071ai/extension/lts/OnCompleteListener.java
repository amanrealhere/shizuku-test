package com.samsung.android.sdk.scs.p071ai.extension.lts;

/* JADX INFO: loaded from: classes2.dex */
public interface OnCompleteListener<T> {
    void onComplete();

    void onError(T t5);

    void onNext(T t5);
}
