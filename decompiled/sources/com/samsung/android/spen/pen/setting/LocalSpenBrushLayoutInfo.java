package com.samsung.android.spen.pen.setting;

import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR\u001a\u0010!\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001a\u0010$\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001a\u0010'\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\u001a\u0010*\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001a¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/LocalSpenBrushLayoutInfo;", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "<init>", "()V", ImageEditorConst.KEY_PARAM_STYLE, "", "getStyle", "()I", "setStyle", "(I)V", "penViewType", "getPenViewType", "setPenViewType", "moveable", "", "getMoveable", "()Z", "setMoveable", "(Z)V", "isOpened", "setOpened", "penWidthRatio", "", "getPenWidthRatio", "()F", "setPenWidthRatio", "(F)V", "penHeightRatio", "getPenHeightRatio", "setPenHeightRatio", "penAlign", "getPenAlign", "setPenAlign", "colorWidthRatio", "getColorWidthRatio", "setColorWidthRatio", "colorHeightRatio", "getColorHeightRatio", "setColorHeightRatio", "colorAlign", "getColorAlign", "setColorAlign", "spaceRatio", "getSpaceRatio", "setSpaceRatio", "getRawObject", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LocalSpenBrushLayoutInfo implements ICoreSpenBrushLayoutInfo {
    private int colorAlign;
    private float colorHeightRatio;
    private float colorWidthRatio;
    private boolean isOpened;
    private boolean moveable;
    private int penAlign;
    private float penHeightRatio;
    private int penViewType;
    private float penWidthRatio;
    private float spaceRatio;
    private int style;

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public int getColorAlign() {
        return this.colorAlign;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public float getColorHeightRatio() {
        return this.colorHeightRatio;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public float getColorWidthRatio() {
        return this.colorWidthRatio;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public boolean getMoveable() {
        return this.moveable;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public int getPenAlign() {
        return this.penAlign;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public float getPenHeightRatio() {
        return this.penHeightRatio;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public int getPenViewType() {
        return this.penViewType;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public float getPenWidthRatio() {
        return this.penWidthRatio;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public Object getRawObject() {
        return this;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public float getSpaceRatio() {
        return this.spaceRatio;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public int getStyle() {
        return this.style;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    /* JADX INFO: renamed from: isOpened, reason: from getter */
    public boolean getIsOpened() {
        return this.isOpened;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setColorAlign(int i11) {
        this.colorAlign = i11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setColorHeightRatio(float f11) {
        this.colorHeightRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setColorWidthRatio(float f11) {
        this.colorWidthRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setMoveable(boolean z9) {
        this.moveable = z9;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setOpened(boolean z9) {
        this.isOpened = z9;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setPenAlign(int i11) {
        this.penAlign = i11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setPenHeightRatio(float f11) {
        this.penHeightRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setPenViewType(int i11) {
        this.penViewType = i11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setPenWidthRatio(float f11) {
        this.penWidthRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setSpaceRatio(float f11) {
        this.spaceRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo
    public void setStyle(int i11) {
        this.style = i11;
    }
}
