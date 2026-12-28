package com.samsung.android.sdk.bixby2.labs;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.WindowInspector;
import com.samsung.android.sdk.bixby2.LogUtil;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler;
import com.samsung.android.sdk.bixby2.labs.data.ErrorInfo;
import com.samsung.android.sdk.bixby2.labs.data.RootViewNode;
import com.samsung.android.sdk.bixby2.labs.data.ViewNodeInfoKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/bixby2/labs/ScreenLayoutHandler;", "Lcom/samsung/android/sdk/bixby2/internalaction/InternalActionHandler;", "()V", "KEY_SCREEN_LAYOUT_INFO", "", "TAG", "actionId", "getActionId", "()Ljava/lang/String;", "executeAction", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", ActionHandler.PARAMS, "getAccessibilityNodeInfo", "", "Lcom/samsung/android/sdk/bixby2/labs/data/RootViewNode;", "bixbyappsdk_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class ScreenLayoutHandler implements InternalActionHandler {
    private static final String KEY_SCREEN_LAYOUT_INFO = "screenLayoutInfo";
    private static final String TAG = "ScreenLayoutHandler";
    public static final ScreenLayoutHandler INSTANCE = new ScreenLayoutHandler();
    private static final String actionId = "bixby_getScreenLayout";

    private ScreenLayoutHandler() {
    }

    private final List<RootViewNode> getAccessibilityNodeInfo() {
        Object objM20541a;
        LogUtil.m8530i(TAG, String.valueOf(Thread.currentThread()));
        ArrayList arrayList = new ArrayList();
        List<View> globalWindowViews = WindowInspector.getGlobalWindowViews();
        LogUtil.m8527c(TAG, "rootView size = " + globalWindowViews.size());
        for (View view : globalWindowViews) {
            ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            String string = ((WindowManager.LayoutParams) layoutParams).getTitle().toString();
            ViewGroup.LayoutParams layoutParams2 = view.getRootView().getLayoutParams();
            AbstractC6405j.m14276d(layoutParams2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            int i11 = ((WindowManager.LayoutParams) layoutParams2).type;
            LogUtil.m8527c(TAG, "rootView = " + string + ", windowType = " + i11);
            try {
                AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = view.getRootView().createAccessibilityNodeInfo();
                accessibilityNodeInfoCreateAccessibilityNodeInfo.setQueryFromAppProcessEnabled(view, true);
                objM20541a = Boolean.valueOf(arrayList.add(new RootViewNode(string, ViewNodeInfoKt.toViewNodeInfo$default(accessibilityNodeInfoCreateAccessibilityNodeInfo, 0, 1, null), Integer.valueOf(i11), null, 8, null)));
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                arrayList.add(new RootViewNode(string, null, Integer.valueOf(i11), new ErrorInfo(thM14262a.getClass().getSimpleName(), AbstractC11229oe.m20519b(thM14262a)), 2, null));
            }
        }
        LogUtil.m8527c(TAG, "ViewNodeInfo size : " + arrayList.size());
        return arrayList;
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public Bundle executeAction(Context context, Bundle params) {
        Object objM20541a;
        LogUtil.m8527c(TAG, "getScreenLayout");
        try {
            String strM22577j = new C13107k().m22577j(getAccessibilityNodeInfo());
            LogUtil.m8527c(TAG, "Screen Layout : " + strM22577j);
            objM20541a = strM22577j;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LogUtil.m8529e(TAG, "exception - " + thM14262a);
        }
        boolean z9 = objM20541a instanceof C6864m;
        Object obj = objM20541a;
        if (z9) {
            obj = "";
        }
        Bundle bundle = new Bundle();
        bundle.putString(KEY_SCREEN_LAYOUT_INFO, (String) obj);
        return bundle;
    }

    @Override // com.samsung.android.sdk.bixby2.internalaction.InternalActionHandler
    public String getActionId() {
        return actionId;
    }
}
