package com.samsung.android.app.routine.routines.generated;

import android.content.Context;
import com.samsung.android.app.routine.CaptureToolActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory;

/* JADX INFO: loaded from: classes.dex */
public final class CaptureToolActionHandlerActionFactory implements RoutineActionHandlerFactory {
    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory
    public RoutineActionHandler create(Context context) {
        return new CaptureToolActionHandler();
    }
}
