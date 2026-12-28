package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.RoutineInfo;

/* JADX INFO: loaded from: classes2.dex */
public interface RoutineInfoManager {
    RoutineInfo getRoutineByActionInstanceId(Context context, long actionInstanceId);
}
