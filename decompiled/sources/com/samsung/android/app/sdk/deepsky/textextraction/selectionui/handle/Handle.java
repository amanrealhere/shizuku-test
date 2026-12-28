package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableOcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.Handle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.TaskBarUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p015ak.C0270e;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u0096\u00012\u00020\u0001:\u0006\u0097\u0001\u0098\u0001\u0096\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u000fJ\u0015\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020\u0010*\u00020,2\u0006\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b0\u0010\u001eJM\u00109\u001a\u00020\u00102\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001007H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0010H\u0002¢\u0006\u0004\b;\u0010\u0012J\u0013\u0010<\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b<\u0010=J%\u0010A\u001a\u00020\b2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020 0>2\u0006\u0010@\u001a\u00020(H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020(H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bE\u0010DJ\u001d\u0010G\u001a\u00020\b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020 0>H\u0002¢\u0006\u0004\bG\u0010HJ%\u0010K\u001a\b\u0012\u0004\u0012\u00020 0>2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020(H\u0002¢\u0006\u0004\bK\u0010LJ#\u0010M\u001a\b\u0012\u0004\u0012\u00020 0>2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020 0>H\u0002¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010QR\u0016\u0010R\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010@\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010TR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010V\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010SR\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010X\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010SR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010SR\u0016\u0010Z\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010SR\u0016\u0010[\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010SR\u0016\u0010\\\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010SR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010]R\u0016\u0010^\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0016\u0010a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010_R\"\u0010g\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010S\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010_\u001a\u0004\bl\u0010\u000f\"\u0004\bm\u0010nR\"\u0010o\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010_\u001a\u0004\bo\u0010\u000f\"\u0004\bp\u0010nR\"\u0010q\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010_\u001a\u0004\bq\u0010\u000f\"\u0004\br\u0010nR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010{\u001a\u0004\u0018\u00010z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u0082\u0001\u001a\u00020(2\u0007\u0010\u0081\u0001\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010T\u001a\u0005\b\u0083\u0001\u0010DR*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R,\u0010\u008c\u0001\u001a\u00030\u008b\u00012\b\u0010\u0081\u0001\u001a\u00030\u008b\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R1\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0099\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$HandleType;", "handleType", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$HandleType;)V", "", "x", "y", "", "contains", "(II)Z", "isNotEmpty", "()Z", "", "setEmpty", "()V", "Landroid/view/View;", "teView", "setTeView", "(Landroid/view/View;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$MovingState;", "newState", "updateMovingState", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$MovingState;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawInfo;", "handleDrawInfo", "updateHandle", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawInfo;)V", "isMoving", "Landroid/graphics/Point;", "touchPoint", "getEffectiveTouchPoint", "(Landroid/graphics/Point;)Landroid/graphics/Point;", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Rect;", "defaultRect", "createDefaultTouchableAreaRect", "(Landroid/graphics/Rect;)Landroid/graphics/Rect;", "Landroid/graphics/drawable/RotateDrawable;", "degree", "setDegree", "(Landroid/graphics/drawable/RotateDrawable;I)V", "updateRectAndDrawable", "Landroid/graphics/drawable/LayerDrawable;", "drawable", "startBounds", "endBounds", "startRotation", "endRotation", "Lkotlin/Function0;", "handleAnimationCallback", "showHandleAnimation", "(Landroid/graphics/drawable/LayerDrawable;Landroid/graphics/Rect;Landroid/graphics/Rect;IILandroid/view/View;Lkotlin/jvm/functions/Function0;)V", "setScaledParameters", "dimenToPixel", "(I)I", "", "targetPoly", "drawAreaRect", "findHandleVisibleRotationAngle", "([Landroid/graphics/Point;Landroid/graphics/Rect;)I", "getInteractableViewRect", "()Landroid/graphics/Rect;", "getCurrentWindowBoundsWithoutInsets", "poly", "computeAngleOfPoly", "([Landroid/graphics/Point;)I", "angle", ImageConst.KEY_RECT, "getRotatedRect", "(ILandroid/graphics/Rect;)[Landroid/graphics/Point;", "getGlobalVisiblePoly", "([Landroid/graphics/Point;)[Landroid/graphics/Point;", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$HandleType;", "Landroid/graphics/drawable/LayerDrawable;", "rotationAngle", "I", "Landroid/graphics/Rect;", "drawableWidth", "drawableHeight", "scaledDrawableWidth", "scaledDrawableHeight", "scaledTouchAreaMarginLeft", "scaledTouchAreaMarginTop", "scaledTouchAreaMarginRight", "scaledTouchAreaMarginBottom", "Landroid/view/View;", "isMagnifyHandle", "Z", "isLeftToRight", "movingState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$MovingState;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawStrategy;", "drawStrategy", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawStrategy;", "isAnimationActive", WiggleAnimationConfig.KEY_COLORINT, "getColor", "()I", "setColor", "(I)V", "isShadowEnabled", "setShadowEnabled", "(Z)V", "isMovingEnabled", "setMovingEnabled", "isGradientEnabled", "setGradientEnabled", "", "gradientColors", "[I", "getGradientColors", "()[I", "setGradientColors", "([I)V", "", "gradientPositions", "[F", "getGradientPositions", "()[F", "setGradientPositions", "([F)V", "value", "touchAreaRect", "getTouchAreaRect", "", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "F", "getScaleFactor", "()F", "setScaleFactor", "(F)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "selectedChar", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "getSelectedChar", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "onDrawInvalidated", "Lkotlin/jvm/functions/Function0;", "getOnDrawInvalidated", "()Lkotlin/jvm/functions/Function0;", "setOnDrawInvalidated", "(Lkotlin/jvm/functions/Function0;)V", "Companion", "HandleType", "MovingState", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Handle {
    private static final PathInterpolator HANDLE_ANIMATION_INTERPOLATOR = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    private int color;
    private final Context context;
    private Rect drawAreaRect;
    private HandleDrawStrategy drawStrategy;
    private LayerDrawable drawable;
    private int drawableHeight;
    private int drawableWidth;
    private int[] gradientColors;
    private float[] gradientPositions;
    private final HandleType handleType;
    private boolean isAnimationActive;
    private boolean isGradientEnabled;
    private boolean isLeftToRight;
    private boolean isMagnifyHandle;
    private boolean isMovingEnabled;
    private boolean isShadowEnabled;
    private MovingState movingState;
    private Function0 onDrawInvalidated;
    private int rotationAngle;
    private float scaleFactor;
    private int scaledDrawableHeight;
    private int scaledDrawableWidth;
    private int scaledTouchAreaMarginBottom;
    private int scaledTouchAreaMarginLeft;
    private int scaledTouchAreaMarginRight;
    private int scaledTouchAreaMarginTop;
    private SelectableCharacter selectedChar;
    private View teView;
    private Rect touchAreaRect;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$HandleType;", "", "<init>", "(Ljava/lang/String;I)V", "START", "END", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public enum HandleType {
        START,
        END;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle$MovingState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "MOVING", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public enum MovingState {
        IDLE,
        MOVING;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    }

    public Handle(Context context, HandleType handleType) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(handleType, "handleType");
        this.context = context;
        this.handleType = handleType;
        this.drawable = new LayerDrawable(new Drawable[0]);
        this.drawAreaRect = new Rect();
        this.isLeftToRight = true;
        MovingState movingState = MovingState.IDLE;
        this.movingState = movingState;
        this.drawStrategy = HandleDrawStrategyFactory.INSTANCE.createDrawStrategy(handleType, movingState, true, true);
        this.color = context.getColor(R$color.textextraction_handle_tint_color);
        this.isMovingEnabled = true;
        DrawUtil drawUtil = DrawUtil.INSTANCE;
        this.gradientColors = drawUtil.m5394xd9cc8c17();
        this.gradientPositions = drawUtil.m5395x7cdd289b();
        this.touchAreaRect = new Rect();
        this.scaleFactor = 1.0f;
        this.selectedChar = SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER();
        RotateDrawable rotateDrawable = this.drawStrategy.getRotateDrawable(context, this.color, this.isGradientEnabled, this.gradientColors, this.gradientPositions);
        this.drawableWidth = rotateDrawable.getIntrinsicWidth() / 3;
        this.drawableHeight = rotateDrawable.getIntrinsicHeight() / 3;
    }

    private final int computeAngleOfPoly(Point[] poly) {
        return (int) (this.isLeftToRight ? VectorUtil.INSTANCE.getRotationDegree(poly[3], poly[2]) : VectorUtil.INSTANCE.getRotationDegree(poly[2], poly[3]));
    }

    private final Rect createDefaultTouchableAreaRect(Rect defaultRect) {
        return new Rect(defaultRect.left - this.scaledTouchAreaMarginLeft, defaultRect.top - this.scaledTouchAreaMarginTop, defaultRect.right + this.scaledTouchAreaMarginRight, defaultRect.bottom + this.scaledTouchAreaMarginBottom);
    }

    private final int dimenToPixel(int i11) {
        return this.context.getResources().getDimensionPixelSize(i11);
    }

    private final int findHandleVisibleRotationAngle(Point[] targetPoly, Rect drawAreaRect) {
        Rect interactableViewRect = getInteractableViewRect();
        int iComputeAngleOfPoly = computeAngleOfPoly(targetPoly);
        int i11 = 180;
        Integer[] numArr = {0, 90, -90, 180};
        ArrayList arrayList = new ArrayList(4);
        for (int i12 = 0; i12 < 4; i12++) {
            arrayList.add(Integer.valueOf(numArr[i12].intValue() + iComputeAngleOfPoly));
        }
        Integer[] numArr2 = (Integer[]) arrayList.toArray(new Integer[0]);
        AbstractC6405j.m14278f(numArr2, "<this>");
        int length = numArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(numArr2, length + 4);
        System.arraycopy(new Integer[]{0, 90, -90, 180}, 0, objArrCopyOf, length, 4);
        AbstractC6405j.m14275c(objArrCopyOf);
        int i13 = 0;
        for (Integer num : (Integer[]) objArrCopyOf) {
            int iIntValue = num.intValue();
            Point[] globalVisiblePoly = getGlobalVisiblePoly(getRotatedRect(iIntValue, drawAreaRect));
            for (Point point : globalVisiblePoly) {
                if (!interactableViewRect.contains(point.x, point.y)) {
                    int i14 = 0;
                    for (Point point2 : globalVisiblePoly) {
                        if (interactableViewRect.contains(point2.x, point2.y)) {
                            i14++;
                        }
                    }
                    if (i14 > i13) {
                        i11 = iIntValue;
                        i13 = i14;
                    }
                }
            }
            return iIntValue;
        }
        return i11;
    }

    private final Rect getCurrentWindowBoundsWithoutInsets() {
        Object systemService = this.context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insets, "getInsets(...)");
        Rect rect = new Rect();
        rect.set(currentWindowMetrics.getBounds());
        TaskBarUtils taskBarUtils = TaskBarUtils.INSTANCE;
        if (taskBarUtils.isTaskBarAvailable(this.context) != TaskBarUtils.TaskBarMode.None) {
            int taskBarCurrentSize = taskBarUtils.getTaskBarCurrentSize(this.context);
            Insets insetsOf = Insets.of(insets.left, insets.top, insets.right, AbstractC11346v1.m20596c(currentWindowMetrics.getBounds().bottom - (windowManager.getMaximumWindowMetrics().getBounds().bottom - taskBarCurrentSize), 0, taskBarCurrentSize));
            AbstractC6405j.m14277e(insetsOf, "of(...)");
            rect.inset(insetsOf);
        } else {
            rect.inset(insets);
        }
        rect.offset(-currentWindowMetrics.getBounds().left, -currentWindowMetrics.getBounds().top);
        return rect;
    }

    private final Point[] getGlobalVisiblePoly(Point[] poly) {
        int[] iArr = new int[2];
        View view = this.teView;
        if (view != null) {
            view.getLocationInWindow(iArr);
        }
        ArrayList arrayList = new ArrayList(poly.length);
        for (Point point : poly) {
            arrayList.add(new Point(point.x + iArr[0], point.y + iArr[1]));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    private final Rect getInteractableViewRect() {
        Rect rect = new Rect();
        View view = this.teView;
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        Rect currentWindowBoundsWithoutInsets = getCurrentWindowBoundsWithoutInsets();
        return new Rect(Math.max(rect.left, currentWindowBoundsWithoutInsets.left), Math.max(rect.top, currentWindowBoundsWithoutInsets.top), Math.min(rect.right, currentWindowBoundsWithoutInsets.right), Math.min(rect.bottom, currentWindowBoundsWithoutInsets.bottom));
    }

    private final Point[] getRotatedRect(int angle, Rect rect) {
        Point[] rotatedDefaultRect = this.drawStrategy.getRotatedDefaultRect(angle, rect);
        ArrayList arrayList = new ArrayList(rotatedDefaultRect.length);
        for (Point point : rotatedDefaultRect) {
            float f11 = point.x;
            float f12 = this.scaleFactor;
            arrayList.add(new Point((int) (f11 / f12), (int) (point.y / f12)));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    private final void setDegree(RotateDrawable rotateDrawable, int i11) {
        rotateDrawable.setLevel((int) ((i11 / 360.0f) * 10000));
    }

    private final void setScaledParameters() {
        float f11 = this.isMagnifyHandle ? this.scaleFactor * 1.2f : this.scaleFactor;
        int iDimenToPixel = dimenToPixel(R$dimen.textextraction_handle_touch_margin_top);
        int iDimenToPixel2 = dimenToPixel(R$dimen.textextraction_handle_touch_margin_bottom);
        int iDimenToPixel3 = dimenToPixel(R$dimen.textextraction_handle_touch_margin_start);
        int iDimenToPixel4 = dimenToPixel(R$dimen.textextraction_handle_touch_margin_end);
        this.scaledDrawableWidth = (int) (this.drawableWidth * f11);
        this.scaledDrawableHeight = (int) (this.drawableHeight * f11);
        this.scaledTouchAreaMarginLeft = (int) (iDimenToPixel3 * f11);
        this.scaledTouchAreaMarginTop = (int) (iDimenToPixel * f11);
        this.scaledTouchAreaMarginRight = (int) (iDimenToPixel4 * f11);
        this.scaledTouchAreaMarginBottom = (int) (iDimenToPixel2 * f11);
    }

    private final void showHandleAnimation(LayerDrawable drawable, final Rect startBounds, final Rect endBounds, final int startRotation, final int endRotation, final View teView, final Function0 handleAnimationCallback) {
        Drawable drawable2 = drawable.getDrawable(0);
        AbstractC6405j.m14276d(drawable2, "null cannot be cast to non-null type android.graphics.drawable.RotateDrawable");
        final RotateDrawable rotateDrawable = (RotateDrawable) drawable2;
        final C6415t c6415t = new C6415t();
        if (this.isShadowEnabled) {
            Drawable drawable3 = drawable.getDrawable(1);
            AbstractC6405j.m14276d(drawable3, "null cannot be cast to non-null type android.graphics.drawable.RotateDrawable");
            c6415t.f28155a = (RotateDrawable) drawable3;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gg.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Handle.showHandleAnimation$lambda$6$lambda$5(startBounds, endBounds, startRotation, endRotation, rotateDrawable, c6415t, this, teView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.Handle$showHandleAnimation$1$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                if (this.this$0.isAnimationActive) {
                    handleAnimationCallback.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                if (this.this$0.isAnimationActive) {
                    handleAnimationCallback.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }
        });
        valueAnimatorOfFloat.setInterpolator(HANDLE_ANIMATION_INTERPOLATOR);
        valueAnimatorOfFloat.setDuration(400L);
        this.isAnimationActive = true;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHandleAnimation$lambda$6$lambda$5(Rect rect, Rect rect2, int i11, int i12, RotateDrawable rotateDrawable, C6415t c6415t, Handle handle, View view, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        DrawUtil drawUtil = DrawUtil.INSTANCE;
        Rect rectInterpolateRect = drawUtil.interpolateRect(rect, rect2, fFloatValue);
        int iInterpolateInt = drawUtil.interpolateInt(i11, i12, fFloatValue);
        rotateDrawable.setBounds(rectInterpolateRect);
        RotateDrawable rotateDrawable2 = (RotateDrawable) c6415t.f28155a;
        if (rotateDrawable2 != null) {
            rotateDrawable2.setBounds(rectInterpolateRect);
        }
        handle.setDegree(rotateDrawable, iInterpolateInt);
        RotateDrawable rotateDrawable3 = (RotateDrawable) c6415t.f28155a;
        if (rotateDrawable3 != null) {
            handle.setDegree(rotateDrawable3, iInterpolateInt);
        }
        view.invalidate();
        Function0 function0 = handle.onDrawInvalidated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateHandle$lambda$2$lambda$1(Handle handle, HandleDrawInfo handleDrawInfo) {
        handle.updateRectAndDrawable(handleDrawInfo);
        return Unit.f28134a;
    }

    private final void updateRectAndDrawable(HandleDrawInfo handleDrawInfo) {
        RotateDrawable shadowDrawable;
        this.drawAreaRect = this.drawStrategy.getDefaultRect(handleDrawInfo, this.scaledDrawableWidth, this.scaledDrawableHeight);
        this.rotationAngle = findHandleVisibleRotationAngle(handleDrawInfo.getSelectedChar().getPoly(), this.drawAreaRect);
        HandleDrawStrategy handleDrawStrategy = this.drawStrategy;
        Rect rect = this.drawAreaRect;
        this.touchAreaRect = handleDrawStrategy.getTouchableAreaRect(rect, createDefaultTouchableAreaRect(rect), this.rotationAngle);
        RotateDrawable rotateDrawable = this.drawStrategy.getRotateDrawable(this.context, this.color, this.isGradientEnabled, this.gradientColors, this.gradientPositions);
        setDegree(rotateDrawable, this.rotationAngle);
        rotateDrawable.setBounds(this.drawAreaRect);
        if (this.isShadowEnabled) {
            shadowDrawable = this.drawStrategy.getShadowDrawable(this.context);
            setDegree(shadowDrawable, this.rotationAngle);
            shadowDrawable.setBounds(this.drawAreaRect);
        } else {
            shadowDrawable = null;
        }
        this.drawable = new LayerDrawable(new RotateDrawable[]{rotateDrawable, shadowDrawable});
    }

    public final boolean contains(int x2, int y6) {
        return this.touchAreaRect.contains(x2, y6);
    }

    public final void draw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        this.drawable.draw(canvas);
    }

    public final Point getEffectiveTouchPoint(Point touchPoint) {
        AbstractC6405j.m14278f(touchPoint, "touchPoint");
        return this.drawStrategy.getEffectiveTouchPoint(touchPoint, this.drawableWidth, this.drawableHeight);
    }

    public final SelectableCharacter getSelectedChar() {
        return this.selectedChar;
    }

    public final Rect getTouchAreaRect() {
        return this.touchAreaRect;
    }

    public final boolean isMoving() {
        return this.movingState == MovingState.MOVING;
    }

    public final boolean isNotEmpty() {
        return !this.drawAreaRect.isEmpty();
    }

    public final void setEmpty() {
        this.drawAreaRect = new Rect();
        this.touchAreaRect = new Rect();
    }

    public final void setGradientColors(int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<set-?>");
        this.gradientColors = iArr;
    }

    public final void setGradientEnabled(boolean z9) {
        this.isGradientEnabled = z9;
    }

    public final void setGradientPositions(float[] fArr) {
        this.gradientPositions = fArr;
    }

    public final void setMovingEnabled(boolean z9) {
        this.isMovingEnabled = z9;
    }

    public final void setOnDrawInvalidated(Function0 function0) {
        this.onDrawInvalidated = function0;
    }

    public final void setScaleFactor(float f11) {
        this.scaleFactor = f11;
    }

    public final void setTeView(View teView) {
        this.teView = teView;
    }

    public final void updateHandle(HandleDrawInfo handleDrawInfo) {
        AbstractC6405j.m14278f(handleDrawInfo, "handleDrawInfo");
        this.isAnimationActive = false;
        this.selectedChar = handleDrawInfo.getSelectedChar();
        boolean isLeftToRight = handleDrawInfo.getIsLeftToRight();
        this.isLeftToRight = isLeftToRight;
        this.drawStrategy = HandleDrawStrategyFactory.INSTANCE.createDrawStrategy(this.handleType, this.movingState, this.isMovingEnabled, isLeftToRight);
        setScaledParameters();
        if (handleDrawInfo.getCharForAnimation() == null) {
            updateRectAndDrawable(handleDrawInfo);
            return;
        }
        Rect defaultRectForAnimation = this.drawStrategy.getDefaultRectForAnimation(handleDrawInfo, this.scaledDrawableWidth, this.scaledDrawableHeight);
        int iFindHandleVisibleRotationAngle = findHandleVisibleRotationAngle(handleDrawInfo.getCharForAnimation().getPoly(), defaultRectForAnimation);
        View view = this.teView;
        if (view != null) {
            showHandleAnimation(this.drawable, this.drawAreaRect, defaultRectForAnimation, this.rotationAngle, iFindHandleVisibleRotationAngle, view, new C0270e(10, this, handleDrawInfo));
        }
    }

    public final void updateMovingState(MovingState newState) {
        AbstractC6405j.m14278f(newState, "newState");
        MovingState movingState = this.movingState;
        if (movingState != newState) {
            LibLogger.m5344i("Handle", this.handleType + " movingState " + movingState + " -> " + newState);
        }
        this.movingState = newState;
        this.isMagnifyHandle = newState != MovingState.IDLE;
    }
}
