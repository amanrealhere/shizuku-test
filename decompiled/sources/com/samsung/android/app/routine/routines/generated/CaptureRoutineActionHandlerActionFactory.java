package com.samsung.android.app.routine.routines.generated;

import android.content.Context;
import com.samsung.android.app.routine.CaptureRoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory;

/* JADX INFO: loaded from: classes.dex */
public final class CaptureRoutineActionHandlerActionFactory implements RoutineActionHandlerFactory {
    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory
    public RoutineActionHandler create(Context context) {
        return new CaptureRoutineActionHandler();
    }
}
