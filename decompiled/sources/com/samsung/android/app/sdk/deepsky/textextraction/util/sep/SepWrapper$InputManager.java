package com.samsung.android.app.sdk.deepsky.textextraction.util.sep;

import android.hardware.input.InputManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"com/samsung/android/app/sdk/deepsky/textextraction/util/sep/SepWrapper$InputManager", "", "<init>", "()V", "Landroid/hardware/input/InputManager;", "inputManager", "", "semGetLidState", "(Landroid/hardware/input/InputManager;)I", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SepWrapper$InputManager {
    public static final SepWrapper$InputManager INSTANCE = new SepWrapper$InputManager();

    private SepWrapper$InputManager() {
    }

    public final int semGetLidState(InputManager inputManager) {
        AbstractC6405j.m14278f(inputManager, "inputManager");
        return inputManager.semGetLidState();
    }
}
