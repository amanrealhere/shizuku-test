package com.samsung.android.app.routine;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.baseutil.capture.ScreenshotCaptureEventNotifier;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.sdk.routines.p070v3.data.ActionResult;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SupportStatus;
import com.samsung.android.sdk.routines.p070v3.interfaces.ActionResultCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataSpecs;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p261kb.RunnableC6343c;

/* JADX INFO: loaded from: classes.dex */
@RoutineMetadataSpecs(values = {ScreenshotActionMetadata.class, ScreenRecorderActionMetadata.class})
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J6\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J6\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0016J0\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineActionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandler;", "<init>", "()V", "isSupported", "Lcom/samsung/android/sdk/routines/v3/data/SupportStatus;", "context", "Landroid/content/Context;", "tag", "", "getCurrentParameterValues", "", "parameterValues", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "instanceId", "", "callback", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "getParameterLabel", "onPerformAction", "Lcom/samsung/android/sdk/routines/v3/interfaces/ActionResultCallback;", "scheduleScreenshotBroadcast", "sendScreenshotBroadcast", "onRequestErrorDialogContents", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "errorCode", "", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureRoutineActionHandler implements RoutineActionHandler {
    public static final int $stable = 0;
    private static final String ACTION_SCREENSHOT = "com.samsung.android.capture.ScreenshotExecutor";
    private static final int CAPTURE_ORIGIN_BIXBY = 5;
    private static final long CAPTURE_SETTLE_MILLIS = 2000;
    private static final String EXTRA_CAPTURE_ORIGIN = "capturedOrigin";
    private static final String PERMISSION_CAPTURE = "com.samsung.permission.CAPTURE";
    private static final String TAG_ACTION_SCREENSHOT = "action_screenshot";
    private static final String TAG_ACTION_SCREEN_RECORDER = "action_screen_recorder";
    private static final String TAG = "CaptureRoutineActionHandler";

    private final void scheduleScreenshotBroadcast(Context context) {
        long j11 = ScreenshotCaptureEventNotifier.f12879a;
        long jElapsedRealtime = j11 == 0 ? 0L : 2000 - (SystemClock.elapsedRealtime() - j11);
        if (jElapsedRealtime <= 0) {
            sendScreenshotBroadcast(context);
            return;
        }
        Log.m7178d(TAG, "scheduleScreenshotBroadcast: delayed by " + jElapsedRealtime + " ms");
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6343c(8, this, context.getApplicationContext()), jElapsedRealtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleScreenshotBroadcast$lambda$0(CaptureRoutineActionHandler captureRoutineActionHandler, Context context) {
        AbstractC6405j.m14275c(context);
        captureRoutineActionHandler.sendScreenshotBroadcast(context);
    }

    private final void sendScreenshotBroadcast(Context context) {
        Log.m7178d(TAG, "Send Screenshot broadcast");
        C2115b c2115b = ScreenshotCaptureEventNotifier.f12882d;
        com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("ScreenshotCaptureEventNotifier", "markRoutineCapturePending");
        ScreenshotCaptureEventNotifier.f12881c = SystemClock.elapsedRealtime() + 10000;
        Intent intent = new Intent(ACTION_SCREENSHOT);
        intent.putExtra(EXTRA_CAPTURE_ORIGIN, 5);
        context.sendBroadcast(intent, PERMISSION_CAPTURE);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public void getCurrentParameterValues(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<ParameterValues> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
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
        if (tag.equals("action_screenshot")) {
            return SupportStatus.SUPPORTED;
        }
        if (tag.equals("action_screen_recorder") && Rune.f13079p) {
            return SupportStatus.SUPPORTED;
        }
        return SupportStatus.NOT_SUPPORTED;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public void onPerformAction(Context context, String tag, ParameterValues parameterValues, long instanceId, ActionResultCallback callback) {
        ActionResult.ResultCode resultCode;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        if (tag.equals("action_screenshot")) {
            scheduleScreenshotBroadcast(context);
            resultCode = ActionResult.ResultCode.SUCCESS;
        } else if (tag.equals("action_screen_recorder")) {
            ScreenRecorderUtils.m7210p(context, false, false);
            resultCode = ActionResult.ResultCode.SUCCESS;
        } else {
            Log.m7178d(TAG, "onPerformAction: unknown action");
            resultCode = ActionResult.ResultCode.FAIL_NOT_AVAILABLE;
        }
        callback.actionFinished(new ActionResult.Default(resultCode));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    public ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        Log.m7178d(TAG, "onRequestErrorDialogContents : " + errorCode);
        ErrorContents errorContentsBuild = new ErrorContents.Builder("Action valid state is not checked, Make Action state valid").setDialogTitle("Action Not Performed").build();
        AbstractC6405j.m14277e(errorContentsBuild, "build(...)");
        return errorContentsBuild;
    }
}
