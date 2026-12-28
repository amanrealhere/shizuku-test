package com.samsung.android.app.smartcapture.aiassist.sticker;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/StickerCenterManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StickerCenterManager {

    /* JADX INFO: renamed from: a */
    public final Context f12248a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12249b;

    /* JADX INFO: renamed from: c */
    public boolean f12250c;

    /* JADX INFO: renamed from: d */
    public boolean f12251d;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/sticker/StickerCenterManager$Companion;", "", "<init>", "()V", "TAG", "", "POSITION_LANDSCAPE", "", "POSITION_PORTRAIT", "MINIMUM_WIDTH", "STICKER_CENTER_VERSION_ENABLE_CLIP_STICKER", "MINIMUM_API_VERSION_POP_OVER_SUPPORT", "STICKER_CENTER_PACKAGE_NAME", "STICKER_CENTER_SAVE_IMAGE_ACTION", "STICKER_CENTER_IMAGE_PATH", "STICKER_CENTER_GIF_ACCESS_TOKEN", "STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_IMAGE_RECT", "STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_USE_ANIMATED", "TEMPORARY_FILE_TO_SEND", "TEMPORARY_DIR_PATH_TO_SEND", "OBJECT_CAPTURE_FILE_PROVIDER_AUTH", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public StickerCenterManager(Context context) {
        this.f12248a = context;
        Logger.f13199a.getClass();
        this.f12249b = Logger.Companion.m6513b("StickerCenterManager");
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m6048a(Context context) {
        int dimension = (int) (context.getResources().getDimension(C2139R.dimen.popover_default_width) / context.getResources().getDisplayMetrics().density);
        int dimension2 = (int) (context.getResources().getDimension(C2139R.dimen.popover_default_height) / context.getResources().getDisplayMetrics().density);
        int dimension3 = (int) (context.getResources().getDimension(C2139R.dimen.popover_start_end_margin) / context.getResources().getDisplayMetrics().density);
        int dimension4 = (int) (context.getResources().getDimension(C2139R.dimen.popover_start_end_margin) / context.getResources().getDisplayMetrics().density);
        Point[] pointArr = {new Point(dimension3, dimension4), new Point(dimension3, dimension4)};
        Log.i("PopOverUtil", "Target width : " + dimension + ", Target height : " + dimension2);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.semSetPopOverOptions(new int[]{dimension, dimension}, new int[]{dimension2, dimension2}, pointArr, new int[]{36, 36});
        return activityOptionsMakeBasic.toBundle();
    }
}
