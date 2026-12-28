package com.samsung.android.spen.pen.engine;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.pen.document.ISpenPageDoc;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/ICoreSpenCapturePage;", "", "setPageDoc", "", "pageDoc", "Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "capturePage", "Landroid/graphics/Bitmap;", "ratio", "", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "captureRect", ImageConst.KEY_RECT, "Landroid/graphics/RectF;", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenCapturePage {
    Bitmap capturePage(float ratio);

    Bitmap capturePage(int width, int height);

    Bitmap captureRect(RectF rect);

    void close();

    void setPageDoc(ISpenPageDoc pageDoc);
}
