package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ConditionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SatisfactionStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J6\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH&J6\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0016J(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/ToolConditionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandler;", "checkValidity", "", "context", "Landroid/content/Context;", "tag", "", "parameterValues", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "instanceId", "", "callback", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "Lcom/samsung/android/sdk/routines/v3/data/ConditionValidity;", "isSatisfied", "Lcom/samsung/android/sdk/routines/v3/data/SatisfactionStatus;", "getParameterLabel", "onEnabled", "onDisabled", "onRequestErrorDialogContents", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "errorCode", "", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ToolConditionHandler extends RoutineConditionHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f18022a;
    public static final String DEFAULT_ERROR_MESSAGE = "ToolCondition does not support error contents.";

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/ToolConditionHandler$Companion;", "", "", "DEFAULT_ERROR_MESSAGE", "Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public static final String DEFAULT_ERROR_MESSAGE = "ToolCondition does not support error contents.";

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f18022a = new Companion();
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void getParameterLabel(ToolConditionHandler toolConditionHandler, Context context, String tag, ParameterValues parameterValues, long j11, ResponseCallback<String> callback) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(tag, "tag");
            AbstractC6405j.m14278f(parameterValues, "parameterValues");
            AbstractC6405j.m14278f(callback, "callback");
            callback.setResponse("");
        }

        public static ErrorContents onRequestErrorDialogContents(ToolConditionHandler toolConditionHandler, Context context, String tag, int i11, long j11) {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(tag, "tag");
            ErrorContents errorContentsBuild = new ErrorContents.Builder("ToolCondition does not support error contents.").build();
            AbstractC6405j.m14277e(errorContentsBuild, "build(...)");
            return errorContentsBuild;
        }
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    void checkValidity(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<ConditionValidity> callback);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    void getParameterLabel(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<String> callback);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    void isSatisfied(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<SatisfactionStatus> callback);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    void onDisabled(Context context, String tag, ParameterValues parameterValues, long instanceId);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    void onEnabled(Context context, String tag, ParameterValues parameterValues, long instanceId);

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId);
}
