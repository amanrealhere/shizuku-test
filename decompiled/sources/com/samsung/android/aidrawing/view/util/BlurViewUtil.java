package com.samsung.android.aidrawing.view.util;

import android.content.Context;
import android.view.SemBlurInfo;
import android.view.View;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/util/BlurViewUtil;", "", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BlurViewUtil {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9865a;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/util/BlurViewUtil$Companion;", "", "<init>", "()V", "BLUR_RADIUS", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public BlurViewUtil() {
        Logger.f8663a.getClass();
        this.f9865a = Logger.Companion.m4849a("BlurViewUtil");
    }

    /* JADX INFO: renamed from: a */
    public static void m5166a(View targetView) {
        AbstractC6405j.m14278f(targetView, "targetView");
        targetView.semSetBlurInfo(null);
    }

    /* JADX INFO: renamed from: b */
    public static void m5167b(BlurViewUtil blurViewUtil, Context context, View targetView, int i11, int i12, int i13, int i14) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 16) != 0) {
            i13 = context.getResources().getColor(R.color.ai_drawing_window_background_color, null);
        }
        boolean z9 = (i14 & 32) == 0;
        LoggerBase loggerBase = blurViewUtil.f9865a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(targetView, "targetView");
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature == null || !semFloatingFeature.getBoolean("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG")) {
            if (z9) {
                loggerBase.m4854f("setBlurView: not support - SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG", new Object[0]);
            }
            targetView.setBackgroundColor(i13);
            return;
        }
        SemBlurInfo.Builder radius = new SemBlurInfo.Builder(0).setBackgroundColor(i13).setRadius(i11);
        AbstractC6405j.m14277e(radius, "setRadius(...)");
        SemBlurInfo semBlurInfoBuild = i12 > 0 ? radius.setBackgroundCornerRadius(i12).build() : radius.build();
        AbstractC6405j.m14275c(semBlurInfoBuild);
        if (z9) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("blurRadius:", ", needCorner:", ", bgColor:", i11, i12);
            sbM8502s.append(i13);
            loggerBase.m4853d(sbM8502s.toString(), new Object[0]);
        }
        targetView.semSetBlurInfo(semBlurInfoBuild);
    }
}
