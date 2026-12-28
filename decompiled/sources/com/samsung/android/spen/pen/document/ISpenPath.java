package com.samsung.android.spen.pen.document;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&J8\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0001H&¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenPath;", "", "moveTo", "", "x", "", "y", "lineTo", "quadTo", "x1", "y1", "x2", "y2", "cubicTo", "x3", "y3", ExtensionConst.VALUE_SCS_OP_CLOSE, "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenPath {
    void close();

    void cubicTo(float x2, float y6, float x5, float y11, float x11, float y12);

    Object getRawObject();

    void lineTo(float x2, float y6);

    void moveTo(float x2, float y6);

    void quadTo(float x2, float y6, float x5, float y11);
}
