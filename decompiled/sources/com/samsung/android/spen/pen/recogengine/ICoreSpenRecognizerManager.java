package com.samsung.android.spen.pen.recogengine;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizerManager;", "", "createRecognizer", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;", "pluginPackage", "", "destroyRecognizer", "", "recognizer", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenRecognizerManager {
    void close();

    ICoreSpenRecognizer createRecognizer();

    ICoreSpenRecognizer createRecognizer(String pluginPackage);

    void destroyRecognizer(ICoreSpenRecognizer recognizer);
}
