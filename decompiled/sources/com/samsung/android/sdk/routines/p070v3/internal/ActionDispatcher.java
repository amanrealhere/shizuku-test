package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.samsung.android.sdk.routines.p070v3.data.ActionResult;
import com.samsung.android.sdk.routines.p070v3.data.ActionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.TargetInstanceInfo;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.routines.p070v3.execution.ExecutionSnapshot;
import com.samsung.android.sdk.routines.p070v3.interfaces.ActionResultCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.TypedRoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.template.ConfigTemplateIpc;
import com.samsung.android.sdk.routines.p070v3.util.RoutinePermissionChecker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p610zc.C13107k;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
class ActionDispatcher {

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.ActionDispatcher$1 */
    public static /* synthetic */ class C29171 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18039a;

        static {
            int[] iArr = new int[ActionMethod.values().length];
            f18039a = iArr;
            try {
                iArr[ActionMethod.GET_CURRENT_PARAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18039a[ActionMethod.PERFORM_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18039a[ActionMethod.RECOVER_ACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18039a[ActionMethod.GET_LABEL_PARAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18039a[ActionMethod.GET_PARAMETER_REPRESENTATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18039a[ActionMethod.GET_AVAILABLE_ENUMERATIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18039a[ActionMethod.GET_PREVIEW_IMAGE_FILE_DESCRIPTOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18039a[ActionMethod.IS_VALID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18039a[ActionMethod.IS_SUPPORT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18039a[ActionMethod.GET_CONFIG_TEMPLATE_CONTENTS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18039a[ActionMethod.GET_CONFIG_PREFLIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18039a[ActionMethod.GET_ERROR_DIALOG_CONTENTS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18039a[ActionMethod.ON_MIGRATE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @FunctionalInterface
    public interface ActionExecution {
        void execute(ActionResultCallback callback);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8599a(Context context, String str, Bundle bundle) {
        ActionMethod actionMethod;
        Bundle bundleM8611b;
        List<TargetInstanceInfo> list;
        String string = bundle.getString(ExtraKey.TAG.getValue());
        if (string == null) {
            Log.m8644e("ActionDispatcher", "callActionHandler - tag is null");
            return null;
        }
        RoutineSdkImpl routineSdkImpl = RoutineSdkImpl.LazyHolder.f18081a;
        RoutineActionHandler routineActionHandlerM8650a = routineSdkImpl.m8650a(string);
        if (routineActionHandlerM8650a == null) {
            routineActionHandlerM8650a = (RoutineActionHandler) routineSdkImpl.f18080g.getWithTimeout(string, 3000L);
        }
        if (routineActionHandlerM8650a == null) {
            Log.m8644e("ActionDispatcher", "callActionHandler - actionHandler is null. tag=".concat(string));
            return null;
        }
        long j11 = bundle.getLong(ExtraKey.INSTANCE_ID.getValue(), 0L);
        StringBuilder sbM17555p = AbstractC8471a.m17555p("callActionHandler start - tag=", string, ", method=", str, ", instanceId=");
        sbM17555p.append(j11);
        Log.m8646i("ActionDispatcher", sbM17555p.toString());
        ParameterValues parameterValuesFromJsonString = ParameterValues.fromJsonString(bundle.getString(ExtraKey.PARAMETER_VALUES.getValue(), ""));
        int[] iArr = C29171.f18039a;
        ActionMethod[] actionMethodArrValues = ActionMethod.values();
        int length = actionMethodArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                Log.m8644e("ActionMethod", "ActionMethod.fromValue - not supported value: " + str);
                actionMethod = ActionMethod.UNKNOWN;
                break;
            }
            actionMethod = actionMethodArrValues[i11];
            if (actionMethod.f18041a.equals(str)) {
                break;
            }
            i11++;
        }
        switch (iArr[actionMethod.ordinal()]) {
            case 1:
                bundleM8611b = m8611b(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 2:
                RoutineActionHandler routineActionHandler = routineActionHandlerM8650a;
                Bundle bundle2 = bundle.getBundle(ExtraKey.EXECUTION_SNAPSHOT.getValue());
                if (bundle2 != null && (routineActionHandler instanceof TypedRoutineActionHandler)) {
                    ExecutionSnapshot executionSnapshotFromBundle = ExecutionSnapshot.fromBundle(bundle2);
                    bundleM8611b = executionSnapshotFromBundle != null ? m8598a(context, (TypedRoutineActionHandler) routineActionHandler, string, executionSnapshotFromBundle, j11) : m8595a(j11, new ActionResult.Default(ActionResult.ResultCode.FAIL_NOT_SUPPORTED));
                } else {
                    bundleM8611b = m8620f(context, routineActionHandler, string, parameterValuesFromJsonString, j11);
                }
                break;
            case 3:
                bundleM8611b = m8621g(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 4:
                bundleM8611b = m8614c(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 5:
                bundleM8611b = m8616d(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 6:
                bundleM8611b = EnumerationDispatch.getAvailableEnumerations(context, routineActionHandlerM8650a, string, bundle);
                break;
            case 7:
                bundleM8611b = m8618e(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 8:
                bundleM8611b = m8597a(context, routineActionHandlerM8650a, string, parameterValuesFromJsonString, j11);
                break;
            case 9:
                bundleM8611b = new Bundle();
                bundleM8611b.putInt(ExtraKey.RESULT_INT.getValue(), routineActionHandlerM8650a.isSupported(context, string).getValue());
                break;
            case 10:
                bundleM8611b = new Bundle();
                bundleM8611b.putBundle(ExtraKey.CONFIG_TEMPLATE.getValue(), routineActionHandlerM8650a.onRequestTemplateContents(context, string).toBundle());
                break;
            case 11:
                bundleM8611b = new Bundle();
                bundleM8611b.putBundle(ExtraKey.CONFIG_PREFLIGHT.getValue(), ConfigTemplateIpc.preflightToBundle(routineActionHandlerM8650a.onRequestConfigPreflight(context, string)));
                break;
            case 12:
                int i12 = bundle.getInt(ExtraKey.RESULT_INT.getValue(), 0);
                Bundle bundle3 = new Bundle();
                bundle3.putBundle(ExtraKey.ERROR_DIALOG_CONTENTS.getValue(), routineActionHandlerM8650a.onRequestErrorDialogContents(context, string, i12, j11).toBundle());
                bundleM8611b = bundle3;
                break;
            case 13:
                bundleM8611b = new Bundle();
                String value = ExtraKey.MIGRATED_PARAMETER.getValue();
                ArrayList<String> stringArrayList = bundle.getStringArrayList(ExtraKey.TARGET_INSTANCES.getValue());
                if (stringArrayList == null) {
                    Log.m8644e("ActionDispatcher", "getTargetInstances() targetInstances is null");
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
                bundleM8611b.putString(value, routineActionHandlerM8650a.onMigrate(context, list));
                break;
            default:
                Log.m8644e("ActionDispatcher", "callActionHandler - not supported method: " + str);
                bundleM8611b = null;
                break;
        }
        Log.m8646i("ActionDispatcher", "callActionHandler end - tag=" + string + ", method=" + str);
        return bundleM8611b;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m8611b(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "getCurrentParameterValues: begin");
        return new BlockingCallDelegator(str).delegate(new C2923c(routineActionHandler, context, str, parameterValues, j11, 1));
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m8614c(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "getParameterLabel: begin");
        return new BlockingCallDelegator(str).delegate(new C2923c(routineActionHandler, context, str, parameterValues, j11, 4));
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m8616d(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "getParameterRepresentation: begin");
        return new BlockingCallDelegator(str).delegate(new C2923c(routineActionHandler, context, str, parameterValues, j11, 3));
    }

    /* JADX INFO: renamed from: e */
    public static Bundle m8618e(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "getPreviewImageFileDescriptor: begin");
        return new BlockingCallDelegator(str).delegate(new C2923c(routineActionHandler, context, str, parameterValues, j11, 2));
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m8620f(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "onPerformAction: begin");
        return m8596a(context, routineActionHandler, str, j11, new C2921a(routineActionHandler, context, str, parameterValues, j11, 1));
    }

    /* JADX INFO: renamed from: g */
    public static Bundle m8621g(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "onPerformReverseAction: begin");
        return m8596a(context, routineActionHandler, str, j11, new C2921a(routineActionHandler, context, str, parameterValues, j11, 0));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m8612b(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineActionHandler.getCurrentParameterValues(context, str, parameterValues, j11, new C2922b(resumeCallback, 0));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Unit m8615c(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineActionHandler.getParameterLabel(context, str, parameterValues, j11, new C2922b(resumeCallback, 4));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Unit m8617d(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineActionHandler.getParameterRepresentation(context, str, parameterValues, j11, new C2922b(resumeCallback, 1));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Unit m8619e(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineActionHandler.getPreviewImageFileDescriptor(context, str, parameterValues, j11, new C2922b(resumeCallback, 3));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8608a(ResumeCallback resumeCallback, ParameterValues parameterValues) {
        Bundle bundle = new Bundle();
        bundle.putString(ExtraKey.PARAMETER_VALUES.getValue(), parameterValues.toJsonString());
        resumeCallback.resume(bundle);
        Log.m8646i("ActionDispatcher", "getCurrentParameterValues: methodCall - end");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m8602a(ActionExecution actionExecution, String str, long j11, ResumeCallback resumeCallback) {
        actionExecution.execute(m8600a(str, j11, resumeCallback));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8598a(Context context, TypedRoutineActionHandler typedRoutineActionHandler, String str, ExecutionSnapshot executionSnapshot, long j11) {
        Log.m8646i("ActionDispatcher", "onPerformTypedAction: begin");
        return m8596a(context, typedRoutineActionHandler, str, j11, new C2921a(typedRoutineActionHandler, context, str, executionSnapshot, j11, 2));
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8596a(Context context, RoutineActionHandler routineActionHandler, final String str, final long j11, final ActionExecution actionExecution) {
        RoutinePermissionChecker.PermissionCheckResult permissionCheckResult;
        ActionResult.ResultCode resultCode;
        try {
            Set<String> requiredPermissions = routineActionHandler.getRequiredPermissions(context, str);
            if (requiredPermissions == null) {
                permissionCheckResult = new RoutinePermissionChecker.PermissionCheckResult(RoutinePermissionChecker.CheckResult.REQUIRED_PERMISSIONS_UNAVAILABLE, null);
            } else if (requiredPermissions.isEmpty()) {
                permissionCheckResult = new RoutinePermissionChecker.PermissionCheckResult(RoutinePermissionChecker.CheckResult.GRANTED, null);
            } else {
                permissionCheckResult = RoutinePermissionChecker.checkPermissionsWithDetails(context, new ArrayList(requiredPermissions));
            }
        } catch (LinkageError | RuntimeException e2) {
            Log.m8645e("ActionDispatcher", "Cannot resolve required permissions for tag=".concat(str), e2);
            permissionCheckResult = new RoutinePermissionChecker.PermissionCheckResult(RoutinePermissionChecker.CheckResult.REQUIRED_PERMISSIONS_UNAVAILABLE, null);
        }
        RoutinePermissionChecker.CheckResult checkResult = permissionCheckResult.checkResult;
        if (checkResult != RoutinePermissionChecker.CheckResult.GRANTED) {
            if (checkResult == RoutinePermissionChecker.CheckResult.PLUGIN_PERMISSION_DENIED) {
                resultCode = ActionResult.ResultCode.FAIL_PLUGIN_PERMISSION_DENIED;
            } else {
                resultCode = ActionResult.ResultCode.FAIL_REQUIRED_PERMISSIONS_UNAVAILABLE;
            }
            Bundle bundleM8595a = m8595a(j11, new ActionResult.Default(resultCode));
            if (permissionCheckResult.deniedPermission != null) {
                bundleM8595a.putString(ExtraKey.DENIED_PERMISSION.getValue(), permissionCheckResult.deniedPermission);
            }
            String value = ExtraKey.ERROR_MESSAGE.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(permissionCheckResult.checkResult.name());
            sb2.append(": ");
            String str2 = permissionCheckResult.deniedPermission;
            if (str2 == null) {
                str2 = "Required permissions are unavailable";
            }
            sb2.append(str2);
            bundleM8595a.putString(value, sb2.toString());
            return bundleM8595a;
        }
        return new BlockingCallDelegator(str).delegate(new Function1() { // from class: com.samsung.android.sdk.routines.v3.internal.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActionDispatcher.m8602a(actionExecution, str, j11, (ResumeCallback) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static ActionResultCallback m8600a(final String str, final long j11, final ResumeCallback resumeCallback) {
        return new ActionResultCallback() { // from class: com.samsung.android.sdk.routines.v3.internal.e
            @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ActionResultCallback
            public final void actionFinished(ActionResult actionResult) {
                ActionDispatcher.m8605a(resumeCallback, j11, str, actionResult);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8605a(ResumeCallback resumeCallback, long j11, String str, ActionResult actionResult) {
        resumeCallback.resume(m8595a(j11, actionResult));
        StringBuilder sb2 = new StringBuilder("actionFinished - tag=");
        sb2.append(str);
        sb2.append(", instanceId=");
        sb2.append(j11);
        sb2.append(", resultCode=");
        sb2.append(actionResult.resultCode.value);
        sb2.append(", hasOutput=");
        sb2.append(actionResult.outputValues != null);
        sb2.append(", hasPendingIntent=");
        sb2.append(actionResult.pendingIntent != null);
        Log.m8646i("ActionDispatcher", sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8595a(long j11, ActionResult actionResult) {
        Bundle bundle = new Bundle();
        bundle.putLong(ExtraKey.INSTANCE_ID.getValue(), j11);
        if (actionResult.isValidCustomErrorCode()) {
            bundle.putInt(ExtraKey.RESULT_TYPE.getValue(), 16);
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), actionResult.customErrorCode);
        } else {
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), actionResult.resultCode.value);
        }
        if (actionResult.outputValues != null) {
            bundle.putString(ExtraKey.OUTPUT_PARAMS.getValue(), actionResult.outputValues.toJsonString());
        }
        if (actionResult.errorMessage != null) {
            bundle.putString(ExtraKey.ERROR_MESSAGE.getValue(), actionResult.errorMessage);
        }
        if (actionResult.pendingIntent != null) {
            bundle.putParcelable(ExtraKey.ACTION_PENDING_INTENT.getValue(), actionResult.pendingIntent);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8610a(ResumeCallback resumeCallback, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(ExtraKey.CONFIG_LABEL_PARAMS.getValue(), str);
        Log.m8646i("ActionDispatcher", "getParameterLabel: resumeCallback - " + str);
        resumeCallback.resume(bundle);
        Log.m8646i("ActionDispatcher", "getParameterLabel: methodCall - end");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8609a(ResumeCallback resumeCallback, ParameterRepresentation parameterRepresentation) {
        Bundle bundle = new Bundle();
        bundle.putString(ExtraKey.CONFIG_PARAMETER_REPRESENTATION.getValue(), new C13107k().m22577j(parameterRepresentation));
        Log.m8646i("ActionDispatcher", "getParameterRepresentation: resumeCallback - " + parameterRepresentation.toDebugString());
        resumeCallback.resume(bundle);
        Log.m8646i("ActionDispatcher", "getParameterRepresentation: methodCall - end");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8606a(ResumeCallback resumeCallback, ParcelFileDescriptor parcelFileDescriptor) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ExtraKey.PREVIEW_IMAGE_FILE_DESCRIPTOR.getValue(), parcelFileDescriptor);
        resumeCallback.resume(bundle);
        Log.m8646i("ActionDispatcher", "getPreviewImageFileDescriptor: methodCall - end");
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m8597a(Context context, RoutineActionHandler routineActionHandler, String str, ParameterValues parameterValues, long j11) {
        Log.m8646i("ActionDispatcher", "checkValidity: begin");
        return new BlockingCallDelegator(str).delegate(new C2923c(routineActionHandler, context, str, parameterValues, j11, 0));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m8601a(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, ResumeCallback resumeCallback) {
        routineActionHandler.checkValidity(context, str, parameterValues, j11, new C2922b(resumeCallback, 2));
        Log.m8646i("ActionDispatcher", "checkValidity: methodCall - end");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8607a(ResumeCallback resumeCallback, ActionValidity actionValidity) {
        Bundle bundle = new Bundle();
        if (actionValidity.isValidCustomCode()) {
            bundle.putInt(ExtraKey.RESULT_TYPE.getValue(), 16);
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), actionValidity.customCode);
        } else {
            bundle.putInt(ExtraKey.RESULT_INT.getValue(), actionValidity.validity.value);
        }
        resumeCallback.resume(bundle);
    }
}
