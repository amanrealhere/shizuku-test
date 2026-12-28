package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.content.Context;
import android.hardware.input.InputManager;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.sep.SepWrapper$InputManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/DeviceUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getLidState", "(Landroid/content/Context;)I", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DeviceUtils {
    public static final DeviceUtils INSTANCE = new DeviceUtils();

    private DeviceUtils() {
    }

    public final int getLidState(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Object systemService = context.getSystemService("input");
        InputManager inputManager = systemService instanceof InputManager ? (InputManager) systemService : null;
        int iSemGetLidState = inputManager != null ? SepWrapper$InputManager.INSTANCE.semGetLidState(inputManager) : -1;
        LibLogger.m5344i("DeviceUtils", "getLidState : state = " + iSemGetLidState + " (1:Close, 0:Open)");
        return iSemGetLidState;
    }
}
