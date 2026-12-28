package com.samsung.android.app.routine;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.capture.ScreenshotCaptureEventNotifier;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.sdk.routines.p070v3.RoutineSdkProvider;
import com.samsung.android.sdk.routines.p070v3.data.ConditionStatus;
import com.samsung.android.sdk.routines.p070v3.data.ConditionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SatisfactionStatus;
import com.samsung.android.sdk.routines.p070v3.data.SupportStatus;
import com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataSpec;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@RoutineMetadataSpec(ScreenshotTakenConditionMetadata.class)
@Metadata(m14255d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J6\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J6\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0016J6\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015H\u0016J(\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J(\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010!\u001a\u00020\u0007J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineConditionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandler;", "<init>", "()V", "enabledByInstance", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "consumedCaptureByInstance", "isSupported", "Lcom/samsung/android/sdk/routines/v3/data/SupportStatus;", "context", "Landroid/content/Context;", "tag", "", "checkValidity", "", "parameterValues", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "instanceId", "callback", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "Lcom/samsung/android/sdk/routines/v3/data/ConditionValidity;", "getParameterLabel", "isSatisfied", "Lcom/samsung/android/sdk/routines/v3/data/SatisfactionStatus;", "onEnabled", "onDisabled", "onRequestErrorDialogContents", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "errorCode", "", "restoreInstanceStates", "shouldNotifyCaptureEvent", "isScreenshotTakenTag", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureRoutineConditionHandler implements RoutineConditionHandler {
    public static final int $stable = 8;
    private static final String TAG = "CaptureRoutineConditionHandler";
    private final ConcurrentHashMap<Long, Boolean> enabledByInstance = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Long> consumedCaptureByInstance = new ConcurrentHashMap<>();

    private final boolean isScreenshotTakenTag(String tag) {
        return AbstractC6405j.m14274b(tag, CaptureRoutineContract.Condition.SCREENSHOT_TAKEN);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void checkValidity(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<ConditionValidity> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        if (isScreenshotTakenTag(tag)) {
            callback.setResponse(new ConditionValidity.Valid());
        } else {
            Log.m6502b(TAG, "checkValidity: unknown tag=".concat(tag));
            callback.setResponse(new ConditionValidity.NotSupport());
        }
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void getParameterLabel(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<String> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.setResponse(context.getString(R.string.title_action_screenshot));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void isSatisfied(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<SatisfactionStatus> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        if (!isScreenshotTakenTag(tag)) {
            Log.m6502b(TAG, "isSatisfied: unknown tag=".concat(tag));
            callback.setResponse(SatisfactionStatus.NOT_SATISFIED);
            return;
        }
        long j11 = ScreenshotCaptureEventNotifier.f12879a;
        Boolean bool = this.enabledByInstance.get(Long.valueOf(instanceId));
        boolean z9 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Long l11 = this.consumedCaptureByInstance.get(Long.valueOf(instanceId));
        boolean z11 = l11 != null && l11.longValue() == j11;
        if (zBooleanValue && j11 != 0 && !z11) {
            z9 = true;
        }
        if (z9) {
            this.consumedCaptureByInstance.put(Long.valueOf(instanceId), Long.valueOf(j11));
        }
        String str = TAG;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("isSatisfied: ", tag, ", instanceId=", instanceId);
        sbM19445k.append(", satisfied=");
        sbM19445k.append(z9);
        sbM19445k.append(" (enabled=");
        sbM19445k.append(zBooleanValue);
        sbM19445k.append(", alreadyConsumed=");
        sbM19445k.append(z11);
        sbM19445k.append(")");
        Log.m6504d(str, sbM19445k.toString());
        callback.setResponse(z9 ? SatisfactionStatus.SATISFIED : SatisfactionStatus.NOT_SATISFIED);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public SupportStatus isSupported(Context context, String tag) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        if (isScreenshotTakenTag(tag)) {
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13026R0.getValue()).booleanValue()) {
                return SupportStatus.SUPPORTED;
            }
        }
        return SupportStatus.NOT_SUPPORTED;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void onDisabled(Context context, String tag, ParameterValues parameterValues, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        if (!isScreenshotTakenTag(tag)) {
            Log.m6502b(TAG, "onDisabled: unknown tag=".concat(tag));
            return;
        }
        this.enabledByInstance.put(Long.valueOf(instanceId), Boolean.FALSE);
        this.consumedCaptureByInstance.remove(Long.valueOf(instanceId));
        Log.m6504d(TAG, "onDisabled: " + tag + ", instanceId=" + instanceId);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void onEnabled(Context context, String tag, ParameterValues parameterValues, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        if (!isScreenshotTakenTag(tag)) {
            Log.m6502b(TAG, "onEnabled: unknown tag=".concat(tag));
            return;
        }
        this.enabledByInstance.put(Long.valueOf(instanceId), Boolean.TRUE);
        this.consumedCaptureByInstance.put(Long.valueOf(instanceId), Long.valueOf(ScreenshotCaptureEventNotifier.f12879a));
        Log.m6504d(TAG, "onEnabled: " + tag + ", instanceId=" + instanceId);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        Log.m6504d(TAG, "onRequestErrorDialogContents: " + tag + ", errorCode=" + errorCode);
        ErrorContents errorContentsBuild = new ErrorContents.Builder("The condition could not be checked").setDialogTitle("Condition error").build();
        AbstractC6405j.m14277e(errorContentsBuild, "build(...)");
        return errorContentsBuild;
    }

    public final void restoreInstanceStates(Context context) {
        AbstractC6405j.m14278f(context, "context");
        try {
            List<ConditionStatus> listQueryAllConditionStatus = RoutineSdkProvider.getInstance().getConditionStatusManager().queryAllConditionStatus(context, CaptureRoutineContract.Condition.SCREENSHOT_TAKEN);
            AbstractC6405j.m14275c(listQueryAllConditionStatus);
            for (ConditionStatus conditionStatus : listQueryAllConditionStatus) {
                this.enabledByInstance.putIfAbsent(Long.valueOf(conditionStatus.getInstanceId()), Boolean.valueOf(conditionStatus.isEnabled()));
            }
            Log.m6504d(TAG, "restoreInstanceStates: restored " + listQueryAllConditionStatus.size() + " instance(s)");
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "restoreInstanceStates: query failed: ", TAG);
        }
    }

    public final boolean shouldNotifyCaptureEvent() {
        return this.enabledByInstance.containsValue(Boolean.TRUE);
    }
}
