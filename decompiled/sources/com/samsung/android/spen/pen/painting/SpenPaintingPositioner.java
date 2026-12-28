package com.samsung.android.spen.pen.painting;

import com.samsung.android.spen.pen.paintingcore.ICoreSpenPaintingPositioner;
import com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/painting/SpenPaintingPositioner;", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner;", "core", "Lcom/samsung/android/spen/pen/paintingcore/ICoreSpenPaintingPositioner;", "<init>", "(Lcom/samsung/android/spen/pen/paintingcore/ICoreSpenPaintingPositioner;)V", "value", "", "minScale", "getMinScale", "()F", "setMinScale", "(F)V", "maxScale", "getMaxScale", "setMaxScale", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "contentScaleMode", "getContentScaleMode", "()Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;", "setContentScaleMode", "(Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$ContentScaleMode;)V", "lockRotation", "", "setPositionChangedListener", "listener", "Lcom/samsung/android/spen/pen/paintingcore/SpenIPaintingPositioner$PositionChangedListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
final class SpenPaintingPositioner implements SpenIPaintingPositioner {
    private final ICoreSpenPaintingPositioner core;

    public SpenPaintingPositioner(ICoreSpenPaintingPositioner core) {
        AbstractC6405j.m14278f(core, "core");
        this.core = core;
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public SpenIPaintingPositioner.ContentScaleMode getContentScaleMode() {
        return SpenIPaintingPositioner.ContentScaleMode.INSTANCE.valueOf(this.core.getContentScaleMode());
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public float getMaxScale() {
        return this.core.getMaxScale();
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public float getMinScale() {
        return this.core.getMinScale();
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public void lockRotation() {
        this.core.lockRotation();
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public void setContentScaleMode(SpenIPaintingPositioner.ContentScaleMode contentScaleMode) {
        ICoreSpenPaintingPositioner iCoreSpenPaintingPositioner = this.core;
        if (contentScaleMode == null) {
            contentScaleMode = SpenIPaintingPositioner.ContentScaleMode.MATCH_PIXEL;
        }
        iCoreSpenPaintingPositioner.setContentScaleMode(contentScaleMode.getValue());
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public void setMaxScale(float f11) {
        this.core.setMaxScale(f11);
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public void setMinScale(float f11) {
        this.core.setMinScale(f11);
    }

    @Override // com.samsung.android.spen.pen.paintingcore.SpenIPaintingPositioner
    public void setPositionChangedListener(SpenIPaintingPositioner.PositionChangedListener listener) {
        this.core.setPositionChangedListener(listener);
    }
}
