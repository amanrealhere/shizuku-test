package com.samsung.android.sdk.bixby2.internalaction;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.labs.InteractiveGuideInAppHandler;
import com.samsung.android.sdk.bixby2.labs.InteractiveGuideStateHandler;
import com.samsung.android.sdk.bixby2.labs.ScreenLayoutHandler;
import com.samsung.android.sdk.command.CommandContract;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionManager;", "", "()V", "labsActions", "", "", "Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionHandler;", "executeAction", "Landroid/os/Bundle;", CommandContract.KEY_ACTION, "context", "Landroid/content/Context;", ActionHandler.PARAMS, "isInternalAction", "", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class InternalActionManager {
    public static final InternalActionManager INSTANCE = new InternalActionManager();
    private static final Map<String, InternalActionHandler> labsActions;

    static {
        ScreenLayoutHandler screenLayoutHandler = ScreenLayoutHandler.INSTANCE;
        Pair pair = new Pair(screenLayoutHandler.getActionId(), screenLayoutHandler);
        InteractiveGuideInAppHandler interactiveGuideInAppHandler = InteractiveGuideInAppHandler.INSTANCE;
        Pair pair2 = new Pair(interactiveGuideInAppHandler.getActionId(), interactiveGuideInAppHandler);
        InteractiveGuideStateHandler interactiveGuideStateHandler = InteractiveGuideStateHandler.INSTANCE;
        labsActions = AbstractC7313b0.m15640g(pair, pair2, new Pair(interactiveGuideStateHandler.getActionId(), interactiveGuideStateHandler));
    }

    private InternalActionManager() {
    }

    public final Bundle executeAction(String action, Context context, Bundle params) {
        Bundle bundleExecuteAction;
        AbstractC6405j.m14278f(action, "action");
        InternalActionHandler internalActionHandler = labsActions.get(action);
        return (internalActionHandler == null || (bundleExecuteAction = internalActionHandler.executeAction(context, params)) == null) ? new Bundle() : bundleExecuteAction;
    }

    public final boolean isInternalAction(String action) {
        AbstractC6405j.m14278f(action, "action");
        return labsActions.containsKey(action);
    }
}
