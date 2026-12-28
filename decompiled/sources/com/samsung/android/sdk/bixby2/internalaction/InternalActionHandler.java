package com.samsung.android.sdk.bixby2.internalaction;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionHandler;", "", "actionId", "", "getActionId", "()Ljava/lang/String;", "executeAction", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", ActionHandler.PARAMS, "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public interface InternalActionHandler {
    Bundle executeAction(Context context, Bundle params);

    String getActionId();
}
