package com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import fj.RunnableC4750h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/ContextualIAManager;", "Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsManager;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualIAManager extends IntelligentAnalyticsManager {

    /* JADX INFO: renamed from: j */
    public static final Companion f12843j = new Companion(0);

    /* JADX INFO: renamed from: k */
    public static ContextualIAManager f12844k;

    /* JADX INFO: renamed from: e */
    public final Handler f12845e;

    /* JADX INFO: renamed from: f */
    public boolean f12846f;

    /* JADX INFO: renamed from: g */
    public boolean f12847g;

    /* JADX INFO: renamed from: h */
    public final ConcurrentHashMap f12848h;

    /* JADX INFO: renamed from: i */
    public final RunnableC4750h f12849i;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\n¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/ContextualIAManager$Companion;", "", "<init>", "()V", "", "IA_LOGGER_DELAY_ENTITY_LIST_ANALYZED", "J", "IA_LOGGER_DELAY_AFTER_CONTEXTUAL_CAPSULE_CREATED", "", "IA_LOGGER_NAME_AI_SELECT_EXTRACT", "Ljava/lang/String;", "IA_LOGGER_KEY_OBJECT_ENTITY_ALL_COUNT", "IA_LOGGER_KEY_HERO_RECT_OPERATED", "IA_LOGGER_KEY_OBJECT_ENTITY_DISPLAYED_DOT_COUNT", "IA_LOGGER_KEY_OBJECT_ENTITY_ALL_TYPE_LIST", "IA_LOGGER_KEY_OBJECT_ENTITY_DISPLAYED_DOT_TYPE_LIST", "IA_LOGGER_KEY_ENTITY_ALL_TYPE_LIST", "IA_LOGGER_KEY_ENTITY_NAMED_ENTITY_COUNT", "IA_LOGGER_KEY_OBJECT_ENTITY_DISPLAYED_CONTEXTUAL_CAPSULE_LIST", "IA_LOGGER_KEY_OBJECT_ENTITY_DISPLAYED_CONTEXTUAL_CAPSULE_COUNT", "IA_LOGGER_VALUE_EMPTY", "IA_LOGGER_VALUE_EMPTY_COUNT", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ContextualIAManager m6203a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            if (ContextualIAManager.f12844k == null) {
                ContextualIAManager contextualIAManager = new ContextualIAManager();
                ContextualIAManager.f12844k = contextualIAManager;
                contextualIAManager.mo6201b(context);
            }
            ContextualIAManager contextualIAManager2 = ContextualIAManager.f12844k;
            AbstractC6405j.m14275c(contextualIAManager2);
            return contextualIAManager2;
        }

        private Companion() {
        }
    }

    public ContextualIAManager() {
        Looper looperMyLooper = Looper.myLooper();
        AbstractC6405j.m14275c(looperMyLooper);
        this.f12845e = new Handler(looperMyLooper);
        this.f12848h = new ConcurrentHashMap();
        this.f12849i = new RunnableC4750h(13, this);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsManager
    /* JADX INFO: renamed from: b */
    public final void mo6201b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        super.mo6201b(context);
        this.f12847g = false;
        ConcurrentHashMap concurrentHashMap = this.f12848h;
        concurrentHashMap.clear();
        concurrentHashMap.put("object_entity_count", "0");
        concurrentHashMap.put("hero_rect_operated", "false");
        concurrentHashMap.put("object_entity_dot_count", "0");
        concurrentHashMap.put("object_entity_all_type_list", "(EMPTY)");
        concurrentHashMap.put("object_entity_dot_type_list", "(EMPTY)");
        concurrentHashMap.put("entity_all_type_list", "(EMPTY)");
        concurrentHashMap.put("entity_named_entity_count", "0");
        concurrentHashMap.put("entity_named_entity_displayed_contextual_capsule_list", "(EMPTY)");
        concurrentHashMap.put("entity_named_entity_displayed_contextual_capsule_count", "0");
    }

    /* JADX INFO: renamed from: c */
    public final void m6202c(int i11) {
        Handler handler = this.f12845e;
        handler.removeCallbacksAndMessages(null);
        this.f12848h.put("entity_named_entity_count", String.valueOf(i11));
        handler.postDelayed(this.f12849i, 5000L);
    }
}
