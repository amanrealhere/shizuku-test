package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public interface RoutineSdk {
    ActionStatusManager getActionStatusManager();

    ConditionStatusManager getConditionStatusManager();

    RoutineInfoManager getRoutineInfoManager();

    long getRoutinesVersionCode(Context context);

    int getSdkVersionCode(Context context);

    @Deprecated
    void setActionHandler(String tag, RoutineActionHandler actionHandler);

    @Deprecated
    void setConditionHandler(String tag, RoutineConditionHandler conditionHandler);

    @Deprecated
    void setHandler(RoutineConditionHandler conditionHandler, RoutineActionHandler actionHandler);
}
