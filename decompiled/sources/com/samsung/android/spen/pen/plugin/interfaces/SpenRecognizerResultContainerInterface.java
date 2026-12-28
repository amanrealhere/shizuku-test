package com.samsung.android.spen.pen.plugin.interfaces;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultContainerInterface;", "", "getResultCount", "", "getResult", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface;", "index", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenRecognizerResultContainerInterface {
    SpenRecognizerResultInterface getResult(int index);

    int getResultCount();
}
