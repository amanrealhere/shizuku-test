package com.samsung.android.aidrawing.common.utils;

import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/DisplayRefreshRateUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DisplayRefreshRateUtils {

    /* JADX INFO: renamed from: a */
    public static final DisplayRefreshRateUtils f8713a = new DisplayRefreshRateUtils();

    /* JADX INFO: renamed from: b */
    public static float f8714b;

    private DisplayRefreshRateUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m4888a(Window window, Display.Mode mode) throws IllegalAccessException, NoSuchFieldException {
        window.getAttributes().preferredDisplayModeId = mode.getModeId();
        Field field = WindowManager.LayoutParams.class.getField("preferredMinDisplayRefreshRate");
        AbstractC6405j.m14277e(field, "getField(...)");
        Field field2 = WindowManager.LayoutParams.class.getField("preferredMaxDisplayRefreshRate");
        AbstractC6405j.m14277e(field2, "getField(...)");
        WindowManager.LayoutParams attributes = window.getAttributes();
        field.setFloat(attributes, mode.getRefreshRate());
        field2.setFloat(attributes, mode.getRefreshRate());
        window.setAttributes(attributes);
    }
}
