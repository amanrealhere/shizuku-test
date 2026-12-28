package com.samsung.android.app.smartcapture.aiassist.controller.util;

import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import kotlin.Metadata;
import p083d4.C3899n1;
import p191hb.C5374f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/util/InitializeUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class InitializeUtils {

    /* JADX INFO: renamed from: a */
    public static final InitializeUtils f11908a = new InitializeUtils();

    private InitializeUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5950a(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.type = 2038;
        attributes.flags |= 768;
        attributes.semAddPrivateFlags(64);
        attributes.layoutInDisplayCutoutMode = 3;
        attributes.setFitInsetsTypes(0);
        attributes.semAddExtensionFlags(SpenWritingView.CAPTURE_BACKGROUND);
        attributes.semAddExtensionFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        window.setAttributes(attributes);
        m5951b(window, true);
        window.setDecorFitsSystemWindows(false);
        C3899n1 c3899n1 = new C3899n1(window, new C5374f(window.getDecorView()));
        if (c3899n1.f20466b != null) {
            c3899n1.m11325a(16);
        }
        WindowInsetsController windowInsetsController = c3899n1.f20465a;
        windowInsetsController.setSystemBarsAppearance(16, 16);
        windowInsetsController.setSystemBarsBehavior(2);
    }

    /* JADX INFO: renamed from: b */
    public static void m5951b(Window window, boolean z9) {
        if (DexUtils.m6361j(window.getContext())) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (z9) {
            attributes.semAddExtensionFlags(67108864);
        } else {
            attributes.semClearExtensionFlags(67108864);
        }
        window.setAttributes(attributes);
    }

    /* JADX INFO: renamed from: c */
    public static void m5952c(WindowManager.LayoutParams layoutParams) {
        layoutParams.semAddExtensionFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
    }
}
