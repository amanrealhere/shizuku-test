package com.samsung.android.app.routine;

import android.content.Context;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.sdk.routines.p070v3.data.ActionResult;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SupportStatus;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberParameter;
import com.samsung.android.sdk.routines.p070v3.interfaces.ActionResultCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.ToolActionHandler;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataSpecs;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@RoutineMetadataSpecs(values = {ShowToolbarAfterCapturingToolMetadata.class, DeleteSharedScreenshotsToolMetadata.class, SaveOriginalScreenshotsToolMetadata.class, HideStatusAndNavigationBarsToolMetadata.class, ShowTapsAndTouchesToolMetadata.class, RecordTopScreenInFlexModeToolMetadata.class, SelfieVideoSizeToolMetadata.class})
@Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J0\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J6\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0016J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J\u0018\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\tH\u0002¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureToolActionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/ToolActionHandler;", "<init>", "()V", "isSupported", "Lcom/samsung/android/sdk/routines/v3/data/SupportStatus;", "context", "Landroid/content/Context;", "tag", "", "onPerformAction", "", "parameterValues", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "instanceId", "", "callback", "Lcom/samsung/android/sdk/routines/v3/interfaces/ActionResultCallback;", "performBooleanToggle", "Lcom/samsung/android/sdk/routines/v3/data/ActionResult$ResultCode;", "performSelfieVideoSize", "getParameterLabel", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "onRequestErrorDialogContents", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "errorCode", "", "putSystemToggle", "", "uri", CaptureRoutineContract.Tool.PARAM_ENABLED, "readSystemToggle", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureToolActionHandler implements ToolActionHandler {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "CaptureToolActionHandler";
    private static final Set<String> SUPPORTED_TAGS = AbstractC7329l.m15683Q(new String[]{CaptureRoutineContract.Tool.SHOW_TOOLBAR_AFTER_CAPTURING, CaptureRoutineContract.Tool.DELETE_SHARED_SCREENSHOTS, CaptureRoutineContract.Tool.SAVE_ORIGINAL_SCREENSHOTS, CaptureRoutineContract.Tool.HIDE_STATUS_AND_NAVIGATION_BARS, CaptureRoutineContract.Tool.SHOW_TAPS_AND_TOUCHES, CaptureRoutineContract.Tool.RECORD_TOP_SCREEN_IN_FLEX_MODE, CaptureRoutineContract.Tool.SELFIE_VIDEO_SIZE});

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureToolActionHandler$Companion;", "", "<init>", "()V", "TAG", "", "SUPPORTED_TAGS", "", "getSUPPORTED_TAGS", "()Ljava/util/Set;", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getSUPPORTED_TAGS() {
            return CaptureToolActionHandler.SUPPORTED_TAGS;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    private final ActionResult.ResultCode performBooleanToggle(Context context, String tag, ParameterValues parameterValues) {
        BooleanParameter booleanParameter = parameterValues.getBooleanParameter(CaptureRoutineContract.Tool.PARAM_ENABLED);
        if (booleanParameter == null) {
            Log.m6502b(TAG, "performBooleanToggle: missing 'enabled' parameter for " + tag);
            return ActionResult.ResultCode.FAIL_INVALID_PARAMETER;
        }
        boolean value = booleanParameter.getValue();
        boolean zPutSystemToggle = true;
        switch (tag) {
            case "smartCapture.perform.deleteSharedScreenshots":
                zPutSystemToggle = putSystemToggle(context, "delete_shared_screenshots", value);
                if (zPutSystemToggle) {
                    HashMap map = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4004", value ? "1" : "0");
                    SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4094", readSystemToggle(context, "delete_shared_screenshots"));
                }
                break;
            case "smartCapture.perform.recordTopScreenInFlexMode":
                ScreenRecorderSharePreference.f14444c.m7192e(context, "record_top_flex_mode", value);
                break;
            case "smartCapture.perform.showToolbarAfterCapturing":
                zPutSystemToggle = putSystemToggle(context, "enable_smart_capture", value);
                if (zPutSystemToggle) {
                    HashMap map2 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4002", value ? "1" : "0");
                    SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4092", readSystemToggle(context, "enable_smart_capture"));
                }
                break;
            case "smartCapture.perform.hideStatusAndNavigationBars":
                zPutSystemToggle = putSystemToggle(context, "exclude_systemui_screenshots", value);
                if (zPutSystemToggle) {
                    HashMap map3 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4003", value ? "1" : "0");
                    SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4093", readSystemToggle(context, "exclude_systemui_screenshots"));
                }
                break;
            case "smartCapture.perform.showTapsAndTouches":
                ScreenRecorderSharePreference.f14444c.m7192e(context, "show_taps_and_touches", value);
                break;
            case "smartCapture.perform.saveOriginalScreenshots":
                zPutSystemToggle = putSystemToggle(context, "save_original_screenshots", value);
                if (zPutSystemToggle) {
                    HashMap map4 = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4019", value ? "1" : "0");
                    SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4199", readSystemToggle(context, "save_original_screenshots"));
                }
                break;
            default:
                Log.m6502b(TAG, "performBooleanToggle: unknown tag ".concat(tag));
                zPutSystemToggle = false;
                break;
        }
        return zPutSystemToggle ? ActionResult.ResultCode.SUCCESS : ActionResult.ResultCode.FAIL_NOT_AVAILABLE;
    }

    private final ActionResult.ResultCode performSelfieVideoSize(Context context, ParameterValues parameterValues) {
        NumberParameter numberParameter = parameterValues.getNumberParameter(CaptureRoutineContract.Tool.PARAM_SIZE);
        Float value = numberParameter != null ? numberParameter.getValue() : null;
        if (value == null) {
            Log.m6502b(TAG, "performSelfieVideoSize: missing 'size' parameter");
            return ActionResult.ResultCode.FAIL_INVALID_PARAMETER;
        }
        int iM20596c = AbstractC11346v1.m20596c(Math.round(value.floatValue()), 1, 5);
        ScreenRecorderUtils.m7198d(context);
        ScreenRecorderUtils.m7209o(context, iM20596c - 1);
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4197", String.valueOf(iM20596c));
        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4013", String.valueOf(iM20596c));
        return ActionResult.ResultCode.SUCCESS;
    }

    private final boolean putSystemToggle(Context context, String uri, boolean enabled) {
        return Settings.System.putInt(context.getContentResolver(), uri, enabled ? 1 : 0);
    }

    private final boolean readSystemToggle(Context context, String uri) {
        return Settings.System.getInt(context.getContentResolver(), uri, 0) != 0;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ToolActionHandler, com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public void getParameterLabel(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<String> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.setResponse("");
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public SupportStatus isSupported(Context context, String tag) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        return SUPPORTED_TAGS.contains(tag) ? SupportStatus.SUPPORTED : SupportStatus.NOT_SUPPORTED;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ToolActionHandler, com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public void onPerformAction(Context context, String tag, ParameterValues parameterValues, long instanceId, ActionResultCallback callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.actionFinished(new ActionResult.Default(tag.equals(CaptureRoutineContract.Tool.SELFIE_VIDEO_SIZE) ? performSelfieVideoSize(context, parameterValues) : performBooleanToggle(context, tag, parameterValues)));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ToolActionHandler, com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        ErrorContents errorContentsBuild = new ErrorContents.Builder("The capture setting could not be changed.").setDialogTitle("Action Not Performed").build();
        AbstractC6405j.m14277e(errorContentsBuild, "build(...)");
        return errorContentsBuild;
    }
}
