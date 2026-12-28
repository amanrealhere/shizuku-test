package com.samsung.android.app.sdk.deepsky.objectcapture.multi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.multi.MultiObjectViewManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureDrawHelperImpl;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureView;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.pen.ocr.C2885a;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 D2\u00020\u0001:\u0001DB{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0019H\u0002J\b\u0010/\u001a\u00020(H\u0002J\u000e\u00100\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u00101\u001a\u00020(J\u0010\u00102\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u00010\u0012J\u0010\u00104\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u00010\u0014J1\u00105\u001a\b\u0012\u0004\u0012\u00020\u0007062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0007082\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020>2\u0006\u00109\u001a\u00020\u0005H\u0002J\u0018\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0010\u0010B\u001a\u00020C2\u0006\u0010,\u001a\u00020-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/multi/MultiObjectViewManager;", "", "context", "Landroid/content/Context;", "imageRatio", "", "centerOffset", "Landroid/graphics/Point;", "parentView", "Landroid/view/ViewGroup;", "objectResult", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "isSelectionMode", "", "useOutGlowLayerView", "useParticleLayerView", "isMultiTapMode", "dragListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;", "moveClipListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;", "index", "", "point", "cropRect", "Landroid/graphics/Rect;", "<init>", "(Landroid/content/Context;FLandroid/graphics/Point;Landroid/view/ViewGroup;Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;ZZZZLcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;ILandroid/graphics/Point;Landroid/graphics/Rect;)V", "objectCaptureViewList", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureView;", "getObjectCaptureViewList", "()Ljava/util/List;", "scaledObjectRectInScreen", "getScaledObjectRectInScreen", "()Landroid/graphics/Rect;", "setScaledObjectRectInScreen", "(Landroid/graphics/Rect;)V", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "updateObjectView", "", "result", "idx", "updateScaledObjectRectInScreen", "bitmap", "Landroid/graphics/Bitmap;", ImageConst.KEY_RECT, "calcCaptureImageScaleFactor", "startAnimation", "clearViewList", "setOnStartDragListener", "listener", "setOnMoveClipListener", "fixDimensions", "", "points", "", "ratio", "offset", "([Landroid/graphics/Point;FLandroid/graphics/Point;)Ljava/util/List;", "getRect", "oi", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "resizeBitmapByScale", TextConst.KEY_PARAM_SOURCE, WiggleAnimationConfig.KEY_SCALE, "getConfig", "Landroid/graphics/Bitmap$Config;", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class MultiObjectViewManager {
    public static final int SELECT_ALL_INDEX = -1;
    public static final String TAG = "MultiObjectViewManager";
    private final Point centerOffset;
    private final Context context;
    private final Rect cropRect;
    private ObjectCaptureDrawHelper.OnStartDragListener dragListener;
    private final float imageRatio;
    private final int index;
    private final boolean isMultiTapMode;
    private final boolean isSelectionMode;
    private ObjectCaptureDrawHelper.OnMoveClipListener moveClipListener;
    private final List<ObjectCaptureView> objectCaptureViewList;
    private final ObjectResult objectResult;
    private final ViewGroup parentView;
    private final Point point;
    private float scaleFactor;
    private Rect scaledObjectRectInScreen;
    private final boolean useOutGlowLayerView;
    private final boolean useParticleLayerView;

    public MultiObjectViewManager(Context context, float f11, Point centerOffset, ViewGroup parentView, ObjectResult objectResult, boolean z9, boolean z11, boolean z12, boolean z13, ObjectCaptureDrawHelper.OnStartDragListener onStartDragListener, ObjectCaptureDrawHelper.OnMoveClipListener onMoveClipListener, int i11, Point point, Rect cropRect) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(centerOffset, "centerOffset");
        AbstractC6405j.m14278f(parentView, "parentView");
        AbstractC6405j.m14278f(objectResult, "objectResult");
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(cropRect, "cropRect");
        this.context = context;
        this.imageRatio = f11;
        this.centerOffset = centerOffset;
        this.parentView = parentView;
        this.objectResult = objectResult;
        this.isSelectionMode = z9;
        this.useOutGlowLayerView = z11;
        this.useParticleLayerView = z12;
        this.isMultiTapMode = z13;
        this.dragListener = onStartDragListener;
        this.moveClipListener = onMoveClipListener;
        this.index = i11;
        this.point = point;
        this.cropRect = cropRect;
        this.objectCaptureViewList = new ArrayList();
        this.scaleFactor = 1.0f;
        LibLogger.m5249d(TAG, "imageRatio : " + f11);
        updateObjectView(objectResult, i11, point, cropRect);
        LibLogger.m5249d(TAG, "MultiObjectViewManager : " + objectResult);
    }

    private final void calcCaptureImageScaleFactor() {
        int i11;
        int i12;
        float f11;
        float f12;
        Object systemService = this.parentView.getContext().getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getRealSize(point);
        defaultDisplay.getSize(point2);
        Rect rect = this.scaledObjectRectInScreen;
        AbstractC6405j.m14275c(rect);
        int iWidth = rect.width();
        Rect rect2 = this.scaledObjectRectInScreen;
        AbstractC6405j.m14275c(rect2);
        int iHeight = rect2.height();
        ObjectCaptureDrawHelperImpl.captureImageScaleFactor = 0.99f;
        if (defaultDisplay.getRotation() == 0 || defaultDisplay.getRotation() == 2) {
            i11 = point.x / 2;
            i12 = (int) (point2.y * 0.25f);
            f11 = point.y;
            f12 = 0.2f;
        } else {
            f12 = 0.4f;
            i11 = (int) (point.x * 0.4f);
            i12 = (int) (point2.y * 0.4f);
            f11 = point.y;
        }
        int i13 = (int) (f11 * f12);
        if (i13 > iHeight) {
            i13 = iHeight;
        }
        if (iHeight > i12) {
            float f13 = (i12 < i13 ? i13 : i12) / iHeight;
            int i14 = (int) (iWidth * f13);
            if (i14 > i11) {
                ObjectCaptureDrawHelperImpl.captureImageScaleFactor = (i11 / i14) * f13;
            } else {
                ObjectCaptureDrawHelperImpl.captureImageScaleFactor = f13;
            }
        } else if (iWidth > i11) {
            ObjectCaptureDrawHelperImpl.captureImageScaleFactor = i11 / iWidth;
        }
        if (ObjectCaptureDrawHelperImpl.captureImageScaleFactor == 1.0f) {
            ObjectCaptureDrawHelperImpl.captureImageScaleFactor = 0.99f;
        }
    }

    private final List<Point> fixDimensions(Point[] points, final float ratio, final Point offset) {
        Object objCollect = Stream.of(Arrays.copyOf(points, points.length)).map(new C2885a(8, new Function1() { // from class: sf.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MultiObjectViewManager.fixDimensions$lambda$5(ratio, offset, (Point) obj);
            }
        })).collect(Collectors.toList());
        AbstractC6405j.m14277e(objCollect, "collect(...)");
        return (List) objCollect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Point fixDimensions$lambda$5(float f11, Point point, Point point2) {
        AbstractC6405j.m14278f(point2, "point");
        return new Point((int) ((point2.x * f11) + point.x + 0.5f), (int) ((point2.y * f11) + point.y + 0.5f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Point fixDimensions$lambda$6(Function1 function1, Object obj) {
        return (Point) function1.invoke(obj);
    }

    private final Bitmap.Config getConfig(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        AbstractC6405j.m14275c(config);
        return config;
    }

    private final Rect getRect(ObjectInfo oi2, float ratio) {
        Rect boundRect = oi2.getBoundRect();
        Point point = new Point();
        point.x = boundRect.left;
        point.y = boundRect.top;
        Point point2 = new Point();
        point2.x = boundRect.right;
        point2.y = boundRect.bottom;
        Point[] pointArr = (Point[]) fixDimensions(new Point[]{point, point2}, ratio, this.centerOffset).toArray(new Point[0]);
        Point point3 = pointArr[0];
        int i11 = point3.x;
        int i12 = point3.y;
        Point point4 = pointArr[1];
        return new Rect(i11, i12, point4.x, point4.y);
    }

    private final Bitmap resizeBitmapByScale(Bitmap source, float scale) {
        int iM11465b = AbstractC4040a.m11465b(source.getWidth() * scale);
        int iM11465b2 = AbstractC4040a.m11465b(source.getHeight() * scale);
        if (iM11465b == source.getWidth() && iM11465b2 == source.getHeight()) {
            return source;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM11465b, iM11465b2, getConfig(source));
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(scale, scale);
        canvas.drawBitmap(source, 0.0f, 0.0f, new Paint(6));
        return bitmapCreateBitmap;
    }

    private final void updateScaledObjectRectInScreen(Bitmap bitmap, Rect rect) {
        float f11 = 1;
        float f12 = 2;
        float width = (int) (((this.scaleFactor - f11) * bitmap.getWidth()) / f12);
        float height = (int) (((this.scaleFactor - f11) * bitmap.getHeight()) / f12);
        this.scaledObjectRectInScreen = new Rect((int) (rect.left - width), (int) (rect.top - height), (int) (rect.right + width), (int) (rect.bottom + height));
    }

    public final void clearViewList() {
        LibLogger.m5249d(TAG, "clearViewList");
        Iterator<T> it = this.objectCaptureViewList.iterator();
        while (it.hasNext()) {
            this.parentView.removeView((ObjectCaptureView) it.next());
        }
        this.objectCaptureViewList.clear();
    }

    public final List<ObjectCaptureView> getObjectCaptureViewList() {
        return this.objectCaptureViewList;
    }

    public final Rect getScaledObjectRectInScreen() {
        return this.scaledObjectRectInScreen;
    }

    public final void setOnMoveClipListener(ObjectCaptureDrawHelper.OnMoveClipListener listener) {
        this.moveClipListener = listener;
        Iterator<T> it = this.objectCaptureViewList.iterator();
        while (it.hasNext()) {
            ((ObjectCaptureView) it.next()).setOnMoveClipListener(listener);
        }
    }

    public final void setOnStartDragListener(ObjectCaptureDrawHelper.OnStartDragListener listener) {
        this.dragListener = listener;
        Iterator<T> it = this.objectCaptureViewList.iterator();
        while (it.hasNext()) {
            ((ObjectCaptureView) it.next()).setOnStartDragListener(listener);
        }
    }

    public final void setScaledObjectRectInScreen(Rect rect) {
        this.scaledObjectRectInScreen = rect;
    }

    public final void startAnimation(int index) {
        LibLogger.m5249d(TAG, "startAnimation " + index);
        this.objectCaptureViewList.get(index).startTabAnimation();
        int i11 = 0;
        for (Object obj : this.objectCaptureViewList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            ObjectCaptureView objectCaptureView = (ObjectCaptureView) obj;
            if (index != i11) {
                objectCaptureView.fadeOutAnimation();
            }
            i11 = i12;
        }
    }

    public final void updateObjectView(ObjectResult result, int idx, Point point, Rect cropRect) {
        AbstractC6405j.m14278f(result, "result");
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(cropRect, "cropRect");
        if (idx != -1) {
            ObjectInfo objectInfo = result.getObjects().get(idx);
            ObjectInfo objectInfo2 = new ObjectInfo(objectInfo.getObjBitmap(), objectInfo.getBoundRect());
            ObjectCaptureView objectCaptureView = new ObjectCaptureView(this.context);
            Bitmap bitmapCopy = objectInfo2.getObjBitmap().copy(Bitmap.Config.ARGB_8888, true);
            AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
            Bitmap bitmapResizeBitmapByScale = resizeBitmapByScale(bitmapCopy, this.imageRatio);
            Rect rect = getRect(objectInfo2, this.imageRatio);
            int i11 = cropRect.left;
            int i12 = rect.left;
            updateScaledObjectRectInScreen(bitmapResizeBitmapByScale, new Rect(i11 + i12, cropRect.top + rect.top, rect.width() + i11 + i12, rect.height() + cropRect.top + rect.top));
            objectCaptureView.getLastTranslatePoint().x = (objectCaptureView.getLastTranslatePoint().x + point.x) - objectCaptureView.getLastTouchPoint().x;
            objectCaptureView.getLastTranslatePoint().y = (objectCaptureView.getLastTranslatePoint().y + point.y) - objectCaptureView.getLastTouchPoint().y;
            objectCaptureView.setCurrentPoint(point);
            objectCaptureView.setLastTouchPoint(point);
            objectCaptureView.setDistanceOfTouchFromCenter(this.scaledObjectRectInScreen, 0.0f, 0.0f);
            objectCaptureView.setCapturedInfo(bitmapResizeBitmapByScale, rect.left, rect.top, Boolean.valueOf(this.isSelectionMode), this.useOutGlowLayerView, this.useParticleLayerView, false);
            objectCaptureView.setMultiTapMode(this.isMultiTapMode);
            objectCaptureView.setOnStartDragListener(this.dragListener);
            objectCaptureView.setOnMoveClipListener(this.moveClipListener);
            this.parentView.addView(objectCaptureView);
            this.objectCaptureViewList.add(objectCaptureView);
            calcCaptureImageScaleFactor();
        } else {
            for (ObjectInfo objectInfo3 : result.getObjects()) {
                ObjectInfo objectInfo4 = new ObjectInfo(objectInfo3.getObjBitmap(), objectInfo3.getBoundRect());
                ObjectCaptureView objectCaptureView2 = new ObjectCaptureView(this.context);
                Bitmap bitmapCopy2 = objectInfo4.getObjBitmap().copy(Bitmap.Config.ARGB_8888, true);
                AbstractC6405j.m14277e(bitmapCopy2, "copy(...)");
                Bitmap bitmapResizeBitmapByScale2 = resizeBitmapByScale(bitmapCopy2, this.imageRatio);
                Rect rect2 = getRect(objectInfo4, this.imageRatio);
                objectCaptureView2.setCapturedInfo(bitmapResizeBitmapByScale2, rect2.left, rect2.top, Boolean.valueOf(this.isSelectionMode), this.useOutGlowLayerView, this.useParticleLayerView, true);
                objectCaptureView2.setMultiTapMode(this.isMultiTapMode);
                objectCaptureView2.setOnStartDragListener(this.dragListener);
                objectCaptureView2.setOnMoveClipListener(this.moveClipListener);
                this.parentView.addView(objectCaptureView2);
                this.objectCaptureViewList.add(objectCaptureView2);
            }
        }
        LibLogger.m5249d(TAG, "updateObjectView " + this.objectCaptureViewList.size());
    }
}
