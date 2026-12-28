package com.samsung.android.spen.pen;

import com.samsung.android.app.routine.CaptureRoutineContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0016\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007R\u0018\u0010\u0011\u001a\u00020\u0012X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "", "type", "", "getType", "()I", "setType", "(I)V", CaptureRoutineContract.Tool.PARAM_SIZE, "", "getSize", "()F", "setSize", "(F)V", "target", "getTarget", "setTarget", "isRemoveShapeEnabled", "", "()Z", "setRemoveShapeEnabled", "(Z)V", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingRemoverInfo {
    Object getRawObject();

    float getSize();

    int getTarget();

    int getType();

    boolean isRemoveShapeEnabled();

    void setRemoveShapeEnabled(boolean z9);

    void setSize(float f11);

    void setTarget(int i11);

    void setType(int i11);
}
