package com.samsung.android.app.smartcapture.aiassist.logging.aicraft;

import android.content.Context;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aicraft.support.IaLog;
import com.samsung.android.aicraft.support.IntelligentAnalyticsHelper;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/aicraft/AiCraftLogger;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiCraftLogger {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f11986a;

    /* JADX INFO: renamed from: b */
    public final IntelligentAnalyticsHelper f11987b;

    /* JADX INFO: renamed from: c */
    public final IaLog.Builder f11988c;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/aicraft/AiCraftLogger$Companion;", "", "<init>", "()V", "TAG", "", "TYPE_UNKNOWN", "", "TYPE_BOUNDARY", "TYPE_TEXT", "TYPE_OBJECT", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public AiCraftLogger(Context context) {
        Logger.f13199a.getClass();
        this.f11986a = Logger.Companion.m6513b("AiCraftLoggingManager");
        this.f11987b = new IntelligentAnalyticsHelper(context.getApplicationContext());
        this.f11988c = new IaLog.Builder("ai_select");
    }

    /* JADX INFO: renamed from: a */
    public static String m5970a(Rect rect) {
        return rect.left + ArcCommonLog.TAG_COMMA + rect.top + ArcCommonLog.TAG_COMMA + rect.right + ArcCommonLog.TAG_COMMA + rect.bottom;
    }
}
