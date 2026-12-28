package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterSpec;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterType;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import com.samsung.android.sdk.routines.v3.annotation.RoutineToolActionMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineToolActionMetadata(capability = @RoutineActionCapability(inputParameters = {@RoutineParameterSpec(description = "Target state: true keeps the original when a screenshot is edited, false does not.", isRequired = true, key = CaptureRoutineContract.Tool.PARAM_ENABLED, type = RoutineParameterType.BOOLEAN)}, notFor = "Requests to edit an image, save a specific file, or change unrelated settings.", outputParameters = {}, selectionBoundary = "Choose this to toggle keeping originals of edited screenshots, not to edit or save a specific image.", whatItControls = "The 'Save original screenshot' setting, which keeps the unedited copy when a screenshot is edited after capture.", whenToUse = "Use this when the user wants to turn 'Save the original of edited screenshots' on or off."), defaultLabel = "Save original of edited screenshots", supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, tag = CaptureRoutineContract.Tool.SAVE_ORIGINAL_SCREENSHOTS)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/SaveOriginalScreenshotsToolMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SaveOriginalScreenshotsToolMetadata {
    public static final int $stable = 0;
}
