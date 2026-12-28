package com.samsung.android.sdk.bixby2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.data.AppMetaInfo;
import com.samsung.android.sdk.bixby2.labs.InteractiveGuideStateManager;
import com.samsung.android.sdk.bixby2.provider.CapsuleProvider;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Sbixby {
    private static final String BIXBY_VERSION_1_0 = "1";
    private static final String TAG = "Sbixby_1.1.3";
    private static Map<String, AppMetaInfo> appMetaInfoMap;
    private static Context mContext;
    private static Sbixby mInstance;
    private static String mPackageName;

    private Sbixby(Context context) {
        mContext = context;
    }

    public static synchronized Sbixby getInstance() throws IllegalStateException {
        if (mInstance == null) {
            throw new IllegalStateException("The Sbixby instance is NULL. do initialize Sbixby before accessing instance.");
        }
        LogUtil.m8528d(TAG, " getInstance()");
        return mInstance;
    }

    public static StateHandler getStateHandler() {
        LogUtil.m8528d(TAG, " getStateHandler()");
        return StateHandler.getInstance();
    }

    public static void initialize(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("App Context is NULL. pass valid context.");
        }
        if (mInstance == null) {
            mInstance = new Sbixby(context);
        }
        mInstance.setPackageName(context.getPackageName());
        CapsuleProvider.setAppInitialized(true);
        LogUtil.m8530i(TAG, "initialized");
    }

    public static boolean isPathRuleBased(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(Constants.BIXBY_AGENT_PKG_NAME, 0);
            if (packageInfo != null && !TextUtils.isEmpty(packageInfo.versionName)) {
                String[] strArrSplit = packageInfo.versionName.split("\\.");
                if (!TextUtils.isEmpty(strArrSplit[0]) && BIXBY_VERSION_1_0.equals(strArrSplit[0])) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            LogUtil.m8528d(TAG, "NameNotFoundException" + e2);
        }
        return false;
    }

    private void setPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("package name is null or empty.");
        }
        mPackageName = str;
    }

    public void addActionHandler(String str, ActionHandler actionHandler, boolean z9) {
        if (TextUtils.isEmpty(str) || actionHandler == null) {
            throw new IllegalArgumentException("Action handler is NULL. pass valid app action handler implementation.");
        }
        LogUtil.m8528d(TAG, " addActionHandler: action Id --> " + str);
        CapsuleProvider.addActionHandler(str, actionHandler, Boolean.valueOf(z9));
    }

    public void addAppMetaInfo(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            LogUtil.m8528d(TAG, "capsuleId cannot be null or empty");
            throw new IllegalArgumentException("capsuleId cannot be null or empty");
        }
        if (appMetaInfoMap == null) {
            appMetaInfoMap = new HashMap();
        }
        appMetaInfoMap.put(str, new AppMetaInfo(str, i11));
    }

    public void addInteractiveGuideStateListener(InteractiveGuideStateListener interactiveGuideStateListener) {
        InteractiveGuideStateManager.INSTANCE.addStateListener(interactiveGuideStateListener);
    }

    public void clearInteractiveGuideStateListener() {
        InteractiveGuideStateManager.INSTANCE.clearListener();
    }

    public Map<String, AppMetaInfo> getAppMetaInfoMap() {
        return appMetaInfoMap;
    }

    public boolean isInteractiveGuideRunning() {
        return InteractiveGuideStateManager.INSTANCE.isInteractiveGuideRunning();
    }

    public void removeActionHandler(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Action id is NULL. pass valid app action id");
        }
        LogUtil.m8528d(TAG, "removing actionHandler with actionId --> " + str);
        CapsuleProvider.removeActionHandler(str);
    }

    public void removeAllActionHandlers() {
        LogUtil.m8528d(TAG, "Removing all action handlers");
        CapsuleProvider.removeAllActionHandlers();
    }

    public void removeAppMetaInfo(String str) {
        if (str != null) {
            appMetaInfoMap.remove(str);
        }
    }

    public void removeInteractiveGuideStateListener(InteractiveGuideStateListener interactiveGuideStateListener) {
        InteractiveGuideStateManager.INSTANCE.removeStateListener(interactiveGuideStateListener);
    }

    public void addActionHandler(String str, ActionHandler actionHandler) {
        addActionHandler(str, actionHandler, false);
    }
}
