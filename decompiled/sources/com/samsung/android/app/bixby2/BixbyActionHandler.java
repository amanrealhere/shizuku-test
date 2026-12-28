package com.samsung.android.app.bixby2;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.action.ResponseCallback;
import org.json.JSONObject;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class BixbyActionHandler extends ActionHandler {
    private static final String TAG = "BixbyActionHandler";
    private final ActionCallback mActionCallback = new ActionCallback() { // from class: com.samsung.android.app.bixby2.BixbyActionHandler.1
        @Override // com.samsung.android.app.bixby2.BixbyActionHandler.ActionCallback
        public void onComplete(JSONObject jsonObject) {
            Log.m6504d(BixbyActionHandler.TAG, "onComplete() response result = " + jsonObject.toString());
            BixbyActionHandler.this.mResponseCallback.onComplete(jsonObject.toString());
        }
    };
    private ResponseCallback mResponseCallback;

    public interface ActionCallback {
        void onComplete(JSONObject jsonObject);
    }

    @Override // com.samsung.android.sdk.bixby2.action.ActionHandler
    public void executeAction(Context context, String actionName, Bundle params, ResponseCallback responseCallback) {
        AbstractC0073a.m148D("executeAction() : ", actionName, TAG);
        this.mResponseCallback = responseCallback;
        BixbyActionManager.getInstance().setAction(context, actionName, params, this.mActionCallback);
    }
}
