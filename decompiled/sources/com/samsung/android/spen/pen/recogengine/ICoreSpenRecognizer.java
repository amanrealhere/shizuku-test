package com.samsung.android.spen.pen.recogengine;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.spen.pen.document.SpenObjectStroke;
import com.samsung.android.spen.pen.plugin.interfaces.SpenRecognizerResultContainerInterface;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\b\u0010\u001e\u001a\u00020\u0003H&¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;", "", "addStroke", "", "stroke", "Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "xdata", "", "ydata", "clearStrokes", "recognize", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultContainerInterface;", "setDisplayMetrics", "xDpi", "", "yDpi", "setRecognizerType", "type", "Lcom/samsung/android/spen/pen/recogengine/SpenRecognizer$RecognizerType;", "createResourceProvider", ImageConst.ImageUpscaleConst.KEY_ENGINE_TYPE, "Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$EngineType;", "resourceType", "Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$ResourceType;", "getResourceProvider", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenResourceProvider;", "setAnalyzerData", "data", "", "setLineSplitterData", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenRecognizer {
    void addStroke(SpenObjectStroke stroke);

    void addStroke(float[] xdata, float[] ydata);

    void clearStrokes();

    void close();

    void createResourceProvider(SpenResourceProvider.EngineType engineType, SpenResourceProvider.ResourceType resourceType);

    ICoreSpenResourceProvider getResourceProvider();

    SpenRecognizerResultContainerInterface recognize();

    void setAnalyzerData(byte[] data);

    void setDisplayMetrics(float xDpi, float yDpi);

    void setLineSplitterData(byte[] data);

    void setRecognizerType(SpenRecognizer.RecognizerType type);
}
