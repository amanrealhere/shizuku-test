package com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsManager;", "", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class IntelligentAnalyticsManager {

    /* JADX INFO: renamed from: c */
    public static final Companion f12853c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static IntelligentAnalyticsManager f12854d;

    /* JADX INFO: renamed from: a */
    public Context f12855a;

    /* JADX INFO: renamed from: b */
    public IntelligentAnalyticsHelperWrapper f12856b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsManager$Companion;", "", "<init>", "()V", "", "IA_LOGGER_VALUE_SEPARATOR", "Ljava/lang/String;", "IA_LOGGER_CALLER_APP_NAME_NONE_OR_OTHERS", "IA_LOGGER_NAME_AI_SELECT_START", "IA_LOGGER_KEY_CALLED_METHOD", "IA_LOGGER_KEY_TOP_ACTIVITY", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public IntelligentAnalyticsManager() {
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("IntelligentAnalyticsManager");
    }

    /* JADX INFO: renamed from: a */
    public final IntelligentAnalyticsHelperWrapper m6206a() {
        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapper = this.f12856b;
        if (intelligentAnalyticsHelperWrapper != null) {
            return intelligentAnalyticsHelperWrapper;
        }
        AbstractC6405j.m14283k("helper");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void mo6201b(Context context) {
        IntelligentAnalyticsHelperWrapper preventIAHelper;
        AbstractC6405j.m14278f(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f12855a = applicationContext;
        IntelligentAnalyticsHelperWrapper.f12850b.getClass();
        if (IntelligentAnalyticsHelperWrapper.f12851c == null) {
            if (Rune.f13024Q0) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
                preventIAHelper = new IntelligentAnalyticsHelperWrapper(applicationContext2);
            } else {
                preventIAHelper = new PreventIAHelper(applicationContext);
            }
            IntelligentAnalyticsHelperWrapper.f12851c = preventIAHelper;
        }
        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapper = IntelligentAnalyticsHelperWrapper.f12851c;
        AbstractC6405j.m14275c(intelligentAnalyticsHelperWrapper);
        this.f12856b = intelligentAnalyticsHelperWrapper;
    }
}
