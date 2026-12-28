package com.samsung.android.app.smartcapture.aiassist.logging;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p491v.RunnableC10523f1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/DelayedSALoggingHelper;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DelayedSALoggingHelper {

    /* JADX INFO: renamed from: i */
    public static final Companion f11966i = new Companion(0);

    /* JADX INFO: renamed from: j */
    public static DelayedSALoggingHelper f11967j;

    /* JADX INFO: renamed from: a */
    public final Context f11968a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11969b;

    /* JADX INFO: renamed from: c */
    public Handler f11970c;

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f11971d;

    /* JADX INFO: renamed from: e */
    public boolean f11972e;

    /* JADX INFO: renamed from: f */
    public int f11973f;

    /* JADX INFO: renamed from: g */
    public int f11974g;

    /* JADX INFO: renamed from: h */
    public final RunnableC10523f1 f11975h;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/DelayedSALoggingHelper$Companion;", "", "<init>", "()V", "", "DELAYED_SA_LOGGER_DELAY_AFTER_CONTEXTUAL_CAPSULE_CREATED", "J", "", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_COMBINED_ACTION", "Ljava/lang/String;", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_MULTIMODAL_ENTITY_TYPE", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_MULTIMODAL_ENTITY_ACTION_NAME", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_MULTIMODAL_LANGUAGE", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_MULTIMODAL_SOLUTION", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_DOT_COUNT", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_HIGHLIGHT_LINE_COUNT", "DELAYED_SA_LOGGER_CONTEXTUAL_CAPSULE_ACTION_COUNT", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static DelayedSALoggingHelper m5960a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            if (DelayedSALoggingHelper.f11967j == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                DelayedSALoggingHelper delayedSALoggingHelper = new DelayedSALoggingHelper(applicationContext);
                DelayedSALoggingHelper.f11967j = delayedSALoggingHelper;
                delayedSALoggingHelper.f11972e = false;
                ConcurrentHashMap concurrentHashMap = delayedSALoggingHelper.f11971d;
                concurrentHashMap.clear();
                concurrentHashMap.put("Dot", "0");
                concurrentHashMap.put("Highlight", "0");
                concurrentHashMap.put("Action", "0");
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    delayedSALoggingHelper.f11970c = new Handler(looperMyLooper);
                }
            }
            DelayedSALoggingHelper delayedSALoggingHelper2 = DelayedSALoggingHelper.f11967j;
            AbstractC6405j.m14275c(delayedSALoggingHelper2);
            return delayedSALoggingHelper2;
        }

        private Companion() {
        }
    }

    public DelayedSALoggingHelper(Context context) {
        this.f11968a = context;
        Logger.f13199a.getClass();
        this.f11969b = Logger.Companion.m6513b(" DelayedSALoggingHelper");
        this.f11971d = new ConcurrentHashMap();
        this.f11975h = new RunnableC10523f1(4, this);
    }
}
