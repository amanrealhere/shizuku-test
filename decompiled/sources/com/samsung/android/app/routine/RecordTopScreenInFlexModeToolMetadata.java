package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterSpec;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterType;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import com.samsung.android.sdk.routines.v3.annotation.RoutineToolActionMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineToolActionMetadata(capability = @RoutineActionCapability(inputParameters = {@RoutineParameterSpec(description = "Target state: true records only the top half of the screen in Flex mode, false records the full screen.", isRequired = true, key = CaptureRoutineContract.Tool.PARAM_ENABLED, type = RoutineParameterType.BOOLEAN)}, notFor = "Requests to start or stop screen recording, take a screenshot, or change unrelated settings.", outputParameters = {}, selectionBoundary = "Choose this to toggle top-screen-only recording for Flex mode, not to start or stop a recording.", whatItControls = "The 'Record top screen in Flex mode' setting, which records only the upper half of a foldable screen while it is folded into Flex mode.", whenToUse = "Use this when the user wants to turn 'Record only the top screen in Flex mode' on or off."), defaultLabel = "Record top screen only in Flex mode", supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, tag = CaptureRoutineContract.Tool.RECORD_TOP_SCREEN_IN_FLEX_MODE)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/RecordTopScreenInFlexModeToolMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RecordTopScreenInFlexModeToolMetadata {
    public static final int $stable = 0;
}
