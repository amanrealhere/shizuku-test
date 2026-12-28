package com.samsung.android.app.smartcapture.aiassist.logging;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.util.AiSelectUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/AiCraftLoggingManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiCraftLoggingManager {

    /* JADX INFO: renamed from: c */
    public static final Companion f11962c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static AiCraftLoggingManager f11963d;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f11964a;

    /* JADX INFO: renamed from: b */
    public final AiCraftLogger f11965b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/AiCraftLoggingManager$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static AiCraftLoggingManager m5959a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            AiCraftLoggingManager aiCraftLoggingManager = AiCraftLoggingManager.f11963d;
            if (aiCraftLoggingManager != null) {
                return aiCraftLoggingManager;
            }
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
            AiCraftLoggingManager aiCraftLoggingManager2 = new AiCraftLoggingManager(applicationContext);
            AiCraftLoggingManager.f11962c.getClass();
            AiCraftLoggingManager.f11963d = aiCraftLoggingManager2;
            return aiCraftLoggingManager2;
        }

        private Companion() {
        }
    }

    public AiCraftLoggingManager(Context context) {
        Logger.f13199a.getClass();
        this.f11964a = Logger.Companion.m6513b("AiCraftLoggingManager");
        Rune.f13043a.getClass();
        this.f11965b = new AiCraftLogger(context);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5957a() {
        return this.f11965b.f11987b.getStatus() != IaStatus.UNAVAILABLE;
    }

    /* JADX INFO: renamed from: b */
    public final void m5958b(Rect rect) {
        if (m5957a()) {
            AiCraftLogger aiCraftLogger = this.f11965b;
            aiCraftLogger.getClass();
            if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                aiCraftLogger.f11986a.mo6511c("AiCraftLogger", "putSelectedObjectRect - Unavailable");
            } else {
                aiCraftLogger.f11988c.putLog("selected_object_rect", AiCraftLogger.m5970a(rect));
            }
        }
        if (FeatureUtils.m6378b()) {
            this.f11964a.mo6511c("Test mode is enabled ! save rect info", new Object[0]);
            AiSelectUtils.m6070a(rect);
        }
    }
}
