package com.samsung.android.sdk.globalpostprocmgr;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GPPProcessing {
    private final String TAG = "GPPProcessing";
    private IGPPProcessingListener mProcessingListener;
    GPPServiceSession mSession;

    public GPPProcessing(GPPServiceSession gPPServiceSession) {
        this.mSession = gPPServiceSession;
    }

    private Message createMessage(Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, 10);
        messageObtain.replyTo = this.mSession.getCallBackMessenger();
        messageObtain.arg1 = 1;
        messageObtain.setData(bundle);
        return messageObtain;
    }

    public void cancel() {
        String key;
        Log.i(this.TAG, "cancel: E");
        HashMap<String, Pair<String, IGPPProcessingListener>> requestIdToListenerMap = this.mSession.getRequestIdToListenerMap();
        for (Map.Entry<String, Pair<String, IGPPProcessingListener>> entry : requestIdToListenerMap.entrySet()) {
            if (((IGPPProcessingListener) entry.getValue().second).equals(this.mProcessingListener)) {
                key = entry.getKey();
                Long lValueOf = Long.valueOf((String) requestIdToListenerMap.get(key).first);
                Log.i(this.TAG, "request id - " + key + "task id - " + lValueOf);
                Bundle bundle = new Bundle();
                bundle.putString(IParameterKey.REQUEST_ID, key);
                bundle.putLong(IParameterKey.TASK_ID, lValueOf.longValue());
                Message messageObtain = Message.obtain((Handler) null, 6);
                messageObtain.replyTo = this.mSession.getCallBackMessenger();
                messageObtain.arg1 = 1;
                messageObtain.setData(bundle);
                this.mSession.sendMessage(messageObtain);
                Log.i(this.TAG, "cancel: X");
            }
        }
        key = null;
        Long lValueOf2 = Long.valueOf((String) requestIdToListenerMap.get(key).first);
        Log.i(this.TAG, "request id - " + key + "task id - " + lValueOf2);
        Bundle bundle2 = new Bundle();
        bundle2.putString(IParameterKey.REQUEST_ID, key);
        bundle2.putLong(IParameterKey.TASK_ID, lValueOf2.longValue());
        Message messageObtain2 = Message.obtain((Handler) null, 6);
        messageObtain2.replyTo = this.mSession.getCallBackMessenger();
        messageObtain2.arg1 = 1;
        messageObtain2.setData(bundle2);
        this.mSession.sendMessage(messageObtain2);
        Log.i(this.TAG, "cancel: X");
    }

    public boolean checkTaskRun(long j11) {
        Bundle bundle = new Bundle();
        bundle.putLong("sec_media_id", j11);
        return this.mSession.sendMessageSync(createMessage(bundle), this.mProcessingListener);
    }

    public void run(Bundle bundle) {
        Log.i(this.TAG, "run: E");
        if (bundle != null) {
            if (bundle.containsKey("media_id") && !bundle.getString("mode").equals("StarTrailV2")) {
                this.mSession.getContext().grantUriPermission("com.samsung.android.globalpostprocmgr", Uri.parse("content://media/external/images/media/" + bundle.getLong("media_id")), 3);
            }
            if (bundle.containsKey(IParameterKey.SEF_ARRAY)) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray(IParameterKey.SEF_ARRAY, bundle.getByteArray(IParameterKey.SEF_ARRAY));
                bundle.putBundle(IParameterKey.BUNDLE_KEY_SEF_INFO, bundle2);
            }
            String strGenerateRequestId = this.mSession.generateRequestId();
            bundle.putString(IParameterKey.REQUEST_ID, strGenerateRequestId);
            this.mSession.mapRequestIdToListener(this.mProcessingListener, strGenerateRequestId);
        }
        Message messageObtain = Message.obtain((Handler) null, 3);
        messageObtain.replyTo = this.mSession.getCallBackMessenger();
        messageObtain.arg1 = 1;
        messageObtain.setData(bundle);
        this.mSession.sendMessage(messageObtain);
        Log.i(this.TAG, "run: X");
    }

    public void setProcessingListener(IGPPProcessingListener iGPPProcessingListener) {
        this.mProcessingListener = iGPPProcessingListener;
    }

    public boolean checkTaskRun(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(IParameterKey.REQUEST_ID, str);
        return this.mSession.sendMessageSync(createMessage(bundle), this.mProcessingListener);
    }
}
