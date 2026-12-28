package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.C0332s;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11229oe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 z2\u00020\u0001:\u0001zB\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010B\u001a\u00020CH\u0002J\u000e\u0010D\u001a\u00020C2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010E\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010\u0011J\u0006\u0010I\u001a\u00020CJ\u0006\u0010J\u001a\u00020CJ\u0006\u0010K\u001a\u00020CJ\u0010\u0010L\u001a\u00020C2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010M\u001a\u00020C2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0018\u0010N\u001a\u00020C2\u0006\u0010O\u001a\u00020&2\u0006\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020CH\u0002J@\u0010S\u001a\u00020C2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010V\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u0010Z\u001a\u00020\n2\u0006\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010+H\u0002J\u0016\u0010^\u001a\u00020C2\u0006\u0010O\u001a\u00020&2\u0006\u0010_\u001a\u00020QJ \u0010`\u001a\u00020C2\b\u0010a\u001a\u0004\u0018\u00010Q2\u0006\u0010b\u001a\u00020&2\u0006\u0010c\u001a\u00020&J\u0010\u0010d\u001a\u00020C2\u0006\u0010e\u001a\u00020&H\u0002JE\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020\n2\u0006\u0010j\u001a\u00020\n2\b\u0010k\u001a\u0004\u0018\u0001072\u0006\u0010l\u001a\u0002072\u0006\u0010m\u001a\u0002072\u0006\u0010n\u001a\u000207¢\u0006\u0002\u0010oJ \u0010p\u001a\u00020C2\u0006\u0010g\u001a\u00020h2\u0006\u0010q\u001a\u00020h2\u0006\u0010n\u001a\u000207H\u0002J \u0010r\u001a\u00020C2\u0006\u0010g\u001a\u00020h2\u0006\u0010s\u001a\u00020h2\u0006\u0010q\u001a\u00020hH\u0002J(\u0010t\u001a\u00020h2\u0006\u0010u\u001a\u00020h2\u0006\u0010v\u001a\u00020\n2\u0006\u0010w\u001a\u00020\n2\u0006\u0010x\u001a\u000207H\u0002J\u0006\u0010y\u001a\u00020CR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R\u001a\u00103\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u001a\u0010?\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006{"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "maskedImageView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/MaskedImageView;", "dummyImageView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/DummyImageView;", "dimView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/DimView;", "frameLayout", "particleLayerView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ParticleLayerView;", "outGlowLayerView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/OutGlowLayerView;", "shadowSpace", "particleSpace", "extraSpace", "dragListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;", "moveClipListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;", "listener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureViewListener;", "zoomAnimatorSet", "Landroid/animation/AnimatorSet;", "lightAnimatorSet", "distanceOfTouchFromCenterX", "distanceOfTouchFromCenterY", "toGoFactorX", "", "toGoFactorY", "moveFromScaleAnimationX", "moveFromScaleAnimationY", "currentPoint", "Landroid/graphics/Point;", "getCurrentPoint", "()Landroid/graphics/Point;", "setCurrentPoint", "(Landroid/graphics/Point;)V", "lastTouchPoint", "getLastTouchPoint", "setLastTouchPoint", "lastTranslatePoint", "getLastTranslatePoint", "setLastTranslatePoint", "multiTapMode", "", "getMultiTapMode", "()Z", "setMultiTapMode", "(Z)V", "touchProcessing", "getTouchProcessing", "setTouchProcessing", "dragging", "getDragging", "setDragging", "init", "", "setViewListener", "setDimView", "view", "attachStateChangeListener", "Landroid/view/View$OnAttachStateChangeListener;", "startAnimation", "startTabAnimation", "fadeOutAnimation", "setOnStartDragListener", "setOnMoveClipListener", "startDragAndDrop", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "objectRectForDndInScreen", "Landroid/graphics/Rect;", "setDragListener", "startDragAndDropWithLocation", "data", "Landroid/content/ClipData;", "shadowBuilder", "Landroid/view/View$DragShadowBuilder;", "myLocalState", "", "flag", "selectedArea", "Landroid/graphics/RectF;", "location", "startScaleDownAnimation", "dndRect", "setDistanceOfTouchFromCenter", "scaledObjectRectInScreen", "translationX", "translationY", "scaleDownAndMove", WiggleAnimationConfig.KEY_SCALE, "setCapturedInfo", "bitmap", "Landroid/graphics/Bitmap;", "x", "y", "isSelectionMode", "useOutGlowLayer", "useParticleLayer", "isSelectAll", "(Landroid/graphics/Bitmap;IILjava/lang/Boolean;ZZZ)V", "useOutGlowLayerView", "outGlowBitmap", "useParticleLayerView", "particleBitmap", "getOutGlowBitmap", TextConst.KEY_PARAM_SOURCE, CaptureRoutineContract.Tool.PARAM_SIZE, "space", "shouldDrawOriginal", "recycleBitmap", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCaptureView extends FrameLayout {
    private static final String TAG = "ObjectCaptureView";
    private final View.OnAttachStateChangeListener attachStateChangeListener;
    private Point currentPoint;
    private DimView dimView;
    private int distanceOfTouchFromCenterX;
    private int distanceOfTouchFromCenterY;
    private ObjectCaptureDrawHelper.OnStartDragListener dragListener;
    private boolean dragging;
    private DummyImageView dummyImageView;
    private int extraSpace;
    private FrameLayout frameLayout;
    private Point lastTouchPoint;
    private Point lastTranslatePoint;
    private AnimatorSet lightAnimatorSet;
    private ObjectCaptureViewListener listener;
    private MaskedImageView maskedImageView;
    private ObjectCaptureDrawHelper.OnMoveClipListener moveClipListener;
    private float moveFromScaleAnimationX;
    private float moveFromScaleAnimationY;
    private boolean multiTapMode;
    private OutGlowLayerView outGlowLayerView;
    private ParticleLayerView particleLayerView;
    private int particleSpace;
    private int shadowSpace;
    private float toGoFactorX;
    private float toGoFactorY;
    private boolean touchProcessing;
    private AnimatorSet zoomAnimatorSet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureView(Context context) {
        super(context);
        AbstractC6405j.m14275c(context);
        this.currentPoint = new Point(0, 0);
        this.lastTouchPoint = new Point(0, 0);
        this.lastTranslatePoint = new Point(0, 0);
        this.touchProcessing = true;
        this.attachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureView$attachStateChangeListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                if (this.this$0.getMultiTapMode()) {
                    return;
                }
                this.this$0.startAnimation();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                v5.removeOnAttachStateChangeListener(this);
            }
        };
        init();
    }

    private final Bitmap getOutGlowBitmap(Bitmap source, int size, int space, boolean shouldDrawOriginal) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth() + size, source.getHeight() + size, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int color = getContext().getColor(C2139R.color.glow_color);
        canvas.drawColor(color, PorterDuff.Mode.CLEAR);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setMaskFilter(new BlurMaskFilter(4.0f, BlurMaskFilter.Blur.NORMAL));
        Bitmap bitmapExtractAlpha = source.extractAlpha();
        AbstractC6405j.m14277e(bitmapExtractAlpha, "extractAlpha(...)");
        paint.setColor(color);
        float f11 = space;
        float f12 = size / 2;
        float f13 = f12 - f11;
        canvas.drawBitmap(bitmapExtractAlpha, f13, f12, paint);
        canvas.drawBitmap(bitmapExtractAlpha, f12, f13, paint);
        float f14 = f11 + f12;
        canvas.drawBitmap(bitmapExtractAlpha, f14, f12, paint);
        canvas.drawBitmap(bitmapExtractAlpha, f12, f14, paint);
        if (shouldDrawOriginal) {
            canvas.drawBitmap(source, f12, f12, (Paint) null);
        }
        bitmapExtractAlpha.recycle();
        return bitmapCreateBitmap;
    }

    private final void init() {
        Object systemService = getContext().getSystemService("layout_inflater");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(C2139R.layout.objectcaptureview_layout, this);
        this.maskedImageView = (MaskedImageView) findViewById(C2139R.id.lighting_gradient);
        this.dummyImageView = (DummyImageView) findViewById(C2139R.id.dummy_layer);
        this.frameLayout = (FrameLayout) findViewById(C2139R.id.framelayout_for_capture_animation);
        this.particleLayerView = (ParticleLayerView) findViewById(C2139R.id.particle_layer);
        this.outGlowLayerView = (OutGlowLayerView) findViewById(C2139R.id.glow_layer);
        addOnAttachStateChangeListener(this.attachStateChangeListener);
    }

    private final void scaleDownAndMove(float scale) {
        Point point = this.lastTranslatePoint;
        int i11 = point.x;
        Point point2 = this.currentPoint;
        int i12 = i11 + point2.x;
        Point point3 = this.lastTouchPoint;
        point.set(i12 - point3.x, (point.y + point2.y) - point3.y);
        Point point4 = this.lastTouchPoint;
        Point point5 = this.currentPoint;
        point4.set(point5.x, point5.y);
        setScaleX(scale);
        setScaleY(scale);
        float f11 = 1 - scale;
        float f12 = this.toGoFactorX * f11;
        this.moveFromScaleAnimationX = f12;
        this.moveFromScaleAnimationY = f11 * this.toGoFactorY;
        setTranslationX(this.lastTranslatePoint.x + f12);
        setTranslationY(this.lastTranslatePoint.y + this.moveFromScaleAnimationY);
    }

    private final void setDragListener() {
        setOnDragListener(new ViewOnDragListenerC2158f(0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setDragListener$lambda$1(ObjectCaptureView objectCaptureView, View view, DragEvent dragEvent) {
        LibLogger.m5252i(TAG, "onDrag. dragEvent: " + dragEvent.getAction());
        int action = dragEvent.getAction();
        if (action == 1) {
            objectCaptureView.dragging = true;
        } else {
            if (action == 3) {
                LibLogger.m5252i(TAG, "ACTION_DROP in ObjectCaptureView");
                objectCaptureView.dragging = false;
                ObjectCaptureViewListener objectCaptureViewListener = objectCaptureView.listener;
                if (objectCaptureViewListener != null) {
                    objectCaptureViewListener.showObjectCaptureResult(false);
                }
                return false;
            }
            if (action == 4) {
                objectCaptureView.dragging = false;
                if (dragEvent.getResult()) {
                    LibLogger.m5252i(TAG, "ACTION_DRAG_ENDED : Drag item is consumed");
                    ObjectCaptureViewListener objectCaptureViewListener2 = objectCaptureView.listener;
                    if (objectCaptureViewListener2 != null) {
                        objectCaptureViewListener2.clearObjectCaptureView();
                    }
                } else {
                    LibLogger.m5252i(TAG, "ACTION_DRAG_ENDED : Nobody take care drag event.");
                    ObjectCaptureViewListener objectCaptureViewListener3 = objectCaptureView.listener;
                    if (objectCaptureViewListener3 != null) {
                        objectCaptureViewListener3.showObjectCaptureResult(false);
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startDragAndDrop(float scaleFactor, Rect objectRectForDndInScreen) {
        setDragListener();
        ObjectCaptureDrawHelper.OnStartDragListener onStartDragListener = this.dragListener;
        if (onStartDragListener != null) {
            LibLogger.m5252i(TAG, "startDragAndDrop: OnStartDragListener. onStarDrag()");
            startDragAndDropWithLocation(onStartDragListener.onStarDrag(), new ObjectCaptureDragShadowBuilder(this, scaleFactor), this, 4195075, new RectF(objectRectForDndInScreen.left, objectRectForDndInScreen.top, objectRectForDndInScreen.right, objectRectForDndInScreen.bottom), null);
            setAlpha(0.0f);
            ObjectCaptureDrawHelper.OnMoveClipListener onMoveClipListener = this.moveClipListener;
            if (onMoveClipListener != null) {
                onMoveClipListener.onMoveClip();
            }
        }
    }

    private final void startDragAndDropWithLocation(ClipData data, View.DragShadowBuilder shadowBuilder, Object myLocalState, int flag, RectF selectedArea, Point location) {
        try {
            LibLogger.m5252i(TAG, "startDragAndDropWithLocation: selectedArea = " + selectedArea);
            Method declaredMethod = View.class.getDeclaredMethod("hidden_startDragAndDrop", ClipData.class, View.DragShadowBuilder.class, Object.class, Integer.TYPE, RectF.class, Point.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, data, shadowBuilder, myLocalState, Integer.valueOf(flag), selectedArea, location);
        } catch (Exception e2) {
            LibLogger.m5250e(TAG, "failed to call hidden_startDragAndDrop: " + e2.getMessage());
            LibLogger.m5253w(TAG, AbstractC11229oe.m20519b(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScaleDownAnimation$lambda$3$lambda$2(ObjectCaptureView objectCaptureView, ValueAnimator valueAnimator) {
        AbstractC6405j.m14278f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue("scaleX");
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        objectCaptureView.scaleDownAndMove(((Float) animatedValue).floatValue());
    }

    private final void useOutGlowLayerView(Bitmap bitmap, Bitmap outGlowBitmap, boolean isSelectAll) {
        int i11 = this.shadowSpace / 2;
        OutGlowLayerView outGlowLayerView = this.outGlowLayerView;
        AbstractC6405j.m14275c(outGlowLayerView);
        outGlowLayerView.updateMask(outGlowBitmap, bitmap, this.extraSpace + this.shadowSpace + i11);
        OutGlowLayerView outGlowLayerView2 = this.outGlowLayerView;
        AbstractC6405j.m14275c(outGlowLayerView2);
        outGlowLayerView2.updateSelectAll(isSelectAll);
        OutGlowLayerView outGlowLayerView3 = this.outGlowLayerView;
        AbstractC6405j.m14275c(outGlowLayerView3);
        outGlowLayerView3.startAnimation();
    }

    private final void useParticleLayerView(Bitmap bitmap, Bitmap particleBitmap, Bitmap outGlowBitmap) {
        int i11 = this.shadowSpace;
        int i12 = this.particleSpace + i11 + this.extraSpace;
        ParticleLayerView particleLayerView = this.particleLayerView;
        AbstractC6405j.m14275c(particleLayerView);
        particleLayerView.updateMask(particleBitmap, outGlowBitmap, this.extraSpace + (i11 / 2));
        ParticleLayerView particleLayerView2 = this.particleLayerView;
        AbstractC6405j.m14275c(particleLayerView2);
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
        particleLayerView2.addShadow(bitmapCopy, i12);
        ParticleLayerView particleLayerView3 = this.particleLayerView;
        AbstractC6405j.m14275c(particleLayerView3);
        particleLayerView3.startAnimation();
    }

    public final void fadeOutAnimation() {
        FrameLayout frameLayout = this.frameLayout;
        if (AbstractC6405j.m14273a(frameLayout != null ? Float.valueOf(frameLayout.getAlpha()) : null, 1.0f)) {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), C2139R.animator.capture_bounce_out_animator);
            animatorLoadAnimator.setTarget(this.frameLayout);
            animatorLoadAnimator.start();
        }
    }

    public final Point getCurrentPoint() {
        return this.currentPoint;
    }

    public final boolean getDragging() {
        return this.dragging;
    }

    public final Point getLastTouchPoint() {
        return this.lastTouchPoint;
    }

    public final Point getLastTranslatePoint() {
        return this.lastTranslatePoint;
    }

    public final boolean getMultiTapMode() {
        return this.multiTapMode;
    }

    public final boolean getTouchProcessing() {
        return this.touchProcessing;
    }

    public final void recycleBitmap() {
        ParticleLayerView particleLayerView = this.particleLayerView;
        if (particleLayerView != null) {
            particleLayerView.recycle();
        }
        OutGlowLayerView outGlowLayerView = this.outGlowLayerView;
        if (outGlowLayerView != null) {
            outGlowLayerView.recycle();
        }
        MaskedImageView maskedImageView = this.maskedImageView;
        if (maskedImageView != null) {
            maskedImageView.recycleBitmap();
        }
        DummyImageView dummyImageView = this.dummyImageView;
        if (dummyImageView != null) {
            dummyImageView.recycleBitmap();
        }
    }

    public final void setCapturedInfo(Bitmap bitmap, int x2, int y6, Boolean isSelectionMode, boolean useOutGlowLayer, boolean useParticleLayer, boolean isSelectAll) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.shadowSpace = getResources().getDimensionPixelSize(C2139R.dimen.extra_space_for_shadow);
        this.particleSpace = getResources().getDimensionPixelSize(C2139R.dimen.particle_extra_space_for_shadow);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2139R.dimen.extra_space);
        this.extraSpace = dimensionPixelSize;
        int i11 = this.shadowSpace + dimensionPixelSize;
        if (useParticleLayer) {
            i11 += this.particleSpace;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bitmap.getWidth() + i11, bitmap.getHeight() + i11);
        int i12 = i11 / 2;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = x2 - i12;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = y6 - i12;
        setLayoutParams(layoutParams);
        if (useOutGlowLayer) {
            LibLogger.m5252i(TAG, "useOutGlow");
            Bitmap outGlowBitmap = getOutGlowBitmap(bitmap, i11, this.shadowSpace, true);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCopy = outGlowBitmap.copy(config, true);
            AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
            useOutGlowLayerView(bitmap, bitmapCopy, isSelectAll);
            if (useParticleLayer) {
                LibLogger.m5252i(TAG, "useParticle");
                Bitmap outGlowBitmap2 = getOutGlowBitmap(bitmap, i11, this.shadowSpace + this.particleSpace, false);
                Bitmap bitmapCopy2 = outGlowBitmap2.copy(config, true);
                AbstractC6405j.m14277e(bitmapCopy2, "copy(...)");
                Bitmap bitmapCopy3 = outGlowBitmap.copy(config, true);
                AbstractC6405j.m14277e(bitmapCopy3, "copy(...)");
                useParticleLayerView(bitmap, bitmapCopy2, bitmapCopy3);
                outGlowBitmap2.recycle();
            }
            outGlowBitmap.recycle();
        }
        AbstractC6405j.m14275c(isSelectionMode);
        if (isSelectionMode.booleanValue()) {
            return;
        }
        MaskedImageView maskedImageView = this.maskedImageView;
        AbstractC6405j.m14275c(maskedImageView);
        maskedImageView.setMask(bitmap, i11, this.shadowSpace);
        DummyImageView dummyImageView = this.dummyImageView;
        AbstractC6405j.m14275c(dummyImageView);
        dummyImageView.setMask(bitmap, i11);
        if (Rune.SUPPORT_AFTER_ONEUI_7_0 && !isSelectAll) {
            MaskedImageView maskedImageView2 = this.maskedImageView;
            AbstractC6405j.m14275c(maskedImageView2);
            maskedImageView2.startAnimation();
        }
        DimView dimView = this.dimView;
        if (dimView != null) {
            dimView.startLightDimAnimation();
        }
    }

    public final void setCurrentPoint(Point point) {
        AbstractC6405j.m14278f(point, "<set-?>");
        this.currentPoint = point;
    }

    public final void setDimView(DimView view) {
        this.dimView = view;
    }

    public final void setDistanceOfTouchFromCenter(Rect scaledObjectRectInScreen, float translationX, float translationY) {
        if (scaledObjectRectInScreen != null) {
            int i11 = scaledObjectRectInScreen.right;
            int i12 = scaledObjectRectInScreen.left;
            int iM19435a = AbstractC10177l0.m19435a(i11, i12, 2, i12);
            int i13 = scaledObjectRectInScreen.bottom;
            int i14 = scaledObjectRectInScreen.top;
            int iM19435a2 = AbstractC10177l0.m19435a(i13, i14, 2, i14);
            Point point = this.lastTouchPoint;
            int i15 = point.x;
            int i16 = (i15 - iM19435a) + ((int) translationX);
            this.distanceOfTouchFromCenterX = i16;
            int i17 = point.y;
            int i18 = (i17 - iM19435a2) + ((int) translationY);
            this.distanceOfTouchFromCenterY = i18;
            float f11 = i16;
            float f12 = 1;
            float f13 = ObjectCaptureDrawHelperImpl.captureImageScaleFactor;
            this.toGoFactorX = f11 / (f12 - f13);
            this.toGoFactorY = i18 / (f12 - f13);
            LibLogger.m5252i(TAG, "setDistanceOfTouchFromCenter lastTouchPoint: " + i15 + " lastTouchPoint: " + i17);
            int i19 = this.distanceOfTouchFromCenterX;
            StringBuilder sb2 = new StringBuilder("setDistanceOfTouchFromCenter distanceOfTouchFromCenterX: ");
            sb2.append(i19);
            LibLogger.m5252i(TAG, sb2.toString());
            MaskedImageView maskedImageView = this.maskedImageView;
            if (maskedImageView != null) {
                maskedImageView.setStartPoint(new PointF(this.distanceOfTouchFromCenterX, this.distanceOfTouchFromCenterY));
            }
        } else {
            LibLogger.m5250e(TAG, "can't setDistanceOfTouchFromCenter. objectInitRect is null");
        }
        this.moveFromScaleAnimationX = 0.0f;
        this.moveFromScaleAnimationY = 0.0f;
    }

    public final void setDragging(boolean z9) {
        this.dragging = z9;
    }

    public final void setLastTouchPoint(Point point) {
        AbstractC6405j.m14278f(point, "<set-?>");
        this.lastTouchPoint = point;
    }

    public final void setLastTranslatePoint(Point point) {
        AbstractC6405j.m14278f(point, "<set-?>");
        this.lastTranslatePoint = point;
    }

    public final void setMultiTapMode(boolean z9) {
        this.multiTapMode = z9;
    }

    public final void setOnMoveClipListener(ObjectCaptureDrawHelper.OnMoveClipListener listener) {
        this.moveClipListener = listener;
    }

    public final void setOnStartDragListener(ObjectCaptureDrawHelper.OnStartDragListener listener) {
        this.dragListener = listener;
    }

    public final void setTouchProcessing(boolean z9) {
        this.touchProcessing = z9;
    }

    public final void setViewListener(ObjectCaptureViewListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.listener = listener;
    }

    public final void startAnimation() {
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), C2139R.animator.capture_zoom_animator);
        AbstractC6405j.m14276d(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
        AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
        this.zoomAnimatorSet = animatorSet;
        animatorSet.setTarget(this.frameLayout);
        AnimatorSet animatorSet2 = this.zoomAnimatorSet;
        AbstractC6405j.m14275c(animatorSet2);
        animatorSet2.start();
        if (!Rune.SUPPORT_AFTER_ONEUI_7_0) {
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), C2139R.animator.capture_light_animator);
            AbstractC6405j.m14276d(animatorLoadAnimator2, "null cannot be cast to non-null type android.animation.AnimatorSet");
            AnimatorSet animatorSet3 = (AnimatorSet) animatorLoadAnimator2;
            this.lightAnimatorSet = animatorSet3;
            animatorSet3.setTarget(this.maskedImageView);
            AnimatorSet animatorSet4 = this.lightAnimatorSet;
            AbstractC6405j.m14275c(animatorSet4);
            animatorSet4.start();
        }
        DimView dimView = this.dimView;
        if (dimView != null) {
            dimView.startLightDimAnimation();
        }
    }

    public final void startScaleDownAnimation(final float scaleFactor, final Rect dndRect) {
        AbstractC6405j.m14278f(dndRect, "dndRect");
        LibLogger.m5249d(TAG, "start scale down animation!");
        AnimatorSet animatorSet = this.zoomAnimatorSet;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = this.lightAnimatorSet;
        if (animatorSet2 != null) {
            animatorSet2.end();
        }
        DimView dimView = this.dimView;
        if (dimView != null) {
            dimView.startRemoveDimAnimation();
        }
        OutGlowLayerView outGlowLayerView = this.outGlowLayerView;
        if (outGlowLayerView != null) {
            outGlowLayerView.endTimeAnimation();
        }
        MaskedImageView maskedImageView = this.maskedImageView;
        if (maskedImageView != null) {
            maskedImageView.setVisibility(8);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), C2139R.animator.capture_scale_down_animator);
        AbstractC6405j.m14276d(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.ObjectAnimator");
        ObjectAnimator objectAnimator = (ObjectAnimator) animatorLoadAnimator;
        objectAnimator.setFloatValues(1.0f, ObjectCaptureDrawHelperImpl.captureImageScaleFactor);
        objectAnimator.addUpdateListener(new C0332s(2, this));
        objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureView$startScaleDownAnimation$1$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
                LibLogger.m5249d("ObjectCaptureView", "scale down animation end ! : " + this.this$0.getTouchProcessing());
                if (this.this$0.getTouchProcessing()) {
                    this.this$0.startDragAndDrop(scaleFactor, dndRect);
                    return;
                }
                ObjectCaptureViewListener objectCaptureViewListener = this.this$0.listener;
                if (objectCaptureViewListener != null) {
                    objectCaptureViewListener.showObjectCaptureResult(false);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }
        });
        objectAnimator.start();
    }

    public final void startTabAnimation() {
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), C2139R.animator.capture_bounce_in_animator);
        AbstractC6405j.m14276d(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
        AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
        this.zoomAnimatorSet = animatorSet;
        animatorSet.setTarget(this.frameLayout);
        AnimatorSet animatorSet2 = this.zoomAnimatorSet;
        AbstractC6405j.m14275c(animatorSet2);
        animatorSet2.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14275c(context);
        this.currentPoint = new Point(0, 0);
        this.lastTouchPoint = new Point(0, 0);
        this.lastTranslatePoint = new Point(0, 0);
        this.touchProcessing = true;
        this.attachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureView$attachStateChangeListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                if (this.this$0.getMultiTapMode()) {
                    return;
                }
                this.this$0.startAnimation();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                v5.removeOnAttachStateChangeListener(this);
            }
        };
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14275c(context);
        this.currentPoint = new Point(0, 0);
        this.lastTouchPoint = new Point(0, 0);
        this.lastTranslatePoint = new Point(0, 0);
        this.touchProcessing = true;
        this.attachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureView$attachStateChangeListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                if (this.this$0.getMultiTapMode()) {
                    return;
                }
                this.this$0.startAnimation();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                v5.removeOnAttachStateChangeListener(this);
            }
        };
        init();
    }
}
