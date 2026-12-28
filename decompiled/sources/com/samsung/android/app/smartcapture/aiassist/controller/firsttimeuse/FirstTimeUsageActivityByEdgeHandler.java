package com.samsung.android.app.smartcapture.aiassist.controller.firsttimeuse;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/firsttimeuse/FirstTimeUsageActivityByEdgeHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/firsttimeuse/FirstTimeUseActivityHandler;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FirstTimeUsageActivityByEdgeHandler extends FirstTimeUseActivityHandler {

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11324b;

    /* JADX INFO: renamed from: c */
    public boolean f11325c;

    /* JADX INFO: renamed from: d */
    public Point f11326d;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/firsttimeuse/FirstTimeUsageActivityByEdgeHandler$Companion;", "", "<init>", "()V", "EXTRA_START_X", "", "EXTRA_START_Y", "INVALID_EDGE_HANDLER_POINT", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public FirstTimeUsageActivityByEdgeHandler() {
        Logger.f13199a.getClass();
        this.f11324b = Logger.Companion.m6513b("FirstTimeUsageActivityByEdgeHandler");
        this.f11326d = new Point(-1, -1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5821a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Point point = new Point(extras.getInt("startX", -1), extras.getInt("startY", -1));
            this.f11326d = point;
            if (point.x != -1 || point.y != -1) {
                this.f11325c = true;
                PreferenceUtil.f12448a.getClass();
                if (!PreferenceUtil.m6100a(aiAssistSmartSelectActivity).getBoolean("from_edge_panel", false)) {
                    SharedPreferences.Editor editorEdit = PreferenceUtil.m6100a(aiAssistSmartSelectActivity).edit();
                    editorEdit.putBoolean("from_edge_panel", true).apply();
                    editorEdit.apply();
                }
                return true;
            }
        }
        return false;
    }
}
