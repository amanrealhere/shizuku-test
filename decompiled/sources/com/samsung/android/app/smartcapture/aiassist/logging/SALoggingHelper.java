package com.samsung.android.app.smartcapture.aiassist.logging;

import android.content.ComponentName;
import android.content.Context;
import android.util.Pair;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/SALoggingHelper;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SALoggingHelper {

    /* JADX INFO: renamed from: b */
    public static int f11981b;

    /* JADX INFO: renamed from: d */
    public static final LoggerBase f11983d;

    /* JADX INFO: renamed from: e */
    public static boolean f11984e;

    /* JADX INFO: renamed from: f */
    public static Context f11985f;

    /* JADX INFO: renamed from: a */
    public static final SALoggingHelper f11980a = new SALoggingHelper();

    /* JADX INFO: renamed from: c */
    public static String f11982c = "Force close";

    static {
        Logger.f13199a.getClass();
        f11983d = Logger.Companion.m6513b("SALoggingHelper");
    }

    private SALoggingHelper() {
    }

    /* JADX INFO: renamed from: a */
    public static String m5961a(String str) {
        switch (str.hashCode()) {
            case -1498201350:
                return !str.equals("CAPTURE(PALM_SWIPE)") ? "Others" : "Palm Swipe";
            case -661919771:
                return !str.equals("POWER_KEY") ? "Others" : "Power button double-click";
            case -454081258:
                return !str.equals("AIR_COMMAND") ? "Others" : "Air Command";
            case -232990494:
                return !str.equals("EDGE_PANEL") ? "Others" : "Edge panels";
            case -49947160:
                return !str.equals("EDGE_PANEL(LONGPRESS)") ? "Others" : "Edge Handler Long Press";
            case 826334864:
                return !str.equals("SMART_CAPTURE") ? "Others" : "Capture Toolbar";
            default:
                return "Others";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5962b(CapsuleAction actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        f11983d.mo6511c("SALoggingHelper", "Action executed : " + actionType + ", selected by hero rect : " + f11984e);
        if (AbstractC12165o.m21648C(actionType.getLoggingDetail())) {
            return;
        }
        Context context = f11985f;
        if (context == null) {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 902), "9021", actionType.getLoggingDetail());
        if (f11984e) {
            Context context2 = f11985f;
            if (context2 == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context2, 902), "9026", actionType.getLoggingDetail());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5963c(CapsuleAction actionType) {
        AbstractC6405j.m14278f(actionType, "actionType");
        f11983d.mo6511c("SALoggingHelper", "Action Suggested : " + actionType + ", selected by hero rect : " + f11984e);
        if (AbstractC12165o.m21648C(actionType.getLoggingDetail())) {
            return;
        }
        Context context = f11985f;
        if (context == null) {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 902), "9025", actionType.getLoggingDetail());
        if (f11984e) {
            Context context2 = f11985f;
            if (context2 == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context2, 902), "9027", actionType.getLoggingDetail());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5964d(boolean z9) {
        f11983d.mo6511c("SALoggingHelper", AbstractC0073a.m164p("HeroRect : ", z9));
        if (z9) {
            Context context = f11985f;
            if (context != null) {
                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9014", "Hero rect 실행");
                return;
            } else {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
        }
        if (z9) {
            throw new C0436e0(7);
        }
        Context context2 = f11985f;
        if (context2 != null) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context2, 901), "9014", "Hero rect 미실행");
        } else {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5965e(ArrayList arrayList) {
        f11983d.mo6511c("SALoggingHelper", AbstractC2834b.m8493j("Highlighted entity list : ", AbstractC7332o.m15727O(arrayList, ",", null, null, null, 62), " ('Others' will be filtered)"));
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!AbstractC6405j.m14274b((String) obj, "Others")) {
                arrayList2.add(obj);
            }
        }
        for (String str : arrayList2) {
            Context context = f11985f;
            if (context == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9043", str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m5966f(Context context, String str, boolean z9) {
        String packageName;
        Pair pair;
        ComponentName componentName;
        List listM6279D = DeviceUtils.m6279D(context);
        if (listM6279D == null || (pair = (Pair) AbstractC7332o.m15722J(listM6279D)) == null || (componentName = (ComponentName) pair.first) == null || (packageName = componentName.getPackageName()) == null) {
            packageName = C2paManifestList.UNKNOWN_VALUE;
        }
        HashMap map = SamsungAnalyticsUtils.f12841a;
        HashMap map2 = new HashMap();
        map2.put("det", packageName);
        map2.put(CommandContract.KEY_ACTION, str);
        SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), z9 ? "9050" : "9049", map2);
    }

    /* JADX INFO: renamed from: g */
    public static void m5967g(String contextualActionName, String str, String str2, String str3) {
        AbstractC6405j.m14278f(contextualActionName, "contextualActionName");
        Context context = f11985f;
        if (context == null) {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
        HashMap map = SamsungAnalyticsUtils.f12841a;
        HashMap map2 = new HashMap();
        map2.put("det", contextualActionName);
        if (str != null) {
            map2.put("Solution", str + "¶" + str2 + "¶" + str3);
        }
        SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9055", map2);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m5968h(SALoggingHelper sALoggingHelper, String str) {
        sALoggingHelper.getClass();
        m5967g(str, null, null, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m5969i(String str) {
        Context context = f11985f;
        if (context != null) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9048", str);
        } else {
            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
            throw null;
        }
    }
}
