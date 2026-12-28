package com.samsung.android.sdk.bixby2.labs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.samsung.android.sdk.bixby2.LogUtil;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12453id;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/InteractiveGuideInAppHandler;", "Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionHandler;", "()V", "DEFAULT_FILE_NAME", "", "KEY_METADATA_FILE_NAME", "KEY_USER_GUIDE_DATA", "TAG", "actionId", "getActionId", "()Ljava/lang/String;", "executeAction", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", ActionHandler.PARAMS, "getInteractiveGuideFileName", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class InteractiveGuideInAppHandler implements InternalActionHandler {
    private static final String DEFAULT_FILE_NAME = "interactive_user_guide.json";
    private static final String KEY_METADATA_FILE_NAME = "com.samsung.android.sdk.bixby2.interactiveGuideFileName";
    private static final String KEY_USER_GUIDE_DATA = "userGuideData";
    private static final String TAG = "InteractiveGuideInAppHandler";
    public static final InteractiveGuideInAppHandler INSTANCE = new InteractiveGuideInAppHandler();
    private static final String actionId = "bixby_getUserGuide";

    private InteractiveGuideInAppHandler() {
    }

    private final String getInteractiveGuideFileName(Context context) {
        ApplicationInfo applicationInfo;
        String string;
        Bundle bundle;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e2) {
            LogUtil.m8529e(TAG, "exception : " + e2);
            applicationInfo = null;
        }
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (string = bundle.getString(KEY_METADATA_FILE_NAME)) == null) {
            string = DEFAULT_FILE_NAME;
        }
        LogUtil.m8530i(TAG, "UserGuide fileName : ".concat(string));
        return string;
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public Bundle executeAction(Context context, Bundle params) {
        Object objM20541a;
        LogUtil.m8530i(TAG, "getInteractiveGuide");
        String str = "";
        String str2 = str;
        if (context != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open(getInteractiveGuideFileName(context));
                AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
                objM20541a = AbstractC12453id.m21966a(new BufferedReader(new InputStreamReader(inputStreamOpen, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LogUtil.m8529e(TAG, "exception : " + thM14262a);
            }
            Object obj = str;
            if (!(objM20541a instanceof C6864m)) {
                obj = objM20541a;
            }
            str2 = (String) obj;
        }
        Bundle bundle = new Bundle();
        bundle.putString(KEY_USER_GUIDE_DATA, str2);
        return bundle;
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public String getActionId() {
        return actionId;
    }
}
