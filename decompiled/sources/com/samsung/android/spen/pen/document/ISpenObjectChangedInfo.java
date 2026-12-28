package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenObjectChangedInfo;", "", "type", "", "getType", "()I", "property", "getProperty", "objectBase", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "getObjectBase", "()Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "beforeRect", "Landroid/graphics/RectF;", "getBeforeRect", "()Landroid/graphics/RectF;", "afterRect", "getAfterRect", "objectList", "", "getObjectList", "()Ljava/util/List;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenObjectChangedInfo {
    RectF getAfterRect();

    RectF getBeforeRect();

    ISpenObjectBase getObjectBase();

    List<ISpenObjectBase> getObjectList();

    int getProperty();

    int getType();
}
