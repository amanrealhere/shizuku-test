package com.samsung.android.app.sdk.deepsky.objectcapture.controller;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DeviceType;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.PopOverUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\rJ0\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/StickerCenterServiceManager;", "", "context", "Landroid/content/Context;", "authForSticker", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getAuthForSticker", "()Ljava/lang/String;", "isStickerCenterEnabled", "", "isStickerCenterPopupSupported", "init", "", "isClippedStickerEnabled", "sendImageToStickerCenter", "filePath", EternalContract.EXTRA_DEVICE_TYPE, "Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DeviceType;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "stickerID", "isAnimatedImage", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class StickerCenterServiceManager {
    private static final int MINIMUM_API_VERSION_POP_OVER_SUPPORT = 15;
    private static final int STICKER_CENTER_VERSION_ENABLE_CLIP_STICKER = 13;
    private static final String TAG = "StickerCenterServiceManager";
    private final String authForSticker;
    private final Context context;
    private boolean isStickerCenterEnabled;
    private boolean isStickerCenterPopupSupported;

    public StickerCenterServiceManager(Context context, String authForSticker) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(authForSticker, "authForSticker");
        this.context = context;
        this.authForSticker = authForSticker;
    }

    public static /* synthetic */ void sendImageToStickerCenter$default(StickerCenterServiceManager stickerCenterServiceManager, String str, DeviceType deviceType, Rect rect, String str2, boolean z9, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z9 = false;
        }
        stickerCenterServiceManager.sendImageToStickerCenter(str, deviceType, rect, str2, z9);
    }

    public final String getAuthForSticker() {
        return this.authForSticker;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void init() {
        Bundle bundle;
        try {
            PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, 128);
            if (packageInfo == null) {
                LibLogger.m5250e(TAG, "Package is not found");
                this.isStickerCenterEnabled = false;
                return;
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            int i11 = (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? -1 : bundle.getInt("com.samsung.android.stickercenter.api.version");
            boolean z9 = true;
            this.isStickerCenterEnabled = i11 >= 13;
            if (i11 < 15) {
                z9 = false;
            }
            this.isStickerCenterPopupSupported = z9;
            if (this.authForSticker.length() == 0) {
                LibLogger.m5250e(TAG, "auth is empty.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
            LibLogger.m5250e(TAG, "sticker center is not installed.");
            this.isStickerCenterEnabled = false;
        }
    }

    public final boolean isClippedStickerEnabled() {
        return this.isStickerCenterEnabled && Rune.INSTANCE.getSUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER();
    }

    public final void sendImageToStickerCenter(String filePath, DeviceType deviceType, Rect rect, String stickerID, boolean isAnimatedImage) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(deviceType, "deviceType");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(stickerID, "stickerID");
        LibLogger.m5249d(TAG, "call sendImageToStickerCenter");
        Uri uriAndProvidePermissionStickerDB = ServiceManagerUtil.INSTANCE.getUriAndProvidePermissionStickerDB(this.context, new File(filePath), this.authForSticker);
        try {
            Intent intent = new Intent();
            intent.setAction(ServiceManagerUtil.STICKER_CENTER_SAVE_IMAGE_ACTION);
            intent.setPackage(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME);
            intent.putExtra(ServiceManagerUtil.STICKER_CENTER_IMAGE_PATH, uriAndProvidePermissionStickerDB);
            intent.putExtra(ServiceManagerUtil.STICKER_CENTER_GIF_ACCESS_TOKEN, stickerID);
            intent.putExtra(ServiceManagerUtil.STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_IMAGE_RECT, rect);
            intent.putExtra(ServiceManagerUtil.STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_USE_ANIMATED, isAnimatedImage);
            PopOverUtil popOverUtil = PopOverUtil.INSTANCE;
            if (!popOverUtil.isPickerPopOverEnabled(this.context, deviceType) || !this.isStickerCenterPopupSupported) {
                this.context.startActivity(intent);
            } else {
                Context context = this.context;
                context.startActivity(intent, popOverUtil.getPopOverDetails(context));
            }
        } catch (Exception e2) {
            LibLogger.m5250e(TAG, "sendImageToStickerCenter error : " + e2.getMessage());
        }
    }
}
