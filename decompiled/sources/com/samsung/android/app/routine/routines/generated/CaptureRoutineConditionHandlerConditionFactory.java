package com.samsung.android.app.routine.routines.generated;

import android.content.Context;
import com.samsung.android.app.routine.CaptureRoutineConditionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandlerFactory;

/* JADX INFO: loaded from: classes.dex */
public final class CaptureRoutineConditionHandlerConditionFactory implements RoutineConditionHandlerFactory {
    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandlerFactory
    public RoutineConditionHandler create(Context context) {
        return new CaptureRoutineConditionHandler();
    }
}
