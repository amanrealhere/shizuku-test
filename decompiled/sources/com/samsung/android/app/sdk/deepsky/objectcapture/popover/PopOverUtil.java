package com.samsung.android.app.sdk.deepsky.objectcapture.popover;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.lib.episode.EternalContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/PopOverUtil;", "", "<init>", "()V", "TAG", "", "POSITION_LANDSCAPE", "", "POSITION_PORTRAIT", "MINIMUM_WIDTH", "getPopOverDetails", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", "isPickerPopOverEnabled", "", EternalContract.EXTRA_DEVICE_TYPE, "Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DeviceType;", "getScreenSizeInDP", "pixelToDp", "px", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PopOverUtil {
    public static final PopOverUtil INSTANCE = new PopOverUtil();
    private static final int MINIMUM_WIDTH = 600;
    private static final int POSITION_LANDSCAPE = 0;
    private static final int POSITION_PORTRAIT = 1;
    private static final String TAG = "PopOverUtil";

    private PopOverUtil() {
    }

    private final int getScreenSizeInDP(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (displayMetrics.widthPixels / displayMetrics.density);
    }

    private final int pixelToDp(Context context, float px2) {
        return (int) (px2 / context.getResources().getDisplayMetrics().density);
    }

    public final Bundle getPopOverDetails(Context context) {
        AbstractC6405j.m14278f(context, "context");
        int iPixelToDp = pixelToDp(context, context.getResources().getDimension(C2139R.dimen.popover_default_width));
        int iPixelToDp2 = pixelToDp(context, context.getResources().getDimension(C2139R.dimen.popover_default_height));
        int iPixelToDp3 = pixelToDp(context, context.getResources().getDimension(C2139R.dimen.popover_start_end_margin));
        int iPixelToDp4 = pixelToDp(context, context.getResources().getDimension(C2139R.dimen.popover_start_end_margin));
        Point[] pointArr = {new Point(iPixelToDp3, iPixelToDp4), new Point(iPixelToDp3, iPixelToDp4)};
        Log.i(TAG, "Target width : " + iPixelToDp + ", Target height : " + iPixelToDp2);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.semSetPopOverOptions(new int[]{iPixelToDp, iPixelToDp}, new int[]{iPixelToDp2, iPixelToDp2}, pointArr, new int[]{36, 36});
        return activityOptionsMakeBasic.toBundle();
    }

    public final boolean isPickerPopOverEnabled(Context context, DeviceType deviceType) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(deviceType, "deviceType");
        return deviceType != DeviceType.NORMAL_TYPE && getScreenSizeInDP(context) >= 600;
    }
}
