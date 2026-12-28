package com.samsung.android.sdk.bixby2.provider;

import android.app.PendingIntent;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.samsung.android.sdk.bixby2.Constants;
import com.samsung.android.sdk.bixby2.LogUtil;
import com.samsung.android.sdk.bixby2.PermissionType;
import com.samsung.android.sdk.bixby2.Sbixby;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.action.ResponseCallback;
import com.samsung.android.sdk.bixby2.data.CapsuleAction;
import com.samsung.android.sdk.bixby2.internalaction.InternalActionManager;
import com.samsung.android.sdk.bixby2.receiver.ApplicationTriggerReceiver;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.bixby2.util.BixbySignatureChecker;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class CapsuleProvider extends ContentProvider {
    private static final String ACTION_APPLICATION_TRIGGER = "com.samsung.android.sdk.bixby2.ACTION_APPLICATION_TRIGGER";
    private static final int ACTION_EXECUTION_FAILURE = -1;
    private static final int ACTION_EXECUTION_SUCCESS = 0;
    private static final int ACTION_EXECUTION_TIMEOUT = 30000;
    private static final int ACTION_NOT_ALLOWED = -3;
    private static final int ACTION_NOT_IMPLEMENTED = -2;
    private static final String APP_CONTENT = "result";
    private static final String PENDING_INTENT = "pending_intent";
    private static final String STATUS_CODE = "status_code";
    private static final String STATUS_MESSAGE = "status_message";
    private static final String TAG = "CapsuleProvider_1.1.3";
    private static final int WAIT_FOR_HANDLER_TIMEOUT = 3000;
    private final Object sActionExecutionLock = new Object();
    private static final boolean mIsUserBuild = "user".equals(Build.TYPE);
    private static final Map<String, CapsuleAction> actionMap = new HashMap();
    private static boolean mIsAppInitialized = false;
    private static boolean mWaitForHandler = false;
    private static final Object sWaitLock = new Object();
    private static String mActionId = null;

    public static void addActionHandler(String str, ActionHandler actionHandler, Boolean bool) {
        Object obj = sWaitLock;
        synchronized (obj) {
            try {
                Map<String, CapsuleAction> map = actionMap;
                if (map.get(str) == null) {
                    map.put(str, new CapsuleAction(actionHandler, bool.booleanValue()));
                    String str2 = mActionId;
                    if (str2 != null && str2.equals(str)) {
                        LogUtil.m8530i(TAG, "handler added: " + str);
                        obj.notify();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private synchronized Bundle executeAction(PermissionType permissionType, final String str, final Bundle bundle) throws Throwable {
        Throwable th2;
        Exception exc;
        try {
            try {
                LogUtil.m8530i(TAG, "executeAction()");
                final CapsuleAction capsuleAction = getCapsuleAction(str);
                try {
                    if (capsuleAction == null) {
                        LogUtil.m8529e(TAG, "Handler not found!!..");
                        return updateStatus(-2, "Action handler not found");
                    }
                    if (permissionType == PermissionType.EXPORTED_ACTION_ALLOWED && !capsuleAction.isExported()) {
                        LogUtil.m8529e(TAG, "Handler is not allowed..");
                        return updateStatus(-3, "Action handler is not allowed");
                    }
                    try {
                        if (bundle == null || !bundle.containsKey("actionType")) {
                            LogUtil.m8529e(TAG, "params missing");
                            return updateStatus(-1, "params missing..");
                        }
                        final CapsuleResponseCallback capsuleResponseCallback = new CapsuleResponseCallback();
                        Thread thread = new Thread(new Runnable() { // from class: com.samsung.android.sdk.bixby2.provider.CapsuleProvider.2
                            @Override // java.lang.Runnable
                            public void run() {
                                capsuleAction.getActionHandler().executeAction(CapsuleProvider.this.getContext(), str, bundle, capsuleResponseCallback);
                            }
                        });
                        thread.start();
                        synchronized (this.sActionExecutionLock) {
                            try {
                                if (!capsuleResponseCallback.actionExecuted) {
                                    this.sActionExecutionLock.wait(30000L);
                                }
                                if (capsuleResponseCallback.actionExecuted) {
                                    Bundle resultBundle = capsuleResponseCallback.getResultBundle();
                                    if (resultBundle != null) {
                                        return resultBundle;
                                    }
                                } else {
                                    LogUtil.m8529e(TAG, "timeout occurred..");
                                    capsuleResponseCallback.setActionTimedOut(true);
                                    thread.interrupt();
                                }
                                return updateStatus(-1, "action execution timed out");
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e11) {
                    exc = e11;
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        } catch (Exception e12) {
            e = e12;
        } catch (Throwable th6) {
            th = th6;
            th2 = th;
            throw th2;
        }
        exc = e;
        LogUtil.m8529e(TAG, "Unable to execute action." + exc);
        exc.printStackTrace();
        return updateStatus(-1, exc.toString());
    }

    private void executeProcessTriggerReceiver() {
        if (getContext() != null) {
            ApplicationTriggerReceiver applicationTriggerReceiver = new ApplicationTriggerReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ACTION_APPLICATION_TRIGGER);
            if (getContext().getApplicationInfo().targetSdkVersion >= 34) {
                getContext().registerReceiver(applicationTriggerReceiver, intentFilter, 4);
            } else {
                getContext().registerReceiver(applicationTriggerReceiver, intentFilter);
            }
            LogUtil.m8530i(TAG, "ApplicationTriggerReceiver registered");
            Intent intent = new Intent();
            intent.setPackage(getContext().getPackageName());
            intent.setAction(ACTION_APPLICATION_TRIGGER);
            intent.addFlags(268435456);
            getContext().sendBroadcast(intent);
        }
    }

    private CapsuleAction getCapsuleAction(String str) throws InterruptedException {
        Map<String, CapsuleAction> map = actionMap;
        CapsuleAction capsuleAction = map.get(str);
        Object obj = sWaitLock;
        synchronized (obj) {
            if (capsuleAction == null) {
                try {
                    if (mWaitForHandler) {
                        mActionId = str;
                        obj.wait(3000L);
                        capsuleAction = map.get(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return capsuleAction;
    }

    private boolean isAllowedSignature(PackageManager packageManager, String str) {
        try {
            return isBixbySignature(packageManager.getPackageInfo(str, 64).signatures);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private boolean isBixbySignature(Signature[] signatureArr) {
        if (signatureArr == null || signatureArr.length <= 0) {
            return false;
        }
        return BixbySignatureChecker.isBixbyAgentSignature(signatureArr[0]) || BixbySignatureChecker.isBixbyAgentSignatureForIot(signatureArr[0]);
    }

    private PermissionType isCallerAllowed() {
        int callingUid = Binder.getCallingUid();
        PackageManager packageManager = getContext().getPackageManager();
        String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
        if (packagesForUid == null) {
            LogUtil.m8529e(TAG, "packages is null");
            return PermissionType.DENIED;
        }
        for (String str : packagesForUid) {
            if (Constants.BIXBY_AGENT_PKG_NAME.equals(str) || Constants.ROUTINE_PKG_NAME.equals(str)) {
                if (!mIsUserBuild || isAllowedSignature(packageManager, str)) {
                    return PermissionType.ALLOWED;
                }
            } else if (Constants.LINK_TO_WINDOWS_PKG_NAME.equals(str)) {
                if (!mIsUserBuild || isAllowedSignature(packageManager, str)) {
                    return PermissionType.EXPORTED_ACTION_ALLOWED;
                }
            } else if (Constants.ACTION_URI_TESTER_PKG_NAME.equals(str) && !mIsUserBuild) {
                return PermissionType.ALLOWED;
            }
        }
        LogUtil.m8529e(TAG, "Not allowed to access capsule provider. package (s): " + Arrays.toString(packagesForUid));
        return PermissionType.DENIED;
    }

    public static void removeActionHandler(String str) {
        Map<String, CapsuleAction> map = actionMap;
        if (map.containsKey(str)) {
            map.remove(str);
            LogUtil.m8528d(TAG, "action handler corresponding to action : " + str + " is removed");
        }
    }

    public static void removeAllActionHandlers() {
        actionMap.clear();
        LogUtil.m8530i(TAG, "Removed all action handlers");
    }

    public static void setAppInitialized(boolean z9) {
        Object obj = sWaitLock;
        synchronized (obj) {
            try {
                if (!mIsAppInitialized && z9) {
                    mIsAppInitialized = z9;
                    LogUtil.m8530i(TAG, "releasing initialize wait lock.");
                    obj.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        new Timer().schedule(new TimerTask() { // from class: com.samsung.android.sdk.bixby2.provider.CapsuleProvider.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                boolean unused = CapsuleProvider.mWaitForHandler = false;
            }
        }, 3000L);
    }

    private Bundle updateStatus(int i11, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(STATUS_CODE, i11);
        if (TextUtils.isEmpty(str) && i11 == -1) {
            str = "Failed to execute action.";
            LogUtil.m8529e(TAG, "Failed to execute action.");
        }
        bundle.putString(STATUS_MESSAGE, str);
        return bundle;
    }

    private void waitForAppInitialization() {
        Object obj = sWaitLock;
        synchronized (obj) {
            if (!mIsAppInitialized) {
                try {
                    obj.wait(5000L);
                } catch (InterruptedException e2) {
                    LogUtil.m8529e(TAG, "interrupted exception");
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        LogUtil.m8530i(TAG, "call()");
        StringBuilder sb2 = new StringBuilder("call(): method --> ");
        sb2.append(str);
        sb2.append(" args --> ");
        sb2.append(str2);
        sb2.append(" extras --> ");
        sb2.append(bundle != null ? bundle.toString() : null);
        LogUtil.m8528d(TAG, sb2.toString());
        PermissionType permissionTypeIsCallerAllowed = isCallerAllowed();
        if (permissionTypeIsCallerAllowed == PermissionType.DENIED) {
            throw new SecurityException("not permission to access capsule provider.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("method is null or empty. pass valid action name.");
        }
        if (!mIsAppInitialized) {
            executeProcessTriggerReceiver();
        }
        waitForAppInitialization();
        if (!mIsAppInitialized) {
            LogUtil.m8529e(TAG, "App initialization error.");
            return updateStatus(-1, "Initialization Failure..");
        }
        if (bundle != null) {
            LogUtil.setEngineeringMode(bundle.getBoolean(LogUtil.KEY_ENGINEERING_MODE, false));
        }
        if (!str.equals(StateHandler.ACTION_GET_APP_STATE)) {
            InternalActionManager internalActionManager = InternalActionManager.INSTANCE;
            if (internalActionManager.isInternalAction(str)) {
                return internalActionManager.executeAction(str, getContext(), bundle);
            }
            if (bundle != null) {
                return executeAction(permissionTypeIsCallerAllowed, str, bundle);
            }
            throw new IllegalArgumentException("action params are EMPTY.");
        }
        Sbixby.getInstance();
        String appState = Sbixby.getStateHandler().getAppState(getContext(), bundle);
        if (appState == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(StateHandler.KEY_APP_STATE, appState);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return "actionUri";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        LogUtil.m8530i(TAG, "onCreate");
        mWaitForHandler = true;
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public class CapsuleResponseCallback implements ResponseCallback {
        private final Bundle resultBundle = new Bundle();
        private boolean actionExecuted = false;
        private boolean actionTimedOut = false;

        public CapsuleResponseCallback() {
        }

        public Bundle getResultBundle() {
            return this.resultBundle;
        }

        @Override // com.samsung.android.sdk.bixby2.action.ResponseCallback
        public void onComplete(String str) {
            LogUtil.m8530i(CapsuleProvider.TAG, "onComplete()");
            synchronized (CapsuleProvider.this.sActionExecutionLock) {
                try {
                    if (this.actionTimedOut) {
                        return;
                    }
                    if (!this.actionExecuted) {
                        LogUtil.m8530i(CapsuleProvider.TAG, "Action Execution Success");
                        this.resultBundle.putInt(CapsuleProvider.STATUS_CODE, 0);
                        this.resultBundle.putString("result", str);
                        LogUtil.m8528d(CapsuleProvider.TAG, "action result: " + str);
                        this.actionExecuted = true;
                        CapsuleProvider.this.sActionExecutionLock.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void setActionTimedOut(boolean z9) {
            this.actionTimedOut = z9;
        }

        @Override // com.samsung.android.sdk.bixby2.action.ResponseCallback
        public void onComplete(String str, PendingIntent pendingIntent) {
            synchronized (CapsuleProvider.this.sActionExecutionLock) {
                try {
                    if (this.actionTimedOut) {
                        return;
                    }
                    if (!this.actionExecuted) {
                        this.resultBundle.putParcelable(CapsuleProvider.PENDING_INTENT, pendingIntent);
                        LogUtil.m8530i(CapsuleProvider.TAG, "action result: pending intent");
                    }
                    onComplete(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
