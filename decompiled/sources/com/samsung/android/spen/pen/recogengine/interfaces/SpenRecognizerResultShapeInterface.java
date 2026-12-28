package com.samsung.android.spen.pen.recogengine.interfaces;

import com.samsung.android.spen.pen.document.SpenObjectContainer;
import com.samsung.android.spen.pen.plugin.interfaces.SpenRecognizerResultInterface;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/interfaces/SpenRecognizerResultShapeInterface;", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface;", "getCandidateShapeCount", "", "getCandidateShapeName", "", "index", "getCandidateShape", "Lcom/samsung/android/spen/pen/document/SpenObjectContainer;", "getCandidateRelevance", "", "getStrokeIndex", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenRecognizerResultShapeInterface extends SpenRecognizerResultInterface {
    float getCandidateRelevance(int index);

    SpenObjectContainer getCandidateShape(int index);

    int getCandidateShapeCount();

    String getCandidateShapeName(int index);

    int[] getStrokeIndex();
}
