package com.samsung.android.app.smartcapture.routines.generated;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.routines.p070v3.interfaces.RequiredPermissions;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutinePermissionRegistry;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class GeneratedRoutinePermissionRegistry implements RoutinePermissionRegistry {
    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutinePermissionRegistry
    public RequiredPermissions findRequiredPermissionsByActionTag(String tag) {
        if (CaptureRoutineContract.Action.SCREENSHOT.equals(tag)) {
            Set set = Collections.EMPTY_SET;
            return new RequiredPermissions(set, set);
        }
        if (CaptureRoutineContract.Action.SCREEN_RECORDER.equals(tag)) {
            Set set2 = Collections.EMPTY_SET;
            return new RequiredPermissions(set2, set2);
        }
        if (CaptureRoutineContract.Tool.SHOW_TOOLBAR_AFTER_CAPTURING.equals(tag)) {
            Set set3 = Collections.EMPTY_SET;
            return new RequiredPermissions(set3, set3);
        }
        if (CaptureRoutineContract.Tool.DELETE_SHARED_SCREENSHOTS.equals(tag)) {
            Set set4 = Collections.EMPTY_SET;
            return new RequiredPermissions(set4, set4);
        }
        if (CaptureRoutineContract.Tool.SAVE_ORIGINAL_SCREENSHOTS.equals(tag)) {
            Set set5 = Collections.EMPTY_SET;
            return new RequiredPermissions(set5, set5);
        }
        if (CaptureRoutineContract.Tool.HIDE_STATUS_AND_NAVIGATION_BARS.equals(tag)) {
            Set set6 = Collections.EMPTY_SET;
            return new RequiredPermissions(set6, set6);
        }
        if (CaptureRoutineContract.Tool.SHOW_TAPS_AND_TOUCHES.equals(tag)) {
            Set set7 = Collections.EMPTY_SET;
            return new RequiredPermissions(set7, set7);
        }
        if (CaptureRoutineContract.Tool.RECORD_TOP_SCREEN_IN_FLEX_MODE.equals(tag)) {
            Set set8 = Collections.EMPTY_SET;
            return new RequiredPermissions(set8, set8);
        }
        if (!CaptureRoutineContract.Tool.SELFIE_VIDEO_SIZE.equals(tag)) {
            return null;
        }
        Set set9 = Collections.EMPTY_SET;
        return new RequiredPermissions(set9, set9);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutinePermissionRegistry
    public RequiredPermissions findRequiredPermissionsByConditionTag(String tag) {
        if (!CaptureRoutineContract.Condition.SCREENSHOT_TAKEN.equals(tag)) {
            return null;
        }
        Set set = Collections.EMPTY_SET;
        return new RequiredPermissions(set, set);
    }
}
