package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ActionProgress;
import com.samsung.android.sdk.routines.p070v3.data.ActionResult;
import com.samsung.android.sdk.routines.p070v3.data.ActionStatus;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ActionStatusManager {
    void completeSuspendedAction(Context context, long actionInstanceId, ActionResult result);

    List<ActionStatus> queryAllActionStatus(Context context, String actionTag);

    void reportSuspendedActionProgress(Context context, long actionInstanceId, ActionProgress progress);
}
