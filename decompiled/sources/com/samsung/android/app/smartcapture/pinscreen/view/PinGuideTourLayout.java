package com.samsung.android.app.smartcapture.pinscreen.view;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/PinGuideTourLayout;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinGuideTourLayout {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f13849f = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13850a;

    /* JADX INFO: renamed from: b */
    public final Window f13851b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13852c;

    /* JADX INFO: renamed from: d */
    public View f13853d;

    /* JADX INFO: renamed from: e */
    public View f13854e;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/PinGuideTourLayout$Companion;", "", "<init>", "()V", "TAG", "", "PIN_GUIDE_POPUP_TITLE", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PinGuideTourLayout(Context displayContext, Window window) {
        AbstractC6405j.m14278f(displayContext, "displayContext");
        this.f13850a = displayContext;
        this.f13851b = window;
        PinLogger.f13827a.getClass();
        this.f13852c = PinLogger.Companion.m6994a("PinGuideTourLayout");
    }

    /* JADX INFO: renamed from: a */
    public final void m7003a() {
        View view = this.f13853d;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        this.f13852c.mo6511c("hideGuidePopup", new Object[0]);
        View view2 = this.f13853d;
        AbstractC6405j.m14275c(view2);
        view2.setVisibility(8);
        this.f13853d = null;
    }
}
