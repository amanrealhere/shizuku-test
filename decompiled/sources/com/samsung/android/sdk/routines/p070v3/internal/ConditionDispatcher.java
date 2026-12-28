package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.ConditionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SatisfactionStatus;
import com.samsung.android.sdk.routines.p070v3.data.TargetInstanceInfo;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import com.samsung.android.sdk.routines.p070v3.template.ConfigTemplateIpc;
import com.samsung.android.sdk.routines.p070v3.util.RoutinePermissionChecker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
class ConditionDispatcher {

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.ConditionDispatcher$1 */
    public static /* synthetic */ class C29191 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18057a;

        static {
            int[] iArr = new int[ConditionMethod.values().length];
            f18057a = iArr;
            try {
                iArr[ConditionMethod.IS_SATISFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18057a[ConditionMethod.ON_ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18057a[ConditionMethod.ON_DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18057a[ConditionMethod.GET_LABEL_PARAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18057a[ConditionMethod.GET_AVAILABLE_ENUMERATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18057a[ConditionMethod.IS_VALID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18057a[ConditionMethod.IS_SUPPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18057a[ConditionMethod.GET_CONFIG_TEMPLATE_CONTENTS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18057a[ConditionMethod.GET_CONFIG_PREFLIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18057a[ConditionMethod.GET_ERROR_DIALOG_CONTENTS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18057a[ConditionMethod.ON_MIGRATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8623a(Context context, String str, Bundle bundle) {
        ConditionMethod conditionMethod;
        Bundle bundleM8630c;
        List<TargetInstanceInfo> list;
        String string = bundle.getString(ExtraKey.TAG.getValue());
        if (string == null) {
            Log.m8644e("ConditionDispatcher", "callConditionHandler - tag is null");
            return null;
        }
        RoutineSdkImpl routineSdkImpl = RoutineSdkImpl.LazyHolder.f18081a;
        RoutineConditionHandler routineConditionHandlerM8651b = routineSdkImpl.m8651b(string);
        if (routineConditionHandlerM8651b == null) {
            routineConditionHandlerM8651b = (RoutineConditionHandler) routineSdkImpl.f18079f.getWithTimeout(string, 3000L);
        }
        if (routineConditionHandlerM8651b == null) {
            Log.m8644e("ConditionDispatcher", "callConditionHandler - conditionHandler is null. tag=".concat(string));
            return null;
        }
        Log.m8646i("ConditionDispatcher", "callConditionHandler start - tag=" + string + ", method=" + str);
        ParameterValues parameterValuesFromJsonString = ParameterValues.fromJsonString(bundle.getString(ExtraKey.PARAMETER_VALUES.getValue(), ""));
        long j11 = bundle.getLong(ExtraKey.INSTANCE_ID.getValue(), 0L);
        int[] iArr = C29191.f18057a;
        ConditionMethod[] conditionMethodArrValues = ConditionMethod.values();
        int length = conditionMethodArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                Log.m8644e("ConditionMethod", "ConditionMethod.fromValue - not supported value: " + str);
                conditionMethod = ConditionMethod.UNKNOWN;
                break;
            }
            conditionMethod = conditionMethodArrValues[i11];
            if (conditionMethod.f18059a.equals(str)) {
                break;
            }
            i11++;
        }
        switch (iArr[conditionMethod.ordinal()]) {
            case 1:
                bundleM8630c = m8630c(context, routineConditionHandlerM8651b, string, parameterValuesFromJsonString, j11);
                break;
            case 2:
                routineConditionHandlerM8651b.onEnabled(context, string, parameterValuesFromJsonString, j11);
                bundleM8630c = null;
                break;
            case 3:
                routineConditionHandlerM8651b.onDisabled(context, string, parameterValuesFromJsonString, j11);
                bundleM8630c = null;
                break;
            case 4:
                bundleM8630c = m8628b(context, routineConditionHandlerM8651b, string, parameterValuesFromJsonString, j11);
                break;
            case 5:
                bundleM8630c = EnumerationDispatch.getAvailableEnumerations(context, routineConditionHandlerM8651b, string, bundle);
                break;
            case 6:
                bundleM8630c = m8622a(context, routineConditionHandlerM8651b, string, parameterValuesFromJsonString, j11);
                break;
            case 7:
                bundleM8630c = new Bundle();
                bundleM8630c.putInt(ExtraKey.RESULT_INT.getValue(), routineConditionHandlerM8651b.isSupported(context, string).getValue());
                break;
            case 8:
                bundleM8630c = new Bundle();
                bundleM8630c.putBundle(ExtraKey.CONFIG_TEMPLATE.getValue(), routineConditionHandlerM8651b.onRequestTemplateContents(context, string).toBundle());
                break;
            case 9:
                bundleM8630c = new Bundle();
                bundleM8630c.putBundle(ExtraKey.CONFIG_PREFLIGHT.getValue(), ConfigTemplateIpc.preflightToBundle(routineConditionHandlerM8651b.onRequestConfigPreflight(context, string)));
                break;
            case 10:
                int i12 = bundle.getInt(ExtraKey.RESULT_INT.getValue(), 0);
                bundleM8630c = new Bundle();
                bundleM8630c.putBundle(ExtraKey.ERROR_DIALOG_CONTENTS.getValue(), routineConditionHandlerM8651b.onRequestErrorDialogContents(context, string, i12, j11).toBundle());
                break;
            case 11:
                bundleM8630c = new Bundle();
                String value = ExtraKey.MIGRATED_PARAMETER.getValue();
                ArrayList<String> stringArrayList = bundle.getStringArrayList(ExtraKey.TARGET_INSTANCES.getValue());
                if (stringArrayList == null) {
                    Log.m8644e("ConditionDispatcher", "getTargetInstances() targetInstances is null");
                    list = Collections.EMPTY_LIST;
                } else {
                    ArrayList arrayList = new ArrayList();
                    C13107k c13107k = new C13107k();
                    int size = stringArrayList.size();
                    int i13 = 0;
                    while (i13 < size) {
                        String str2 = stringArrayList.get(i13);
                        i13++;
                        arrayList.add((TargetInstanceInfo) c13107k.m22571d(str2, TargetInstanceInfo.class));
                    }
                    list = arrayList;
                }
                bundleM8630c.putString(value, routineConditionHandlerM8651b.onMigrate(context, list));
                break;
            default:
                Log.m8644e("ConditionDispatcher", "callConditionHandler - not supported method: " + str);
                bundleM8630c = null;
                break;
        }
        Log.m8646i("ConditionDispatcher", "callConditionHandler end - tag=" + string + ", method=" + str);
        return bundleM8630c;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m8628b(Context context, RoutineConditionHandler routineConditionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ConditionDispatcher", "getParameterLabel: begin");
        return new BlockingCallDelegator(str).delegate(new C2926f(routineConditionHandler, context, str, parameterValues, j11, 2));
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m8630c(Context context, RoutineConditionHandler routineConditionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ConditionDispatcher", "isSatisfied: begin");
        return new BlockingCallDelegator(str).delegate(new C2926f(routineConditionHandler, context, str, parameterValues, j11, 0));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m8629b(RoutineConditionHandler routineConditionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineConditionHandler.getParameterLabel(context, str, parameterValues, j11, new C2922b(resumeCallback, 5));
        Log.m8646i("ConditionDispatcher", "getParameterLabel: methodCall - end");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Unit m8631c(RoutineConditionHandler routineConditionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineConditionHandler.isSatisfied(context, str, parameterValues, j11, new C2922b(resumeCallback, 7));
        Log.m8646i("ConditionDispatcher", "isSatisfied: methodCall - end");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8626a(ResumeCallback resumeCallback, SatisfactionStatus satisfactionStatus) {
        Bundle bundle = new Bundle();
        bundle.putInt(ExtraKey.RESULT_INT.getValue(), satisfactionStatus.getValue());
        resumeCallback.resume(bundle);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8627a(ResumeCallback resumeCallback, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(ExtraKey.CONFIG_LABEL_PARAMS.getValue(), str);
        resumeCallback.resume(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007d  */
    /* JADX INFO: renamed from: a */
    public static Bundle m8622a(Context context, RoutineConditionHandler routineConditionHandler, String str, ParameterValues parameterValues, long j11) {
        Bundle bundle;
        Log.m8646i("ConditionDispatcher", "checkValidity: begin");
        try {
            Set<String> requiredPermissions = routineConditionHandler.getRequiredPermissions(context, str);
            if (requiredPermissions == null || requiredPermissions.isEmpty()) {
                bundle = null;
            } else {
                RoutinePermissionChecker.PermissionCheckResult permissionCheckResultCheckPermissionsWithDetails = RoutinePermissionChecker.checkPermissionsWithDetails(context, new ArrayList(requiredPermissions));
                if (permissionCheckResultCheckPermissionsWithDetails.checkResult == RoutinePermissionChecker.CheckResult.GRANTED) {
                    bundle = null;
                } else {
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("checkValidity: permission denied, tag=", str, ", permission=");
                    sbM8501r.append(permissionCheckResultCheckPermissionsWithDetails.deniedPermission);
                    Log.m8647w("ConditionDispatcher", sbM8501r.toString());
                    ConditionValidity.Validity validity = ConditionValidity.Validity.PERMISSION_DENIED;
                    String str2 = permissionCheckResultCheckPermissionsWithDetails.deniedPermission;
                    String str3 = permissionCheckResultCheckPermissionsWithDetails.checkResult.name() + ": " + permissionCheckResultCheckPermissionsWithDetails.deniedPermission;
                    bundle = new Bundle();
                    bundle.putInt(ExtraKey.RESULT_INT.getValue(), validity.value);
                    if (str2 != null) {
                        bundle.putString(ExtraKey.DENIED_PERMISSION.getValue(), str2);
                    }
                    bundle.putString(ExtraKey.ERROR_MESSAGE.getValue(), str3);
                }
            }
        } catch (LinkageError | RuntimeException e2) {
            Log.m8645e("ConditionDispatcher", "Cannot resolve required permissions for tag=".concat(str), e2);
            ConditionValidity.Validity validity2 = ConditionValidity.Validity.NOT_AVAILABLE;
            String str4 = RoutinePermissionChecker.CheckResult.REQUIRED_PERMISSIONS_UNAVAILABLE.name() + ": " + str;
            Bundle bundle2 = new Bundle();
            bundle2.putInt(ExtraKey.RESULT_INT.getValue(), validity2.value);
            bundle2.putString(ExtraKey.ERROR_MESSAGE.getValue(), str4);
            bundle = bundle2;
        }
        return bundle != null ? bundle : new BlockingCallDelegator(str).delegate(new C2926f(routineConditionHandler, context, str, parameterValues, j11, 1));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m8624a(RoutineConditionHandler routineConditionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineConditionHandler.checkValidity(context, str, parameterValues, j11, new C2922b(resumeCallback, 6));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8625a(ResumeCallback resumeCallback, ConditionValidity conditionValidity) {
        Bundle bundle = new Bundle();
        ConditionValidity.Validity validity = conditionValidity.validity;
        if (validity == ConditionValidity.Validity.CUSTOM_ERROR) {
            bundle.putInt(ExtraKey.RESULT_TYPE.getValue(), 16);
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), conditionValidity.customCode);
        } else if (validity == ConditionValidity.Validity.CUSTOM_WARNING) {
            bundle.putInt(ExtraKey.RESULT_TYPE.getValue(), 32);
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), conditionValidity.customCode);
        } else {
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), conditionValidity.validity.value);
        }
        resumeCallback.resume(bundle);
        Log.m8646i("ConditionDispatcher", "checkValidity: methodCall - end");
    }
}
