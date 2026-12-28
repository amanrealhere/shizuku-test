package com.samsung.android.spen.pen.setting;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0019\u0018\u0000 42\u00020\u0001:\u00014B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u0010R$\u0010(\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R$\u0010+\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R$\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0010R$\u00101\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!¨\u00065"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenBrushLayoutInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "<init>", "(Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "setCoreImpl$SPenApi_release", "value", "", ImageEditorConst.KEY_PARAM_STYLE, "getStyle", "()I", "setStyle", "(I)V", "penViewType", "getPenViewType", "setPenViewType", "", "moveable", "getMoveable", "()Z", "setMoveable", "(Z)V", "isOpened", "setOpened", "", "penWidthRatio", "getPenWidthRatio", "()F", "setPenWidthRatio", "(F)V", "penHeightRatio", "getPenHeightRatio", "setPenHeightRatio", "penAlign", "getPenAlign", "setPenAlign", "colorWidthRatio", "getColorWidthRatio", "setColorWidthRatio", "colorHeightRatio", "getColorHeightRatio", "setColorHeightRatio", "colorAlign", "getColorAlign", "setColorAlign", "spaceRatio", "getSpaceRatio", "setSpaceRatio", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenBrushLayoutInfo {
    public static final int ALIGN_BOTTOM = 0;
    public static final int ALIGN_END = 1;
    public static final int ALIGN_START = 2;
    public static final int ALIGN_TOP = 3;
    public static final int PEN_VIEW_TYPE_LIST = 2;
    public static final int PEN_VIEW_TYPE_OPEN_CLOSE = 1;
    public static final int STYLE_PACKED = 2;
    public static final int STYLE_SPREAD = 1;
    private ICoreSpenBrushLayoutInfo coreImpl;

    public SpenBrushLayoutInfo(ICoreSpenBrushLayoutInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final int getColorAlign() {
        return this.coreImpl.getColorAlign();
    }

    public final float getColorHeightRatio() {
        return this.coreImpl.getColorHeightRatio();
    }

    public final float getColorWidthRatio() {
        return this.coreImpl.getColorWidthRatio();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenBrushLayoutInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final boolean getMoveable() {
        return this.coreImpl.getMoveable();
    }

    public final int getPenAlign() {
        return this.coreImpl.getPenAlign();
    }

    public final float getPenHeightRatio() {
        return this.coreImpl.getPenHeightRatio();
    }

    public final int getPenViewType() {
        return this.coreImpl.getPenViewType();
    }

    public final float getPenWidthRatio() {
        return this.coreImpl.getPenWidthRatio();
    }

    public final float getSpaceRatio() {
        return this.coreImpl.getSpaceRatio();
    }

    public final int getStyle() {
        return this.coreImpl.getStyle();
    }

    public final boolean isOpened() {
        return this.coreImpl.getIsOpened();
    }

    public final void setColorAlign(int i11) {
        this.coreImpl.setColorAlign(i11);
    }

    public final void setColorHeightRatio(float f11) {
        this.coreImpl.setColorHeightRatio(f11);
    }

    public final void setColorWidthRatio(float f11) {
        this.coreImpl.setColorWidthRatio(f11);
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenBrushLayoutInfo iCoreSpenBrushLayoutInfo) {
        AbstractC6405j.m14278f(iCoreSpenBrushLayoutInfo, "<set-?>");
        this.coreImpl = iCoreSpenBrushLayoutInfo;
    }

    public final void setMoveable(boolean z9) {
        this.coreImpl.setMoveable(z9);
    }

    public final void setOpened(boolean z9) {
        this.coreImpl.setOpened(z9);
    }

    public final void setPenAlign(int i11) {
        this.coreImpl.setPenAlign(i11);
    }

    public final void setPenHeightRatio(float f11) {
        this.coreImpl.setPenHeightRatio(f11);
    }

    public final void setPenViewType(int i11) {
        this.coreImpl.setPenViewType(i11);
    }

    public final void setPenWidthRatio(float f11) {
        this.coreImpl.setPenWidthRatio(f11);
    }

    public final void setSpaceRatio(float f11) {
        this.coreImpl.setSpaceRatio(f11);
    }

    public final void setStyle(int i11) {
        this.coreImpl.setStyle(i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenBrushLayoutInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenBrushLayoutInfo iCoreSpenBrushLayoutInfoCreateSpenBrushLayoutInfo = SpenLoader.INSTANCE.createSpenBrushLayoutInfo();
        this(iCoreSpenBrushLayoutInfoCreateSpenBrushLayoutInfo == null ? new LocalSpenBrushLayoutInfo() : iCoreSpenBrushLayoutInfoCreateSpenBrushLayoutInfo);
    }
}
