package com.samsung.android.spen.pen.paintingcore;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0016\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u0018\u0010\u000b\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/spen/pen/paintingcore/ICoreSpenPaintingPositioner;", "", "minScale", "", "getMinScale", "()F", "setMinScale", "(F)V", "maxScale", "getMaxScale", "setMaxScale", "contentScaleMode", "", "getContentScaleMode", "()I", "setContentScaleMode", "(I)V", "lockRotation", "", "setPositionChangedListener", "listener", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$PositionChangedListener;", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenPaintingPositioner {
    int getContentScaleMode();

    float getMaxScale();

    float getMinScale();

    Object getRawObject();

    void lockRotation();

    void setContentScaleMode(int i11);

    void setMaxScale(float f11);

    void setMinScale(float f11);

    void setPositionChangedListener(SpenIPaintingPositioner.PositionChangedListener listener);
}
