package com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import fj.RunnableC4750h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/ScreenAiEngineIAManager;", "Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/IntelligentAnalyticsManager;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiEngineIAManager extends IntelligentAnalyticsManager {

    /* JADX INFO: renamed from: k */
    public static final Companion f12857k = new Companion(0);

    /* JADX INFO: renamed from: l */
    public static volatile ScreenAiEngineIAManager f12858l;

    /* JADX INFO: renamed from: f */
    public Handler f12860f;

    /* JADX INFO: renamed from: h */
    public boolean f12862h;

    /* JADX INFO: renamed from: i */
    public boolean f12863i;

    /* JADX INFO: renamed from: e */
    public long f12859e = -1;

    /* JADX INFO: renamed from: g */
    public final ConcurrentHashMap f12861g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j */
    public final RunnableC4750h f12864j = new RunnableC4750h(14, this);

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/intelligentanalytics/ScreenAiEngineIAManager$Companion;", "", "<init>", "()V", "", "IA_LOGGER_NAME_SCREEN_AI_ENGINE_PIPELINE", "Ljava/lang/String;", "IA_LOGGER_NAME_SCREEN_AI_ENGINE_PIPELINE_DURATION_TEST", "IA_LOGGER_NAME_SCREEN_AI_ENGINE_MULTIMODAL_EXTRACTION", "IA_LOGGER_KEY_DURATION", "IA_LOGGER_KEY_ALL_DURATION", "IA_LOGGER_KEY_BITMAP", "IA_LOGGER_KEY_SIZE", "IA_LOGGER_KEY_FEATURE", "IA_LOGGER_KEY_SUB_FEATURE", "IA_LOGGER_KEY_CATEGORY", "IA_LOGGER_VALUE_TIME_INF", "IA_LOGGER_HANDLER_WAIT_TIME", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ScreenAiEngineIAManager m6207a(Context context) {
            ScreenAiEngineIAManager screenAiEngineIAManager;
            ScreenAiEngineIAManager screenAiEngineIAManager2 = ScreenAiEngineIAManager.f12858l;
            if (screenAiEngineIAManager2 != null) {
                return screenAiEngineIAManager2;
            }
            synchronized (this) {
                ScreenAiEngineIAManager.f12857k.getClass();
                screenAiEngineIAManager = ScreenAiEngineIAManager.f12858l;
                if (screenAiEngineIAManager == null) {
                    screenAiEngineIAManager = new ScreenAiEngineIAManager();
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    screenAiEngineIAManager.mo6201b(applicationContext);
                    ScreenAiEngineIAManager.f12858l = screenAiEngineIAManager;
                }
            }
            return screenAiEngineIAManager;
        }

        private Companion() {
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsManager
    /* JADX INFO: renamed from: b */
    public final void mo6201b(Context context) {
        super.mo6201b(context);
        this.f12861g.clear();
        this.f12859e = -1L;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.f12860f = new Handler(looperMyLooper);
        }
    }
}
