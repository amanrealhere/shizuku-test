package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.samsung.android.sdk.routines.p070v3.data.SupportStatus;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class SupportStateDispatcher {
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX INFO: renamed from: a */
    public static Bundle m8652a(Context context, Bundle bundle) {
        SupportStatus supportStatusIsSupported;
        int i11;
        ArrayList<String> stringArrayList = bundle.getStringArrayList(ExtraKey.SUPPORT_TAGS.getValue());
        int[] intArray = bundle.getIntArray(ExtraKey.SUPPORT_TYPES.getValue());
        if (stringArrayList == null || intArray == null || stringArrayList.size() != intArray.length) {
            return null;
        }
        for (int i12 = 0; i12 < intArray.length; i12++) {
            if (stringArrayList.get(i12) == null || !((i11 = intArray[i12]) == 1 || i11 == 2)) {
                return null;
            }
        }
        RoutineSdkImpl routineSdkImpl = RoutineSdkImpl.LazyHolder.f18081a;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(stringArrayList.size());
        for (int i13 = 0; i13 < intArray.length; i13++) {
            String str = stringArrayList.get(i13);
            try {
                if (intArray[i13] == 1) {
                    RoutineActionHandler routineActionHandlerM8650a = routineSdkImpl.m8650a(str);
                    if (routineActionHandlerM8650a != null) {
                        supportStatusIsSupported = routineActionHandlerM8650a.isSupported(context, str);
                    } else {
                        supportStatusIsSupported = null;
                    }
                } else {
                    RoutineConditionHandler routineConditionHandlerM8651b = routineSdkImpl.m8651b(str);
                    if (routineConditionHandlerM8651b != null) {
                        supportStatusIsSupported = routineConditionHandlerM8651b.isSupported(context, str);
                    } else {
                        supportStatusIsSupported = null;
                    }
                }
                if (supportStatusIsSupported != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(ExtraKey.SUPPORT_TAG.getValue(), str);
                    bundle2.putInt(ExtraKey.SUPPORT_TYPE.getValue(), intArray[i13]);
                    bundle2.putInt(ExtraKey.SUPPORT_STATE.getValue(), supportStatusIsSupported.getValue());
                    arrayList.add(bundle2);
                }
            } catch (RuntimeException e2) {
                Log.m8645e("SupportStateDispatcher", "getSupportStates: failed for tag=" + str, e2);
            }
        }
        Bundle bundle3 = new Bundle();
        bundle3.putParcelableArrayList(ExtraKey.SUPPORT_RESULTS.getValue(), arrayList);
        return bundle3;
    }
}
