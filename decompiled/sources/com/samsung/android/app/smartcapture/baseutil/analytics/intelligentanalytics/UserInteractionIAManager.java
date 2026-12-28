package com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics;

import android.content.Context;
import com.samsung.android.p064ia.support.IaLog;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/UserInteractionIAManager;", "Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsManager;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class UserInteractionIAManager extends IntelligentAnalyticsManager {

    /* JADX INFO: renamed from: g */
    public static final Companion f12865g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static UserInteractionIAManager f12866h;

    /* JADX INFO: renamed from: e */
    public int f12867e;

    /* JADX INFO: renamed from: f */
    public long f12868f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/UserInteractionIAManager$Companion;", "", "<init>", "()V", "", "IA_LOGGER_NAME_AI_SELECT_RECOMMEND_MUSIC", "Ljava/lang/String;", "IA_LOGGER_NAME_AI_SELECT_RECOMMEND_SEARCH", "IA_LOGGER_NAME_AI_SELECT_SELECT_BOUNDARY", "IA_LOGGER_NAME_AI_SELECT_SELECT_ACTION", "IA_LOGGER_NAME_AI_SELECT_SELECT_ACTION_DETAIL", "IA_LOGGER_NAME_AI_SELECT_SELECT_CONTEXTUAL_ACTION", "IA_LOGGER_NAME_AI_SELECT_SELECT_MUSIC", "IA_LOGGER_NAME_AI_SELECT_USER_TOUCH", "IA_LOGGER_KEY_USER_SELECTED_CONTEXTUAL_CAPSULE", "IA_LOGGER_KEY_CAPSULE_EXTRACTED_LIST", "IA_LOGGER_KEY_TOP_ACTIVITY_WHEN_USER_SELECTED_MUSIC_CAPSULE", "IA_LOGGER_KEY_TOP_ACTIVITY_WHEN_MUSIC_CAPSULE_RECOMMENDED", "IA_LOGGER_KEY_TOP_ACTIVITY_WHEN_USER_SELECTED_SEARCH_CAPSULE", "IA_LOGGER_KEY_ENTITY_TYPE_WHEN_USER_SELECTED_SEARCH_CAPSULE", "IA_LOGGER_KEY_AI_SELECT_USER_SELECTED_TOTAL_COUNT", "IA_LOGGER_KEY_AI_SELECT_USER_SELECTED_FIRST_TIME_DURATION", "IA_LOGGER_KEY_AI_SELECT_SELECTED_CAPSULE_ACTION_TYPE", "IA_LOGGER_KEY_AI_SELECT_SELECTED_CAPSULE_ACTION_DETAIL", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static UserInteractionIAManager m6210a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            if (UserInteractionIAManager.f12866h == null) {
                UserInteractionIAManager userInteractionIAManager = new UserInteractionIAManager();
                UserInteractionIAManager.f12866h = userInteractionIAManager;
                userInteractionIAManager.mo6201b(context);
            }
            UserInteractionIAManager userInteractionIAManager2 = UserInteractionIAManager.f12866h;
            AbstractC6405j.m14275c(userInteractionIAManager2);
            return userInteractionIAManager2;
        }

        private Companion() {
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsManager
    /* JADX INFO: renamed from: b */
    public final void mo6201b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        super.mo6201b(context);
        this.f12867e = 0;
        this.f12868f = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final void m6208c(String name) {
        AbstractC6405j.m14278f(name, "name");
        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = m6206a();
        IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_select_action").putLog("selected_capsule_action_type", name).build();
        AbstractC6405j.m14277e(iaLogBuild, "build(...)");
        intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
    }

    /* JADX INFO: renamed from: d */
    public final void m6209d(String name) {
        AbstractC6405j.m14278f(name, "name");
        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = m6206a();
        IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_select_action_detail").putLog("selected_capsule_action_detail", name).build();
        AbstractC6405j.m14277e(iaLogBuild, "build(...)");
        intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
    }
}
