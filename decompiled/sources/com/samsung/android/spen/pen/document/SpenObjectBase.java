package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010 \u001a\u00020!2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0017J\u0018\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\b\u0010\u0010\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020%J\u0018\u0010'\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010(\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010%J\u0006\u0010)\u001a\u00020!J\u000e\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenObjectBase;)V", "getCoreImpl", "()Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "type", "", "getType", "()I", ImageConst.KEY_RECT, "Landroid/graphics/RectF;", "getRect", "()Landroid/graphics/RectF;", "value", "", "rotation", "getRotation", "()F", "setRotation", "(F)V", "", "visible", "getVisible", "()Z", "setVisible", "(Z)V", "lockState", "getLockState", "setLockState", "setRect", "", "regionOnly", "setExtraDataString", "key", "", "getExtraDataString", "setExtraDataInt", "getExtraDataInt", "clearChangedFlag", "copy", TextConst.KEY_PARAM_SOURCE, "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenObjectBase {
    public static final int TYPE_CONTAINER = 4;
    public static final int TYPE_IMAGE = 3;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_SHAPE = 7;
    public static final int TYPE_STROKE = 1;
    public static final int TYPE_TEXT_BOX = 2;
    private final ISpenObjectBase coreImpl;

    public SpenObjectBase(ISpenObjectBase coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final void clearChangedFlag() {
        this.coreImpl.clearChangedFlag();
    }

    public final void copy(SpenObjectBase source) {
        AbstractC6405j.m14278f(source, "source");
        this.coreImpl.copy(source.coreImpl);
    }

    public final ISpenObjectBase getCoreImpl() {
        return this.coreImpl;
    }

    public final int getExtraDataInt(String key) {
        return this.coreImpl.getExtraDataInt(key);
    }

    public final String getExtraDataString(String key) {
        AbstractC6405j.m14278f(key, "key");
        return this.coreImpl.getExtraDataString(key);
    }

    public final boolean getLockState() {
        return this.coreImpl.getLockState();
    }

    public final RectF getRect() {
        return this.coreImpl.getRect();
    }

    public final float getRotation() {
        return this.coreImpl.getRotation();
    }

    public final int getType() {
        return this.coreImpl.getType();
    }

    public final boolean getVisible() {
        return this.coreImpl.getVisible();
    }

    public final void setExtraDataInt(String key, int value) {
        this.coreImpl.setExtraDataInt(key, value);
    }

    public final void setExtraDataString(String key, String value) {
        AbstractC6405j.m14278f(key, "key");
        this.coreImpl.setExtraDataString(key, value);
    }

    public final void setLockState(boolean z9) {
        this.coreImpl.setLockState(z9);
    }

    public final void setRect(RectF rect, boolean regionOnly) {
        AbstractC6405j.m14278f(rect, "rect");
        this.coreImpl.setRect(rect, regionOnly);
    }

    public final void setRotation(float f11) {
        this.coreImpl.setRotation(f11);
    }

    public final void setVisible(boolean z9) {
        this.coreImpl.setVisible(z9);
    }
}
