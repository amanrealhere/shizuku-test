package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Window;
import com.samsung.android.app.smartcapture.pinscreen.util.OnGuidePopVisibilityChangeListener;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.view.PinGuideTourLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/GuideTourHelper;", "Lcom/samsung/android/app/smartcapture/pinscreen/util/OnGuidePopVisibilityChangeListener;", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GuideTourHelper implements OnGuidePopVisibilityChangeListener {

    /* JADX INFO: renamed from: a */
    public final Context f13568a;

    /* JADX INFO: renamed from: b */
    public final PinLoggerImpl f13569b;

    /* JADX INFO: renamed from: c */
    public final PinGuideTourLayout f13570c;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/GuideTourHelper$Companion;", "", "<init>", "()V", "TAG", "", "PREFERENCE_NAME", "PREFERENCE_KEY_DO_NOT_SHOW_AGAIN", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public GuideTourHelper(Context displayContext, Window window) {
        AbstractC6405j.m14278f(displayContext, "displayContext");
        this.f13568a = displayContext;
        PinLogger.f13827a.getClass();
        this.f13569b = PinLogger.Companion.m6994a("GuideTourHelper");
        this.f13570c = new PinGuideTourLayout(displayContext, window);
    }

    /* JADX INFO: renamed from: a */
    public final void m6958a(boolean z9) {
        if (z9) {
            SharedPreferences sharedPreferences = this.f13568a.getSharedPreferences("pin_guided_tour_popup", 0);
            AbstractC6405j.m14277e(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("doNotShowAgainPopup", true);
            editorEdit.apply();
        }
        this.f13570c.m7003a();
    }
}
