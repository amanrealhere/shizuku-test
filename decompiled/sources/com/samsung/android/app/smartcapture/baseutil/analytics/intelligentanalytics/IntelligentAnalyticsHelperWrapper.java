package com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics;

import android.content.Context;
import com.samsung.android.p064ia.support.IaLog;
import com.samsung.android.p064ia.support.IaStatus;
import com.samsung.android.p064ia.support.IntelligentAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsHelperWrapper;", "", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class IntelligentAnalyticsHelperWrapper {

    /* JADX INFO: renamed from: b */
    public static final Companion f12850b = new Companion(0);

    /* JADX INFO: renamed from: c */
    public static IntelligentAnalyticsHelperWrapper f12851c;

    /* JADX INFO: renamed from: a */
    public final IntelligentAnalyticsHelper f12852a;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsHelperWrapper$Companion;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public IntelligentAnalyticsHelperWrapper(Context context) {
        this.f12852a = new IntelligentAnalyticsHelper(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public IaStatus mo6204a() {
        IaStatus status = this.f12852a.getStatus();
        AbstractC6405j.m14277e(status, "getStatus(...)");
        return status;
    }

    /* JADX INFO: renamed from: b */
    public void mo6205b(IaLog iaLog) {
        this.f12852a.sendToProvider(iaLog);
    }
}
