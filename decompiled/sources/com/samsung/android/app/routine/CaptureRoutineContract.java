package com.samsung.android.app.routine;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineContract;", "", "<init>", "()V", "Action", "Condition", "Tool", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureRoutineContract {
    public static final int $stable = 0;
    public static final CaptureRoutineContract INSTANCE = new CaptureRoutineContract();

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineContract$Action;", "", "<init>", "()V", "SCREENSHOT", "", "SCREEN_RECORDER", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Action {
        public static final int $stable = 0;
        public static final Action INSTANCE = new Action();
        public static final String SCREENSHOT = "action_screenshot";
        public static final String SCREEN_RECORDER = "action_screen_recorder";

        private Action() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineContract$Condition;", "", "<init>", "()V", "SCREENSHOT_TAKEN", "", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Condition {
        public static final int $stable = 0;
        public static final Condition INSTANCE = new Condition();
        public static final String SCREENSHOT_TAKEN = "smartCapture.trigger.screenshotTaken";

        private Condition() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/routine/CaptureRoutineContract$Tool;", "", "<init>", "()V", "PARAM_ENABLED", "", "PARAM_SIZE", "DELETE_SHARED_SCREENSHOTS", "SAVE_ORIGINAL_SCREENSHOTS", "SHOW_TAPS_AND_TOUCHES", "SHOW_TOOLBAR_AFTER_CAPTURING", "HIDE_STATUS_AND_NAVIGATION_BARS", "RECORD_TOP_SCREEN_IN_FLEX_MODE", "SELFIE_VIDEO_SIZE", "SELFIE_VIDEO_SIZE_MIN", "", "SELFIE_VIDEO_SIZE_MAX", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Tool {
        public static final int $stable = 0;
        public static final String DELETE_SHARED_SCREENSHOTS = "smartCapture.perform.deleteSharedScreenshots";
        public static final String HIDE_STATUS_AND_NAVIGATION_BARS = "smartCapture.perform.hideStatusAndNavigationBars";
        public static final Tool INSTANCE = new Tool();
        public static final String PARAM_ENABLED = "enabled";
        public static final String PARAM_SIZE = "size";
        public static final String RECORD_TOP_SCREEN_IN_FLEX_MODE = "smartCapture.perform.recordTopScreenInFlexMode";
        public static final String SAVE_ORIGINAL_SCREENSHOTS = "smartCapture.perform.saveOriginalScreenshots";
        public static final String SELFIE_VIDEO_SIZE = "smartCapture.perform.selfieVideoSize";
        public static final int SELFIE_VIDEO_SIZE_MAX = 5;
        public static final int SELFIE_VIDEO_SIZE_MIN = 1;
        public static final String SHOW_TAPS_AND_TOUCHES = "smartCapture.perform.showTapsAndTouches";
        public static final String SHOW_TOOLBAR_AFTER_CAPTURING = "smartCapture.perform.showToolbarAfterCapturing";

        private Tool() {
        }
    }

    private CaptureRoutineContract() {
    }
}
