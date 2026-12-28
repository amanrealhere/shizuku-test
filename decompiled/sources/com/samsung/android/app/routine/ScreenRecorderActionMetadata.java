package com.samsung.android.app.routine;

import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCapability;
import com.samsung.android.sdk.routines.v3.annotation.RoutineActionCategory;
import com.samsung.android.sdk.routines.v3.annotation.RoutineActionMetadata;
import com.samsung.android.sdk.routines.v3.annotation.RoutineActionReversible;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataConfiguration;
import com.samsung.android.sdk.routines.v3.annotation.RoutineMetadataPresentation;
import com.samsung.android.sdk.routines.v3.annotation.RoutineSupportStatusCheckPolicy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@RoutineActionMetadata(capability = @RoutineActionCapability(inputParameters = {}, notFor = "Requests to take a screenshot, stop an ongoing recording, or edit videos.", outputParameters = {}, selectionBoundary = "Choose this for starting a screen video recording, not for taking a still screenshot.", whatItControls = "Starting a screen recording session.", whenToUse = "Use this when the user wants a routine to start recording the screen as a video."), category = RoutineActionCategory.FUNCTIONS, configuration = @RoutineMetadataConfiguration(supportStatusCheckPolicy = RoutineSupportStatusCheckPolicy.CHECK_ONCE, version = 1), defaultLabel = "Record screen", presentation = @RoutineMetadataPresentation(iconRef = "@drawable/ic_routines_ic_screen_recorder", labelRef = "@string/record_screen"), reversible = RoutineActionReversible.FALSE, tag = CaptureRoutineContract.Action.SCREEN_RECORDER)
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/routine/ScreenRecorderActionMetadata;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenRecorderActionMetadata {
    public static final int $stable = 0;
}
