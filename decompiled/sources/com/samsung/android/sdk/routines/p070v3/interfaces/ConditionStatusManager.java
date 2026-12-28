package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ConditionStatus;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ConditionStatusManager {
    void notifyConditionChanged(Context context, String conditionTag);

    void notifyConditionChanged(Context context, String conditionTag, int instanceId);

    List<ConditionStatus> queryAllConditionStatus(Context context, String conditionTag);
}
