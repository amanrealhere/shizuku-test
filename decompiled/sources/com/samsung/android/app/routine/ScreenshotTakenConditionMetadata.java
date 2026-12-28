package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineConditionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineConditionCategory;
import com.samsung.android.sdk.routines.v3.annotation.RoutineConditionMetadata;
import com.samsung.android.sdk.routines.v3.annotation.RoutineConditionTriggerType;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataConfiguration;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataPresentation;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineConditionMetadata(capability = @RoutineConditionCapability(inputParameters = {}, notFor = "Requests to take a screenshot, record the screen, or react to screen recording events.", selectionBoundary = "Choose this to react to a screenshot being taken, not to take a screenshot or record the screen.", whatItChecks = "Whether a screenshot has just been captured and saved.", whenToUse = "Use this when the user wants a routine to run whenever a screenshot is taken on the device."), category = RoutineConditionCategory.DEVICE_EVENT, configuration = @RoutineMetadataConfiguration(supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, version = 1), defaultLabel = "Screen captured", presentation = @RoutineMetadataPresentation(iconRef = "@drawable/ic_routines_ic_screen_captured", labelRef = "@string/routine_condition_screen_captured"), tag = CaptureRoutineContract.Condition.SCREENSHOT_TAKEN, triggerType = RoutineConditionTriggerType.EVENT)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/ScreenshotTakenConditionMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenshotTakenConditionMetadata {
    public static final int $stable = 0;
}
