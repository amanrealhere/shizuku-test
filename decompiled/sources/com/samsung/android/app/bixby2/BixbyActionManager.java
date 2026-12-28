package com.samsung.android.app.bixby2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.UserHandle;
import com.samsung.android.app.SemDualAppManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BixbyActionManager {
    private static final String MAIN_AI_SERVICE_CLASS_NAME = "com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseService";
    private static final String MAIN_SERVICE_CLASS_NAME = "com.samsung.android.app.smartcapture.smartselect.SmartClipMainService";
    private static final String SMARTSELECT_EDGE_PACKAGE_NAME = "com.samsung.android.app.smartcapture";
    private static final String TAG = "BixbyActionManager";
    private static volatile BixbyActionManager sInstance;
    private BixbyActionHandler.ActionCallback mActionCallback = null;
    private Messenger mMessenger;

    public static class Response {
        private String mAction;
        private final Bundle mBundle = new Bundle();

        public String getAction() {
            return this.mAction;
        }

        public Object getData(String key) {
            return this.mBundle.getParcelable(key);
        }

        public void setAction(String action) {
            this.mAction = action;
        }

        public void setData(String key, Object value) {
            this.mBundle.putParcelable(key, (Parcelable) value);
        }
    }

    public class ResponseHandler extends Handler {
        public ResponseHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Response response = new Response();
            int i11 = msg.what;
            if (i11 == 2) {
                response.setAction(Constants.BixbyActions.ACTION_GET_CAPTURE_IMAGES);
                response.setData("uri", null);
                BixbyActionManager.this.sendPreviewResponse(response);
            } else {
                if (i11 != 3) {
                    super.handleMessage(msg);
                    return;
                }
                Uri uri = (Uri) msg.obj;
                response.setAction(Constants.BixbyActions.ACTION_GET_CAPTURE_IMAGES);
                response.setData("uri", uri);
                BixbyActionManager.this.sendPreviewResponse(response);
            }
        }
    }

    private void connectToBixbyResponseService(Context context, final Bundle params) {
        if (!DeviceUtils.m6333p0(context, MAIN_AI_SERVICE_CLASS_NAME)) {
            Log.m6504d(TAG, "BixbyResponseService is not running");
            sendResponse(Constants.BixbyResponse.RESULT_FAIL, Constants.BixbyResponse.NOT_SUPPORTED);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(SMARTSELECT_EDGE_PACKAGE_NAME, MAIN_AI_SERVICE_CLASS_NAME);
        intent.putExtras(params);
        UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(DeviceUtils.m6330o(context.getApplicationContext()));
        if (userHandleM6673b == null) {
            userHandleM6673b = UserHandle.SEM_CURRENT;
        }
        context.semBindServiceAsUser(intent, new ServiceConnection() { // from class: com.samsung.android.app.bixby2.BixbyActionManager.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                BixbyActionManager.this.mMessenger = new Messenger(service);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = params;
                messageObtain.replyTo = new Messenger(BixbyActionManager.this.new ResponseHandler());
                try {
                    BixbyActionManager.this.mMessenger.send(messageObtain);
                } catch (RemoteException e2) {
                    Log.m6502b(BixbyActionManager.TAG, "BixbyResponseService Connected error:" + e2);
                }
                Log.m6504d(BixbyActionManager.TAG, "BixbyResponseService Connected");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                BixbyActionManager.this.mMessenger = null;
                Log.m6504d(BixbyActionManager.TAG, "BixbyResponseService Disconnected");
            }
        }, 0, userHandleM6673b);
    }

    private void connectToSmartClipService(Context context, final Bundle params) {
        if (!DeviceUtils.m6333p0(context, MAIN_SERVICE_CLASS_NAME)) {
            Log.m6504d(TAG, "Smart select service is not running");
            sendResponse(Constants.BixbyResponse.RESULT_FAIL, Constants.BixbyResponse.NOT_SUPPORTED);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(SMARTSELECT_EDGE_PACKAGE_NAME, MAIN_SERVICE_CLASS_NAME);
        intent.addFlags(268697600);
        intent.putExtras(params);
        int iM6330o = DeviceUtils.m6330o(context.getApplicationContext());
        if (SemDualAppManager.isDualAppId(iM6330o)) {
            iM6330o = 0;
        }
        UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(iM6330o);
        if (userHandleM6673b == null) {
            userHandleM6673b = UserHandle.SEM_CURRENT;
        }
        context.semBindServiceAsUser(intent, new ServiceConnection() { // from class: com.samsung.android.app.bixby2.BixbyActionManager.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                BixbyActionManager.this.mMessenger = new Messenger(service);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = params;
                messageObtain.replyTo = new Messenger(BixbyActionManager.this.new ResponseHandler());
                try {
                    BixbyActionManager.this.mMessenger.send(messageObtain);
                } catch (RemoteException e2) {
                    Log.m6502b(BixbyActionManager.TAG, "SmartClip onServiceConnected:" + e2);
                }
                Log.m6504d(BixbyActionManager.TAG, "SmartClip onServiceConnected");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                BixbyActionManager.this.mMessenger = null;
                Log.m6504d(BixbyActionManager.TAG, "SmartClip onServiceDisconnected");
            }
        }, 0, userHandleM6673b);
    }

    public static BixbyActionManager getInstance() {
        if (sInstance == null) {
            synchronized (BixbyActionManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BixbyActionManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    private void handleGetCaptureImagesAction(Context context, Bundle params) {
        if (Rune.f13049c) {
            connectToBixbyResponseService(context, params);
        } else {
            connectToSmartClipService(context, params);
        }
    }

    private void handleScreenRecorderStatus(Context context) {
        if (!Rune.f13079p) {
            sendResponse(Constants.BixbyResponse.RESULT_DISABLE, null);
        } else if (DeviceUtils.m6333p0(context, ScreenRecorderService.class.getName())) {
            sendResponse("true", null);
        } else {
            sendResponse("false", null);
        }
    }

    private void handleStartRecorderAction(Context context) {
        Intent intent = new Intent(context, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_START");
        context.startService(intent);
        sendResponse(Constants.BixbyResponse.RESULT_SUCCESS, null);
    }

    private void handleStopRecorderAction(Context context) {
        Intent intent = new Intent(context, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_STOP");
        context.startService(intent);
        sendResponse(Constants.BixbyResponse.RESULT_SUCCESS, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPreviewResponse(Response response) {
        String action = response.getAction();
        Log.m6504d(TAG, "Response received: " + action);
        if (Constants.BixbyActions.ACTION_GET_CAPTURE_IMAGES.equals(action)) {
            Uri uri = (Uri) response.getData("uri");
            if (uri != null) {
                sendResponseUri(Constants.BixbyResponse.RESULT_SUCCESS, uri);
            } else {
                sendResponse(Constants.BixbyResponse.RESULT_FAIL, Constants.BixbyResponse.NO_VALID_URI);
            }
        }
    }

    private void sendResponse(String result, String description) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", result);
            if (description != null) {
                jSONObject.put("description", description);
            }
        } catch (JSONException e2) {
            Log.m6502b(TAG, "Generating result json failed : " + e2);
        }
        this.mActionCallback.onComplete(jSONObject);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void sendResponseUri(String result, Uri uri) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(uri);
        try {
            jSONObject.put("result", result);
            jSONObject2.put(Constants.BixbyResponse.CAPTURE_IMAGES, jSONArray);
            jSONObject.put(Constants.BixbyResponse.CONTENTS, jSONObject2);
        } catch (JSONException e2) {
            Log.m6502b(TAG, "Generating result json failed : " + e2);
        }
        this.mActionCallback.onComplete(jSONObject);
    }

    public void setAction(Context context, String actionName, Bundle params, BixbyActionHandler.ActionCallback callback) {
        this.mActionCallback = callback;
        Log.m6504d(TAG, "setAction : " + actionName);
        actionName.getClass();
        switch (actionName) {
            case "GetCaptureImages":
                handleGetCaptureImagesAction(context, params);
                break;
            case "StopScreenRecorder":
                handleStopRecorderAction(context);
                break;
            case "StartScreenRecorder":
                handleStartRecorderAction(context);
                break;
            case "ScreenRecorderStatus":
                handleScreenRecorderStatus(context);
                break;
            default:
                sendResponse(Constants.BixbyResponse.RESULT_FAIL, Constants.BixbyResponse.NOT_SUPPORTED);
                break;
        }
    }
}
