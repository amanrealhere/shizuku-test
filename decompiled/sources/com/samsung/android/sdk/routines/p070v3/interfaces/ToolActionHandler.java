package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J6\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/ToolActionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandler;", "onPerformAction", "", "context", "Landroid/content/Context;", "tag", "", "parameterValues", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "instanceId", "", "callback", "Lcom/samsung/android/sdk/routines/v3/interfaces/ActionResultCallback;", "getParameterLabel", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "onRequestErrorDialogContents", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "errorCode", "", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ToolActionHandler extends RoutineActionHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f18021a;
    public static final String DEFAULT_ERROR_MESSAGE = "Failed to perform action.";

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/ToolActionHandler$Companion;", "", "", "DEFAULT_ERROR_MESSAGE", "Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public static final String DEFAULT_ERROR_MESSAGE = "Failed to perform action.";

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f18021a = new Companion();
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void getParameterLabel(ToolActionHandler toolActionHandler, Context context, String tag, ParameterValues parameterValues, long j11, ResponseCallback<String> callback) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(tag, "tag");
            AbstractC6405j.m14278f(parameterValues, "parameterValues");
            AbstractC6405j.m14278f(callback, "callback");
            callback.setResponse("");
        }

        public static ErrorContents onRequestErrorDialogContents(ToolActionHandler toolActionHandler, Context context, String tag, int i11, long j11) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(tag, "tag");
            ErrorContents errorContentsBuild = new ErrorContents.Builder("Failed to perform action.").build();
            AbstractC6405j.m14277e(errorContentsBuild, "build(...)");
            return errorContentsBuild;
        }
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    void getParameterLabel(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<String> callback);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    void onPerformAction(Context context, String tag, ParameterValues parameterValues, long instanceId, ActionResultCallback callback);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler
    ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId);
}
