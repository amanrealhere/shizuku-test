package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0011H&J\u001a\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH&J\u001a\u0010!\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0003H&J\u0012\u0010\"\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\b\u0010#\u001a\u00020\u001aH&J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0000H&J\b\u0010&\u001a\u00020\u0001H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "", "type", "", "getType", "()I", ImageConst.KEY_RECT, "Landroid/graphics/RectF;", "getRect", "()Landroid/graphics/RectF;", "rotation", "", "getRotation", "()F", "setRotation", "(F)V", "visible", "", "getVisible", "()Z", "setVisible", "(Z)V", "lockState", "getLockState", "setLockState", "setRect", "", "regionOnly", "setExtraDataString", "key", "", "value", "getExtraDataString", "setExtraDataInt", "getExtraDataInt", "clearChangedFlag", "copy", TextConst.KEY_PARAM_SOURCE, "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenObjectBase {
    void clearChangedFlag();

    void copy(ISpenObjectBase source);

    int getExtraDataInt(String key);

    String getExtraDataString(String key);

    boolean getLockState();

    Object getRawObject();

    RectF getRect();

    float getRotation();

    int getType();

    boolean getVisible();

    void setExtraDataInt(String key, int value);

    void setExtraDataString(String key, String value);

    void setLockState(boolean z9);

    void setRect(RectF rect, boolean regionOnly);

    void setRotation(float f11);

    void setVisible(boolean z9);
}
