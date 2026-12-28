package com.samsung.android.sesl.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.widget.FrameLayout;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u00020\u0001:\u000e\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJD\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0002JL\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040,2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\rH\u0002J \u0010<\u001a\u0002042\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0002J\b\u0010=\u001a\u00020#H\u0002J \u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\rH\u0002J \u0010>\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u0019H\u0002J\u0010\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020CH\u0014J\u0010\u0010D\u001a\u00020\r2\u0006\u0010E\u001a\u00020\rH\u0002J\b\u0010F\u001a\u00020#H\u0014J(\u0010G\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0007H\u0014J\u0006\u0010L\u001a\u00020#J\u0006\u0010M\u001a\u00020#J\b\u0010N\u001a\u00020OH\u0002J\u0006\u0010P\u001a\u00020#J\u0006\u0010Q\u001a\u00020#J\b\u0010R\u001a\u00020#H\u0002J\u000e\u0010S\u001a\u00020#2\u0006\u0010T\u001a\u00020\rJ\u000e\u0010U\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u0019J \u0010V\u001a\u00020#2\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010X\u001a\u0004\u0018\u00010(J\u001a\u0010Y\u001a\u00020#2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020#0\"J\u0010\u0010[\u001a\u00020#2\u0006\u0010\\\u001a\u00020\u0014H\u0002J×\u0001\u0010]\u001a\u00020#2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010pJ\u000e\u0010q\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010r\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0019J\u000e\u0010s\u001a\u00020#2\u0006\u0010\f\u001a\u00020lJ\u000e\u0010t\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ&\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020\r2\u0006\u0010w\u001a\u00020\r2\u0006\u0010x\u001a\u00020\r2\u0006\u0010y\u001a\u00020\rJ\u000e\u0010z\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010{\u001a\u00020#2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\rJ\u000e\u0010|\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010}\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010~\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u007f\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0080\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0081\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0082\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0083\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0084\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u000f\u0010\u0085\u0001\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rJ\u0011\u0010\u0086\u0001\u001a\u00020#2\u0006\u0010T\u001a\u00020\rH\u0002J\u0011\u0010\u0087\u0001\u001a\u00020#2\u0006\u0010T\u001a\u00020\rH\u0002J\u0007\u0010\u0088\u0001\u001a\u00020#J\t\u0010\u0089\u0001\u001a\u00020#H\u0002J\t\u0010\u008a\u0001\u001a\u00020#H\u0002J-\u0010\u008b\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*2\u0007\u0010\u008d\u0001\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0003J6\u0010\u008e\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0007\u0010\u008f\u0001\u001a\u00020\r2\u0007\u0010\u0090\u0001\u001a\u00020\rH\u0003J$\u0010\u0091\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0003J\u0014\u0010\u0092\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*H\u0003J&\u0010\u0093\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*2\u0007\u0010\u0094\u0001\u001a\u00020\r2\u0007\u0010\u0095\u0001\u001a\u00020\rH\u0003J-\u0010\u0096\u0001\u001a\u00020#2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010*2\u0007\u0010\u008d\u0001\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020#\u0018\u00010\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009e\u0001"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "TAG", "", "value", "", "animProgress", "getAnimProgress", "()F", "setAnimProgress", "(F)V", "<set-?>", "Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationState;", "animState", "getAnimState", "()Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationState;", "frameRate", "", "handler", "Landroid/os/Handler;", "handlerRunnable", "Ljava/lang/Runnable;", "lastFrameTimeMs", "lights", "", "Lcom/samsung/android/sesl/widget/AIPresenceView$LightData;", "Lkotlin/Function1;", "", "onStateChanged", "getOnStateChanged", "()Lkotlin/jvm/functions/Function1;", "viewParams", "Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "viewshader", "Landroid/graphics/RuntimeShader;", "borderPosition", "Lkotlin/Pair;", "t", "cx", "cy", "halfW", "halfH", "r", "calculateBorderTravelControlPoints", "", "ts", "signAnimation", "cHW", "cHH", "offsetW", "offsetH", "corner", "calculateBorderTravelTimestamps", "cancelAnimator", "clamp", "min", "max", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "dp", "v", "onDetachedFromWindow", "onSizeChanged", "w", "h", "oldw", "oldh", "pause", "play", "prepareBrushUniforms", "Lcom/samsung/android/sesl/widget/AIPresenceView$BrushUniforms;", "printParamsForDebug", "reset", "resumeAnimator", "seekTo", "progress", "setFrameRate", "setLightsViewData", "lightdata", "viewdata", "setOnStateChangedListener", "listener", "setState", "s", "setViewData", "initialRatioX", "initialRatioY", "cornerRadius", "innerMargin", "centerMarginRatioX", "centerMarginRatioY", "centerMarginStrength", "centerMarginRange", "visTailLength", "visOuterBandWidth", "visInnerBandWidth", "visSoftMinCoef", "visRadius", "animationMode", "Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;", "animationDurationMs", "animationDirection", "animationOffset", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Float;)V", "setViewDataAnimationDirection", "setViewDataAnimationDurationMs", "setViewDataAnimationMode", "setViewDataAnimationOffset", "setViewDataCenterMargin", "ratioX", "ratioY", "strength", "range", "setViewDataCornerRadius", "setViewDataInitialRatio", "setViewDataInnerMargin", "setViewDataVisCircleDist", "setViewDataVisCircleNum", "setViewDataVisInnerBandWidth", "setViewDataVisMargin", "setViewDataVisOuterBandWidth", "setViewDataVisRadius", "setViewDataVisRadiusRatio", "setViewDataVisSoftMinCoef", "setViewDataVisTailLength", "startAnimatorFrom", "startHandlerLoop", "stop", "stopHandler", "update", "uploadAnimationUniforms", "sh", "density", "uploadBaseUniforms", "cW", "cH", "uploadBorderTravelUniforms", "uploadBrushUniforms", "uploadUniforms", "vw", "vh", "uploadVisibilitySweepUniforms", "AnimationMode", "AnimationState", "BrushUniforms", "LightData", "Preset", "ShaderSource", "ViewData", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class AIPresenceView extends FrameLayout {
    private final String TAG;
    private float animProgress;
    private AnimationState animState;
    private long frameRate;
    private Handler handler;
    private Runnable handlerRunnable;
    private long lastFrameTimeMs;
    private List<LightData> lights;
    private Function1 onStateChanged;
    private ViewData viewParams;
    private final RuntimeShader viewshader;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;", "", "(Ljava/lang/String;I)V", "NONE", "VISIBILITY_SWEEP", "BORDER_TRAVEL", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public enum AnimationMode {
        NONE,
        VISIBILITY_SWEEP,
        BORDER_TRAVEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationState;", "", "(Ljava/lang/String;I)V", "IDLE", "RUNNING", "PAUSED", "STOPPED", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public enum AnimationState {
        IDLE,
        RUNNING,
        PAUSED,
        STOPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$BrushUniforms;", "", "posRad", "", "colors", "softness", "angleCosSin", "([F[F[F[F)V", "getAngleCosSin", "()[F", "setAngleCosSin", "([F)V", "getColors", "setColors", "getPosRad", "setPosRad", "getSoftness", "setSoftness", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final /* data */ class BrushUniforms {
        private float[] angleCosSin;
        private float[] colors;
        private float[] posRad;
        private float[] softness;

        public BrushUniforms(float[] posRad, float[] colors, float[] softness, float[] angleCosSin) {
            AbstractC6405j.m14278f(posRad, "posRad");
            AbstractC6405j.m14278f(colors, "colors");
            AbstractC6405j.m14278f(softness, "softness");
            AbstractC6405j.m14278f(angleCosSin, "angleCosSin");
            this.posRad = posRad;
            this.colors = colors;
            this.softness = softness;
            this.angleCosSin = angleCosSin;
        }

        public static /* synthetic */ BrushUniforms copy$default(BrushUniforms brushUniforms, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                fArr = brushUniforms.posRad;
            }
            if ((i11 & 2) != 0) {
                fArr2 = brushUniforms.colors;
            }
            if ((i11 & 4) != 0) {
                fArr3 = brushUniforms.softness;
            }
            if ((i11 & 8) != 0) {
                fArr4 = brushUniforms.angleCosSin;
            }
            return brushUniforms.copy(fArr, fArr2, fArr3, fArr4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float[] getPosRad() {
            return this.posRad;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float[] getColors() {
            return this.colors;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float[] getSoftness() {
            return this.softness;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float[] getAngleCosSin() {
            return this.angleCosSin;
        }

        public final BrushUniforms copy(float[] posRad, float[] colors, float[] softness, float[] angleCosSin) {
            AbstractC6405j.m14278f(posRad, "posRad");
            AbstractC6405j.m14278f(colors, "colors");
            AbstractC6405j.m14278f(softness, "softness");
            AbstractC6405j.m14278f(angleCosSin, "angleCosSin");
            return new BrushUniforms(posRad, colors, softness, angleCosSin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!BrushUniforms.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.samsung.android.sesl.widget.AIPresenceView.BrushUniforms");
            BrushUniforms brushUniforms = (BrushUniforms) other;
            return Arrays.equals(this.posRad, brushUniforms.posRad) && Arrays.equals(this.colors, brushUniforms.colors) && Arrays.equals(this.softness, brushUniforms.softness) && Arrays.equals(this.angleCosSin, brushUniforms.angleCosSin);
        }

        public final float[] getAngleCosSin() {
            return this.angleCosSin;
        }

        public final float[] getColors() {
            return this.colors;
        }

        public final float[] getPosRad() {
            return this.posRad;
        }

        public final float[] getSoftness() {
            return this.softness;
        }

        public int hashCode() {
            return Arrays.hashCode(this.angleCosSin) + ((Arrays.hashCode(this.softness) + ((Arrays.hashCode(this.colors) + (Arrays.hashCode(this.posRad) * 31)) * 31)) * 31);
        }

        public final void setAngleCosSin(float[] fArr) {
            AbstractC6405j.m14278f(fArr, "<set-?>");
            this.angleCosSin = fArr;
        }

        public final void setColors(float[] fArr) {
            AbstractC6405j.m14278f(fArr, "<set-?>");
            this.colors = fArr;
        }

        public final void setPosRad(float[] fArr) {
            AbstractC6405j.m14278f(fArr, "<set-?>");
            this.posRad = fArr;
        }

        public final void setSoftness(float[] fArr) {
            AbstractC6405j.m14278f(fArr, "<set-?>");
            this.softness = fArr;
        }

        public String toString() {
            String string = Arrays.toString(this.posRad);
            String string2 = Arrays.toString(this.colors);
            return AbstractC0073a.m168t(AbstractC8471a.m17555p("BrushUniforms(posRad=", string, ", colors=", string2, ", softness="), Arrays.toString(this.softness), ", angleCosSin=", Arrays.toString(this.angleCosSin), ")");
        }
    }

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$Preset;", "", "lights", "", "Lcom/samsung/android/sesl/widget/AIPresenceView$LightData;", "viewData", "Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "(Ljava/util/List;Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;)V", "getLights", "()Ljava/util/List;", "getViewData", "()Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final /* data */ class Preset {
        private final List<LightData> lights;
        private final ViewData viewData;

        public Preset(List<LightData> lights, ViewData viewData) {
            AbstractC6405j.m14278f(lights, "lights");
            AbstractC6405j.m14278f(viewData, "viewData");
            this.lights = lights;
            this.viewData = viewData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Preset copy$default(Preset preset, List list, ViewData viewData, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = preset.lights;
            }
            if ((i11 & 2) != 0) {
                viewData = preset.viewData;
            }
            return preset.copy(list, viewData);
        }

        public final List<LightData> component1() {
            return this.lights;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ViewData getViewData() {
            return this.viewData;
        }

        public final Preset copy(List<LightData> lights, ViewData viewData) {
            AbstractC6405j.m14278f(lights, "lights");
            AbstractC6405j.m14278f(viewData, "viewData");
            return new Preset(lights, viewData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Preset)) {
                return false;
            }
            Preset preset = (Preset) other;
            return AbstractC6405j.m14274b(this.lights, preset.lights) && AbstractC6405j.m14274b(this.viewData, preset.viewData);
        }

        public final List<LightData> getLights() {
            return this.lights;
        }

        public final ViewData getViewData() {
            return this.viewData;
        }

        public int hashCode() {
            return this.viewData.hashCode() + (this.lights.hashCode() * 31);
        }

        public String toString() {
            return "Preset(lights=" + this.lights + ", viewData=" + this.viewData + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$ShaderSource;", "", "()V", "COMMON", "", "getCOMMON", "()Ljava/lang/String;", "MAX_BRUSHES", "", "VISIBILITY_SWEEP_SNAKE_MAX_NUM", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final class ShaderSource {
        public static final int MAX_BRUSHES = 20;
        public static final int VISIBILITY_SWEEP_SNAKE_MAX_NUM = 11;
        public static final ShaderSource INSTANCE = new ShaderSource();
        private static final String COMMON = "const int MAX_BRUSHES = 20;\n\nuniform float2  uResolution;\nuniform float2  uClipCenter;\nuniform float2  uClipHalfSize;\nuniform float   uCornerRadius;\nuniform float   uInnerMargin;\n\nuniform float2  uCenterMarginRatio;\nuniform float   uCenterMarginStrength;\nuniform float   uCenterMarginRange;\n\nuniform float2  uOriginalResolution;\n\nuniform int     uBrushCount;\nuniform float4  uBrushPosRad[20];\nuniform float4  uBrushColor[20];\nuniform float   uBrushSoftness[20];\nuniform float2  uBrushAngleCosSin[20];   \n\nuniform float2  uVisHeadPos;   \nuniform float2  uVisTailPos;   \nuniform float   uVisRadius;    \nuniform float   uVisSoftMinCoef; \nuniform float   uVisOuterBandWidth; \nuniform float   uVisInnerBandWidth; \nuniform float2  uVisSnakePos[11];\nuniform float   uVisSnakeRadiusRatio[11];\nuniform int     uVisSnakeNum;\n\nuniform float2  uMVCpts[9];\nuniform float2  uMVCpts_anim[9];\n\nuniform int  animMode;\n\nfloat smin(float a, float b, float k ) {\n    float h = clamp(0.5 + 0.5 * (b-a) / k, 0.0, 1.0);\n    return mix(b, a,h) - k*h*(1.0-h);\n}\n\nfloat roundedRectSDF(float2 pos, float2 center, float2 halfSize, float r) {\n    float2 q = abs(pos - center) - (halfSize - float2(r, r));\n    return length(max(q, float2(0.0, 0.0))) + min(max(q.x, q.y), 0.0) - r;\n}\n\nfloat ellipseWeight(float2 pos, float2 center, float2 radius, float softness, float2 angle) {\n    float2 d    = pos - center;\n    float2 rot  = float2(d.x * angle.x - d.y * angle.y, d.x * angle.y + d.y * angle.x);\n    float2 scaled = rot / max(radius, float2(0.001, 0.001));\n    float  dist = length(scaled);\n    return 1.0 - smoothstep(softness, 1.0, dist);\n}\n\nfloat sdEllipse(float2 p, float2 ab) {\n    return (length(p / ab) - 1.0) * min(ab.x, ab.y);\n}\n\nfloat clipAlpha(float2 actualPos, float2 designPos) {\n    float actualRatio = uOriginalResolution.x / max(uOriginalResolution.y, 0.001);\n    float2 outerPos = actualPos * actualRatio;\n    float2 outerCenter = uOriginalResolution / 2.0 * actualRatio;\n    float2 outerHalfSize = uOriginalResolution / 2.0 * actualRatio;\n\n    float maxR = min(outerHalfSize.x, outerHalfSize.y);\n    float cornerRadius = min(uCornerRadius * actualRatio, maxR);\n\n    float outline = roundedRectSDF(outerPos, outerCenter, outerHalfSize, 0.0);\n    float outerFade = smoothstep(0.0, uInnerMargin, -outline) * step(outline, 0.0);\n    if (uCenterMarginRatio.x <= 0.0 || uCenterMarginRatio.y <= 0.0) {\n        return outerFade;\n    }\n\n    float fade = 1.0;\n    float innerOutside = 0.0;\n\n    float2 centerMarginPos = designPos;\n    float2 centerMarginCenter = uClipCenter;\n    float2 centerMarginHalfSize = uClipHalfSize;\n\n    float diagonal = length(centerMarginHalfSize);\n    float range = diagonal * uCenterMarginRange;\n\n    float2 innerHalfSize = uCenterMarginRatio * centerMarginHalfSize;\n    float distanceFromBoundary = roundedRectSDF(\n            centerMarginPos,\n            centerMarginCenter,\n            innerHalfSize,\n            0.0);\n    float distFromInner = 1.0 - smoothstep(0.0, range, distanceFromBoundary);\n    innerOutside = distFromInner;\n\n    float outerInside = smoothstep(0.0, uInnerMargin, -outline);\n    fade = (1.0 - innerOutside * uCenterMarginStrength) * outerInside * outerFade;\n    return fade;\n}\n\nfloat4 blendBrushes(float2 coord) {\n    float3 accColor = float3(0.0);\n    float  accAlpha = 0.0;\n    for (int i = 0; i < MAX_BRUSHES; i++) {\n        if (i >= uBrushCount) break;\n        float2 bc  = uBrushPosRad[i].xy;\n        float2 br  = uBrushPosRad[i].zw;\n        float4 col = uBrushColor[i];\n        float  sft = uBrushSoftness[i];\n        float  w   = ellipseWeight(coord, bc, br, sft, uBrushAngleCosSin[i]);\n        float  ba  = col.a * w;\n        accColor  += col.rgb * ba * (1.0 - accAlpha);\n        accAlpha  += ba * (1.0 - accAlpha);\n    }\n    return float4(accColor, clamp( accAlpha,0.0, 1.0));\n}\n\nfloat linearstep(float edge0, float edge1, float x) {\n    return clamp((x - edge0) / (edge1 - edge0), 0.0, 1.0);\n}\n\nfloat smoothleanerstep(float edge0, float edge1 , float x, float blend) {\n    float t = clamp((x-edge0)/(edge1-edge0),0.0,1.0);\n    float s = t*t*(3.0-2.0*t);\n    return mix(t,s,blend);\n}\n\nhalf4 debugSnakePath(float2 fragCoord, float alpha){\n    float4 c = blendBrushes(fragCoord);\n    float R = 20.0;\n    float dist = length(fragCoord - uVisSnakePos[0]);\n    float sweep = step(dist, R);\n    return half4(half3(c.rgb * alpha) + half3(sweep, sweep, sweep), 1.0);\n}\n\nhalf4 debugControlPoints(float2 fragCoord) {       \n    float3 debugColor = float3(0.0);\n    for (int i = 0; i < 8; i++) {\n        float2 diff = fragCoord - uMVCpts[i];\n        float d = length(diff);\n        float dotSize = 1.0 - step(15.0, d);\n        debugColor += float3(0.0, 0.0, 1.0) * dotSize; // blue = original\n\n        float2 diffA = fragCoord - uMVCpts_anim[i];\n        float dA = length(diffA);\n        float dotASize = 1.0 - step(15.0, dA);\n        debugColor += float3(1.0, 0.0, 0.0) * dotASize; // red = animated\n    }\n    return half4(debugColor, 1.0);\n}\n\nhalf4 main(float2 originFragCoord) {\n    float2 fragCoord = originFragCoord * uResolution;\n    float ca = clipAlpha(originFragCoord, fragCoord);\n    //return half4(ca, ca, ca, 1.0);\n    //return debugSnakePath(fragCoord, ca);\n\n    if(animMode == 0 ) {\n        float4 c = blendBrushes(fragCoord);                \n        return half4(half3(c.rgb* ca), half(c.a * ca));\n    }\n    else if(animMode == 1) {\n        float4 c = blendBrushes(fragCoord);\n\n        float R         = max(uVisRadius, 0.001);\n        float sweep = 0.0;\n        float minDist = 1e9;\n        \n        for (int i = 0 ; i < 11; i++){\n            if (i >= uVisSnakeNum) break;\n            minDist = smin(minDist, length(fragCoord - uVisSnakePos[i]) - R*uVisSnakeRadiusRatio[i] , uVisSoftMinCoef);\n        }\n        //minDist = max(minDist, - R * 0.2);\n        //sweep= clamp(1.0 - smoothstep(-uVisInnerBandWidth, uVisOuterBandWidth ,minDist), 0.0, 1.0);\n        sweep = clamp(1.0 - smoothleanerstep(-uVisInnerBandWidth, uVisOuterBandWidth ,minDist, 0.5), 0.0, 1.0);\n        if (sweep <= 0.0) return half4(0.0);    \n\n        return half4(half3(c.rgb * sweep * ca), half(c.a * sweep * ca));\n    }\n    else {\n        float2 sumPos = float2(0.0, 0.0);\n        float  sumW   = 0.0;\n\n        float2 bPrev = uMVCpts[7];\n        float2 bCurr = uMVCpts[0];\n\n        for (int i = 0; i < 8; i++) {\n            float2 bNext = uMVCpts[i+1];\n\n            float2 rp = bPrev - fragCoord;\n            float2 rc = bCurr - fragCoord;\n            float2 rn = bNext - fragCoord;\n\n            float  lc = length(rc);\n            float2 dc = rc / max(lc, 0.0001);\n            float2 dp = rp / max(length(rp), 0.001);\n            float2 dn = rn / max(length(rn), 0.001);\n\n            //  b_prev, b_curr angle\n            float cosA = clamp(dot(dp, dc), -1.0, 1.0);\n            float sinA = dp.x * dc.y - dp.y * dc.x;\n            float tanA = sinA / max(1.0 + cosA, 0.001);\n\n            // b_curr, b_next angle\n            float cosB = clamp(dot(dc, dn), -1.0, 1.0);\n            float sinB = dc.x * dn.y - dc.y * dn.x;\n            float tanB = sinB / max(1.0 + cosB, 0.001);\n\n            float w = (tanA + tanB) / max(lc, 0.001);\n\n            float2 bAnim = uMVCpts_anim[i];\n\n            sumPos += w * bAnim;\n            sumW   += w;\n\n            bPrev = bCurr;\n            bCurr = bNext;\n        }                                \n        float2 sample = sumW > 0.001 ? sumPos / sumW : fragCoord;\n        float4 c = blendBrushes(sample);\n        half4 result = half4(half3(c.rgb * ca), half(c.a * ca));          \n\n        //result += debugControlPoints(fragCoord);\n        return result;\n    }\n}";

        private ShaderSource() {
        }

        public final String getCOMMON() {
            return COMMON;
        }
    }

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\bL\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 j2\u00020\u0001:\u0001jB×\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0012HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0016HÆ\u0003J\t\u0010X\u001a\u00020\u0018HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003JÛ\u0001\u0010c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u0003HÆ\u0001J\u0013\u0010d\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010g\u001a\u00020\u0012HÖ\u0001J\t\u0010h\u001a\u00020iHÖ\u0001R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010\u001fR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001d\"\u0004\bE\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010\u001fR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001f¨\u0006k"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "", "initialRatioX", "", "initialRatioY", "cornerRadius", "innerMargin", "centerMarginRatioX", "centerMarginRatioY", "centerMarginStrength", "centerMarginRange", "visTailLength", "visOuterBandWidth", "visInnerBandWidth", "visSoftMinCoef", "visRadius", "visRadiusRatio", "visCircleNum", "", "visCircleDist", "visRouteMargin", "animationMode", "Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;", "animationDurationMs", "", "animationDirection", "animationOffset", "(FFFFFFFFFFFFFFIFFLcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;JFF)V", "getAnimationDirection", "()F", "setAnimationDirection", "(F)V", "getAnimationDurationMs", "()J", "setAnimationDurationMs", "(J)V", "getAnimationMode", "()Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;", "setAnimationMode", "(Lcom/samsung/android/sesl/widget/AIPresenceView$AnimationMode;)V", "getAnimationOffset", "setAnimationOffset", "getCenterMarginRange", "setCenterMarginRange", "getCenterMarginRatioX", "setCenterMarginRatioX", "getCenterMarginRatioY", "setCenterMarginRatioY", "getCenterMarginStrength", "setCenterMarginStrength", "getCornerRadius", "setCornerRadius", "getInitialRatioX", "setInitialRatioX", "getInitialRatioY", "setInitialRatioY", "getInnerMargin", "setInnerMargin", "getVisCircleDist", "setVisCircleDist", "getVisCircleNum", "()I", "setVisCircleNum", "(I)V", "getVisInnerBandWidth", "setVisInnerBandWidth", "getVisOuterBandWidth", "setVisOuterBandWidth", "getVisRadius", "setVisRadius", "getVisRadiusRatio", "setVisRadiusRatio", "getVisRouteMargin", "setVisRouteMargin", "getVisSoftMinCoef", "setVisSoftMinCoef", "getVisTailLength", "setVisTailLength", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final /* data */ class ViewData {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final ViewData DEFAULT = new ViewData(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, null, 0, 0.0f, 0.0f, SpenSettingSelectionInfo.FIND_TYPE_ALL, null);
        private float animationDirection;
        private long animationDurationMs;
        private AnimationMode animationMode;
        private float animationOffset;
        private float centerMarginRange;
        private float centerMarginRatioX;
        private float centerMarginRatioY;
        private float centerMarginStrength;
        private float cornerRadius;
        private float initialRatioX;
        private float initialRatioY;
        private float innerMargin;
        private float visCircleDist;
        private int visCircleNum;
        private float visInnerBandWidth;
        private float visOuterBandWidth;
        private float visRadius;
        private float visRadiusRatio;
        private float visRouteMargin;
        private float visSoftMinCoef;
        private float visTailLength;

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData$Companion;", "", "()V", "DEFAULT", "Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "getDEFAULT", "()Lcom/samsung/android/sesl/widget/AIPresenceView$ViewData;", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ViewData getDEFAULT() {
                return ViewData.DEFAULT;
            }

            private Companion() {
            }
        }

        public ViewData() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, null, 0L, 0.0f, 0.0f, SpenSettingSelectionInfo.FIND_TYPE_ALL, null);
        }

        public static /* synthetic */ ViewData copy$default(ViewData viewData, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, int i11, float f26, float f27, AnimationMode animationMode, long j11, float f28, float f29, int i12, Object obj) {
            float f31 = (i12 & 1) != 0 ? viewData.initialRatioX : f11;
            return viewData.copy(f31, (i12 & 2) != 0 ? viewData.initialRatioY : f12, (i12 & 4) != 0 ? viewData.cornerRadius : f13, (i12 & 8) != 0 ? viewData.innerMargin : f14, (i12 & 16) != 0 ? viewData.centerMarginRatioX : f15, (i12 & 32) != 0 ? viewData.centerMarginRatioY : f16, (i12 & 64) != 0 ? viewData.centerMarginStrength : f17, (i12 & 128) != 0 ? viewData.centerMarginRange : f18, (i12 & 256) != 0 ? viewData.visTailLength : f19, (i12 & 512) != 0 ? viewData.visOuterBandWidth : f21, (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? viewData.visInnerBandWidth : f22, (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? viewData.visSoftMinCoef : f23, (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? viewData.visRadius : f24, (i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? viewData.visRadiusRatio : f25, (i12 & 16384) != 0 ? viewData.visCircleNum : i11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? viewData.visCircleDist : f26, (i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? viewData.visRouteMargin : f27, (i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? viewData.animationMode : animationMode, (i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 ? viewData.animationDurationMs : j11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? viewData.animationDirection : f28, (i12 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? viewData.animationOffset : f29);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getInitialRatioX() {
            return this.initialRatioX;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final float getVisOuterBandWidth() {
            return this.visOuterBandWidth;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final float getVisInnerBandWidth() {
            return this.visInnerBandWidth;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final float getVisSoftMinCoef() {
            return this.visSoftMinCoef;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final float getVisRadius() {
            return this.visRadius;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final float getVisRadiusRatio() {
            return this.visRadiusRatio;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getVisCircleNum() {
            return this.visCircleNum;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final float getVisCircleDist() {
            return this.visCircleDist;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final float getVisRouteMargin() {
            return this.visRouteMargin;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final AnimationMode getAnimationMode() {
            return this.animationMode;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final long getAnimationDurationMs() {
            return this.animationDurationMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getInitialRatioY() {
            return this.initialRatioY;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final float getAnimationDirection() {
            return this.animationDirection;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final float getAnimationOffset() {
            return this.animationOffset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getInnerMargin() {
            return this.innerMargin;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getCenterMarginRatioX() {
            return this.centerMarginRatioX;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getCenterMarginRatioY() {
            return this.centerMarginRatioY;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getCenterMarginStrength() {
            return this.centerMarginStrength;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final float getCenterMarginRange() {
            return this.centerMarginRange;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final float getVisTailLength() {
            return this.visTailLength;
        }

        public final ViewData copy(float initialRatioX, float initialRatioY, float cornerRadius, float innerMargin, float centerMarginRatioX, float centerMarginRatioY, float centerMarginStrength, float centerMarginRange, float visTailLength, float visOuterBandWidth, float visInnerBandWidth, float visSoftMinCoef, float visRadius, float visRadiusRatio, int visCircleNum, float visCircleDist, float visRouteMargin, AnimationMode animationMode, long animationDurationMs, float animationDirection, float animationOffset) {
            AbstractC6405j.m14278f(animationMode, "animationMode");
            return new ViewData(initialRatioX, initialRatioY, cornerRadius, innerMargin, centerMarginRatioX, centerMarginRatioY, centerMarginStrength, centerMarginRange, visTailLength, visOuterBandWidth, visInnerBandWidth, visSoftMinCoef, visRadius, visRadiusRatio, visCircleNum, visCircleDist, visRouteMargin, animationMode, animationDurationMs, animationDirection, animationOffset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewData)) {
                return false;
            }
            ViewData viewData = (ViewData) other;
            return Float.compare(this.initialRatioX, viewData.initialRatioX) == 0 && Float.compare(this.initialRatioY, viewData.initialRatioY) == 0 && Float.compare(this.cornerRadius, viewData.cornerRadius) == 0 && Float.compare(this.innerMargin, viewData.innerMargin) == 0 && Float.compare(this.centerMarginRatioX, viewData.centerMarginRatioX) == 0 && Float.compare(this.centerMarginRatioY, viewData.centerMarginRatioY) == 0 && Float.compare(this.centerMarginStrength, viewData.centerMarginStrength) == 0 && Float.compare(this.centerMarginRange, viewData.centerMarginRange) == 0 && Float.compare(this.visTailLength, viewData.visTailLength) == 0 && Float.compare(this.visOuterBandWidth, viewData.visOuterBandWidth) == 0 && Float.compare(this.visInnerBandWidth, viewData.visInnerBandWidth) == 0 && Float.compare(this.visSoftMinCoef, viewData.visSoftMinCoef) == 0 && Float.compare(this.visRadius, viewData.visRadius) == 0 && Float.compare(this.visRadiusRatio, viewData.visRadiusRatio) == 0 && this.visCircleNum == viewData.visCircleNum && Float.compare(this.visCircleDist, viewData.visCircleDist) == 0 && Float.compare(this.visRouteMargin, viewData.visRouteMargin) == 0 && this.animationMode == viewData.animationMode && this.animationDurationMs == viewData.animationDurationMs && Float.compare(this.animationDirection, viewData.animationDirection) == 0 && Float.compare(this.animationOffset, viewData.animationOffset) == 0;
        }

        public final float getAnimationDirection() {
            return this.animationDirection;
        }

        public final long getAnimationDurationMs() {
            return this.animationDurationMs;
        }

        public final AnimationMode getAnimationMode() {
            return this.animationMode;
        }

        public final float getAnimationOffset() {
            return this.animationOffset;
        }

        public final float getCenterMarginRange() {
            return this.centerMarginRange;
        }

        public final float getCenterMarginRatioX() {
            return this.centerMarginRatioX;
        }

        public final float getCenterMarginRatioY() {
            return this.centerMarginRatioY;
        }

        public final float getCenterMarginStrength() {
            return this.centerMarginStrength;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public final float getInitialRatioX() {
            return this.initialRatioX;
        }

        public final float getInitialRatioY() {
            return this.initialRatioY;
        }

        public final float getInnerMargin() {
            return this.innerMargin;
        }

        public final float getVisCircleDist() {
            return this.visCircleDist;
        }

        public final int getVisCircleNum() {
            return this.visCircleNum;
        }

        public final float getVisInnerBandWidth() {
            return this.visInnerBandWidth;
        }

        public final float getVisOuterBandWidth() {
            return this.visOuterBandWidth;
        }

        public final float getVisRadius() {
            return this.visRadius;
        }

        public final float getVisRadiusRatio() {
            return this.visRadiusRatio;
        }

        public final float getVisRouteMargin() {
            return this.visRouteMargin;
        }

        public final float getVisSoftMinCoef() {
            return this.visSoftMinCoef;
        }

        public final float getVisTailLength() {
            return this.visTailLength;
        }

        public int hashCode() {
            return Float.hashCode(this.animationOffset) + AbstractC0073a.m149a(this.animationDirection, AbstractC0073a.m153e((this.animationMode.hashCode() + AbstractC0073a.m149a(this.visRouteMargin, AbstractC0073a.m149a(this.visCircleDist, AbstractC2834b.m8485b(this.visCircleNum, AbstractC0073a.m149a(this.visRadiusRatio, AbstractC0073a.m149a(this.visRadius, AbstractC0073a.m149a(this.visSoftMinCoef, AbstractC0073a.m149a(this.visInnerBandWidth, AbstractC0073a.m149a(this.visOuterBandWidth, AbstractC0073a.m149a(this.visTailLength, AbstractC0073a.m149a(this.centerMarginRange, AbstractC0073a.m149a(this.centerMarginStrength, AbstractC0073a.m149a(this.centerMarginRatioY, AbstractC0073a.m149a(this.centerMarginRatioX, AbstractC0073a.m149a(this.innerMargin, AbstractC0073a.m149a(this.cornerRadius, AbstractC0073a.m149a(this.initialRatioY, Float.hashCode(this.initialRatioX) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, this.animationDurationMs, 31), 31);
        }

        public final void setAnimationDirection(float f11) {
            this.animationDirection = f11;
        }

        public final void setAnimationDurationMs(long j11) {
            this.animationDurationMs = j11;
        }

        public final void setAnimationMode(AnimationMode animationMode) {
            AbstractC6405j.m14278f(animationMode, "<set-?>");
            this.animationMode = animationMode;
        }

        public final void setAnimationOffset(float f11) {
            this.animationOffset = f11;
        }

        public final void setCenterMarginRange(float f11) {
            this.centerMarginRange = f11;
        }

        public final void setCenterMarginRatioX(float f11) {
            this.centerMarginRatioX = f11;
        }

        public final void setCenterMarginRatioY(float f11) {
            this.centerMarginRatioY = f11;
        }

        public final void setCenterMarginStrength(float f11) {
            this.centerMarginStrength = f11;
        }

        public final void setCornerRadius(float f11) {
            this.cornerRadius = f11;
        }

        public final void setInitialRatioX(float f11) {
            this.initialRatioX = f11;
        }

        public final void setInitialRatioY(float f11) {
            this.initialRatioY = f11;
        }

        public final void setInnerMargin(float f11) {
            this.innerMargin = f11;
        }

        public final void setVisCircleDist(float f11) {
            this.visCircleDist = f11;
        }

        public final void setVisCircleNum(int i11) {
            this.visCircleNum = i11;
        }

        public final void setVisInnerBandWidth(float f11) {
            this.visInnerBandWidth = f11;
        }

        public final void setVisOuterBandWidth(float f11) {
            this.visOuterBandWidth = f11;
        }

        public final void setVisRadius(float f11) {
            this.visRadius = f11;
        }

        public final void setVisRadiusRatio(float f11) {
            this.visRadiusRatio = f11;
        }

        public final void setVisRouteMargin(float f11) {
            this.visRouteMargin = f11;
        }

        public final void setVisSoftMinCoef(float f11) {
            this.visSoftMinCoef = f11;
        }

        public final void setVisTailLength(float f11) {
            this.visTailLength = f11;
        }

        public String toString() {
            float f11 = this.initialRatioX;
            float f12 = this.initialRatioY;
            float f13 = this.cornerRadius;
            float f14 = this.innerMargin;
            float f15 = this.centerMarginRatioX;
            float f16 = this.centerMarginRatioY;
            float f17 = this.centerMarginStrength;
            float f18 = this.centerMarginRange;
            float f19 = this.visTailLength;
            float f21 = this.visOuterBandWidth;
            float f22 = this.visInnerBandWidth;
            float f23 = this.visSoftMinCoef;
            float f24 = this.visRadius;
            float f25 = this.visRadiusRatio;
            int i11 = this.visCircleNum;
            float f26 = this.visCircleDist;
            float f27 = this.visRouteMargin;
            AnimationMode animationMode = this.animationMode;
            long j11 = this.animationDurationMs;
            float f28 = this.animationDirection;
            float f29 = this.animationOffset;
            StringBuilder sbM172x = AbstractC0073a.m172x("ViewData(initialRatioX=", ", initialRatioY=", ", cornerRadius=", f11, f12);
            AbstractC2834b.m8481B(sbM172x, f13, ", innerMargin=", f14, ", centerMarginRatioX=");
            AbstractC2834b.m8481B(sbM172x, f15, ", centerMarginRatioY=", f16, ", centerMarginStrength=");
            AbstractC2834b.m8481B(sbM172x, f17, ", centerMarginRange=", f18, ", visTailLength=");
            AbstractC2834b.m8481B(sbM172x, f19, ", visOuterBandWidth=", f21, ", visInnerBandWidth=");
            AbstractC2834b.m8481B(sbM172x, f22, ", visSoftMinCoef=", f23, ", visRadius=");
            AbstractC2834b.m8481B(sbM172x, f24, ", visRadiusRatio=", f25, ", visCircleNum=");
            sbM172x.append(i11);
            sbM172x.append(", visCircleDist=");
            sbM172x.append(f26);
            sbM172x.append(", visRouteMargin=");
            sbM172x.append(f27);
            sbM172x.append(", animationMode=");
            sbM172x.append(animationMode);
            sbM172x.append(", animationDurationMs=");
            sbM172x.append(j11);
            sbM172x.append(", animationDirection=");
            sbM172x.append(f28);
            sbM172x.append(", animationOffset=");
            sbM172x.append(f29);
            sbM172x.append(")");
            return sbM172x.toString();
        }

        public ViewData(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, int i11, float f26, float f27, AnimationMode animationMode, long j11, float f28, float f29) {
            AbstractC6405j.m14278f(animationMode, "animationMode");
            this.initialRatioX = f11;
            this.initialRatioY = f12;
            this.cornerRadius = f13;
            this.innerMargin = f14;
            this.centerMarginRatioX = f15;
            this.centerMarginRatioY = f16;
            this.centerMarginStrength = f17;
            this.centerMarginRange = f18;
            this.visTailLength = f19;
            this.visOuterBandWidth = f21;
            this.visInnerBandWidth = f22;
            this.visSoftMinCoef = f23;
            this.visRadius = f24;
            this.visRadiusRatio = f25;
            this.visCircleNum = i11;
            this.visCircleDist = f26;
            this.visRouteMargin = f27;
            this.animationMode = animationMode;
            this.animationDurationMs = j11;
            this.animationDirection = f28;
            this.animationOffset = f29;
        }

        public /* synthetic */ ViewData(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, int i11, float f26, float f27, AnimationMode animationMode, long j11, float f28, float f29, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0.0f : f11, (i12 & 2) != 0 ? 0.0f : f12, (i12 & 4) != 0 ? 60.0f : f13, (i12 & 8) != 0 ? 0.0f : f14, (i12 & 16) != 0 ? 0.0f : f15, (i12 & 32) != 0 ? 0.0f : f16, (i12 & 64) != 0 ? 1.0f : f17, (i12 & 128) != 0 ? 1.0f : f18, (i12 & 256) != 0 ? 0.05f : f19, (i12 & 512) != 0 ? 0.0f : f21, (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 0.0f : f22, (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 0.0f : f23, (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 200.0f : f24, (i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? 1.0f : f25, (i12 & 16384) != 0 ? 2 : i11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? 0.1f : f26, (i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? 0.0f : f27, (i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? AnimationMode.VISIBILITY_SWEEP : animationMode, (i12 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 ? 4000L : j11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? 1.0f : f28, (i12 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? 0.0f : f29);
        }
    }

    @Metadata(m14257k = 3, m14258mv = {1, 9, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AnimationState.values().length];
            try {
                iArr[AnimationState.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnimationMode.values().length];
            try {
                iArr2[AnimationMode.VISIBILITY_SWEEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AnimationMode.BORDER_TRAVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AnimationMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPresenceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.TAG = "AIPresenceView";
        this.lights = C7339v.f30921a;
        this.frameRate = 60L;
        try {
            this.viewshader = new RuntimeShader(ShaderSource.INSTANCE.getCOMMON());
            this.animState = AnimationState.IDLE;
            this.viewParams = ViewData.INSTANCE.getDEFAULT();
            this.viewParams = new ViewData(320.0f, 265.0f, 40.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.05f, 0.0f, 0.0f, 0.0f, 200.0f, 0.0f, 0, 0.0f, 0.0f, AnimationMode.VISIBILITY_SWEEP, 4000L, -1.0f, 0.0f, 1107968, null);
            this.lights = AbstractC7333p.m15782l(new LightData(-150.0f, -150.0f, 170.0f, 291.0f, -14782006, 1.0f, 1.0f, 45.0f), new LightData(0.0f, -200.0f, 600.0f, 200.0f, -14782006, 1.0f, 1.0f, 0.0f), new LightData(280.0f, -44.0f, 200.0f, 600.0f, -3491028, 1.0f, 1.0f, 0.0f), new LightData(350.0f, 231.0f, 580.0f, 350.0f, -2224369, 1.0f, 1.0f, -5.0f), new LightData(-174.0f, 213.0f, 180.0f, 180.0f, -13910224, 1.1f, 1.0f, 0.0f));
            setWillNotDraw(false);
        } catch (Exception e2) {
            Log.e(this.TAG, "Shader compilation failed: " + e2.getMessage());
            Log.e(this.TAG, "Shader source:\n" + ShaderSource.INSTANCE.getCOMMON());
            e2.printStackTrace();
            throw new RuntimeException(AbstractC2834b.m8492i("Shader compilation failed: ", e2.getMessage()), e2);
        }
    }

    private final Pair borderPosition(float t5, float cx2, float cy2, float halfW, float halfH, float r5) {
        float f11 = r5 * 2.0f;
        float f12 = (halfW * 2.0f) - f11;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        float f13 = (halfH * 2.0f) - f11;
        float f14 = f13 >= 0.0f ? f13 : 0.0f;
        float f15 = 1.5707964f * r5;
        float f16 = (4.0f * f15) + ((f12 + f14) * 2.0f);
        float f17 = f12 / f16;
        float f18 = f15 / f16;
        float f19 = f14 / f16;
        char c11 = 5;
        float[] fArr = {f17, f18, f19, f18, f17, f18, f19, f18};
        float f21 = 1.0f;
        float f22 = ((t5 % 1.0f) + 1.0f) % 1.0f;
        float[] fArr2 = new float[8];
        int i11 = 0;
        for (int i12 = 8; i11 < i12; i12 = 8) {
            Iterator it = new C5479h(0, i11, 1).iterator();
            float f23 = f21;
            float f24 = f12;
            double d11 = 0.0d;
            while (it.hasNext()) {
                d11 += (double) fArr[((C5478g) it).nextInt()];
                c11 = c11;
                fArr = fArr;
            }
            fArr2[i11] = (float) d11;
            i11++;
            f12 = f24;
            f21 = f23;
        }
        float f25 = f21;
        float f26 = f12;
        char c12 = c11;
        float[] fArr3 = fArr;
        float f27 = fArr2[0];
        if (f22 < f27) {
            return new Pair(Float.valueOf(((f22 / fArr3[0]) * f26) + (cx2 - halfW) + r5), Float.valueOf(cy2 - halfH));
        }
        float f28 = fArr2[1];
        if (f22 < f28) {
            double d12 = (float) (((((double) ((f22 - f27) / fArr3[1])) * 3.141592653589793d) / ((double) 2)) - 1.5707963267948966d);
            return new Pair(Float.valueOf((((float) Math.cos(d12)) * r5) + ((cx2 + halfW) - r5)), Float.valueOf((((float) Math.sin(d12)) * r5) + (cy2 - halfH) + r5));
        }
        float f29 = fArr2[2];
        if (f22 < f29) {
            return new Pair(Float.valueOf(cx2 + halfW), Float.valueOf((((f22 - f28) / fArr3[2]) * f14) + (cy2 - halfH) + r5));
        }
        float f31 = fArr2[3];
        if (f22 < f31) {
            double d13 = (float) ((((double) ((f22 - f29) / fArr3[3])) * 3.141592653589793d) / ((double) 2));
            return new Pair(Float.valueOf((((float) Math.cos(d13)) * r5) + ((cx2 + halfW) - r5)), Float.valueOf((((float) Math.sin(d13)) * r5) + ((cy2 + halfH) - r5)));
        }
        float f32 = fArr2[4];
        if (f22 < f32) {
            return new Pair(Float.valueOf(((cx2 + halfW) - r5) - (((f22 - f31) / fArr3[4]) * f26)), Float.valueOf(cy2 + halfH));
        }
        float f33 = fArr2[c12];
        if (f22 < f33) {
            double d14 = (float) (((((double) ((f22 - f32) / fArr3[c12])) * 3.141592653589793d) / ((double) 2)) + 1.5707963267948966d);
            return new Pair(Float.valueOf((((float) Math.cos(d14)) * r5) + (cx2 - halfW) + r5), Float.valueOf((((float) Math.sin(d14)) * r5) + ((cy2 + halfH) - r5)));
        }
        float f34 = fArr2[6];
        if (f22 < f34) {
            return new Pair(Float.valueOf(cx2 - halfW), Float.valueOf(((cy2 + halfH) - r5) - (((f22 - f33) / fArr3[6]) * f14)));
        }
        double d15 = (float) (((((double) ((f22 - f34) / (f25 - f34))) * 3.141592653589793d) / ((double) 2)) + 3.141592653589793d);
        return new Pair(Float.valueOf((((float) Math.cos(d15)) * r5) + (cx2 - halfW) + r5), Float.valueOf((((float) Math.sin(d15)) * r5) + (cy2 - halfH) + r5));
    }

    private final Pair calculateBorderTravelControlPoints(float[] ts, float signAnimation, float cHW, float cHH, float offsetW, float offsetH, float corner) {
        float[] fArr = new float[18];
        float[] fArr2 = new float[18];
        for (int i11 = 0; i11 < 8; i11++) {
            Pair pairBorderPosition = borderPosition(ts[i11], cHW, cHH, offsetW, offsetH, corner);
            float fFloatValue = ((Number) pairBorderPosition.f28131a).floatValue();
            float fFloatValue2 = ((Number) pairBorderPosition.f28132b).floatValue();
            Pair pairBorderPosition2 = borderPosition(ts[i11] - signAnimation, cHW, cHH, offsetW, offsetH, corner);
            float fFloatValue3 = ((Number) pairBorderPosition2.f28131a).floatValue();
            float fFloatValue4 = ((Number) pairBorderPosition2.f28132b).floatValue();
            int i12 = i11 * 2;
            fArr[i12] = fFloatValue;
            int i13 = i12 + 1;
            fArr[i13] = fFloatValue2;
            fArr2[i12] = fFloatValue3;
            fArr2[i13] = fFloatValue4;
        }
        fArr[16] = fArr[0];
        fArr[17] = fArr[1];
        fArr2[16] = fArr2[0];
        fArr2[17] = fArr2[1];
        return new Pair(fArr, fArr2);
    }

    private final float[] calculateBorderTravelTimestamps(float signAnimation, float cHW, float cHH) {
        float f11 = (cHW * 0.5f) / (cHW + cHH);
        float f12 = ((signAnimation % 1.0f) + 1.0f) % 1.0f;
        float f13 = f11 + 0.5f;
        return new float[]{0.0f, f11, 0.5f, f13, f12, (((f11 + f12) % 1.0f) + 1.0f) % 1.0f, (((f12 + 0.5f) % 1.0f) + 1.0f) % 1.0f, (((f13 + f12) % 1.0f) + 1.0f) % 1.0f};
    }

    private final void cancelAnimator() {
        stopHandler();
        this.handler = null;
    }

    private final float clamp(float value, float min, float max) {
        return Math.min(Math.max(value, min), max);
    }

    /* JADX INFO: renamed from: dp */
    private final float m9478dp(float v5) {
        return TypedValue.applyDimension(1, v5, getResources().getDisplayMetrics());
    }

    private final BrushUniforms prepareBrushUniforms() {
        int size = this.lights.size();
        if (size > 20) {
            size = 20;
        }
        float[] fArr = new float[80];
        float[] fArr2 = new float[80];
        float[] fArr3 = new float[20];
        float[] fArr4 = new float[40];
        for (int i11 = 0; i11 < size; i11++) {
            LightData lightData = this.lights.get(i11);
            float fM9478dp = m9478dp((this.viewParams.getInitialRatioX() * 0.5f) + lightData.getX());
            float fM9478dp2 = m9478dp((this.viewParams.getInitialRatioY() * 0.5f) + lightData.getY());
            int i12 = i11 * 4;
            fArr[i12] = fM9478dp;
            int i13 = i12 + 1;
            fArr[i13] = fM9478dp2;
            int i14 = i12 + 2;
            fArr[i14] = m9478dp(lightData.getRadiusX());
            int i15 = i12 + 3;
            fArr[i15] = m9478dp(lightData.getRadiusY());
            fArr2[i12] = Color.red(lightData.getColor()) / 255.0f;
            fArr2[i13] = Color.green(lightData.getColor()) / 255.0f;
            fArr2[i14] = Color.blue(lightData.getColor()) / 255.0f;
            fArr2[i15] = lightData.getOpacity() * (Color.alpha(lightData.getColor()) / 255.0f);
            fArr3[i11] = 1.0f - lightData.getSoftness();
            int i16 = i11 * 2;
            double d11 = -Math.toRadians(lightData.getAngleDegrees());
            fArr4[i16] = (float) Math.cos(d11);
            fArr4[i16 + 1] = (float) Math.sin(d11);
        }
        return new BrushUniforms(fArr, fArr2, fArr3, fArr4);
    }

    private final void resumeAnimator() {
        startHandlerLoop(getAnimProgress());
        setState(AnimationState.RUNNING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnimProgress(float f11) {
        this.animProgress = f11;
        invalidate();
    }

    private final void setState(AnimationState s5) {
        if (this.animState == s5) {
            return;
        }
        this.animState = s5;
        Function1 function1 = this.onStateChanged;
        if (function1 != null) {
            function1.invoke(s5);
        }
    }

    private final void startAnimatorFrom(float progress) {
        cancelAnimator();
        startHandlerLoop(progress);
        setState(AnimationState.RUNNING);
    }

    private final void startHandlerLoop(float progress) {
        final long j11 = (long) (1000.0d / this.frameRate);
        if (j11 < 1) {
            j11 = 1;
        }
        this.handler = new Handler(Looper.getMainLooper());
        this.lastFrameTimeMs = System.currentTimeMillis() - ((long) (progress * this.viewParams.getAnimationDurationMs()));
        Runnable runnable = new Runnable() { // from class: com.samsung.android.sesl.widget.AIPresenceView.startHandlerLoop.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis() - AIPresenceView.this.lastFrameTimeMs;
                AIPresenceView aIPresenceView = AIPresenceView.this;
                aIPresenceView.setAnimProgress(AbstractC11346v1.m20595b((jCurrentTimeMillis % aIPresenceView.viewParams.getAnimationDurationMs()) / AIPresenceView.this.viewParams.getAnimationDurationMs(), 0.0f, 1.0f));
                Handler handler = AIPresenceView.this.handler;
                if (handler != null) {
                    handler.postDelayed(this, j11);
                }
            }
        };
        this.handlerRunnable = runnable;
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    private final void stopHandler() {
        Handler handler;
        Runnable runnable = this.handlerRunnable;
        if (runnable != null && (handler = this.handler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.handlerRunnable = null;
    }

    private final void update() {
        invalidate();
    }

    private final void uploadAnimationUniforms(RuntimeShader sh, float density, float cHW, float cHH) {
        int i11 = WhenMappings.$EnumSwitchMapping$1[this.viewParams.getAnimationMode().ordinal()];
        if (i11 == 1) {
            uploadVisibilitySweepUniforms(sh, density, cHW, cHH);
        } else {
            if (i11 != 2) {
                return;
            }
            uploadBorderTravelUniforms(sh, cHW, cHH);
        }
    }

    private final void uploadBaseUniforms(RuntimeShader sh, float cHW, float cHH, float cW, float cH) {
        if (sh != null) {
            sh.setFloatUniform("uClipCenter", cHW, cHH);
            sh.setFloatUniform("uClipHalfSize", cHW, cHH);
            sh.setFloatUniform("uCornerRadius", m9478dp(this.viewParams.getCornerRadius()));
            sh.setFloatUniform("uInnerMargin", m9478dp(this.viewParams.getInnerMargin()));
            sh.setFloatUniform("uResolution", cW / getWidth(), cH / getHeight());
            sh.setIntUniform("animMode", this.viewParams.getAnimationMode().ordinal());
            sh.setFloatUniform("uCenterMarginRatio", this.viewParams.getCenterMarginRatioX(), this.viewParams.getCenterMarginRatioY());
            sh.setFloatUniform("uCenterMarginRange", this.viewParams.getCenterMarginRange());
            sh.setFloatUniform("uCenterMarginStrength", this.viewParams.getCenterMarginStrength());
            sh.setFloatUniform("uOriginalResolution", getWidth(), getHeight());
        }
    }

    private final void uploadBorderTravelUniforms(RuntimeShader sh, float cHW, float cHH) {
        float f11 = cHW + 10.0f;
        float f12 = cHH + 10.0f;
        float animationDirection = this.viewParams.getAnimationDirection() * (this.viewParams.getAnimationOffset() + getAnimProgress());
        float[] fArrCalculateBorderTravelTimestamps = calculateBorderTravelTimestamps(animationDirection, f11, f12);
        AbstractC6405j.m14278f(fArrCalculateBorderTravelTimestamps, "<this>");
        if (fArrCalculateBorderTravelTimestamps.length > 1) {
            Arrays.sort(fArrCalculateBorderTravelTimestamps);
        }
        Pair pairCalculateBorderTravelControlPoints = calculateBorderTravelControlPoints(fArrCalculateBorderTravelTimestamps, animationDirection, cHW, cHH, f11, f12, 0.0f);
        float[] fArr = (float[]) pairCalculateBorderTravelControlPoints.f28131a;
        float[] fArr2 = (float[]) pairCalculateBorderTravelControlPoints.f28132b;
        if (sh != null) {
            sh.setFloatUniform("uMVCpts", fArr);
            sh.setFloatUniform("uMVCpts_anim", fArr2);
        }
    }

    private final void uploadBrushUniforms(RuntimeShader sh) {
        int size = this.lights.size();
        if (size > 20) {
            size = 20;
        }
        BrushUniforms brushUniformsPrepareBrushUniforms = prepareBrushUniforms();
        if (sh != null) {
            sh.setIntUniform("uBrushCount", size);
            sh.setFloatUniform("uBrushPosRad", brushUniformsPrepareBrushUniforms.getPosRad());
            sh.setFloatUniform("uBrushColor", brushUniformsPrepareBrushUniforms.getColors());
            sh.setFloatUniform("uBrushSoftness", brushUniformsPrepareBrushUniforms.getSoftness());
            sh.setFloatUniform("uBrushAngleCosSin", brushUniformsPrepareBrushUniforms.getAngleCosSin());
        }
    }

    private final void uploadUniforms(RuntimeShader sh, float vw2, float vh) {
        float f11 = getResources().getDisplayMetrics().density;
        float fM9478dp = m9478dp(this.viewParams.getInitialRatioX()) * 0.5f;
        float fM9478dp2 = m9478dp(this.viewParams.getInitialRatioY()) * 0.5f;
        uploadBaseUniforms(sh, fM9478dp, fM9478dp2, m9478dp(this.viewParams.getInitialRatioX()), m9478dp(this.viewParams.getInitialRatioY()));
        uploadBrushUniforms(sh);
        uploadAnimationUniforms(sh, f11, fM9478dp, fM9478dp2);
    }

    private final void uploadVisibilitySweepUniforms(RuntimeShader sh, float density, float cHW, float cHH) {
        AIPresenceView aIPresenceView = this;
        int i11 = 1;
        int visCircleNum = (aIPresenceView.viewParams.getVisCircleNum() * 2) + 1;
        float[] fArr = new float[22];
        float[] fArr2 = new float[11];
        float width = aIPresenceView.getWidth() / 2.0f;
        float height = aIPresenceView.getHeight() / 2.0f;
        float fM9478dp = aIPresenceView.m9478dp(aIPresenceView.viewParams.getVisRouteMargin()) + width;
        float fM9478dp2 = aIPresenceView.m9478dp(aIPresenceView.viewParams.getVisRouteMargin()) + height;
        float fMin = Math.min(aIPresenceView.m9478dp(aIPresenceView.viewParams.getCornerRadius()), Math.min(fM9478dp, fM9478dp2));
        float width2 = (cHW * 2.0f) / aIPresenceView.getWidth();
        float height2 = (2.0f * cHH) / aIPresenceView.getHeight();
        float animationOffset = (aIPresenceView.viewParams.getAnimationOffset() + aIPresenceView.getAnimProgress()) * aIPresenceView.viewParams.getAnimationDirection();
        int visCircleNum2 = aIPresenceView.viewParams.getVisCircleNum();
        float f11 = width;
        Pair pairBorderPosition = aIPresenceView.borderPosition(animationOffset, f11, height, fM9478dp, fM9478dp2, fMin);
        float fFloatValue = ((Number) pairBorderPosition.f28131a).floatValue();
        float fFloatValue2 = ((Number) pairBorderPosition.f28132b).floatValue();
        int i12 = visCircleNum2 * 2;
        fArr[i12] = fFloatValue * width2;
        fArr[i12 + 1] = fFloatValue2 * height2;
        fArr2[visCircleNum2] = 1.0f;
        int visCircleNum3 = aIPresenceView.viewParams.getVisCircleNum();
        if (1 <= visCircleNum3) {
            float f12 = 0.0f;
            while (true) {
                float f13 = f11;
                float f14 = fM9478dp;
                float fPow = (float) Math.pow(aIPresenceView.viewParams.getVisRadiusRatio(), i11);
                float visCircleDist = (aIPresenceView.viewParams.getVisCircleDist() * fPow) + f12;
                float animationOffset2 = ((aIPresenceView.viewParams.getAnimationOffset() + aIPresenceView.getAnimProgress()) - visCircleDist) * aIPresenceView.viewParams.getAnimationDirection();
                float animationOffset3 = (aIPresenceView.viewParams.getAnimationOffset() + aIPresenceView.getAnimProgress() + visCircleDist) * aIPresenceView.viewParams.getAnimationDirection();
                height = height;
                fM9478dp = f14;
                Pair pairBorderPosition2 = aIPresenceView.borderPosition(animationOffset2, f13, height, fM9478dp, fM9478dp2, fMin);
                float fFloatValue3 = ((Number) pairBorderPosition2.f28131a).floatValue();
                float fFloatValue4 = ((Number) pairBorderPosition2.f28132b).floatValue();
                int i13 = visCircleNum2 + i11;
                int i14 = i13 * 2;
                fArr[i14] = fFloatValue3 * width2;
                fArr[i14 + 1] = fFloatValue4 * height2;
                fArr2[i13] = fPow;
                aIPresenceView = this;
                Pair pairBorderPosition3 = aIPresenceView.borderPosition(animationOffset3, f13, height, fM9478dp, fM9478dp2, fMin);
                float fFloatValue5 = ((Number) pairBorderPosition3.f28131a).floatValue();
                float fFloatValue6 = ((Number) pairBorderPosition3.f28132b).floatValue();
                int i15 = visCircleNum2 - i11;
                int i16 = i15 * 2;
                fArr[i16] = fFloatValue5 * width2;
                fArr[i16 + 1] = fFloatValue6 * height2;
                fArr2[i15] = fPow;
                if (i11 == visCircleNum3) {
                    break;
                }
                i11++;
                f11 = f13;
                f12 = visCircleDist;
            }
        }
        if (sh != null) {
            sh.setFloatUniform("uVisSnakePos", fArr);
            sh.setFloatUniform("uVisRadius", aIPresenceView.viewParams.getVisRadius() * density);
            sh.setFloatUniform("uVisOuterBandWidth", aIPresenceView.viewParams.getVisOuterBandWidth() * density);
            sh.setFloatUniform("uVisInnerBandWidth", aIPresenceView.viewParams.getVisInnerBandWidth() * density);
            sh.setFloatUniform("uVisSoftMinCoef", aIPresenceView.viewParams.getVisSoftMinCoef());
            sh.setFloatUniform("uVisSnakeRadiusRatio", fArr2);
            sh.setIntUniform("uVisSnakeNum", visCircleNum);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws Throwable {
        ?? r5;
        AbstractC6405j.m14278f(canvas, "canvas");
        RuntimeShader runtimeShader = this.viewshader;
        if (runtimeShader == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        try {
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            r5 = (width > 0.0f ? 1 : (width == 0.0f ? 0 : -1));
            try {
                if (r5 <= 0 || height <= 0.0f) {
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(iSave);
                    return;
                }
                uploadUniforms(runtimeShader, width, height);
                Paint paint = new Paint();
                paint.setShader(runtimeShader);
                canvas.drawRect(0.0f, 0.0f, width, height, paint);
                canvas.restoreToCount(iSave);
                super.dispatchDraw(canvas);
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r5 = canvas;
        }
        Throwable th4 = th;
        r5.restoreToCount(iSave);
        throw th4;
    }

    public final float getAnimProgress() {
        return this.animProgress;
    }

    public final AnimationState getAnimState() {
        return this.animState;
    }

    public final Function1 getOnStateChanged() {
        return this.onStateChanged;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }

    @Override // android.view.View
    public void onSizeChanged(int w3, int h11, int oldw, int oldh) {
        super.onSizeChanged(w3, h11, oldw, oldh);
        RuntimeShader runtimeShader = this.viewshader;
        if (runtimeShader != null) {
            runtimeShader.setFloatUniform("uResolution", this.viewParams.getInitialRatioX() / getWidth(), this.viewParams.getInitialRatioY() / getHeight());
        }
        RuntimeShader runtimeShader2 = this.viewshader;
        if (runtimeShader2 != null) {
            runtimeShader2.setFloatUniform("uOriginalResolution", getWidth(), getHeight());
        }
    }

    public final void pause() {
        if (this.animState != AnimationState.RUNNING) {
            return;
        }
        stopHandler();
        setState(AnimationState.PAUSED);
    }

    public final void play() {
        if (this.viewParams.getAnimationMode() == AnimationMode.NONE) {
            return;
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.animState.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                startAnimatorFrom(getAnimProgress());
            } else {
                resumeAnimator();
            }
        }
    }

    public final void printParamsForDebug() {
        Log.d(this.TAG, "========== ViewData Params ==========");
        Log.d(this.TAG, "initialRatioX: " + this.viewParams.getInitialRatioX());
        Log.d(this.TAG, "initialRatioY: " + this.viewParams.getInitialRatioY());
        Log.d(this.TAG, "cornerRadius: " + this.viewParams.getCornerRadius());
        Log.d(this.TAG, "innerMargin: " + this.viewParams.getInnerMargin());
        Log.d(this.TAG, "centerMarginRatioX: " + this.viewParams.getCenterMarginRatioX());
        Log.d(this.TAG, "centerMarginRatioY: " + this.viewParams.getCenterMarginRatioY());
        Log.d(this.TAG, "centerMarginStrength: " + this.viewParams.getCenterMarginRange());
        Log.d(this.TAG, "centerMarginStrength: " + this.viewParams.getCenterMarginStrength());
        Log.d(this.TAG, "visTailLength: " + this.viewParams.getVisTailLength());
        Log.d(this.TAG, "visBandWidth: " + this.viewParams.getVisOuterBandWidth());
        Log.d(this.TAG, "visBandWidth: " + this.viewParams.getVisInnerBandWidth());
        Log.d(this.TAG, "visRadius: " + this.viewParams.getVisRadius());
        Log.d(this.TAG, "visRouteMargin: " + this.viewParams.getVisRouteMargin());
        Log.d(this.TAG, "animationMode: " + this.viewParams.getAnimationMode());
        Log.d(this.TAG, "animationDurationMs: " + this.viewParams.getAnimationDurationMs());
        Log.d(this.TAG, "animationDirection: " + this.viewParams.getAnimationDirection());
        Log.d(this.TAG, "========== Light Params (Brushes) ==========");
        int i11 = 0;
        for (Object obj : this.lights) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            LightData lightData = (LightData) obj;
            Log.d(this.TAG, "Light[" + i11 + "]:");
            Log.d(this.TAG, "  x: " + lightData.getX() + ", y: " + lightData.getY());
            Log.d(this.TAG, "  radiusX: " + lightData.getRadiusX() + ", radiusY: " + lightData.getRadiusY());
            AbstractC0073a.m145A("  color: #", Integer.toHexString(lightData.getColor()), this.TAG);
            Log.d(this.TAG, "  softness: " + lightData.getSoftness() + ", opacity: " + lightData.getOpacity());
            Log.d(this.TAG, "  angleDegrees: " + lightData.getAngleDegrees());
            i11 = i12;
        }
    }

    public final void reset() {
        cancelAnimator();
        setAnimProgress(0.0f);
        setState(AnimationState.IDLE);
    }

    public final void seekTo(float progress) {
        setAnimProgress(AbstractC11346v1.m20595b(progress, 0.0f, 1.0f));
        if (this.animState == AnimationState.RUNNING) {
            this.lastFrameTimeMs = System.currentTimeMillis() - ((long) (getAnimProgress() * this.viewParams.getAnimationDurationMs()));
        }
    }

    public final void setFrameRate(long frameRate) {
        this.frameRate = clamp(frameRate, 0L, 120L);
        update();
    }

    public final void setLightsViewData(List<LightData> lightdata, ViewData viewdata) {
        if (lightdata != null) {
            this.lights = lightdata;
        }
        if (viewdata != null) {
            this.viewParams = viewdata;
        }
        uploadUniforms(this.viewshader, getWidth(), getHeight());
        update();
    }

    public final void setOnStateChangedListener(Function1 listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.onStateChanged = listener;
    }

    public final void setViewData(Float initialRatioX, Float initialRatioY, Float cornerRadius, Float innerMargin, Float centerMarginRatioX, Float centerMarginRatioY, Float centerMarginStrength, Float centerMarginRange, Float visTailLength, Float visOuterBandWidth, Float visInnerBandWidth, Float visSoftMinCoef, Float visRadius, AnimationMode animationMode, Long animationDurationMs, Float animationDirection, Float animationOffset) {
        if (initialRatioX != null) {
            this.viewParams.setInitialRatioX(initialRatioX.floatValue());
        }
        if (initialRatioY != null) {
            this.viewParams.setInitialRatioY(initialRatioY.floatValue());
        }
        if (cornerRadius != null) {
            this.viewParams.setCornerRadius(cornerRadius.floatValue());
        }
        if (innerMargin != null) {
            this.viewParams.setInnerMargin(innerMargin.floatValue());
        }
        if (centerMarginRatioX != null) {
            this.viewParams.setCenterMarginRatioX(centerMarginRatioX.floatValue());
        }
        if (centerMarginRatioY != null) {
            this.viewParams.setCenterMarginRatioY(centerMarginRatioY.floatValue());
        }
        if (centerMarginStrength != null) {
            this.viewParams.setCenterMarginStrength(centerMarginStrength.floatValue());
        }
        if (centerMarginRange != null) {
            this.viewParams.setCenterMarginRange(centerMarginRange.floatValue());
        }
        if (visTailLength != null) {
            this.viewParams.setVisTailLength(visTailLength.floatValue());
        }
        if (visOuterBandWidth != null) {
            this.viewParams.setVisOuterBandWidth(visOuterBandWidth.floatValue());
        }
        if (visInnerBandWidth != null) {
            this.viewParams.setVisInnerBandWidth(visInnerBandWidth.floatValue());
        }
        if (visSoftMinCoef != null) {
            this.viewParams.setVisSoftMinCoef(visSoftMinCoef.floatValue());
        }
        if (visRadius != null) {
            this.viewParams.setVisRadius(visRadius.floatValue());
        }
        if (animationMode != null) {
            this.viewParams.setAnimationMode(animationMode);
        }
        if (animationDurationMs != null) {
            this.viewParams.setAnimationDurationMs(animationDurationMs.longValue());
        }
        if (animationDirection != null) {
            this.viewParams.setAnimationDirection(animationDirection.floatValue());
        }
        if (animationOffset != null) {
            this.viewParams.setAnimationOffset(animationOffset.floatValue());
        }
        update();
    }

    public final void setViewDataAnimationDirection(float value) {
        this.viewParams.setAnimationDirection(value);
        update();
    }

    public final void setViewDataAnimationDurationMs(long value) {
        this.viewParams.setAnimationDurationMs(value);
        update();
    }

    public final void setViewDataAnimationMode(AnimationMode value) {
        AbstractC6405j.m14278f(value, "value");
        this.viewParams.setAnimationMode(value);
        update();
    }

    public final void setViewDataAnimationOffset(float value) {
        this.viewParams.setAnimationOffset(value);
        update();
    }

    public final void setViewDataCenterMargin(float ratioX, float ratioY, float strength, float range) {
        this.viewParams.setCenterMarginRatioX(ratioX);
        this.viewParams.setCenterMarginRatioY(ratioY);
        this.viewParams.setCenterMarginStrength(strength);
        this.viewParams.setCenterMarginRange(range);
        update();
    }

    public final void setViewDataCornerRadius(float value) {
        this.viewParams.setCornerRadius(value);
        update();
    }

    public final void setViewDataInitialRatio(float w3, float h11) {
        this.viewParams.setInitialRatioX(w3);
        this.viewParams.setInitialRatioY(h11);
        update();
    }

    public final void setViewDataInnerMargin(float value) {
        this.viewParams.setInnerMargin(value);
        update();
    }

    public final void setViewDataVisCircleDist(float value) {
        this.viewParams.setVisCircleDist(value);
        update();
    }

    public final void setViewDataVisCircleNum(int value) {
        this.viewParams.setVisCircleNum(value);
        update();
    }

    public final void setViewDataVisInnerBandWidth(float value) {
        this.viewParams.setVisInnerBandWidth(value);
        update();
    }

    public final void setViewDataVisMargin(float value) {
        this.viewParams.setVisRouteMargin(value);
        update();
    }

    public final void setViewDataVisOuterBandWidth(float value) {
        this.viewParams.setVisOuterBandWidth(value);
        update();
    }

    public final void setViewDataVisRadius(float value) {
        this.viewParams.setVisRadius(value);
        update();
    }

    public final void setViewDataVisRadiusRatio(float value) {
        this.viewParams.setVisRadiusRatio(value);
        update();
    }

    public final void setViewDataVisSoftMinCoef(float value) {
        this.viewParams.setVisSoftMinCoef(value);
        update();
    }

    public final void setViewDataVisTailLength(float value) {
        this.viewParams.setVisTailLength(value);
        update();
    }

    public final void stop() {
        cancelAnimator();
        setAnimProgress(0.0f);
        setState(AnimationState.STOPPED);
    }

    private final long clamp(long value, long min, long max) {
        return Math.min(Math.max(value, min), max);
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/AIPresenceView$LightData;", "", "x", "", "y", "radiusX", "radiusY", WiggleAnimationConfig.KEY_COLORINT, "", "softness", "opacity", "angleDegrees", "(FFFFIFFF)V", "getAngleDegrees", "()F", "getColor", "()I", "getOpacity", "getRadiusX", "getRadiusY", "getSoftness", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final /* data */ class LightData {
        private final float angleDegrees;
        private final int color;
        private final float opacity;
        private final float radiusX;
        private final float radiusY;
        private final float softness;
        private final float x;
        private final float y;

        public LightData(float f11, float f12, float f13, float f14, int i11, float f15, float f16, float f17) {
            this.x = f11;
            this.y = f12;
            this.radiusX = f13;
            this.radiusY = f14;
            this.color = i11;
            this.softness = f15;
            this.opacity = f16;
            this.angleDegrees = f17;
        }

        public static /* synthetic */ LightData copy$default(LightData lightData, float f11, float f12, float f13, float f14, int i11, float f15, float f16, float f17, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                f11 = lightData.x;
            }
            if ((i12 & 2) != 0) {
                f12 = lightData.y;
            }
            if ((i12 & 4) != 0) {
                f13 = lightData.radiusX;
            }
            if ((i12 & 8) != 0) {
                f14 = lightData.radiusY;
            }
            if ((i12 & 16) != 0) {
                i11 = lightData.color;
            }
            if ((i12 & 32) != 0) {
                f15 = lightData.softness;
            }
            if ((i12 & 64) != 0) {
                f16 = lightData.opacity;
            }
            if ((i12 & 128) != 0) {
                f17 = lightData.angleDegrees;
            }
            float f18 = f16;
            float f19 = f17;
            int i13 = i11;
            float f21 = f15;
            return lightData.copy(f11, f12, f13, f14, i13, f21, f18, f19);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getRadiusX() {
            return this.radiusX;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getRadiusY() {
            return this.radiusY;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getSoftness() {
            return this.softness;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getOpacity() {
            return this.opacity;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final float getAngleDegrees() {
            return this.angleDegrees;
        }

        public final LightData copy(float x2, float y6, float radiusX, float radiusY, int color, float softness, float opacity, float angleDegrees) {
            return new LightData(x2, y6, radiusX, radiusY, color, softness, opacity, angleDegrees);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LightData)) {
                return false;
            }
            LightData lightData = (LightData) other;
            return Float.compare(this.x, lightData.x) == 0 && Float.compare(this.y, lightData.y) == 0 && Float.compare(this.radiusX, lightData.radiusX) == 0 && Float.compare(this.radiusY, lightData.radiusY) == 0 && this.color == lightData.color && Float.compare(this.softness, lightData.softness) == 0 && Float.compare(this.opacity, lightData.opacity) == 0 && Float.compare(this.angleDegrees, lightData.angleDegrees) == 0;
        }

        public final float getAngleDegrees() {
            return this.angleDegrees;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getOpacity() {
            return this.opacity;
        }

        public final float getRadiusX() {
            return this.radiusX;
        }

        public final float getRadiusY() {
            return this.radiusY;
        }

        public final float getSoftness() {
            return this.softness;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return Float.hashCode(this.angleDegrees) + AbstractC0073a.m149a(this.opacity, AbstractC0073a.m149a(this.softness, AbstractC2834b.m8485b(this.color, AbstractC0073a.m149a(this.radiusY, AbstractC0073a.m149a(this.radiusX, AbstractC0073a.m149a(this.y, Float.hashCode(this.x) * 31, 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            float f11 = this.x;
            float f12 = this.y;
            float f13 = this.radiusX;
            float f14 = this.radiusY;
            int i11 = this.color;
            float f15 = this.softness;
            float f16 = this.opacity;
            float f17 = this.angleDegrees;
            StringBuilder sbM172x = AbstractC0073a.m172x("LightData(x=", ", y=", ", radiusX=", f11, f12);
            AbstractC2834b.m8481B(sbM172x, f13, ", radiusY=", f14, ", color=");
            sbM172x.append(i11);
            sbM172x.append(", softness=");
            sbM172x.append(f15);
            sbM172x.append(", opacity=");
            sbM172x.append(f16);
            sbM172x.append(", angleDegrees=");
            sbM172x.append(f17);
            sbM172x.append(")");
            return sbM172x.toString();
        }

        public /* synthetic */ LightData(float f11, float f12, float f13, float f14, int i11, float f15, float f16, float f17, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(f11, f12, f13, f14, i11, (i12 & 32) != 0 ? 0.6f : f15, (i12 & 64) != 0 ? 1.0f : f16, (i12 & 128) != 0 ? 0.0f : f17);
        }
    }

    public /* synthetic */ AIPresenceView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPresenceView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
