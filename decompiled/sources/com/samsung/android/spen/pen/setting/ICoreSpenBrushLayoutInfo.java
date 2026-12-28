package com.samsung.android.spen.pen.setting;

import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0018\bf\u0018\u00002\u00020\u0001J\b\u0010+\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u0018\u0010\u000b\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u00020\fX¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0013\u001a\u00020\u0014X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u00020\u0014X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0018\u0010\u001c\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0005\"\u0004\b\u001e\u0010\u0007R\u0018\u0010\u001f\u001a\u00020\u0014X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u0018\u0010\"\u001a\u00020\u0014X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u0018\u0010%\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0005\"\u0004\b'\u0010\u0007R\u0018\u0010(\u001a\u00020\u0014X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "", ImageEditorConst.KEY_PARAM_STYLE, "", "getStyle", "()I", "setStyle", "(I)V", "penViewType", "getPenViewType", "setPenViewType", "moveable", "", "getMoveable", "()Z", "setMoveable", "(Z)V", "isOpened", "setOpened", "penWidthRatio", "", "getPenWidthRatio", "()F", "setPenWidthRatio", "(F)V", "penHeightRatio", "getPenHeightRatio", "setPenHeightRatio", "penAlign", "getPenAlign", "setPenAlign", "colorWidthRatio", "getColorWidthRatio", "setColorWidthRatio", "colorHeightRatio", "getColorHeightRatio", "setColorHeightRatio", "colorAlign", "getColorAlign", "setColorAlign", "spaceRatio", "getSpaceRatio", "setSpaceRatio", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenBrushLayoutInfo {
    int getColorAlign();

    float getColorHeightRatio();

    float getColorWidthRatio();

    boolean getMoveable();

    int getPenAlign();

    float getPenHeightRatio();

    int getPenViewType();

    float getPenWidthRatio();

    Object getRawObject();

    float getSpaceRatio();

    int getStyle();

    boolean isOpened();

    void setColorAlign(int i11);

    void setColorHeightRatio(float f11);

    void setColorWidthRatio(float f11);

    void setMoveable(boolean z9);

    void setOpened(boolean z9);

    void setPenAlign(int i11);

    void setPenHeightRatio(float f11);

    void setPenViewType(int i11);

    void setPenWidthRatio(float f11);

    void setSpaceRatio(float f11);

    void setStyle(int i11);
}
