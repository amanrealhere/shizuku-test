package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterSpec;
import com.samsung.android.sdk.routines.v3.annotation.RoutineParameterType;
import com.samsung.android.sdk.routines.v3.annotation.RoutineRangeDomain;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import com.samsung.android.sdk.routines.v3.annotation.RoutineToolActionMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineToolActionMetadata(capability = @RoutineActionCapability(inputParameters = {@RoutineParameterSpec(description = "Selfie (front camera) video overlay size, from 1 (smallest) to 5 (largest).", isRequired = true, key = CaptureRoutineContract.Tool.PARAM_SIZE, rangeDomain = @RoutineRangeDomain(max = 5, min = 1), type = RoutineParameterType.NUMBER)}, notFor = "Requests to start or stop screen recording, turn the selfie camera on or off, or change unrelated settings.", outputParameters = {}, selectionBoundary = "Choose this to set the selfie overlay size, not to enable the camera or start a recording.", whatItControls = "The 'Selfie video size' setting (1 = smallest, 5 = largest), which sets the size of the front-camera overlay during screen recording.", whenToUse = "Use this when the user wants to set the size of the selfie (front camera) video overlay shown during screen recording."), defaultLabel = "Selfie video size", supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, tag = CaptureRoutineContract.Tool.SELFIE_VIDEO_SIZE)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/SelfieVideoSizeToolMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelfieVideoSizeToolMetadata {
    public static final int $stable = 0;
}
