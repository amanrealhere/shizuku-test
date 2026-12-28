package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterSpec;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterType;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import com.samsung.android.sdk.routines.v3.annotation.RoutineToolActionMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineToolActionMetadata(capability = @RoutineActionCapability(inputParameters = {@RoutineParameterSpec(description = "Target state: true shows tap/touch indicators while screen recording, false hides them.", isRequired = true, key = CaptureRoutineContract.Tool.PARAM_ENABLED, type = RoutineParameterType.BOOLEAN)}, notFor = "Requests to start or stop screen recording, take a screenshot, or change unrelated settings.", outputParameters = {}, selectionBoundary = "Choose this to toggle touch indicators for screen recording, not to start or stop a recording.", whatItControls = "The 'Show taps' setting, which draws indicators where the user touches the screen while recording.", whenToUse = "Use this when the user wants to turn 'Show taps' (touch indicators) during screen recording on or off."), defaultLabel = "Show taps during screen recording", supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, tag = CaptureRoutineContract.Tool.SHOW_TAPS_AND_TOUCHES)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/ShowTapsAndTouchesToolMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ShowTapsAndTouchesToolMetadata {
    public static final int $stable = 0;
}
