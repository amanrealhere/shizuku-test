package com.samsung.android.app.sdk.deepsky.objectcapture.base;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.LayerType;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarMenu;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DeviceType;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.MotionClipperData;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.MotionClipperListener;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import java.util.List;
import kotlin.Metadata;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002deJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&J\b\u0010\u001e\u001a\u00020\u000fH&J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&J\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&J(\u0010 \u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u000fH&J\b\u0010(\u001a\u00020\u000fH&J\u0018\u0010(\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J\u001a\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H&J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2\u0006\u0010.\u001a\u00020\u000fH'J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010$\u001a\u000200H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u000fH&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u000fH&J\b\u00105\u001a\u00020+H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\u0010\u00108\u001a\u00020\u00032\u0006\u0010$\u001a\u000200H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;H'J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020>H&J\b\u0010?\u001a\u00020\u0003H&J\b\u0010@\u001a\u00020%H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\u0010\u0010F\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u000fH&J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010=\u001a\u00020HH&J\b\u0010I\u001a\u00020JH&J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020MH&J\u0010\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020PH&J\u0010\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u000bH&J\b\u0010S\u001a\u00020\u000fH&J\u001a\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020V2\b\b\u0002\u0010W\u001a\u00020XH&J\u0010\u0010Y\u001a\u00020\u00032\u0006\u0010=\u001a\u00020ZH&J\b\u0010[\u001a\u00020\u0003H&J!\u0010\\\u001a\u00020\u00032\u0012\u0010]\u001a\n\u0012\u0006\b\u0001\u0012\u00020_0^\"\u00020_H&¢\u0006\u0002\u0010`J\b\u0010a\u001a\u00020\u000fH&J\u0010\u0010b\u001a\u00020\u00032\u0006\u0010=\u001a\u00020cH&¨\u0006fÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "", "init", "", "parentView", "Landroid/view/ViewGroup;", "setScaleFactor", WiggleAnimationConfig.KEY_SCALE, "", "setOnScaleState", "scaleState", "", "setOnTranslationState", "translationState", "handleTouchEvent", "", "event", "Landroid/view/MotionEvent;", "setObjectResult", "objectResult", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "getObjectResult", "maskedObjectResult", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "getMaskedObjectResult", "", "clearMaskedObjectResult", "startObjectCaptureByLongClick", "x", "y", "startObjectCaptureByButton", "startObjectCaptureByTap", "startObjectCaptureByResult", "index", "point", "Landroid/graphics/PointF;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "setShowToolbarImmediately", "immediately", "isObjectSelected", "setBitmap", "bitmap", "Landroid/graphics/Bitmap;", "sourceUriForC2pa", "Landroid/net/Uri;", "isScale", "setBitmapRect", "Landroid/graphics/RectF;", "setAnimatedBitmapInfo", "isAnimated", "setFlexMode", "isFlexMode", "getObjectCaptureBitmap", "clearObjectCapture", "clearDimView", "updateObjectRect", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "setOnStartDragListener", "listener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;", "showToolbar", "getObjectCaptureViewRect", "dismissToolbar", "hideToolbar", "addToolbarMenu", ExternalSettingsProvider.EXTRA_MENU, "Landroid/view/Menu;", "useDefaultMenu", "setToolbarOnMenuItemClickListener", "Landroid/view/MenuItem$OnMenuItemClickListener;", "createToolbarMenuBuilder", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu$Builder;", "setToolbarMenu", "toolbarMenu", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu;", "setDeviceType", EternalContract.EXTRA_DEVICE_TYPE, "Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DeviceType;", "setToolbarMaxWidth", IParameterKey.SRC_WIDTH, "isSelectAll", "generateGif", "data", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperData;", "stickerPath", "", "connectMotionClipperSession", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperListener;", "disconnectMotionClipperSession", "setLayerView", "type", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/LayerType;", "([Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/LayerType;)V", "isVideoClippingSupported", "setOnMoveClipListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;", "OnStartDragListener", "OnMoveClipListener", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ObjectCaptureDrawHelper {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;", "", "onMoveClip", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnMoveClipListener {
        void onMoveClip();
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0004À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;", "", "onStarDrag", "Landroid/content/ClipData;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnStartDragListener {
        ClipData onStarDrag();
    }

    static /* synthetic */ void generateGif$default(ObjectCaptureDrawHelper objectCaptureDrawHelper, MotionClipperData motionClipperData, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateGif");
        }
        if ((i11 & 2) != 0) {
            str = "";
        }
        objectCaptureDrawHelper.generateGif(motionClipperData, str);
    }

    void addToolbarMenu(Menu menu);

    void clearDimView();

    void clearMaskedObjectResult();

    void clearObjectCapture();

    void connectMotionClipperSession(MotionClipperListener listener);

    ToolbarMenu.Builder createToolbarMenuBuilder();

    void disconnectMotionClipperSession();

    void dismissToolbar();

    @InterfaceC6854c
    void dispatchDraw(Canvas canvas);

    void generateGif(MotionClipperData data, String stickerPath);

    List<MaskedObjectResult> getMaskedObjectResult();

    Bitmap getObjectCaptureBitmap();

    Rect getObjectCaptureViewRect();

    ObjectResult getObjectResult();

    boolean handleTouchEvent(MotionEvent event);

    void hideToolbar();

    void init(ViewGroup parentView);

    int isObjectSelected(float x2, float y6);

    boolean isObjectSelected();

    /* JADX INFO: renamed from: isSelectAll */
    boolean getIsSelectAll();

    boolean isVideoClippingSupported();

    void setAnimatedBitmapInfo(boolean isAnimated);

    void setBitmap(Bitmap bitmap);

    void setBitmap(Bitmap bitmap, Uri sourceUriForC2pa);

    @InterfaceC6854c
    void setBitmap(Bitmap bitmap, boolean isScale);

    void setBitmapRect(RectF rect);

    void setDeviceType(DeviceType deviceType);

    void setFlexMode(boolean isFlexMode);

    void setLayerView(LayerType... type);

    void setObjectResult(MaskedObjectResult maskedObjectResult);

    void setObjectResult(ObjectResult objectResult);

    void setOnMoveClipListener(OnMoveClipListener listener);

    void setOnScaleState(int scaleState);

    void setOnStartDragListener(OnStartDragListener listener);

    void setOnTranslationState(int translationState);

    void setScaleFactor(float scale);

    void setShowToolbarImmediately(boolean immediately);

    void setToolbarMaxWidth(int width);

    void setToolbarMenu(ToolbarMenu toolbarMenu);

    void setToolbarOnMenuItemClickListener(MenuItem.OnMenuItemClickListener listener);

    void showToolbar();

    boolean startObjectCaptureByButton();

    boolean startObjectCaptureByButton(float x2, float y6);

    boolean startObjectCaptureByLongClick(float x2, float y6);

    void startObjectCaptureByResult(ObjectResult objectResult, int index, PointF point, Rect rect);

    int startObjectCaptureByTap(float x2, float y6);

    void updateObjectRect(RectF rect);

    void useDefaultMenu(boolean useDefaultMenu);
}
