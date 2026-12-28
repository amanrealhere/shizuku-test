package com.samsung.android.spen.pen;

import com.samsung.android.app.routine.CaptureRoutineContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/spen/pen/LocalSpenSettingRemoverInfoImpl;", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "<init>", "()V", "type", "", "getType", "()I", "setType", "(I)V", CaptureRoutineContract.Tool.PARAM_SIZE, "", "getSize", "()F", "setSize", "(F)V", "target", "getTarget", "setTarget", "isRemoveShapeEnabled", "", "()Z", "setRemoveShapeEnabled", "(Z)V", "getRawObject", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LocalSpenSettingRemoverInfoImpl implements ICoreSpenSettingRemoverInfo {
    private boolean isRemoveShapeEnabled;
    private float size;
    private int target;
    private int type;

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public Object getRawObject() {
        return this;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public float getSize() {
        return this.size;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public int getTarget() {
        return this.target;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public int getType() {
        return this.type;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    /* JADX INFO: renamed from: isRemoveShapeEnabled, reason: from getter */
    public boolean getIsRemoveShapeEnabled() {
        return this.isRemoveShapeEnabled;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public void setRemoveShapeEnabled(boolean z9) {
        this.isRemoveShapeEnabled = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public void setSize(float f11) {
        this.size = f11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public void setTarget(int i11) {
        this.target = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo
    public void setType(int i11) {
        this.type = i11;
    }
}
