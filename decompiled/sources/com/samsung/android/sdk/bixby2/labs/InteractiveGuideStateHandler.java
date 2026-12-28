package com.samsung.android.sdk.bixby2.labs;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0010\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016J0\u0010\u0011\u001a\u0002H\u0012\"\u0010\b\u0000\u0010\u0012\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u0002H\u0012H\u0082\b¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/InteractiveGuideStateHandler;", "Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionHandler;", "()V", "DEFAULT_TIME_TO_LIVE", "", "KEY_RUNNING_STATE", "", "KEY_TIME_TO_LIVE", "TAG", "actionId", "getActionId", "()Ljava/lang/String;", "executeAction", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", ActionHandler.PARAMS, "safeValueOf", "T", "", "type", "default", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class InteractiveGuideStateHandler implements InternalActionHandler {
    private static final long DEFAULT_TIME_TO_LIVE = 60000;
    private static final String KEY_RUNNING_STATE = "runningState";
    private static final String KEY_TIME_TO_LIVE = "timeToLive";
    private static final String TAG = "InteractiveGuideStateHandler";
    public static final InteractiveGuideStateHandler INSTANCE = new InteractiveGuideStateHandler();
    private static final String actionId = "bixby_updateUserGuideState";

    private InteractiveGuideStateHandler() {
    }

    private final /* synthetic */ <T extends Enum<T>> T safeValueOf(String type, T t5) {
        try {
            AbstractC6405j.m14281i();
            throw null;
        } catch (IllegalArgumentException unused) {
            return t5;
        }
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public Bundle executeAction(Context context, Bundle params) {
        if (params != null) {
            InteractiveGuideStateManager interactiveGuideStateManager = InteractiveGuideStateManager.INSTANCE;
            Enum r5 = InteractiveGuideStateManager.State.FINISHED;
            String string = params.getString(KEY_RUNNING_STATE, r5.toString());
            AbstractC6405j.m14277e(string, "getString(...)");
            try {
                Enum enumValueOf = Enum.valueOf(InteractiveGuideStateManager.State.class, string);
                AbstractC6405j.m14275c(enumValueOf);
                r5 = enumValueOf;
            } catch (IllegalArgumentException unused) {
            }
            interactiveGuideStateManager.updateCurrentState((InteractiveGuideStateManager.State) r5, params.getLong(KEY_TIME_TO_LIVE, DEFAULT_TIME_TO_LIVE));
        }
        return new Bundle();
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public String getActionId() {
        return actionId;
    }
}
