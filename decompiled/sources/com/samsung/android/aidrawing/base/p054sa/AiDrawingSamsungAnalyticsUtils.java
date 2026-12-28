package com.samsung.android.aidrawing.base.p054sa;

import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p124en.EnumC4277d;
import p359ow.C8055d;
import p474u9.AbstractC10237q7;
import p528wm.AbstractC11459a;
import q00.AbstractC8471a;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/base/sa/AiDrawingSamsungAnalyticsUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSamsungAnalyticsUtils {

    /* JADX INFO: renamed from: a */
    public static final AiDrawingSamsungAnalyticsUtils f8400a = new AiDrawingSamsungAnalyticsUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8401b;

    /* JADX INFO: renamed from: c */
    public static long f8402c;

    static {
        Logger.f8663a.getClass();
        f8401b = Logger.Companion.m4849a("AiDrawingSamsungAnalyticsUtils");
    }

    private AiDrawingSamsungAnalyticsUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m4791a(long j11, String str, String str2) {
        f8401b.m4853d(AbstractC0073a.m157i(j11, " }", AbstractC8471a.m17555p("makeCustomDimensionLog - { eventId : ", str, ", screenId : ", str2, ", eventValue : ")), new Object[0]);
        C8055d c8055d = new C8055d(12);
        c8055d.m17129O(str);
        c8055d.m17130P(str2);
        HashMap map = new HashMap();
        map.put(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, String.valueOf(j11));
        c8055d.m17128N("cd", AbstractC10237q7.m19503f(AbstractC11459a.m20699b(map), EnumC4277d.TWO_DEPTH));
        HashMap mapM17138j = c8055d.m17138j();
        AbstractC6405j.m14277e(mapM17138j, "build(...)");
        return mapM17138j;
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m4792b(String str, String str2) {
        f8401b.m4853d(AbstractC2834b.m8494k("makeEventLog - { eventId : ", str, ", screenId : ", str2, " }"), new Object[0]);
        C8055d c8055d = new C8055d(12);
        c8055d.m17129O(str);
        c8055d.m17130P(str2);
        HashMap mapM17138j = c8055d.m17138j();
        AbstractC6405j.m14277e(mapM17138j, "build(...)");
        return mapM17138j;
    }

    /* JADX INFO: renamed from: c */
    public static String m4793c() {
        FlowFactory.f8474a.getClass();
        StateFlow stateFlow = FlowFactory.f8475b.f8632Q;
        boolean z9 = stateFlow.f8593d.f21943a.getValue() != null;
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4861a()) {
            ScreenId.f8451a.getClass();
            return z9 ? "004" : "001";
        }
        if (((Number) stateFlow.f8598i.f21943a.getValue()).intValue() != 0) {
            ScreenId.f8451a.getClass();
            return z9 ? "005" : "002";
        }
        ScreenId.f8451a.getClass();
        return z9 ? "006" : "003";
    }

    /* JADX INFO: renamed from: d */
    public static void m4794d(HashMap map) {
        C9809a.m19033y().m19035B(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m4795e(Long l11) {
        Event.f8423a.getClass();
        SaEvent saEvent = Event.f8428f;
        AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = f8400a;
        if (l11 == null) {
            String str = saEvent.f8449a;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str, m4793c()));
        } else {
            String str2 = saEvent.f8449a;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4791a(l11.longValue(), str2, m4793c()));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m4796f(Long l11) {
        Event.f8423a.getClass();
        SaEvent saEvent = Event.f8429g;
        AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = f8400a;
        if (l11 == null) {
            String str = saEvent.f8449a;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str, m4793c()));
        } else {
            String str2 = saEvent.f8449a;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4791a(l11.longValue(), str2, m4793c()));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m4797g(int i11) {
        AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = f8400a;
        if (i11 == 1) {
            Event.f8423a.getClass();
            SaEvent saEvent = Event.f8437o;
            String str = saEvent.f8449a;
            String str2 = saEvent.f8450b;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str, str2));
            return;
        }
        if (i11 == 2) {
            Event.f8423a.getClass();
            SaEvent saEvent2 = Event.f8438p;
            String str3 = saEvent2.f8449a;
            String str4 = saEvent2.f8450b;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str3, str4));
            return;
        }
        if (i11 == 3) {
            Event.f8423a.getClass();
            SaEvent saEvent3 = Event.f8439q;
            String str5 = saEvent3.f8449a;
            String str6 = saEvent3.f8450b;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str5, str6));
            return;
        }
        if (i11 == 4) {
            Event.f8423a.getClass();
            SaEvent saEvent4 = Event.f8440r;
            String str7 = saEvent4.f8449a;
            String str8 = saEvent4.f8450b;
            aiDrawingSamsungAnalyticsUtils.getClass();
            m4794d(m4792b(str7, str8));
            return;
        }
        if (i11 != 5) {
            return;
        }
        Event.f8423a.getClass();
        SaEvent saEvent5 = Event.f8441s;
        String str9 = saEvent5.f8449a;
        String str10 = saEvent5.f8450b;
        aiDrawingSamsungAnalyticsUtils.getClass();
        m4794d(m4792b(str9, str10));
    }

    /* JADX INFO: renamed from: h */
    public static void m4798h(String str) {
        long j11 = 0;
        if (str != null) {
            switch (str.hashCode()) {
                case -1950957123:
                    if (str.equals("fromEdgePanel")) {
                        j11 = 3;
                    }
                    break;
                case -1527136789:
                    if (str.equals("fromAirCommand")) {
                        j11 = 1;
                    }
                    break;
                case 1181686996:
                    if (str.equals("com.samsung.android.app.notes")) {
                        j11 = 5;
                    }
                    break;
                case 1492745755:
                    if (str.equals("fromSmartSelect")) {
                        j11 = 2;
                    }
                    break;
                case 1499275331:
                    str.equals("Settings");
                    break;
            }
        }
        f8402c = j11;
    }
}
